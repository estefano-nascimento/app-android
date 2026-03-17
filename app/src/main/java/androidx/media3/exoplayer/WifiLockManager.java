package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes6.dex */
final class WifiLockManager {
    final Context ColorUtils;
    boolean FlutterError;
    WifiManager.WifiLock IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public WifiLockManager(Context context) {
        this.ColorUtils = context.getApplicationContext();
    }

    final void ColorUtils() {
        WifiManager.WifiLock wifiLock = this.IsEnabledMessage;
        if (wifiLock == null) {
            return;
        }
        if (this.IsEnabledMessageCompanion && this.FlutterError) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }
}
