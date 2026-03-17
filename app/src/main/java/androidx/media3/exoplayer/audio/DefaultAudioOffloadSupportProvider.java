package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioOffloadSupport;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultAudioOffloadSupportProvider implements DefaultAudioSink.AudioOffloadSupportProvider {
    private final Context ColorUtils;
    private Boolean IsEnabledMessage;

    public DefaultAudioOffloadSupportProvider() {
        this(null);
    }

    public DefaultAudioOffloadSupportProvider(Context context) {
        this.ColorUtils = context;
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioOffloadSupportProvider
    public final AudioOffloadSupport IsEnabledMessageCompanion(Format format, AudioAttributes audioAttributes) {
        boolean zBooleanValue;
        AudioManager audioManager;
        Assertions.FlutterError(format);
        Assertions.FlutterError(audioAttributes);
        if (Util.ToggleMessage < 29 || format.AudioAttributesImplBaseParcelizer == -1) {
            return AudioOffloadSupport.ColorUtilsCompanion;
        }
        Context context = this.ColorUtils;
        Boolean bool = this.IsEnabledMessage;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null && (audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO)) != null) {
                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                boolean z = false;
                if (parameters != null && parameters.equals("offloadVariableRateSupported=1")) {
                    z = true;
                }
                this.IsEnabledMessage = Boolean.valueOf(z);
            } else {
                this.IsEnabledMessage = Boolean.FALSE;
            }
            zBooleanValue = this.IsEnabledMessage.booleanValue();
        }
        int iFlutterError = androidx.media3.common.MimeTypes.FlutterError((String) Assertions.FlutterError(format.MediaBrowserCompatApi21Impl), format.IPostMessageServiceStub);
        if (iFlutterError == 0 || Util.ToggleMessage < Util.IsEnabledMessage(iFlutterError)) {
            return AudioOffloadSupport.ColorUtilsCompanion;
        }
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(format.IPostMessageService);
        if (iColorUtilsCompanion == 0) {
            return AudioOffloadSupport.ColorUtilsCompanion;
        }
        try {
            AudioFormat audioFormatColorUtils = Util.ColorUtils(format.AudioAttributesImplBaseParcelizer, iColorUtilsCompanion, iFlutterError);
            if (Util.ToggleMessage >= 31) {
                if (audioAttributes.FlutterError == null) {
                    audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
                }
                return Api31.FlutterError(audioFormatColorUtils, audioAttributes.FlutterError.IsEnabledMessage, zBooleanValue);
            }
            if (audioAttributes.FlutterError == null) {
                audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
            }
            return Api29.ColorUtilsCompanion(audioFormatColorUtils, audioAttributes.FlutterError.IsEnabledMessage, zBooleanValue);
        } catch (IllegalArgumentException unused) {
            return AudioOffloadSupport.ColorUtilsCompanion;
        }
    }

    static final class Api29 {
        private Api29() {
        }

        public static AudioOffloadSupport ColorUtilsCompanion(AudioFormat audioFormat, android.media.AudioAttributes audioAttributes, boolean z) {
            if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
                return AudioOffloadSupport.ColorUtilsCompanion;
            }
            AudioOffloadSupport.Builder builder = new AudioOffloadSupport.Builder();
            builder.IsEnabledMessage = true;
            builder.IsEnabledMessageCompanion = z;
            return builder.IsEnabledMessage();
        }
    }

    static final class Api31 {
        private Api31() {
        }

        public static AudioOffloadSupport FlutterError(AudioFormat audioFormat, android.media.AudioAttributes audioAttributes, boolean z) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return AudioOffloadSupport.ColorUtilsCompanion;
            }
            AudioOffloadSupport.Builder builder = new AudioOffloadSupport.Builder();
            boolean z2 = Util.ToggleMessage > 32 && playbackOffloadSupport == 2;
            builder.IsEnabledMessage = true;
            builder.FlutterError = z2;
            builder.IsEnabledMessageCompanion = z;
            return builder.IsEnabledMessage();
        }
    }
}
