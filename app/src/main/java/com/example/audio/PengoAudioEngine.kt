package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

class PengoAudioEngine(context: Context) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var tts: TextToSpeech? = null
    @Volatile
    private var ttsReady = false

    var soundEnabled: Boolean = true
    var hapticsEnabled: Boolean = true

    init {
        try {
            tts = TextToSpeech(appContext) { status ->
                ttsReady = (status == TextToSpeech.SUCCESS)
                if (ttsReady) {
                    tts?.language = Locale.US
                }
            }
        } catch (e: Exception) {
            Log.w("PengoAudio", "TTS unavailable on device", e)
        }
    }

    fun speak(text: String, locale: Locale = Locale.JAPANESE, slow: Boolean = false) {
        if (!soundEnabled || text.isBlank()) return
        val engine = tts
        if (ttsReady && engine != null) {
            try {
                val res = engine.setLanguage(locale)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine.language = Locale.US
                }
                engine.setSpeechRate(if (slow) 0.62f else 0.96f)
                engine.setPitch(1.06f)
                engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pengo_${System.currentTimeMillis()}")
            } catch (e: Exception) {
                Log.w("PengoAudio", "TTS speak failed", e)
                playPop()
            }
        } else {
            playPop()
        }
    }

    fun playPop() {
        if (!soundEnabled) return
        scope.launch { playToneSequence(listOf(ToneNote(520.0, 45, 0.25))) }
    }

    fun playCorrect() {
        if (!soundEnabled) return
        hapticClick(strong = false)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(523.25, 95, 0.35),  // C5
                    ToneNote(659.25, 110, 0.40), // E5
                    ToneNote(783.99, 175, 0.38)  // G5
                )
            )
        }
    }

    fun playWrong() {
        if (!soundEnabled) return
        hapticClick(strong = true)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(260.0, 120, 0.35),
                    ToneNote(195.0, 180, 0.32)
                )
            )
        }
    }

    fun playCelebration() {
        if (!soundEnabled) return
        hapticClick(strong = false)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(523.25, 90, 0.36),  // C5
                    ToneNote(659.25, 90, 0.36),  // E5
                    ToneNote(783.99, 90, 0.36),  // G5
                    ToneNote(1046.50, 290, 0.42) // C6
                )
            )
        }
    }

    fun playPianoNotes(frequenciesHz: List<Double>, noteDurationMs: Int = 420) {
        if (!soundEnabled || frequenciesHz.isEmpty()) return
        scope.launch {
            val notes = frequenciesHz.map { ToneNote(it, noteDurationMs, 0.48, pianoLike = true) }
            playToneSequence(notes)
        }
    }

    fun playChessMove() {
        if (!soundEnabled) return
        hapticClick(strong = false)
        scope.launch {
            playToneSequence(listOf(ToneNote(310.0, 42, 0.28), ToneNote(195.0, 55, 0.22)))
        }
    }

    fun playChessCapture() {
        if (!soundEnabled) return
        hapticClick(strong = true)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(420.0, 45, 0.34),
                    ToneNote(220.0, 80, 0.38)
                )
            )
        }
    }

    fun playChessCheck() {
        if (!soundEnabled) return
        hapticClick(strong = true)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(620.0, 80, 0.36),
                    ToneNote(880.0, 140, 0.40)
                )
            )
        }
    }

    fun playRivalRoast() {
        if (!soundEnabled) return
        hapticClick(strong = false)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(340.0, 65, 0.30),
                    ToneNote(280.0, 65, 0.30),
                    ToneNote(210.0, 120, 0.34)
                )
            )
        }
    }

    fun playComboUp(combo: Int) {
        if (!soundEnabled) return
        val base = 440.0 + (combo.coerceAtMost(8) * 55.0)
        scope.launch {
            playToneSequence(
                listOf(
                    ToneNote(base, 65, 0.30),
                    ToneNote(base * 1.25, 110, 0.34)
                )
            )
        }
    }

    fun hapticClick(strong: Boolean = false) {
        if (!hapticsEnabled) return
        try {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val manager = appContext.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                manager?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                appContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
            if (vibrator?.hasVibrator() == true) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    val duration = if (strong) 45L else 18L
                    val amp = if (strong) 180 else 95
                    vibrator.vibrate(VibrationEffect.createOneShot(duration, amp))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator.vibrate(if (strong) 45L else 18L)
                }
            }
        } catch (_: Exception) {
        }
    }

    private data class ToneNote(
        val freqHz: Double,
        val durationMs: Int,
        val amplitude: Double,
        val pianoLike: Boolean = false
    )

    private fun playToneSequence(notes: List<ToneNote>) {
        val sampleRate = 22050
        val totalSamples = notes.sumOf { (sampleRate * it.durationMs / 1000.0).toInt() }
        if (totalSamples <= 0) return

        val pcm = ShortArray(totalSamples)
        var offset = 0
        for (note in notes) {
            val count = (sampleRate * note.durationMs / 1000.0).toInt()
            for (i in 0 until count) {
                val t = i.toDouble() / sampleRate
                val progress = i.toDouble() / count.coerceAtLeast(1)
                val attack = (i / (sampleRate * 0.008)).coerceAtMost(1.0)
                val envelope = if (note.pianoLike) {
                    attack * exp(-3.8 * progress)
                } else {
                    attack * (1.0 - progress * progress)
                }
                val wave = if (note.pianoLike) {
                    sin(2.0 * PI * note.freqHz * t) * 0.7 +
                        sin(4.0 * PI * note.freqHz * t) * 0.22 +
                        sin(6.0 * PI * note.freqHz * t) * 0.08
                } else {
                    sin(2.0 * PI * note.freqHz * t) * 0.85 +
                        sin(4.0 * PI * note.freqHz * t) * 0.15
                }
                val sample = (wave * envelope * note.amplitude * Short.MAX_VALUE).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                if (offset + i < pcm.size) {
                    pcm[offset + i] = sample.toShort()
                }
            }
            offset += count
        }

        try {
            val audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(pcm.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            audioTrack.write(pcm, 0, pcm.size)
            audioTrack.play()
            Thread.sleep((totalSamples * 1000L / sampleRate) + 40L)
            audioTrack.stop()
            audioTrack.release()
        } catch (e: Exception) {
            Log.w("PengoAudio", "AudioTrack playback error", e)
        }
    }

    fun release() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        }
    }
}
