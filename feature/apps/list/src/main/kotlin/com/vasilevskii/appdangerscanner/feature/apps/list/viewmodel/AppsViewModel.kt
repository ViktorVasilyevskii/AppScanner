package com.vasilevskii.appdangerscanner.feature.apps.list.viewmodel

import android.content.Context
import android.graphics.drawable.Drawable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vasilevskii.appdangerscanner.core.domain.RiskLevel
import com.vasilevskii.appdangerscanner.data.source.repository.AppInfoCollectorRepository
import com.vasilevskii.appdangerscanner.domain.repository.AppsRepository
import com.vasilevskii.appdangerscanner.domain.usecase.GetInstalledAppsUseCase
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.AppsListState
import com.vasilevskii.appdangerscanner.feature.apps.risk.RiskEvaluator
import com.vasilevskii.appdangerscanner.ui.model.AppInfoDetailsWithIcon
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppsViewModel @Inject constructor(
    private val appsRepository: AppsRepository,
    private val appInfoCollectorRepository: AppInfoCollectorRepository,
    private val riskEvaluator: RiskEvaluator,
    @ApplicationContext private val context: Context
    ) : ViewModel() {

    private val getInstalledAppsUseCase = GetInstalledAppsUseCase(appsRepository)

    private val searchQuery = MutableStateFlow("")

    private val _state = MutableStateFlow(AppsListState(isLoading = true))
    val state: StateFlow<AppsListState> = _state

    private val _selectedRiskLevel = MutableStateFlow<RiskLevel?>(null)
    val selectedRiskLevel: StateFlow<RiskLevel?> = _selectedRiskLevel

    val filteredApps: StateFlow<List<AppInfoDetailsWithIcon>> =
        combine(_state, searchQuery, _selectedRiskLevel) {
            state, searchQuery, riskLevel ->

            val query = searchQuery.trim().lowercase()

            state.apps.filter { app ->

                val appName = app.appInfoDetails.appName.lowercase()
                val packageName = app.appInfoDetails.packageName.lowercase()

                val matchesSearch = query.isEmpty() || appName.contains(query) || packageName.contains(query)
                val matchesRisk = riskLevel == null || app.riskResult?.level == riskLevel

                matchesSearch && matchesRisk
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        loadApps()
    }

    fun setRiskFilter(level: RiskLevel?) {
        _selectedRiskLevel.value = level
    }

    fun updateSearchQuery(newQuery: String) {
        _state.update {
            it.copy(searchQuery = newQuery)
        }
        searchQuery.value = newQuery
    }

    private fun loadApps() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val installedApps = getInstalledAppsUseCase().first()
                val installedAppsList: List<AppInfoDetailsWithIcon> =
                    appInfoCollectorRepository.getApps(installedApps)
                        .map { details ->
                            AppInfoDetailsWithIcon(
                                appInfoDetails = details,
                                riskResult = riskEvaluator.evaluateApp(details)
                            )
                        }

                _state.update {
                    it.copy(
                        apps = installedAppsList,
                        isLoading = false,
                        error = null
                    )
                }

                loadIconsIncrementally(installedAppsList)
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Error"
                    )
                }
            }
        }
    }

    private fun loadIconsIncrementally(installedApps: List<AppInfoDetailsWithIcon>) {
        viewModelScope.launch(Dispatchers.IO) {

            var current = installedApps

            installedApps.chunked(8).forEach { chunk ->

                val updatedChunk = chunk.map { app ->
                    val icon = loadIconSafely(app.appInfoDetails.packageName)

                    current.find {
                        it.appInfoDetails.packageName == app.appInfoDetails.packageName
                    }?.copy(icon = icon)
                }

                current = current.map { existing ->
                    updatedChunk.find {
                        it?.appInfoDetails?.packageName == existing.appInfoDetails.packageName
                    } ?: existing
                }

                _state.update {
                    it.copy(
                        apps = current,
                    )
                }
            }
        }
    }

    private fun loadIconSafely(packageName: String): Drawable? {
        return try {
            context.packageManager.getApplicationIcon(packageName)
        } catch (ignored: Exception) {
            null
        }
    }
}