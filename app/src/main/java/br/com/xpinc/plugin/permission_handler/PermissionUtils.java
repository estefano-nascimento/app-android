package br.com.xpinc.plugin.permission_handler;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class PermissionUtils {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = (~(i3 | i4)) | i5;
        int i8 = i4 | i3 | i5;
        int i9 = ~i3;
        int i10 = i3 + i5 + i2 + ((-421447895) * i6) + ((-859425246) * i);
        int i11 = i10 * i10;
        int i12 = (i3 * (-629045104)) + 1817116672 + ((-629045104) * i5) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i2) + ((-2125594624) * i6) + (888930304 * i) + (441384960 * i11);
        int i13 = (i3 * 1303038832) + 2077918271 + (i5 * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i2 * 1303038783) + (i6 * 1583617559) + (i * (-1102559138)) + (i11 * 510722048);
        return i12 + ((i13 * i13) * 607191040) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int FlutterError(java.lang.String r22) {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.permission_handler.PermissionUtils.FlutterError(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.util.List<java.lang.String> FlutterError(android.content.Context r6, int r7) {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.permission_handler.PermissionUtils.FlutterError(android.content.Context, int):java.util.List");
    }

    private static boolean ColorUtilsCompanion(Context context, ArrayList<String> arrayList, String str) {
        int i = 2 % 2;
        if (arrayList != null) {
            try {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (it.next().equals(str)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (context == null) {
            return false;
        }
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
        if (packageInfo != null) {
            Iterator it2 = new ArrayList(Arrays.asList(packageInfo.requestedPermissions)).iterator();
            while (it2.hasNext()) {
                int i2 = ColorUtils + 77;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    if (((String) it2.next()).equals(str)) {
                        return true;
                    }
                } else {
                    ((String) it2.next()).equals(str);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
            int i3 = ColorUtils + 89;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 85 / 0;
            }
            return false;
        }
        int i5 = ColorUtils + 119;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 == 0;
    }

    static int IsEnabledMessageCompanion(Activity activity, String str, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
            if (i != -1) {
                return 1;
            }
        } else if (i != -1) {
            return 1;
        }
        int i6 = i3 + 47;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return ColorUtilsCompanion(activity, str);
    }

    static void IsEnabledMessage(Activity activity, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (activity == null) {
            return;
        }
        List<String> listFlutterError = FlutterError(activity, i);
        if (listFlutterError != null) {
            listFlutterError.isEmpty();
            int i5 = ColorUtils + 83;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = ColorUtilsCompanion + 49;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
    }

    static int ColorUtilsCompanion(Activity activity, String str) {
        int i = 2 % 2;
        if (activity == null) {
            int i2 = ColorUtils + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 323446477, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{activity, str}, -323446477, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
        boolean z = !IsEnabledMessage(activity, str);
        if (zBooleanValue) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if (z) {
                int i7 = i4 + 39;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                z = false;
            } else {
                z = true;
            }
        }
        if (!zBooleanValue) {
            int i9 = ColorUtils + 63;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            if (z) {
                IsEnabledMessage(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 243193865, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{activity, str}, -243193864, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }
        }
        if (!zBooleanValue || !z) {
            int i11 = ColorUtils + 123;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return 0;
        }
        int i13 = ColorUtils + 77;
        int i14 = i13 % 128;
        ColorUtilsCompanion = i14;
        int i15 = i13 % 2;
        int i16 = i14 + 29;
        ColorUtils = i16 % 128;
        int i17 = i16 % 2;
        return 4;
    }

    private static boolean IsEnabledMessage(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (activity != null) {
            return !ActivityCompat.IsEnabledMessage(activity, str);
        }
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 == 0;
    }

    private static String ColorUtilsCompanion(Context context, String str) {
        int i = 2 % 2;
        if (Build.VERSION.SDK_INT >= 31) {
            int i2 = ColorUtils + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (ColorUtilsCompanion(context, null, str)) {
                return str;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (Build.VERSION.SDK_INT < 29 || !ColorUtilsCompanion(context, null, "android.permission.ACCESS_FINE_LOCATION")) {
                return null;
            }
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            ColorUtilsCompanion(context, null, "android.permission.ACCESS_FINE_LOCATION");
            throw null;
        }
        if (ColorUtilsCompanion(context, null, "android.permission.ACCESS_FINE_LOCATION")) {
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        if (!ColorUtilsCompanion(context, null, "android.permission.ACCESS_COARSE_LOCATION")) {
            return null;
        }
        int i5 = ColorUtils + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return "android.permission.ACCESS_COARSE_LOCATION";
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Context context = (Context) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = context.getSharedPreferences(str, 0).getBoolean("sp_permission_handler_permission_was_denied_before", false);
        int i4 = ColorUtils + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Context context = (Context) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        (i2 % 2 != 0 ? context.getSharedPreferences(str, 1) : context.getSharedPreferences(str, 0)).edit().putBoolean("sp_permission_handler_permission_was_denied_before", true).apply();
        int i3 = ColorUtilsCompanion + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static boolean ColorUtils(Context context, String str) {
        Object[] objArr = {context, str};
        return ((Boolean) IsEnabledMessage(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 323446477, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr, -323446477, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
    }

    private static void FlutterError(Context context, String str) {
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        IsEnabledMessage(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 243193865, iColorUtilsCompanion, new Object[]{context, str}, -243193864, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }
}
