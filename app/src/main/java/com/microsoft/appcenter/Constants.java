package com.microsoft.appcenter;

import android.content.Context;
import com.microsoft.appcenter.utils.AppCenterLog;

/* JADX INFO: loaded from: classes10.dex */
public class Constants {
    public static String FlutterError = null;
    public static boolean IsEnabledMessageCompanion = false;

    public static void FlutterError(Context context) {
        if (context != null) {
            try {
                FlutterError = context.getFilesDir().getAbsolutePath();
            } catch (Exception unused) {
                AppCenterLog.ColorUtilsCompanion();
            }
        }
        if (context == null || context.getApplicationInfo() == null) {
            return;
        }
        IsEnabledMessageCompanion = (context.getApplicationInfo().flags & 2) > 0;
    }
}
