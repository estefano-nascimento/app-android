package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.util.ObjectsCompat;
import androidx.media.AudioAttributesCompat;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes6.dex */
public class AudioFocusRequestCompat {
    static final AudioAttributesCompat FlutterError = new AudioAttributesCompat.Builder().FlutterError(1).ColorUtilsCompanion();
    private final AudioAttributesCompat ColorUtils;
    private final int ColorUtilsCompanion;
    private final Object IsEnabledMessage;
    private final Handler IsEnabledMessageCompanion;
    private final AudioManager.OnAudioFocusChangeListener Messages_gKt;
    private final boolean ToggleMessage;

    AudioFocusRequestCompat(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributesCompat audioAttributesCompat, boolean z) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = handler;
        this.ColorUtils = audioAttributesCompat;
        this.ToggleMessage = z;
        if (Build.VERSION.SDK_INT >= 26 || handler.getLooper() == Looper.getMainLooper()) {
            this.Messages_gKt = onAudioFocusChangeListener;
        } else {
            this.Messages_gKt = new OnAudioFocusChangeListenerHandlerCompat(onAudioFocusChangeListener, handler);
        }
        this.IsEnabledMessage = Build.VERSION.SDK_INT >= 26 ? Api26Impl.kA_(i, IsEnabledMessage(), z, this.Messages_gKt, handler) : null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFocusRequestCompat)) {
            return false;
        }
        AudioFocusRequestCompat audioFocusRequestCompat = (AudioFocusRequestCompat) obj;
        return this.ColorUtilsCompanion == audioFocusRequestCompat.ColorUtilsCompanion && this.ToggleMessage == audioFocusRequestCompat.ToggleMessage && ObjectsCompat.IsEnabledMessageCompanion(this.Messages_gKt, audioFocusRequestCompat.Messages_gKt) && ObjectsCompat.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, audioFocusRequestCompat.IsEnabledMessageCompanion) && ObjectsCompat.IsEnabledMessageCompanion(this.ColorUtils, audioFocusRequestCompat.ColorUtils);
    }

    public int hashCode() {
        return ObjectsCompat.IsEnabledMessage(Integer.valueOf(this.ColorUtilsCompanion), this.Messages_gKt, this.IsEnabledMessageCompanion, this.ColorUtils, Boolean.valueOf(this.ToggleMessage));
    }

    AudioAttributes IsEnabledMessage() {
        AudioAttributesCompat audioAttributesCompat = this.ColorUtils;
        if (audioAttributesCompat != null) {
            return (AudioAttributes) audioAttributesCompat.FlutterError();
        }
        return null;
    }

    AudioFocusRequest kz_() {
        return Util$$ExternalSyntheticApiModelOutline0.kK_(this.IsEnabledMessage);
    }

    public static final class Builder {
        private AudioManager.OnAudioFocusChangeListener ColorUtils;
        private AudioAttributesCompat ColorUtilsCompanion = AudioFocusRequestCompat.FlutterError;
        private Handler FlutterError;
        private int IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        private static boolean ColorUtilsCompanion(int i) {
            return i == 1 || i == 2 || i == 3 || i == 4;
        }

        public Builder(int i) {
            IsEnabledMessage(i);
        }

        public final Builder IsEnabledMessage(int i) {
            if (ColorUtilsCompanion(i)) {
                this.IsEnabledMessage = i;
                return this;
            }
            StringBuilder sb = new StringBuilder("Illegal audio focus gain type ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }

        public final Builder FlutterError(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            return IsEnabledMessageCompanion(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
        }

        public final Builder IsEnabledMessageCompanion(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            if (onAudioFocusChangeListener == null) {
                throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
            }
            if (handler == null) {
                throw new IllegalArgumentException("Handler must not be null");
            }
            this.ColorUtils = onAudioFocusChangeListener;
            this.FlutterError = handler;
            return this;
        }

        public final Builder ColorUtilsCompanion(AudioAttributesCompat audioAttributesCompat) {
            if (audioAttributesCompat == null) {
                throw new NullPointerException("Illegal null AudioAttributes");
            }
            this.ColorUtilsCompanion = audioAttributesCompat;
            return this;
        }

        public final AudioFocusRequestCompat ColorUtilsCompanion() {
            if (this.ColorUtils == null) {
                throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
            }
            return new AudioFocusRequestCompat(this.IsEnabledMessage, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        }

        public final Builder FlutterError(boolean z) {
            this.IsEnabledMessageCompanion = z;
            return this;
        }
    }

    static class OnAudioFocusChangeListenerHandlerCompat implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {
        private final Handler ColorUtilsCompanion;
        private final AudioManager.OnAudioFocusChangeListener IsEnabledMessageCompanion;

        OnAudioFocusChangeListenerHandlerCompat(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.IsEnabledMessageCompanion = onAudioFocusChangeListener;
            this.ColorUtilsCompanion = new Handler(handler.getLooper(), this);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            Handler handler = this.ColorUtilsCompanion;
            handler.sendMessage(Message.obtain(handler, 2782386, i, 0));
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 2782386) {
                return false;
            }
            this.IsEnabledMessageCompanion.onAudioFocusChange(message.arg1);
            return true;
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static AudioFocusRequest kA_(int i, AudioAttributes audioAttributes, boolean z, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            return new AudioFocusRequest.Builder(i).setAudioAttributes(audioAttributes).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        }
    }

    public AudioManager.OnAudioFocusChangeListener IsEnabledMessageCompanion() {
        return this.Messages_gKt;
    }

    public int ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    public AudioAttributesCompat ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
