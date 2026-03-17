package androidx.media;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioManagerCompat {
    public static int IsEnabledMessage(AudioManager audioManager, AudioFocusRequestCompat audioFocusRequestCompat) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (audioFocusRequestCompat == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.kC_(audioManager, audioFocusRequestCompat.kz_());
        }
        return audioManager.requestAudioFocus(audioFocusRequestCompat.IsEnabledMessageCompanion(), audioFocusRequestCompat.ColorUtilsCompanion().IsEnabledMessage(), audioFocusRequestCompat.ColorUtils());
    }

    public static int ColorUtilsCompanion(AudioManager audioManager, AudioFocusRequestCompat audioFocusRequestCompat) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (audioFocusRequestCompat == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.kB_(audioManager, audioFocusRequestCompat.kz_());
        }
        return audioManager.abandonAudioFocus(audioFocusRequestCompat.IsEnabledMessageCompanion());
    }

    private AudioManagerCompat() {
    }

    static class Api21Impl {
        private Api21Impl() {
        }
    }

    static class Api26Impl {
        static int kB_(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
            return audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }

        static int kC_(AudioManager audioManager, AudioFocusRequest audioFocusRequest) {
            return audioManager.requestAudioFocus(audioFocusRequest);
        }

        private Api26Impl() {
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }
    }
}
