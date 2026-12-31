package com.elseatarot.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import com.elseatarot.app.R

class SoundEffectManager(context: Context) {

    private val appContext = context.applicationContext
    private val audioAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_GAME)
        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
        .build()

    private val soundPool: SoundPool
    private val successSoundId: Int
    private val failSoundId: Int
    private var revealPlayer: MediaPlayer? = null

    var isMuted: Boolean = false

    init {
        soundPool = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(audioAttributes)
            .build()

        successSoundId = soundPool.load(appContext, R.raw.success, 1)
        failSoundId = soundPool.load(appContext, R.raw.fail, 1)
    }

    fun playReveal() {
        if (isMuted) return

        // Use MediaPlayer for the longer reveal clip so it never hits SoundPool's 1 MB PCM buffer cap
        releaseRevealPlayer()
        revealPlayer = MediaPlayer.create(appContext, R.raw.reveal)?.apply {
            setAudioAttributes(audioAttributes)
            setVolume(0.9f, 0.9f)
            setOnCompletionListener { player ->
                player.release()
                if (revealPlayer === player) {
                    revealPlayer = null
                }
            }
            start()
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

    private fun releaseRevealPlayer() {
        revealPlayer?.run {
            try {
                if (isPlaying) stop()
            } catch (_: IllegalStateException) {
            }
            release()
        }
        revealPlayer = null
    }

    fun release() {
        releaseRevealPlayer()
        soundPool.release()
    }
}
