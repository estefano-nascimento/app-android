package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFd1ySDK;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFg1wSDK implements AFg1sSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFVersionDeclaration = 0;
    private static char afDebugLog = 19447;
    private static char afErrorLog = 23261;
    private static int afErrorLogForExcManagerOnly = 1;
    private static char afRDLog = 57771;
    private static char afWarnLog = 63732;
    private final AFa1cSDK AFInAppEventParameterName;
    private final AFh1bSDK AFInAppEventType;
    private final Context AFKeystoreWrapper;
    private final AFd1pSDK AFLogger;
    private final Lazy afInfoLog;
    private final Lazy afVerboseLog;
    private final AFg1gSDK d;
    private final AFd1xSDK e;
    private final AFd1qSDK force;
    private final AFf1aSDK i;
    private final AFh1lSDK registerClient;
    private final AFg1xSDK unregisterClient;
    private final AFb1aSDK v;
    private final AFd1ySDK valueOf;
    private final AFi1lSDK values;
    private final AFd1nSDK w;

    public AFg1wSDK(Context context, AFh1bSDK aFh1bSDK, AFd1ySDK aFd1ySDK, AFi1lSDK aFi1lSDK, AFa1cSDK aFa1cSDK, AFg1gSDK aFg1gSDK, AFd1xSDK aFd1xSDK, AFd1pSDK aFd1pSDK, AFh1lSDK aFh1lSDK, AFg1xSDK aFg1xSDK, AFb1aSDK aFb1aSDK, AFd1nSDK aFd1nSDK, AFf1aSDK aFf1aSDK, AFd1qSDK aFd1qSDK) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFh1bSDK, "");
        Intrinsics.checkNotNullParameter(aFd1ySDK, "");
        Intrinsics.checkNotNullParameter(aFi1lSDK, "");
        Intrinsics.checkNotNullParameter(aFa1cSDK, "");
        Intrinsics.checkNotNullParameter(aFg1gSDK, "");
        Intrinsics.checkNotNullParameter(aFd1xSDK, "");
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(aFh1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1xSDK, "");
        Intrinsics.checkNotNullParameter(aFb1aSDK, "");
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        Intrinsics.checkNotNullParameter(aFf1aSDK, "");
        Intrinsics.checkNotNullParameter(aFd1qSDK, "");
        this.AFKeystoreWrapper = context;
        this.AFInAppEventType = aFh1bSDK;
        this.valueOf = aFd1ySDK;
        this.values = aFi1lSDK;
        this.AFInAppEventParameterName = aFa1cSDK;
        this.d = aFg1gSDK;
        this.e = aFd1xSDK;
        this.AFLogger = aFd1pSDK;
        this.registerClient = aFh1lSDK;
        this.unregisterClient = aFg1xSDK;
        this.v = aFb1aSDK;
        this.w = aFd1nSDK;
        this.i = aFf1aSDK;
        this.force = aFd1qSDK;
        this.afInfoLog = LazyKt.lazy(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1wSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.afVerboseLog = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1wSDK.2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private final AppsFlyerProperties AFInAppEventType() {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 111) % 128;
        AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) this.afInfoLog.getValue();
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 75) % 128;
        return appsFlyerProperties;
    }

    private final SimpleDateFormat AFInAppEventParameterName() {
        int i = afErrorLogForExcManagerOnly + 5;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return (SimpleDateFormat) this.afVerboseLog.getValue();
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void valueOf(AFa1rSDK aFa1rSDK) {
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        Map<String, Object> mapAFKeystoreWrapper = aFa1rSDK.AFKeystoreWrapper();
        if (!aFa1rSDK.AFInAppEventParameterName()) {
            Intrinsics.checkNotNullExpressionValue(mapAFKeystoreWrapper, "");
            String str = aFa1rSDK.e;
            Intrinsics.checkNotNullExpressionValue(str, "");
            values(mapAFKeystoreWrapper, str);
        } else {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 107) % 128;
            Intrinsics.checkNotNullExpressionValue(mapAFKeystoreWrapper, "");
            AFInAppEventParameterName(mapAFKeystoreWrapper, aFa1rSDK.d, this.force.AFKeystoreWrapper, this.force.valueOf);
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 3) % 128;
        }
        afLogForce(mapAFKeystoreWrapper);
        afRDLog(mapAFKeystoreWrapper);
        afDebugLog(mapAFKeystoreWrapper);
        afVerboseLog(mapAFKeystoreWrapper);
        afErrorLogForExcManagerOnly(mapAFKeystoreWrapper);
        AFKeystoreWrapper(mapAFKeystoreWrapper, aFa1rSDK.AFInAppEventParameterName());
        AFVersionDeclaration(mapAFKeystoreWrapper);
        getLevel(mapAFKeystoreWrapper);
        AFInAppEventType(mapAFKeystoreWrapper, aFa1rSDK);
        mapAFKeystoreWrapper.put("af_events_api", "1");
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void values(Map<String, Object> map, boolean z, Function0<String> function0) {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 1) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function0, "");
        AFInAppEventParameterName(map);
        AFLogger(map);
        afWarnLog(map);
        AFInAppEventParameterName(map, z);
        values(map, function0);
        int i = AFVersionDeclaration + 63;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final void AFInAppEventParameterName(Map<String, Object> map) {
        try {
            long j = this.AFKeystoreWrapper.getPackageManager().getPackageInfo(this.AFKeystoreWrapper.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j)));
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 75) % 128;
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e);
        }
    }

    private final void AFLogger(Map<String, Object> map) {
        try {
            PackageInfo packageInfo = this.AFKeystoreWrapper.getPackageManager().getPackageInfo(this.AFKeystoreWrapper.getPackageName(), 0);
            if (packageInfo.versionCode > this.e.AFKeystoreWrapper("versionCode", 0)) {
                int i = afErrorLogForExcManagerOnly + 13;
                AFVersionDeclaration = i % 128;
                if (i % 2 == 0) {
                    this.e.AFInAppEventParameterName("versionCode", packageInfo.versionCode);
                } else {
                    this.e.AFInAppEventParameterName("versionCode", packageInfo.versionCode);
                    throw new ArithmeticException();
                }
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            AFd1pSDK aFd1pSDK = this.AFLogger;
            map.put("app_version_name", AFb1rSDK.AFInAppEventType(aFd1pSDK.AFInAppEventParameterName.AFKeystoreWrapper, aFd1pSDK.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(this.AFLogger.AFInAppEventParameterName.AFKeystoreWrapper.getApplicationInfo().targetSdkVersion));
            long j = packageInfo.firstInstallTime;
            long j2 = packageInfo.lastUpdateTime;
            map.put("date1", AFInAppEventParameterName().format(new Date(j)));
            map.put("date2", AFInAppEventParameterName().format(new Date(j2)));
            Object[] objArr = new Object[1];
            a("螐ꇪᙫ\u2b75彔瓥䐹犏Ꟁ⣅璾떣馼駧虔挶", View.MeasureSpec.getMode(0) + 15, objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat simpleDateFormatAFInAppEventParameterName = AFInAppEventParameterName();
            Intrinsics.checkNotNullExpressionValue(simpleDateFormatAFInAppEventParameterName, "");
            map.put(strIntern, AFInAppEventType(simpleDateFormatAFInAppEventParameterName));
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 125) % 128;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void AFInAppEventParameterName(AFa1rSDK aFa1rSDK) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 113) % 128;
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        Map<String, Object> mapAFKeystoreWrapper = aFa1rSDK.AFKeystoreWrapper();
        Intrinsics.checkNotNullExpressionValue(mapAFKeystoreWrapper, "");
        AFInAppEventType(mapAFKeystoreWrapper, aFa1rSDK.AFInAppEventParameterName());
        AFKeystoreWrapper(aFa1rSDK);
        e(mapAFKeystoreWrapper);
        afErrorLog(mapAFKeystoreWrapper);
        AFKeystoreWrapper(mapAFKeystoreWrapper);
        AFKeystoreWrapper(mapAFKeystoreWrapper, this.force.values);
        AFLogger$LogLevel(mapAFKeystoreWrapper);
        mapAFKeystoreWrapper.put("cell", MapsKt.mapOf(TuplesKt.to("mcc", Integer.valueOf(this.AFKeystoreWrapper.getResources().getConfiguration().mcc)), TuplesKt.to("mnc", Integer.valueOf(this.AFKeystoreWrapper.getResources().getConfiguration().mnc))));
        mapAFKeystoreWrapper.put("sig", values());
        mapAFKeystoreWrapper.put("last_boot_time", Long.valueOf(valueOf()));
        mapAFKeystoreWrapper.put("disk", unregisterClient());
        int i = AFVersionDeclaration + 23;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final void AFKeystoreWrapper(AFa1rSDK aFa1rSDK) {
        int i = AFVersionDeclaration + 1;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 != 0) {
            if (!aFa1rSDK.AFInAppEventParameterName()) {
                try {
                    aFa1rSDK.AFKeystoreWrapper().putAll(this.values.AFKeystoreWrapper());
                    return;
                } catch (Exception e) {
                    AFLogger.afErrorLogForExcManagerOnly("error while getting sensors data", e);
                    StringBuilder sb = new StringBuilder("Unexpected exception from AFSensorManager: ");
                    sb.append(e.getMessage());
                    AFLogger.afRDLog(sb.toString());
                }
            }
            int i2 = AFVersionDeclaration + 71;
            afErrorLogForExcManagerOnly = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        aFa1rSDK.AFInAppEventParameterName();
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void valueOf(Map<String, Object> map) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 5) % 128;
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = AFInAppEventType().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, string2);
        }
        String string4 = AFInAppEventType().getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        String string5 = AFInAppEventType().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string5 != null) {
            map.put("customData", string5);
        } else {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 79) % 128;
        }
        String string6 = AFInAppEventType().getString(AppsFlyerProperties.APP_USER_ID);
        if (string6 != null) {
            map.put("appUserId", string6);
        }
        String string7 = AFInAppEventType().getString(AppsFlyerProperties.USER_EMAILS);
        if (string7 != null) {
            int i = AFVersionDeclaration + 103;
            afErrorLogForExcManagerOnly = i % 128;
            if (i % 2 == 0) {
                map.put("user_emails", string7);
                throw null;
            }
            map.put("user_emails", string7);
        }
        AFd1zSDK aFd1zSDK = this.force.AFInAppEventType;
        if (aFd1zSDK == null || (strArr = aFd1zSDK.AFInAppEventType) == null) {
            return;
        }
        map.put("sharing_filter", strArr);
    }

    private String values() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 65) % 128;
        String strValueOf = AFb1rSDK.valueOf(this.AFKeystoreWrapper.getApplicationContext().getPackageManager(), this.AFKeystoreWrapper.getApplicationContext().getPackageName());
        int i = afErrorLogForExcManagerOnly + 23;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return strValueOf;
        }
        throw null;
    }

    private static long valueOf() {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 95) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 35) % 128;
        return jCurrentTimeMillis - jElapsedRealtime;
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final long AFKeystoreWrapper() {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 83) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = afErrorLogForExcManagerOnly + 103;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return jCurrentTimeMillis;
        }
        throw null;
    }

    private static String unregisterClient() {
        long availableBlocksLong;
        long blockCountLong;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        int i = AFVersionDeclaration + 73;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            long blockSizeLong = statFs.getBlockSizeLong();
            availableBlocksLong = statFs.getAvailableBlocksLong() ^ blockSizeLong;
            blockCountLong = statFs.getBlockCountLong() & blockSizeLong;
        } else {
            long blockSizeLong2 = statFs.getBlockSizeLong();
            availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong2;
            blockCountLong = statFs.getBlockCountLong() * blockSizeLong2;
        }
        double dPow = Math.pow(2.0d, 20.0d);
        StringBuilder sb = new StringBuilder();
        sb.append((long) (availableBlocksLong / dPow));
        sb.append(JsonPointer.SEPARATOR);
        sb.append((long) (blockCountLong / dPow));
        return sb.toString();
    }

    private void AFKeystoreWrapper(Map<String, Object> map, boolean z) {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 83) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.v.AFInAppEventParameterName());
        if (z) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 31) % 128;
            map.put("platform_extension_v2", this.AFInAppEventType.AFKeystoreWrapper());
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 87) % 128;
        }
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 27) % 128;
    }

    private void AFInAppEventType(Map<String, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "");
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", AFInAppEventParameterName("ro.product.cpu.abi"));
        map2.put("cpu_abi2", AFInAppEventParameterName("ro.product.cpu.abi2"));
        map2.put("arch", AFInAppEventParameterName("os.arch"));
        map2.put("build_display_id", AFInAppEventParameterName("ro.build.display.id"));
        if (z) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 1) % 128;
            d(map2);
            if (this.AFLogger.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) <= 2) {
                int i = AFVersionDeclaration + 71;
                afErrorLogForExcManagerOnly = i % 128;
                if (i % 2 == 0) {
                    map2.putAll(this.values.AFInAppEventType());
                    throw null;
                }
                map2.putAll(this.values.AFInAppEventType());
            }
        }
        map2.put("dim", this.AFInAppEventParameterName.values(this.AFKeystoreWrapper));
        map.put("deviceData", map2);
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 47) % 128;
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void AFKeystoreWrapper(Map<String, Object> map) {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 3) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        AFh1hSDK aFh1hSDK = this.registerClient.values;
        AFh1mSDK aFh1mSDKAFKeystoreWrapper = aFh1hSDK != null ? aFh1hSDK.AFKeystoreWrapper() : null;
        if (aFh1mSDKAFKeystoreWrapper != null) {
            map.put("network", aFh1mSDKAFKeystoreWrapper.AFInAppEventParameterName);
            map.put("ivc", Boolean.valueOf(aFh1mSDKAFKeystoreWrapper.valueOf()));
            if (AFInAppEventType().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                return;
            }
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 123) % 128;
            String str = aFh1mSDKAFKeystoreWrapper.AFKeystoreWrapper;
            if (str != null) {
                map.put("operator", str);
            }
            String str2 = aFh1mSDKAFKeystoreWrapper.values;
            if (str2 != null) {
                int i = AFVersionDeclaration + 59;
                afErrorLogForExcManagerOnly = i % 128;
                if (i % 2 != 0) {
                    map.put("carrier", str2);
                } else {
                    map.put("carrier", str2);
                    throw new ArithmeticException();
                }
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void AFInAppEventType(Map<String, Object> map) {
        boolean z = true;
        int i = afErrorLogForExcManagerOnly + 1;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFInAppEventType().getString("advertiserId");
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (AFInAppEventType().getString("advertiserId") == null) {
            AFb1qSDK.values(this.AFKeystoreWrapper, map);
            if (AFInAppEventType().getString("advertiserId") != null) {
                afErrorLogForExcManagerOnly = (AFVersionDeclaration + 121) % 128;
            } else {
                z = false;
            }
            map.put("GAID_retry", String.valueOf(z));
        }
        int i2 = AFVersionDeclaration + 109;
        afErrorLogForExcManagerOnly = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void valueOf(Map<String, Object> map, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i));
        map.put("iaecounter", String.valueOf(i2));
        if (AFLogger()) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 39) % 128;
            z = false;
        } else {
            int i3 = afErrorLogForExcManagerOnly;
            AFVersionDeclaration = (i3 + 11) % 128;
            AFVersionDeclaration = (i3 + 73) % 128;
            z = true;
        }
        map.put("isFirstCall", String.valueOf(z));
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void values(Map<String, Object> map) throws JSONException {
        int i = AFVersionDeclaration + 95;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String str = this.force.AFInAppEventParameterName;
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (this.force.AFInAppEventParameterName != null) {
            if (map.get("af_deeplink") == null) {
                JSONObject jSONObject = new JSONObject(this.force.AFInAppEventParameterName);
                jSONObject.put("isPush", "true");
                map.put("af_deeplink", jSONObject.toString());
                AFVersionDeclaration = (afErrorLogForExcManagerOnly + 33) % 128;
                return;
            }
            int i2 = AFVersionDeclaration + 81;
            afErrorLogForExcManagerOnly = i2 % 128;
            if (i2 % 2 == 0) {
                AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                throw null;
            }
            AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
            int i3 = AFVersionDeclaration + 49;
            afErrorLogForExcManagerOnly = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1sSDK
    public final void values(AFa1rSDK aFa1rSDK) {
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        Map<String, Object> mapAFKeystoreWrapper = aFa1rSDK.AFKeystoreWrapper();
        Intrinsics.checkNotNullExpressionValue(mapAFKeystoreWrapper, "");
        mapAFKeystoreWrapper.put("open_referrer", aFa1rSDK.values);
        String str = aFa1rSDK.unregisterClient;
        if (str != null) {
            int i = AFVersionDeclaration + 23;
            afErrorLogForExcManagerOnly = i % 128;
            if (i % 2 == 0) {
                StringsKt.isBlank(str);
                throw new ArithmeticException();
            }
            if (StringsKt.isBlank(str)) {
                return;
            }
            int i2 = afErrorLogForExcManagerOnly;
            AFVersionDeclaration = (i2 + 9) % 128;
            int i3 = i2 + 19;
            AFVersionDeclaration = i3 % 128;
            if (i3 % 2 == 0) {
                mapAFKeystoreWrapper.put("af_web_referrer", aFa1rSDK.unregisterClient);
            } else {
                mapAFKeystoreWrapper.put("af_web_referrer", aFa1rSDK.unregisterClient);
                throw null;
            }
        }
    }

    private final void d(Map<String, Object> map) {
        AFd1ySDK.AFa1uSDK aFa1uSDKValues = this.valueOf.values(this.AFKeystoreWrapper);
        float f = aFa1uSDKValues.values;
        String str = aFa1uSDKValues.AFInAppEventType;
        map.put("btl", String.valueOf(f));
        if (str != null) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 47) % 128;
            map.put("btch", str);
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 55) % 128;
        }
    }

    private void unregisterClient(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = AFInAppEventType().getString(AppsFlyerProperties.ONELINK_VERSION);
        if (string != null) {
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 65) % 128;
            map.put("onelink_id", string);
        }
        if (string2 != null) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 83) % 128;
            map.put("onelink_ver", string2);
        }
    }

    private void values(Map<String, Object> map, String str) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 119) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String strAFInAppEventType = this.e.AFInAppEventType("prev_event_name", (String) null);
            if (strAFInAppEventType != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", this.e.AFInAppEventType("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", strAFInAppEventType);
                map.put("prev_event", jSONObject);
            }
            this.e.valueOf("prev_event_name", str);
            this.e.AFInAppEventParameterName("prev_event_timestamp", System.currentTimeMillis());
            int i = AFVersionDeclaration + 63;
            afErrorLogForExcManagerOnly = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("Error while processing previous event.", e);
        }
    }

    private String registerClient() {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 123) % 128;
        String strD = null;
        if (!this.e.valueOf("INSTALL_STORE")) {
            if (e()) {
                strD = d();
                afErrorLogForExcManagerOnly = (AFVersionDeclaration + 95) % 128;
            }
            this.e.valueOf("INSTALL_STORE", strD);
            return strD;
        }
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 107) % 128;
        return this.e.AFInAppEventType("INSTALL_STORE", (String) null);
    }

    private String d() {
        int i = afErrorLogForExcManagerOnly + 51;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            String string = AFInAppEventType().getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string != null) {
                return string;
            }
            String strValueOf = valueOf("AF_STORE");
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 3) % 128;
            return strValueOf;
        }
        AFInAppEventType().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        throw new ArithmeticException();
    }

    private String AFInAppEventType(SimpleDateFormat simpleDateFormat) {
        int i = AFVersionDeclaration + 1;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleDateFormat, "");
            this.e.AFInAppEventType("appsFlyerFirstInstall", (String) null);
            throw null;
        }
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        String strAFInAppEventType = this.e.AFInAppEventType("appsFlyerFirstInstall", (String) null);
        if (strAFInAppEventType == null) {
            if (e()) {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                strAFInAppEventType = simpleDateFormat.format(new Date());
            } else {
                strAFInAppEventType = "";
            }
            this.e.valueOf("appsFlyerFirstInstall", strAFInAppEventType);
        }
        AFg1pSDK.i$default(AFLogger.INSTANCE, AFg1jSDK.GENERAL, "AppsFlyer: first launch date: ".concat(String.valueOf(strAFInAppEventType)), false, 4, null);
        Intrinsics.checkNotNullExpressionValue(strAFInAppEventType, "");
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 21) % 128;
        return strAFInAppEventType;
    }

    private boolean e() {
        int i = AFVersionDeclaration + 63;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            this.e.valueOf("appsFlyerCount");
            throw null;
        }
        if (!this.e.valueOf("appsFlyerCount")) {
            return true;
        }
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 91) % 128;
        return false;
    }

    private boolean AFLogger() {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 57) % 128;
        boolean z = Boolean.parseBoolean(this.e.AFInAppEventType("sentSuccessfully", (String) null));
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 59) % 128;
        return z;
    }

    private String i() {
        String string = AFInAppEventType().getString("preInstallName");
        if (string != null) {
            int i = AFVersionDeclaration;
            afErrorLogForExcManagerOnly = (i + 35) % 128;
            int i2 = i + 29;
            afErrorLogForExcManagerOnly = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw new ArithmeticException();
        }
        if (this.e.valueOf("preInstallName")) {
            string = this.e.AFInAppEventType("preInstallName", (String) null);
        } else {
            if (e()) {
                string = w();
                if (string == null) {
                    string = valueOf("AF_PRE_INSTALL_NAME");
                }
                AFVersionDeclaration = (afErrorLogForExcManagerOnly + 83) % 128;
            }
            if (string != null) {
                this.e.valueOf("preInstallName", string);
                afErrorLogForExcManagerOnly = (AFVersionDeclaration + 111) % 128;
            }
        }
        if (string != null) {
            int i3 = AFVersionDeclaration + 19;
            afErrorLogForExcManagerOnly = i3 % 128;
            if (i3 % 2 == 0) {
                AFInAppEventType().set("preInstallName", string);
                throw null;
            }
            AFInAppEventType().set("preInstallName", string);
        }
        return string;
    }

    private void AFKeystoreWrapper(Map<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        if (AFInAppEventType().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            return;
        }
        Object objValues = this.unregisterClient.values(this.e);
        String str2 = (CharSequence) objValues;
        if (str2 != null && str2.length() != 0) {
            map.put("imei", objValues);
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 83) % 128;
        }
        String strAFInAppEventType = AFInAppEventType(str);
        if (strAFInAppEventType != null) {
            this.e.valueOf("androidIdCached", strAFInAppEventType);
            map.put("android_id", strAFInAppEventType);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFa1bSDK aFa1bSDKAFInAppEventType = AFb1qSDK.AFInAppEventType(this.AFKeystoreWrapper);
        if (aFa1bSDKAFInAppEventType == null) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 47) % 128;
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean bool = aFa1bSDKAFInAppEventType.AFKeystoreWrapper;
        Intrinsics.checkNotNullExpressionValue(bool, "");
        linkedHashMap.put("isManual", bool);
        String str3 = aFa1bSDKAFInAppEventType.valueOf;
        Intrinsics.checkNotNullExpressionValue(str3, "");
        linkedHashMap.put("val", str3);
        Boolean bool2 = aFa1bSDKAFInAppEventType.AFInAppEventType;
        if (bool2 != null) {
            int i = AFVersionDeclaration + 95;
            afErrorLogForExcManagerOnly = i % 128;
            if (i % 2 == 0) {
                linkedHashMap.put("isLat", bool2);
                throw null;
            }
            linkedHashMap.put("isLat", bool2);
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 109) % 128;
        }
        map.put("oaid", linkedHashMap);
    }

    private final String AFInAppEventType(String str) {
        String str2;
        if (AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false) && ((str2 = str) == null || str2.length() == 0)) {
            int i = AFVersionDeclaration + 111;
            afErrorLogForExcManagerOnly = i % 128;
            if (i % 2 != 0) {
                if (v()) {
                    return afInfoLog();
                }
            } else {
                v();
                throw null;
            }
        } else if (str != null) {
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 81) % 128;
            return str;
        }
        return null;
    }

    private final String afInfoLog() {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 103) % 128;
        String strAFInAppEventType = this.e.AFInAppEventType("androidIdCached", (String) null);
        try {
            String string = Settings.Secure.getString(this.AFKeystoreWrapper.getContentResolver(), "android_id");
            if (string != null) {
                int i = afErrorLogForExcManagerOnly + 33;
                AFVersionDeclaration = i % 128;
                if (i % 2 == 0) {
                    return string;
                }
                throw new NullPointerException();
            }
        } catch (Exception e) {
            AFLogger.afErrorLog(e.getMessage(), e);
        }
        if (strAFInAppEventType == null) {
            return null;
        }
        AFLogger.afDebugLog("use cached AndroidId: ".concat(String.valueOf(strAFInAppEventType)));
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 109) % 128;
        return strAFInAppEventType;
    }

    private static void e(Map<String, Object> map) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 51) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a("沍ᔄ檢轎㸼ᯗ", 5 - KeyEvent.normalizeMetaState(0), objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put(SpaySdk.EXTRA_DEVICE_TYPE, Build.TYPE);
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 13) % 128;
    }

    private void AFInAppEventParameterName(Map<String, Object> map, String str, String str2, AFc1dSDK aFc1dSDK) {
        int i = afErrorLogForExcManagerOnly + 3;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            e();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (e()) {
            afInfoLog(map);
            i(map);
            force(map);
            AFc1uSDK.values(this.w, this.e);
        }
        v(map);
        unregisterClient(map);
        registerClient(map);
        AFInAppEventParameterName(map, str2);
        AFInAppEventType(map, str);
        w(map);
        if (aFc1dSDK != null) {
            aFc1dSDK.valueOf(map);
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 103) % 128;
        }
    }

    private final void afInfoLog(Map<String, Object> map) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 17) % 128;
        if (!AFInAppEventType().isOtherSdkStringDisabled()) {
            map.put("batteryLevel", String.valueOf(this.valueOf.values(this.AFKeystoreWrapper).values));
        }
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 47) % 128;
    }

    private final void i(Map<String, Object> map) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 125) % 128;
        UiModeManager uiModeManager = (UiModeManager) this.AFKeystoreWrapper.getSystemService(UiModeManager.class);
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        map.put("tv", Boolean.TRUE);
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 33) % 128;
    }

    private final void force(Map<String, Object> map) {
        int i = afErrorLogForExcManagerOnly + 29;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            if (AFg1qSDK.AFKeystoreWrapper(this.AFKeystoreWrapper)) {
                map.put("inst_app", Boolean.TRUE);
                AFVersionDeclaration = (afErrorLogForExcManagerOnly + 37) % 128;
                return;
            }
            return;
        }
        AFg1qSDK.AFKeystoreWrapper(this.AFKeystoreWrapper);
        throw null;
    }

    private void v(Map<String, Object> map) {
        long seconds;
        Intrinsics.checkNotNullParameter(map, "");
        long jAFInAppEventType = this.e.AFInAppEventType("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e.AFInAppEventParameterName("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
        if (jAFInAppEventType > 0) {
            seconds = TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - jAFInAppEventType);
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 5) % 128;
        } else {
            seconds = -1;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 65) % 128;
    }

    private static void AFInAppEventParameterName(Map<String, Object> map, String str) {
        int i = AFVersionDeclaration + 3;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            throw new ArithmeticException();
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (str != null) {
            map.put("phone", str);
        }
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 51) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void AFInAppEventType(java.util.Map<java.lang.String, java.lang.Object> r6, java.lang.String r7) {
        /*
            r5 = this;
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 67
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r0
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 1
            if (r0 == 0) goto L23
            int r2 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r2 = r2 + 11
            int r2 = r2 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r2
            int r0 = r0.length()
            if (r0 == 0) goto L23
            r0 = 0
            goto L24
        L23:
            r0 = r1
        L24:
            r0 = r0 ^ r1
            r1 = 0
            java.lang.String r2 = "referrer"
            if (r0 == 0) goto L3e
            int r0 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r0 = r0 + 65
            int r3 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L3a
            r6.put(r2, r7)
            goto L3e
        L3a:
            r6.put(r2, r7)
            throw r1
        L3e:
            com.appsflyer.internal.AFd1xSDK r7 = r5.e
            java.lang.String r0 = "extraReferrers"
            java.lang.String r7 = r7.AFInAppEventType(r0, r1)
            if (r7 == 0) goto L64
            int r3 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r3 = r3 + 121
            int r4 = r3 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L60
            r6.put(r0, r7)
            int r7 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r7 = r7 + 39
            int r7 = r7 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r7
            goto L64
        L60:
            r6.put(r0, r7)
            throw r1
        L64:
            com.appsflyer.AppsFlyerProperties r7 = r5.AFInAppEventType()
            com.appsflyer.internal.AFd1xSDK r0 = r5.e
            java.lang.String r7 = r7.getReferrer(r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L92
            int r1 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r1 = r1 + 61
            int r1 = r1 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r1
            int r0 = r0.length()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r6.get(r2)
            if (r0 != 0) goto L92
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 69
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r0
            r6.put(r2, r7)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.AFInAppEventType(java.util.Map, java.lang.String):void");
    }

    private void w(Map<String, Object> map) {
        long j;
        int i = AFVersionDeclaration + 115;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.d.force;
            if (j == 1) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.d.force;
            if (j == 0) {
                return;
            }
        }
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 47) % 128;
        map.put("prev_session_dur", Long.valueOf(j));
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 123) % 128;
    }

    private static void afRDLog(Map<String, Object> map) {
        int i = afErrorLogForExcManagerOnly + 103;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFc1uSDK aFc1uSDK = AFc1uSDK.INSTANCE;
            AFc1uSDK.valueOf();
            AFc1uSDK aFc1uSDK2 = AFc1uSDK.INSTANCE;
            AFc1uSDK.AFInAppEventParameterName();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        AFc1uSDK aFc1uSDK3 = AFc1uSDK.INSTANCE;
        Object objValueOf = AFc1uSDK.valueOf();
        AFc1uSDK aFc1uSDK4 = AFc1uSDK.INSTANCE;
        String strAFInAppEventParameterName = AFc1uSDK.AFInAppEventParameterName();
        if (objValueOf != null) {
            int i2 = afErrorLogForExcManagerOnly + 63;
            AFVersionDeclaration = i2 % 128;
            if (i2 % 2 != 0) {
                throw new ArithmeticException();
            }
            if (strAFInAppEventParameterName == null || Integer.parseInt(strAFInAppEventParameterName) <= 0) {
                return;
            }
            map.put("reinstallCounter", strAFInAppEventParameterName);
            map.put("originalAppsflyerId", objValueOf);
        }
    }

    private void afDebugLog(Map<String, Object> map) {
        int i = afErrorLogForExcManagerOnly + 33;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(this.i.AFKeystoreWrapper());
            throw new ArithmeticException();
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.putAll(this.i.AFKeystoreWrapper());
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 21) % 128;
    }

    private void afVerboseLog(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = AFInAppEventType().getString(AppsFlyerProperties.EXTENSION);
        String str = string;
        if (str != null && str.length() != 0) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 71) % 128;
            map.put(AppsFlyerProperties.EXTENSION, string);
        }
        int i = afErrorLogForExcManagerOnly + 53;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void afWarnLog(java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.appsflyer.internal.AFd1pSDK r1 = r6.AFLogger
            java.lang.String r1 = r1.AFInAppEventParameterName()
            com.appsflyer.internal.AFd1xSDK r2 = r6.e
            java.lang.String r2 = AFKeystoreWrapper(r2, r1)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2e
            int r5 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r5 = r5 + 93
            int r5 = r5 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r5
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r5 = r5 ^ r4
            if (r5 == 0) goto L2e
            int r5 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r5 = r5 + 7
            int r5 = r5 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r5
            r5 = r4
            goto L2f
        L2e:
            r5 = r3
        L2f:
            if (r2 != 0) goto L34
            if (r1 == 0) goto L34
            r3 = r4
        L34:
            if (r5 == r4) goto L40
            int r2 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r2 = r2 + 71
            int r2 = r2 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r2
            if (r3 == 0) goto L45
        L40:
            java.lang.String r2 = "af_latestchannel"
            r7.put(r2, r1)
        L45:
            java.lang.String r1 = r6.registerClient()
            if (r1 == 0) goto L5e
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "af_installstore"
            r7.put(r2, r1)
        L5e:
            java.lang.String r1 = r6.i()
            if (r1 == 0) goto L77
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "af_preinstall_name"
            r7.put(r2, r1)
        L77:
            java.lang.String r1 = r6.d()
            if (r1 == 0) goto L90
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "af_currentstore"
            r7.put(r0, r1)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.afWarnLog(java.util.Map):void");
    }

    private static void AFInAppEventParameterName(Map<String, Object> map, boolean z) {
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 55) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("af_preinstalled", String.valueOf(z));
        int i = AFVersionDeclaration + 55;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static void afErrorLog(Map<String, Object> map) {
        int i = AFVersionDeclaration + 69;
        afErrorLogForExcManagerOnly = i % 128;
        try {
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e);
        }
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            throw new NullPointerException();
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("lang", Locale.getDefault().getDisplayLanguage());
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 31) % 128;
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e2);
        }
        try {
            map.put("country", Locale.getDefault().getCountry());
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e3);
        }
    }

    private void afErrorLogForExcManagerOnly(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        try {
            String strAFKeystoreWrapper = AFb1iSDK.AFKeystoreWrapper(this.w, this.e);
            if (strAFKeystoreWrapper != null) {
                int i = afErrorLogForExcManagerOnly + 87;
                AFVersionDeclaration = i % 128;
                if (i % 2 == 0) {
                    map.put("uid", strAFKeystoreWrapper);
                    return;
                } else {
                    map.put("uid", strAFKeystoreWrapper);
                    throw new NullPointerException();
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("ERROR: could not get uid ");
            sb.append(th.getMessage());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            AFLogger.afErrorLog(string, th);
        }
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 89) % 128;
    }

    private void AFVersionDeclaration(Map<String, Object> map) {
        int i = afErrorLogForExcManagerOnly + 103;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(AFf1bSDK.values(this.AFKeystoreWrapper))));
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        boolean zValues = AFf1bSDK.values(this.AFKeystoreWrapper);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(zValues)));
        if (!zValues) {
            map.put("tokenRefreshConfigured", Boolean.FALSE);
        }
        map.put("registeredUninstall", Boolean.valueOf(AFf1bSDK.values(this.e)));
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 3) % 128;
    }

    private void AFLogger$LogLevel(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFa1bSDK aFa1bSDKAFInAppEventType = AFb1qSDK.AFInAppEventType(this.AFKeystoreWrapper.getContentResolver());
        if (aFa1bSDKAFInAppEventType == null) {
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 25) % 128;
            return;
        }
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 63) % 128;
        map.put("amazon_aid", aFa1bSDKAFInAppEventType.valueOf);
        map.put("amazon_aid_limit", String.valueOf(aFa1bSDKAFInAppEventType.AFInAppEventType));
    }

    private void getLevel(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        if (!(!this.e.valueOf("is_stop_tracking_used"))) {
            int i = afErrorLogForExcManagerOnly + 83;
            AFVersionDeclaration = i % 128;
            if (i % 2 == 0) {
                map.put("istu", String.valueOf(this.e.values("is_stop_tracking_used")));
                AFVersionDeclaration = (afErrorLogForExcManagerOnly + 33) % 128;
            } else {
                map.put("istu", String.valueOf(this.e.values("is_stop_tracking_used")));
                throw null;
            }
        }
        int i2 = AFVersionDeclaration + 19;
        afErrorLogForExcManagerOnly = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    private void afLogForce(Map<String, Object> map) {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 11) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String str = this.unregisterClient.unregisterClient;
        String str2 = str;
        if (str2 != null) {
            int i = afErrorLogForExcManagerOnly + 53;
            AFVersionDeclaration = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
            if (str2.length() != 0) {
                map.put("appsflyerKey", str);
            }
        }
    }

    private void values(Map<String, Object> map, Function0<String> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function0, "");
        if (AFInAppEventType().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            AFVersionDeclaration = (afErrorLogForExcManagerOnly + 71) % 128;
            try {
                this.AFKeystoreWrapper.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                strInvoke = function0.invoke();
            } catch (PackageManager.NameNotFoundException e) {
                AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", e, true);
                AFLogger.afWarnLog("Exception while collecting facebook's attribution ID. ");
                strInvoke = null;
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while collecting facebook's attribution ID. ", th);
                strInvoke = null;
            }
            if (strInvoke != null) {
                int i = AFVersionDeclaration + 13;
                afErrorLogForExcManagerOnly = i % 128;
                map.put("fb", strInvoke);
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }
        int i2 = afErrorLogForExcManagerOnly + 15;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static String AFKeystoreWrapper(AFd1xSDK aFd1xSDK, String str) {
        int i = afErrorLogForExcManagerOnly + 39;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            String strAFInAppEventType = aFd1xSDK.AFInAppEventType("CACHED_CHANNEL", (String) null);
            if (strAFInAppEventType != null) {
                return strAFInAppEventType;
            }
            aFd1xSDK.valueOf("CACHED_CHANNEL", str);
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 85) % 128;
            return str;
        }
        aFd1xSDK.AFInAppEventType("CACHED_CHANNEL", (String) null);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0042, code lost:
    
        if (r7 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String AFInAppEventParameterName(java.lang.String r7) {
        /*
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 35
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r1
            int r0 = r0 % 2
            java.lang.String r1 = "get"
            java.lang.String r2 = "android.os.SystemProperties"
            r3 = 0
            r4 = 1
            r5 = 0
            if (r0 != 0) goto L2c
            java.lang.Class r0 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L5c
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r2[r3] = r6     // Catch: java.lang.Throwable -> L5c
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5c
            r1[r3] = r7     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r7 = r0.invoke(r5, r1)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L54
            goto L44
        L2c:
            java.lang.Class r0 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L5c
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r2[r3] = r6     // Catch: java.lang.Throwable -> L5c
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5c
            r1[r3] = r7     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r7 = r0.invoke(r5, r1)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L54
        L44:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L5c
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L53
            return r7
        L53:
            throw r5
        L54:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            throw r7     // Catch: java.lang.Throwable -> L5c
        L5c:
            r7 = move-exception
            java.lang.String r0 = r7.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.AFInAppEventParameterName(java.lang.String):java.lang.String");
    }

    private final String valueOf(String str) {
        int i = afErrorLogForExcManagerOnly + 73;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            this.AFLogger.AFInAppEventParameterName(str);
            throw new ArithmeticException();
        }
        String strAFInAppEventParameterName = this.AFLogger.AFInAppEventParameterName(str);
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 21) % 128;
        return strAFInAppEventParameterName;
    }

    private final String w() {
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 19) % 128;
        File fileValues = values(AFInAppEventParameterName("ro.appsflyer.preinstall.path"));
        if (AFInAppEventParameterName(fileValues)) {
            afErrorLogForExcManagerOnly = (AFVersionDeclaration + 87) % 128;
            fileValues = values(valueOf("AF_PRE_INSTALL_PATH"));
        }
        if (AFInAppEventParameterName(fileValues)) {
            fileValues = values("/data/local/tmp/pre_install.appsflyer");
        }
        if (AFInAppEventParameterName(fileValues)) {
            fileValues = values("/etc/pre_install.appsflyer");
        }
        if (AFInAppEventParameterName(fileValues)) {
            int i = afErrorLogForExcManagerOnly + 31;
            AFVersionDeclaration = i % 128;
            if (i % 2 == 0) {
                return null;
            }
            throw new ArithmeticException();
        }
        String packageName = this.AFKeystoreWrapper.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        String strAFKeystoreWrapper = AFKeystoreWrapper(fileValues, packageName);
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 101) % 128;
        return strAFKeystoreWrapper;
    }

    private static File values(String str) {
        if (str != null) {
            try {
                if (StringsKt.trim((CharSequence) str).toString().length() > 0) {
                    afErrorLogForExcManagerOnly = (AFVersionDeclaration + 27) % 128;
                    return new File(StringsKt.trim((CharSequence) str).toString());
                }
                AFVersionDeclaration = (afErrorLogForExcManagerOnly + 95) % 128;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getMessage(), th);
            }
        }
        int i = afErrorLogForExcManagerOnly + 63;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static boolean AFInAppEventParameterName(File file) {
        int i = AFVersionDeclaration + 71;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            throw new ArithmeticException();
        }
        if (file != null && !(!file.exists())) {
            return false;
        }
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 109) % 128;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0051 A[EXC_TOP_SPLITTER, PHI: r2
      0x0051: PHI (r2v4 java.io.InputStreamReader) = (r2v3 java.io.InputStreamReader), (r2v6 java.io.InputStreamReader) binds: [B:18:0x004f, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String AFKeystoreWrapper(java.io.File r5, java.lang.String r6) {
        /*
            int r0 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r0 = r0 + 103
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r0
            r0 = 0
            if (r5 != 0) goto Lc
            return r0
        Lc:
            java.util.Properties r1 = new java.util.Properties     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            r1.<init>()     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            java.io.InputStream r3 = (java.io.InputStream) r3     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            java.io.Reader r2 = (java.io.Reader) r2     // Catch: java.lang.Throwable -> L46 java.io.FileNotFoundException -> L57
            r1.load(r2)     // Catch: java.lang.Throwable -> L44 java.io.FileNotFoundException -> L58
            java.lang.String r3 = "Found PreInstall property!"
            com.appsflyer.AFLogger.afInfoLog(r3)     // Catch: java.lang.Throwable -> L44 java.io.FileNotFoundException -> L58
            java.lang.String r5 = r1.getProperty(r6)     // Catch: java.lang.Throwable -> L44 java.io.FileNotFoundException -> L58
            r2.close()     // Catch: java.lang.Throwable -> L33
            goto L3b
        L33:
            r6 = move-exception
            java.lang.String r0 = r6.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r6)
        L3b:
            int r6 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r6 = r6 + 15
            int r6 = r6 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r6
            return r5
        L44:
            r5 = move-exception
            goto L48
        L46:
            r5 = move-exception
            r2 = r0
        L48:
            java.lang.String r6 = r5.getMessage()     // Catch: java.lang.Throwable -> L81
            com.appsflyer.AFLogger.afErrorLog(r6, r5)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L80
        L51:
            r2.close()     // Catch: java.lang.Throwable -> L55
            goto L80
        L55:
            r5 = move-exception
            goto L70
        L57:
            r2 = r0
        L58:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = "PreInstall file wasn't found: "
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L81
            r6.append(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L81
            com.appsflyer.AFLogger.afDebugLog(r5)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L78
            goto L51
        L70:
            java.lang.String r6 = r5.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r6, r5)
            goto L80
        L78:
            int r5 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r5 = r5 + 37
            int r5 = r5 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r5
        L80:
            return r0
        L81:
            r5 = move-exception
            if (r2 != 0) goto L8d
            int r6 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r6 = r6 + 11
            int r6 = r6 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r6
            goto L99
        L8d:
            r2.close()     // Catch: java.lang.Throwable -> L91
            goto L99
        L91:
            r6 = move-exception
            java.lang.String r0 = r6.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r6)
        L99:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.AFKeystoreWrapper(java.io.File, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean v() {
        /*
            r4 = this;
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventType()
            java.lang.String r1 = "collectAndroidIdForceByUser"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            r1 = 1
            if (r0 != 0) goto L3c
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 73
            int r3 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r3
            int r0 = r0 % 2
            java.lang.String r3 = "collectIMEIForceByUser"
            if (r0 != 0) goto L27
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventType()
            boolean r0 = r0.getBoolean(r3, r1)
            if (r0 == 0) goto L32
            goto L3c
        L27:
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventType()
            boolean r0 = r0.getBoolean(r3, r2)
            r0 = r0 ^ r1
            if (r0 == 0) goto L3c
        L32:
            int r0 = com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration
            int r0 = r0 + 31
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly = r0
            r0 = r2
            goto L3d
        L3c:
            r0 = r1
        L3d:
            r0 = r0 ^ r1
            if (r0 == 0) goto L54
            int r0 = com.appsflyer.internal.AFg1wSDK.afErrorLogForExcManagerOnly
            int r0 = r0 + 125
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.AFVersionDeclaration = r0
            com.appsflyer.internal.AFb1tSDK.AFInAppEventType()
            android.content.Context r0 = r4.AFKeystoreWrapper
            boolean r0 = com.appsflyer.internal.AFb1tSDK.AFInAppEventParameterName(r0)
            if (r0 == 0) goto L54
            return r2
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.v():boolean");
    }

    private void registerClient(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFg1gSDK aFg1gSDK = this.d;
        HashMap map2 = new HashMap(aFg1gSDK.AFInAppEventType);
        aFg1gSDK.AFInAppEventType.clear();
        this.d.valueOf.AFKeystoreWrapper("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (map2.isEmpty()) {
            return;
        }
        AFVersionDeclaration = (afErrorLogForExcManagerOnly + 35) % 128;
        Map<String, Object> mapAFInAppEventParameterName = AFb1tSDK.AFInAppEventParameterName(map);
        Intrinsics.checkNotNullExpressionValue(mapAFInAppEventParameterName, "");
        mapAFInAppEventParameterName.put("gcd", map2);
        afErrorLogForExcManagerOnly = (AFVersionDeclaration + 43) % 128;
    }

    private static void AFInAppEventType(Map<String, Object> map, AFa1rSDK aFa1rSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        String str = aFa1rSDK.e;
        if (str != null) {
            map.put("eventName", str);
            map.put("eventValue", new JSONObject(aFa1rSDK.AFInAppEventType == null ? new HashMap() : aFa1rSDK.AFInAppEventType).toString());
        }
    }

    private static void a(String str, int i, Object[] objArr) {
        char[] charArray;
        int i2 = $10 + 31;
        int i3 = i2 % 128;
        $11 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            $10 = (i3 + 61) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 15) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFj1uSDK aFj1uSDK = new AFj1uSDK();
        char[] cArr2 = new char[cArr.length];
        aFj1uSDK.values = 0;
        char[] cArr3 = new char[2];
        while (aFj1uSDK.values < cArr.length) {
            cArr3[0] = cArr[aFj1uSDK.values];
            cArr3[1] = cArr[aFj1uSDK.values + 1];
            int i4 = 58224;
            for (int i5 = 0; i5 < 16; i5++) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                char c3 = (char) (c - (((c2 + i4) ^ ((c2 << 4) + ((char) (((long) afRDLog) ^ (-7551638670892174108L))))) ^ ((c2 >>> 5) + ((char) (((long) afDebugLog) ^ (-7551638670892174108L))))));
                cArr3[1] = c3;
                cArr3[0] = (char) (c2 - ((((c3 << 4) + ((char) (((long) afErrorLog) ^ (-7551638670892174108L)))) ^ (c3 + i4)) ^ ((c3 >>> 5) + ((char) (((long) afWarnLog) ^ (-7551638670892174108L))))));
                i4 -= 40503;
            }
            cArr2[aFj1uSDK.values] = cArr3[0];
            cArr2[aFj1uSDK.values + 1] = cArr3[1];
            aFj1uSDK.values += 2;
        }
        objArr[0] = new String(cArr2, 0, i);
    }
}
