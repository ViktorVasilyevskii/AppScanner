package com.vasilevskii.appdangerscanner.feature.apps.details.viewmodel

import android.content.Context
import android.graphics.drawable.Drawable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vasilevskii.appdangerscanner.core.ui_model.AppInfoDetailsWithIcon
import com.vasilevskii.appdangerscanner.core.ui_model.RiskFactorGroup
import com.vasilevskii.appdangerscanner.domain.repository.AppInfoRepository
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.AppDetailsState
import com.vasilevskii.appdangerscanner.feature.apps.details.navigation.AppDetailsDestination
import com.vasilevskii.appdangerscanner.feature.apps.risk.RiskEvaluator
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val appInfoRepository: AppInfoRepository,
    savedStateHandle: SavedStateHandle,
    @ApplicationContext private val context: Context,
    private val riskEvaluator: RiskEvaluator
) : ViewModel() {

    private val packageName: String =
        requireNotNull(savedStateHandle.get<String>(AppDetailsDestination.ARG_PACKAGE)) {
            "Missing argument: ${AppDetailsDestination.ARG_PACKAGE}"
        }

    private val packageManager = context.packageManager

    private val _state = MutableStateFlow(AppDetailsState())
    val state = _state.asStateFlow()

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(isLoading = true, error = null) }

            runCatching {
                val appInfo = appInfoRepository.getAppDetails(packageName)
                val icon = loadIconSafely(packageName)
                val risk = riskEvaluator.evaluateApp(appInfo)

                val groups = risk.factors
                    .groupBy { it.category }
                    .map { (category, factors) ->
                        RiskFactorGroup(category,
                            factors.sortedByDescending {
                                it.effectiveRisk()
                            }
                        )
                    }

                AppInfoDetailsWithIcon(appInfo, icon, risk, groups)
            }.onSuccess { data ->
                _state.update {
                    it.copy(isLoading = false, data = data)
                }
            }.onFailure { e ->
                _state.update {
                    it.copy(isLoading = false, error = e.message)
                }
            }
        }
    }

    private fun loadIconSafely(packageName: String): Drawable? {
        return try {
            packageManager.getApplicationIcon(packageName)
        } catch (e: Exception) {
            null
        }
    }
}