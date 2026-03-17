package br.com.xpinc.mobile.commons.extensions;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u0006\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\r"}, d2 = {"Landroid/content/Context;", "Landroid/content/pm/PackageInfo;", "ColorUtils", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "IsEnabledMessage", "(Landroid/content/Context;)Z", "Landroid/view/View;", "", "(Landroid/content/Context;Landroid/view/View;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final PackageInfo ColorUtils(Context context) throws PackageManager.NameNotFoundException {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        Intrinsics.checkNotNullExpressionValue(packageInfo, "");
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return packageInfo;
        }
        throw null;
    }

    public static final String IsEnabledMessageCompanion(Context context, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        if (bundle == null) {
            int i2 = ColorUtilsCompanion + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        String string = bundle.getString(str);
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        int i5 = 3 % 3;
        return string;
    }

    public static final boolean IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "");
            if ((applicationInfo.flags & 2) == 0) {
                return false;
            }
            int i4 = FlutterError + 121;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void IsEnabledMessageCompanion(Context context, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(view, "");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
