package androidx.media3.exoplayer;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes6.dex */
final class WakeLockManager {
    PowerManager.WakeLock ColorUtils;
    boolean ColorUtilsCompanion;
    final Context FlutterError;
    boolean IsEnabledMessageCompanion;

    public WakeLockManager(Context context) {
        this.FlutterError = context.getApplicationContext();
    }

    final void ColorUtilsCompanion() {
        PowerManager.WakeLock wakeLock = this.ColorUtils;
        if (wakeLock == null) {
            return;
        }
        if (this.IsEnabledMessageCompanion && this.ColorUtilsCompanion) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
