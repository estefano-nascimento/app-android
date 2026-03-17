package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class NavUtils {
    public static boolean FlutterError(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }

    public static void ColorUtils(Activity activity, Intent intent) {
        activity.navigateUpTo(intent);
    }

    public static Intent FlutterError(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(activity);
        if (strColorUtilsCompanion == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strColorUtilsCompanion);
        try {
            if (IsEnabledMessage(activity, componentName) == null) {
                return Intent.makeMainActivity(componentName);
            }
            return new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static Intent ColorUtilsCompanion(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strIsEnabledMessage = IsEnabledMessage(context, componentName);
        if (strIsEnabledMessage == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strIsEnabledMessage);
        if (IsEnabledMessage(context, componentName2) == null) {
            return Intent.makeMainActivity(componentName2);
        }
        return new Intent().setComponent(componentName2);
    }

    public static String ColorUtilsCompanion(Activity activity) {
        try {
            return IsEnabledMessage(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static String IsEnabledMessage(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : Build.VERSION.SDK_INT >= 24 ? 787072 : 640);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        if (activityInfo.metaData == null || (string = activityInfo.metaData.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append(string);
        return sb.toString();
    }

    private NavUtils() {
    }
}
