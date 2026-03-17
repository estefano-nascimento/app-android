package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioCapabilitiesReceiver {
    AudioAttributes ColorUtils;
    final AudioDeviceCallbackV23 ColorUtilsCompanion;
    AudioCapabilities FlutterError;
    final ExternalSurroundSoundSettingObserver IsEnabledMessage;
    final Context IsEnabledMessageCompanion;
    final Handler Messages_gKt;
    AudioDeviceInfoApi23 ToggleMessage;
    boolean ToggleMessageCompanion;
    final BroadcastReceiver WakelockPlusApi;
    private final Listener WakelockPlusApiCompanion;

    public interface Listener {
        void IsEnabledMessageCompanion(AudioCapabilities audioCapabilities);
    }

    static /* synthetic */ AudioDeviceInfoApi23 ColorUtilsCompanion(AudioCapabilitiesReceiver audioCapabilitiesReceiver) {
        audioCapabilitiesReceiver.ToggleMessage = null;
        return null;
    }

    AudioCapabilitiesReceiver(Context context, Listener listener, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        Context applicationContext = context.getApplicationContext();
        this.IsEnabledMessageCompanion = applicationContext;
        this.WakelockPlusApiCompanion = (Listener) Assertions.FlutterError(listener);
        this.ColorUtils = audioAttributes;
        this.ToggleMessage = audioDeviceInfoApi23;
        Handler handlerColorUtilsCompanion = Util.ColorUtilsCompanion();
        this.Messages_gKt = handlerColorUtilsCompanion;
        this.ColorUtilsCompanion = Util.ToggleMessage >= 23 ? new AudioDeviceCallbackV23() : null;
        this.WakelockPlusApi = Util.ToggleMessage >= 21 ? new HdmiAudioPlugBroadcastReceiver(this, (byte) 0) : null;
        Uri uriIsEnabledMessageCompanion = AudioCapabilities.IsEnabledMessageCompanion();
        this.IsEnabledMessage = uriIsEnabledMessageCompanion != null ? new ExternalSurroundSoundSettingObserver(handlerColorUtilsCompanion, applicationContext.getContentResolver(), uriIsEnabledMessageCompanion) : null;
    }

    public final void FlutterError(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = this.ToggleMessage;
        if (Util.IsEnabledMessageCompanion(audioDeviceInfo, audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.ColorUtils)) {
            return;
        }
        AudioDeviceInfoApi23 audioDeviceInfoApi232 = audioDeviceInfo != null ? new AudioDeviceInfoApi23(audioDeviceInfo) : null;
        this.ToggleMessage = audioDeviceInfoApi232;
        ColorUtilsCompanion(AudioCapabilities.IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils, audioDeviceInfoApi232));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtilsCompanion(AudioCapabilities audioCapabilities) {
        if (!this.ToggleMessageCompanion || audioCapabilities.equals(this.FlutterError)) {
            return;
        }
        this.FlutterError = audioCapabilities;
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(audioCapabilities);
    }

    final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver() {
        }

        /* synthetic */ HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver audioCapabilitiesReceiver, byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilities.ColorUtilsCompanion(context, intent, audioCapabilitiesReceiver.ColorUtils, AudioCapabilitiesReceiver.this.ToggleMessage));
        }
    }

    final class ExternalSurroundSoundSettingObserver extends ContentObserver {
        final ContentResolver ColorUtilsCompanion;
        final Uri IsEnabledMessage;

        public ExternalSurroundSoundSettingObserver(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.ColorUtilsCompanion = contentResolver;
            this.IsEnabledMessage = uri;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilities.IsEnabledMessage(audioCapabilitiesReceiver.IsEnabledMessageCompanion, AudioCapabilitiesReceiver.this.ColorUtils, AudioCapabilitiesReceiver.this.ToggleMessage));
        }
    }

    final class AudioDeviceCallbackV23 extends AudioDeviceCallback {
        private AudioDeviceCallbackV23() {
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilities.IsEnabledMessage(audioCapabilitiesReceiver.IsEnabledMessageCompanion, AudioCapabilitiesReceiver.this.ColorUtils, AudioCapabilitiesReceiver.this.ToggleMessage));
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (Util.FlutterError(audioDeviceInfoArr, AudioCapabilitiesReceiver.this.ToggleMessage)) {
                AudioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilitiesReceiver.this);
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilities.IsEnabledMessage(audioCapabilitiesReceiver.IsEnabledMessageCompanion, AudioCapabilitiesReceiver.this.ColorUtils, AudioCapabilitiesReceiver.this.ToggleMessage));
        }
    }

    static final class Api23 {
        public static void IsEnabledMessageCompanion(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) Assertions.FlutterError((AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void ColorUtilsCompanion(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) Assertions.FlutterError((AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }

        private Api23() {
        }
    }
}
