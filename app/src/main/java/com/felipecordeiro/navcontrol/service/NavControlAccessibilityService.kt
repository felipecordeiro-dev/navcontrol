package com.felipecordeiro.navcontrol.service

import android.accessibilityservice.AccessibilityService
import android.annotation.SuppressLint
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@SuppressLint("AccessibilityPolicy")
class NavControlAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        _isRunning.value = true
        Log.d(TAG, "NavControl AccessibilityService conectado!")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Não precisamos ler eventos da tela por enquanto
    }

    override fun onInterrupt() {
        Log.d(TAG, "NavControl AccessibilityService interrompido.")
    }

    override fun onDestroy() {
        super.onDestroy()
        _isRunning.value = false
        Log.d(TAG, "NavControl AccessibilityService desconectado.")
    }

    companion object {
        private const val TAG = "NavControlService"
        private val _isRunning = MutableStateFlow(false)
        val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()
    }
}