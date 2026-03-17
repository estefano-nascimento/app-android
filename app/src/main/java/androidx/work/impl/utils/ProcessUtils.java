package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.work.Configuration;
import androidx.work.Logger;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessUtils {
    private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("ProcessUtils");

    private ProcessUtils() {
    }

    public static boolean IsEnabledMessage(Context context, Configuration configuration) {
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(context);
        if (!TextUtils.isEmpty(configuration.FlutterError)) {
            return TextUtils.equals(strIsEnabledMessageCompanion, configuration.FlutterError);
        }
        return TextUtils.equals(strIsEnabledMessageCompanion, context.getApplicationInfo().processName);
    }

    private static String IsEnabledMessageCompanion(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (Build.VERSION.SDK_INT < 28) {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, ProcessUtils.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                if (objInvoke instanceof String) {
                    return (String) objInvoke;
                }
            } catch (Throwable unused) {
                Logger.FlutterError();
            }
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        return runningAppProcessInfo.processName;
                    }
                }
            }
            return null;
        }
        return Application.getProcessName();
    }
}
