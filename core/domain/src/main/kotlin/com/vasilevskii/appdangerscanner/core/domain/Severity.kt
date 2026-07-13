package com.vasilevskii.appdangerscanner.core.domain

typealias Severity = Level

fun Severity.toWeight(): Double = when(this) {
    Severity.NONE -> 0.0
    Severity.SAFE -> 0.0
    Severity.LOW -> 0.2
    Severity.MEDIUM -> 0.4
    Severity.HIGH -> 0.7
    Severity.CRITICAL -> 0.9
}