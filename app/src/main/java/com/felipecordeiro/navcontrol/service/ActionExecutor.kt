package com.felipecordeiro.navcontrol.service

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.media.AudioManager
import com.felipecordeiro.navcontrol.domain.NavAction

class ActionExecutor(
    private val service: AccessibilityService
) {
    private val audioManager =
        service.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    fun execute(action: NavAction) {
        when (action) {
            NavAction.VOLUME_UP -> {
                audioManager.adjustStreamVolume(
                    AudioManager.STREAM_MUSIC,
                    AudioManager.ADJUST_RAISE,
                    AudioManager.FLAG_SHOW_UI
                )
            }

            NavAction.VOLUME_DOWN -> {
                audioManager.adjustStreamVolume(
                    AudioManager.STREAM_MUSIC,
                    AudioManager.ADJUST_LOWER,
                    AudioManager.FLAG_SHOW_UI
                )
            }

            NavAction.LOCK_SCREEN -> {
                service.performGlobalAction(AccessibilityService.GLOBAL_ACTION_LOCK_SCREEN)
            }

            NavAction.POWER_MENU -> {
                service.performGlobalAction(AccessibilityService.GLOBAL_ACTION_POWER_DIALOG)
            }
        }
    }
}