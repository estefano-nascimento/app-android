package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class PackageManagerHelper {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("PackageManagerHelper");

    private PackageManagerHelper() {
    }

    public static void IsEnabledMessage(Context context, Class<?> cls, boolean z) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            Logger.FlutterError();
            cls.getName();
        } catch (Exception e) {
            Logger.FlutterError();
            cls.getName();
            new Throwable[1][0] = e;
        }
    }
}
