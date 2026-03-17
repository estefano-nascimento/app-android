package br.com.xpinc.plugin.permission_handler;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes8.dex */
final class PermissionManager implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private boolean ColorUtils = false;
    private RequestPermissionsSuccessCallback ColorUtilsCompanion;
    private Activity IsEnabledMessage;
    private Map<Integer, Integer> IsEnabledMessageCompanion;

    @FunctionalInterface
    interface CheckPermissionsSuccessCallback {
        void ColorUtilsCompanion(int i);
    }

    @FunctionalInterface
    interface RequestPermissionsSuccessCallback {
        void ColorUtils(Map<Integer, Integer> map);
    }

    @FunctionalInterface
    interface ShouldShowRequestPermissionRationaleSuccessCallback {
        void ColorUtils(boolean z);
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i);
        int i11 = ~i;
        int i12 = i11 | i3;
        int i13 = ~(i6 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i3 + i + i5 + ((-573665793) * i2) + ((-1595597844) * i4);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i3) + 959184896 + (1033409659 * i) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i5) + (1316749312 * i2) + (833617920 * i4) + (497221632 * i18);
        int i20 = ((i3 * 2143800573) - 1595758) + (i * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i5 * 2143800411) + (i2 * 1405922725) + (i4 * (-1943733020)) + (i18 * 1827733504);
        return i19 + ((i20 * i20) * (-911933440)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    PermissionManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v17, types: [int] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        int i3;
        boolean zCanRequestPackageInstalls;
        int i4;
        ?? IsNotificationPolicyAccessGranted;
        int i5 = 2 % 2;
        if (i != 209 && i != 210) {
            int i6 = FlutterError;
            int i7 = i6 + 53;
            ToggleMessage = i7 % 128;
            if (i7 % 2 != 0 ? i != 211 : i != 22929) {
                if (i != 212) {
                    int i8 = i6 + 41;
                    ToggleMessage = i8 % 128;
                    if (i8 % 2 != 0 ? i != 213 : i != 18887) {
                        return false;
                    }
                }
            }
        }
        boolean z = i2 == -1;
        if (i == 209) {
            i3 = 16;
            IsNotificationPolicyAccessGranted = z;
        } else if (i == 210) {
            int i9 = FlutterError + 87;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            int i11 = FlutterError + 67;
            ToggleMessage = i11 % 128;
            if (i11 % 2 == 0) {
                i3 = 81;
                IsNotificationPolicyAccessGranted = Environment.isExternalStorageManager();
            } else {
                i3 = 22;
                IsNotificationPolicyAccessGranted = Environment.isExternalStorageManager();
            }
        } else if (i == 211) {
            i3 = 23;
            IsNotificationPolicyAccessGranted = Settings.canDrawOverlays(this.IsEnabledMessage);
        } else if (i == 212) {
            if (Build.VERSION.SDK_INT < 26) {
                return false;
            }
            int i12 = FlutterError + 31;
            ToggleMessage = i12 % 128;
            if (i12 % 2 == 0) {
                zCanRequestPackageInstalls = this.IsEnabledMessage.getPackageManager().canRequestPackageInstalls();
                i4 = 118;
            } else {
                zCanRequestPackageInstalls = this.IsEnabledMessage.getPackageManager().canRequestPackageInstalls();
                i4 = 24;
            }
            int i13 = i4;
            IsNotificationPolicyAccessGranted = zCanRequestPackageInstalls;
            i3 = i13;
        } else {
            if (i != 213) {
                return false;
            }
            i3 = 27;
            IsNotificationPolicyAccessGranted = ((NotificationManager) this.IsEnabledMessage.getSystemService("notification")).isNotificationPolicyAccessGranted();
        }
        HashMap map = new HashMap();
        map.put(Integer.valueOf(i3), Integer.valueOf((int) IsNotificationPolicyAccessGranted));
        this.ColorUtilsCompanion.ColorUtils(map);
        return true;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 61;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        if (i != 24) {
            int i6 = i3 + 17;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            this.ColorUtils = false;
            return false;
        }
        if (this.IsEnabledMessageCompanion == null) {
            return false;
        }
        for (int i8 = 0; i8 < strArr.length; i8++) {
            String str = strArr[i8];
            int iFlutterError = PermissionUtils.FlutterError(str);
            if (iFlutterError != 20) {
                int i9 = iArr[i8];
                if (iFlutterError == 7) {
                    if (!this.IsEnabledMessageCompanion.containsKey(7)) {
                        int i10 = FlutterError + 85;
                        ToggleMessage = i10 % 128;
                        int i11 = i10 % 2;
                        this.IsEnabledMessageCompanion.put(7, Integer.valueOf(PermissionUtils.IsEnabledMessageCompanion(this.IsEnabledMessage, str, i9)));
                    }
                    if (!this.IsEnabledMessageCompanion.containsKey(14)) {
                        this.IsEnabledMessageCompanion.put(14, Integer.valueOf(PermissionUtils.IsEnabledMessageCompanion(this.IsEnabledMessage, str, i9)));
                    }
                } else if (iFlutterError == 4) {
                    int iIsEnabledMessageCompanion = PermissionUtils.IsEnabledMessageCompanion(this.IsEnabledMessage, str, i9);
                    if (!this.IsEnabledMessageCompanion.containsKey(4)) {
                        int i12 = FlutterError + 123;
                        ToggleMessage = i12 % 128;
                        if (i12 % 2 == 0) {
                            this.IsEnabledMessageCompanion.put(5, Integer.valueOf(iIsEnabledMessageCompanion));
                        } else {
                            this.IsEnabledMessageCompanion.put(4, Integer.valueOf(iIsEnabledMessageCompanion));
                        }
                    }
                } else if (iFlutterError == 3) {
                    int i13 = FlutterError + 9;
                    ToggleMessage = i13 % 128;
                    int i14 = i13 % 2;
                    int iIsEnabledMessageCompanion2 = PermissionUtils.IsEnabledMessageCompanion(this.IsEnabledMessage, str, i9);
                    if (Build.VERSION.SDK_INT < 29 && !this.IsEnabledMessageCompanion.containsKey(4)) {
                        this.IsEnabledMessageCompanion.put(4, Integer.valueOf(iIsEnabledMessageCompanion2));
                    }
                    if (!this.IsEnabledMessageCompanion.containsKey(5)) {
                        this.IsEnabledMessageCompanion.put(5, Integer.valueOf(iIsEnabledMessageCompanion2));
                    }
                    this.IsEnabledMessageCompanion.put(Integer.valueOf(iFlutterError), Integer.valueOf(iIsEnabledMessageCompanion2));
                } else if (!this.IsEnabledMessageCompanion.containsKey(Integer.valueOf(iFlutterError))) {
                    this.IsEnabledMessageCompanion.put(Integer.valueOf(iFlutterError), Integer.valueOf(PermissionUtils.IsEnabledMessageCompanion(this.IsEnabledMessage, str, i9)));
                }
                PermissionUtils.IsEnabledMessage(this.IsEnabledMessage, iFlutterError);
            }
        }
        this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion);
        this.ColorUtils = false;
        int i15 = FlutterError + 95;
        ToggleMessage = i15 % 128;
        int i16 = i15 % 2;
        return true;
    }

    final void ColorUtils(int i, Context context, CheckPermissionsSuccessCallback checkPermissionsSuccessCallback) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        checkPermissionsSuccessCallback.ColorUtilsCompanion(FlutterError(i, context));
        int i5 = FlutterError + 105;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    final void ColorUtils(List<Integer> list, Activity activity, RequestPermissionsSuccessCallback requestPermissionsSuccessCallback, ErrorCallback errorCallback) {
        Map<Integer, Integer> map;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this.ColorUtils) {
            errorCallback.IsEnabledMessageCompanion("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).");
            return;
        }
        if (activity == null) {
            errorCallback.IsEnabledMessageCompanion("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        this.ColorUtilsCompanion = requestPermissionsSuccessCallback;
        this.IsEnabledMessage = activity;
        this.IsEnabledMessageCompanion = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i5 = ToggleMessage + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        for (Integer num : list) {
            if (FlutterError(num.intValue(), activity) != 1) {
                List<String> listFlutterError = PermissionUtils.FlutterError(activity, num.intValue());
                if (listFlutterError == null || listFlutterError.isEmpty()) {
                    if (!this.IsEnabledMessageCompanion.containsKey(num)) {
                        this.IsEnabledMessageCompanion.put(num, 0);
                        if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                            this.IsEnabledMessageCompanion.put(num, 0);
                        } else {
                            int i7 = FlutterError + 71;
                            ToggleMessage = i7 % 128;
                            if (i7 % 2 == 0) {
                                map = this.IsEnabledMessageCompanion;
                                i = 3;
                            } else {
                                map = this.IsEnabledMessageCompanion;
                                i = 2;
                            }
                            map.put(num, i);
                        }
                    }
                } else if (num.intValue() == 16) {
                    FlutterError("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", 209);
                } else if (Build.VERSION.SDK_INT >= 30 && num.intValue() == 22) {
                    FlutterError("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", 210);
                } else if (num.intValue() == 23) {
                    int i8 = FlutterError + 71;
                    ToggleMessage = i8 % 128;
                    FlutterError("android.settings.action.MANAGE_OVERLAY_PERMISSION", i8 % 2 == 0 ? 2085 : Primes.SMALL_FACTOR_LIMIT);
                } else if (Build.VERSION.SDK_INT >= 26 && num.intValue() == 24) {
                    FlutterError("android.settings.MANAGE_UNKNOWN_APP_SOURCES", 212);
                } else if (num.intValue() == 27) {
                    ColorUtils(-1059687592, ErrorTypeConstructor.ColorUtils(), 1059687593, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"}, ErrorTypeConstructor.ColorUtils());
                } else {
                    arrayList.addAll(listFlutterError);
                }
            } else if (!this.IsEnabledMessageCompanion.containsKey(num)) {
                this.IsEnabledMessageCompanion.put(num, 1);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (arrayList.size() <= 0) {
            this.ColorUtils = false;
            if (this.IsEnabledMessageCompanion.size() > 0) {
                requestPermissionsSuccessCallback.ColorUtils(this.IsEnabledMessageCompanion);
                return;
            }
            return;
        }
        int i9 = FlutterError + 85;
        ToggleMessage = i9 % 128;
        if (i9 % 2 == 0) {
            this.ColorUtils = false;
            ActivityCompat.FlutterError(activity, strArr, 43);
        } else {
            this.ColorUtils = true;
            ActivityCompat.FlutterError(activity, strArr, 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int FlutterError(int i, Context context) {
        int i2 = 2 % 2;
        if (i == 17) {
            return ((Integer) ColorUtils(-226561378, ErrorTypeConstructor.ColorUtils(), 226561378, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, context}, ErrorTypeConstructor.ColorUtils())).intValue();
        }
        if (i == 3) {
            int i3 = FlutterError + 83;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return ColorUtilsCompanion(context);
        }
        if (i == 21) {
            return ColorUtils(context);
        }
        if ((i == 30 || i == 28 || i == 29) && Build.VERSION.SDK_INT < 31) {
            int i5 = FlutterError + 57;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return ColorUtils(context);
            }
            int iColorUtils = ColorUtils(context);
            int i6 = 92 / 0;
            return iColorUtils;
        }
        List<String> listFlutterError = PermissionUtils.FlutterError(context, i);
        if (listFlutterError == null) {
            return 1;
        }
        if (listFlutterError.size() == 0) {
            if (i != 22 || Build.VERSION.SDK_INT >= 30) {
                return 0;
            }
            int i7 = FlutterError + 117;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            return 2;
        }
        byte b = context.getApplicationInfo().targetSdkVersion >= 23;
        Iterator<String> it = listFlutterError.iterator();
        while (!(!it.hasNext())) {
            String next = it.next();
            if (b != false) {
                Object obj = null;
                if (i == 16) {
                    int i9 = FlutterError + 81;
                    ToggleMessage = i9 % 128;
                    if (i9 % 2 == 0) {
                        context.getPackageName();
                        obj.hashCode();
                        throw null;
                    }
                    String packageName = context.getPackageName();
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                        return 1;
                    }
                    int i10 = FlutterError + 111;
                    ToggleMessage = i10 % 128;
                    int i11 = i10 % 2;
                    return 0;
                }
                if (i == 22) {
                    if (Build.VERSION.SDK_INT < 30) {
                        return 2;
                    }
                    return Environment.isExternalStorageManager() ? 1 : 0;
                }
                if (i == 23) {
                    int i12 = FlutterError + 65;
                    ToggleMessage = i12 % 128;
                    if (i12 % 2 != 0) {
                        return Settings.canDrawOverlays(context) ? 1 : 0;
                    }
                    Settings.canDrawOverlays(context);
                    obj.hashCode();
                    throw null;
                }
                if (i == 24 && Build.VERSION.SDK_INT >= 26) {
                    return context.getPackageManager().canRequestPackageInstalls() ? 1 : 0;
                }
                if (i == 27) {
                    return ((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0;
                }
                if (ContextCompat.checkSelfPermission(context, next) != 0) {
                    int i13 = FlutterError + 61;
                    ToggleMessage = i13 % 128;
                    int i14 = i13 % 2;
                    return 0;
                }
            }
        }
        return 1;
    }

    private void FlutterError(String str, int i) {
        int i2 = 2 % 2;
        String packageName = this.IsEnabledMessage.getPackageName();
        Intent intent = new Intent();
        intent.setAction(str);
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        intent.setData(Uri.parse(sb.toString()));
        this.IsEnabledMessage.startActivityForResult(intent, i);
        int i3 = ToggleMessage + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        ((PermissionManager) objArr[0]).IsEnabledMessage.startActivityForResult(new Intent((String) objArr[1]), 213);
        int i2 = FlutterError + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    static void ColorUtilsCompanion(int i, Activity activity, ShouldShowRequestPermissionRationaleSuccessCallback shouldShowRequestPermissionRationaleSuccessCallback, ErrorCallback errorCallback) {
        int i2 = 2 % 2;
        if (activity == null) {
            errorCallback.IsEnabledMessageCompanion("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        List<String> listFlutterError = PermissionUtils.FlutterError(activity, i);
        if (listFlutterError != null) {
            if (listFlutterError.isEmpty()) {
                int i3 = ToggleMessage + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    shouldShowRequestPermissionRationaleSuccessCallback.ColorUtils(false);
                    return;
                } else {
                    shouldShowRequestPermissionRationaleSuccessCallback.ColorUtils(false);
                    return;
                }
            }
            shouldShowRequestPermissionRationaleSuccessCallback.ColorUtils(ActivityCompat.IsEnabledMessage(activity, listFlutterError.get(0)));
            return;
        }
        int i4 = ToggleMessage + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            shouldShowRequestPermissionRationaleSuccessCallback.ColorUtils(false);
        } else {
            shouldShowRequestPermissionRationaleSuccessCallback.ColorUtils(false);
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PermissionManager permissionManager = (PermissionManager) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        if (Build.VERSION.SDK_INT < 33) {
            int i2 = FlutterError + 19;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return NotificationManagerCompat.FlutterError(context).ColorUtils() ? 1 : 0;
        }
        if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            return Integer.valueOf(PermissionUtils.ColorUtilsCompanion(permissionManager.IsEnabledMessage, "android.permission.POST_NOTIFICATIONS"));
        }
        int i4 = FlutterError + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return 1;
    }

    private static int ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (PermissionUtils.FlutterError(context, 21) == null || !(!r3.isEmpty())) {
            return 0;
        }
        int i4 = FlutterError + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return 1;
    }

    private int ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (Build.VERSION.SDK_INT < 31) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                int i4 = ToggleMessage;
                int i5 = i4 + 109;
                FlutterError = i5 % 128;
                i = i5 % 2 == 0 ? 0 : 1;
                int i6 = i4 + 53;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 3 % 4;
                }
            }
            return i;
        }
        int i8 = ToggleMessage + 57;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            int i10 = FlutterError + 7;
            int i11 = i10 % 128;
            ToggleMessage = i11;
            int i12 = i10 % 2;
            if (iCheckSelfPermission != 0) {
                int i13 = i11 + 53;
                FlutterError = i13 % 128;
                if (i13 % 2 == 0) {
                    return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == -1 ? PermissionUtils.ColorUtilsCompanion(this.IsEnabledMessage, "android.permission.ACCESS_COARSE_LOCATION") : PermissionUtils.ColorUtilsCompanion(this.IsEnabledMessage, "android.permission.ACCESS_FINE_LOCATION");
                }
                ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION");
                throw null;
            }
        }
        return 1;
    }

    private void FlutterError(String str) {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        ColorUtils(-1059687592, ErrorTypeConstructor.ColorUtils(), 1059687593, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, str}, iColorUtils);
    }

    private int IsEnabledMessageCompanion(Context context) {
        return ((Integer) ColorUtils(-226561378, ErrorTypeConstructor.ColorUtils(), 226561378, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, context}, ErrorTypeConstructor.ColorUtils())).intValue();
    }
}
