package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
final class StreamVolumeManager {
    int ColorUtils;
    VolumeChangeReceiver ColorUtilsCompanion;
    final AudioManager FlutterError;
    final Listener IsEnabledMessage;
    final Context IsEnabledMessageCompanion;
    private final Handler ToggleMessage;
    private int ToggleMessageCompanion;
    private boolean WakelockPlusApi;

    public interface Listener {
        void ColorUtilsCompanion();

        void FlutterError(int i, boolean z);
    }

    public StreamVolumeManager(Context context, Handler handler, Listener listener) {
        boolean zIsStreamMute;
        Context applicationContext = context.getApplicationContext();
        this.IsEnabledMessageCompanion = applicationContext;
        this.ToggleMessage = handler;
        this.IsEnabledMessage = listener;
        AudioManager audioManager = (AudioManager) Assertions.IsEnabledMessageCompanion((AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO));
        this.FlutterError = audioManager;
        this.ColorUtils = 3;
        this.ToggleMessageCompanion = ColorUtils(audioManager, 3);
        int i = this.ColorUtils;
        byte b = 0;
        if (Util.ToggleMessage >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i);
        } else {
            zIsStreamMute = ColorUtils(audioManager, i) == 0;
        }
        this.WakelockPlusApi = zIsStreamMute;
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver(this, b);
        try {
            applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.ColorUtilsCompanion = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.IsEnabledMessage("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtils() {
        boolean zIsStreamMute;
        int iColorUtils = ColorUtils(this.FlutterError, this.ColorUtils);
        AudioManager audioManager = this.FlutterError;
        int i = this.ColorUtils;
        if (Util.ToggleMessage >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i);
        } else {
            zIsStreamMute = ColorUtils(audioManager, i) == 0;
        }
        if (this.ToggleMessageCompanion == iColorUtils && this.WakelockPlusApi == zIsStreamMute) {
            return;
        }
        this.ToggleMessageCompanion = iColorUtils;
        this.WakelockPlusApi = zIsStreamMute;
        this.IsEnabledMessage.FlutterError(iColorUtils, zIsStreamMute);
    }

    private static int ColorUtils(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder("Could not retrieve stream volume for stream type ");
            sb.append(i);
            Log.IsEnabledMessage("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        /* synthetic */ VolumeChangeReceiver(StreamVolumeManager streamVolumeManager, byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Handler handler = StreamVolumeManager.this.ToggleMessage;
            final StreamVolumeManager streamVolumeManager = StreamVolumeManager.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.StreamVolumeManager$VolumeChangeReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    streamVolumeManager.ColorUtils();
                }
            });
        }
    }
}
