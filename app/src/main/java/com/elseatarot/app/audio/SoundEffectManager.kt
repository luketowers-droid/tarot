package com.elseatarot.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.util.Log
import com.elseatarot.app.R

class SoundEffectManager(context: Context) {

    private val soundPool: SoundPool
    private val revealSoundId: Int
    private val successSoundId: Int
    private val failSoundId: Int

    var isMuted: Boolean = false

    init {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(audioAttributes)
            .build()

        revealSoundId = soundPool.load(context, R.raw.reveal, 1)
        successSoundId = soundPool.load(context, R.raw.success, 1)
        failSoundId = soundPool.load(context, R.raw.fail, 1)
    }

    fun playReveal() {
        if (!isMuted) {
            soundPool.play(revealSoundId, 0.9f, 0.9f, 1, 0, 1.0f)
        }
    }

    fun playSuccess() {
        if (!isMuted) {
            soundPool.play(successSoundId, 1.0f, 1.0f, 1, 0, 1.0f)
        }
    }

    fun playFail() {
        if (!isMuted) {
            soundPool.play(failSoundId, 0.8f, 0.8f, 1, 0, 1.0f)
        }
    }

    fun release() {
        soundPool.release()
    }
}
