package br.com.topaz.i;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.PermissionChecker;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final Context a;

    public int b(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5) {
                        return 3;
                    }
                }
            }
        }
        return i2;
    }

    public int c(int i) {
        if (i != 0) {
            return i != 2 ? 1 : -1;
        }
        return 0;
    }

    public boolean a() {
        return PermissionChecker.IsEnabledMessage(this.a, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public void a(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManagerCompat.FlutterError(this.a).ie_(ComponentDialog$$ExternalSyntheticApiModelOutline0.ap_("OFD_HEARTBEAT_CHANNEL", "HEARTBEAT_NOTIFICATIONS", i));
        }
    }

    public e(Context context) {
        this.a = context;
    }
}
