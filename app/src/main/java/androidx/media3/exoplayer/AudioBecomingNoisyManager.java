package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes6.dex */
final class AudioBecomingNoisyManager {
    private final AudioBecomingNoisyReceiver ColorUtilsCompanion;
    private final Context FlutterError;
    private boolean IsEnabledMessageCompanion;

    public interface EventListener {
        void FlutterError();
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, EventListener eventListener) {
        this.FlutterError = context.getApplicationContext();
        this.ColorUtilsCompanion = new AudioBecomingNoisyReceiver(handler, eventListener);
    }

    public final void ColorUtils(boolean z) {
        if (z && !this.IsEnabledMessageCompanion) {
            this.FlutterError.registerReceiver(this.ColorUtilsCompanion, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.IsEnabledMessageCompanion = true;
        } else {
            if (z || !this.IsEnabledMessageCompanion) {
                return;
            }
            this.FlutterError.unregisterReceiver(this.ColorUtilsCompanion);
            this.IsEnabledMessageCompanion = false;
        }
    }

    final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {
        private final Handler ColorUtils;
        private final EventListener IsEnabledMessageCompanion;

        public AudioBecomingNoisyReceiver(Handler handler, EventListener eventListener) {
            this.ColorUtils = handler;
            this.IsEnabledMessageCompanion = eventListener;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.ColorUtils.post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (AudioBecomingNoisyManager.this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion.FlutterError();
            }
        }
    }
}
