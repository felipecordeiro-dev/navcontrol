package com.felipecordeiro.navcontrol.service

import android.accessibilityservice.AccessibilityService
import android.annotation.SuppressLint
import android.util.Log
import android.view.accessibility.AccessibilityEvent

@SuppressLint("AccessibilityPolicy")
class NavControlAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.d(TAG, "NavControl AccessibilityService conectado!")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Não precisamos ler eventos da tela por enquanto
    }

    override fun onInterrupt() {
        Log.d(TAG, "NavControl AccessibilityService interrompido.")
    }

    companion object {
        private const val TAG = "NavControlService"
    }
}