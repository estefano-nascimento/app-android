package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFb1gSDK implements AFb1bSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static final int AFInAppEventParameterName;
    private static char e = 0;
    private static int force = 1;
    private static char i;
    private static char unregisterClient;
    private static int v;
    private static char w;
    private final AFd1mSDK AFLogger;
    private List<String> values = new ArrayList();
    private boolean AFInAppEventType = true;
    private final Map<String, Object> valueOf = new HashMap();
    private boolean registerClient = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int AFKeystoreWrapper = 0;
    private boolean d = false;

    static {
        e();
        AFInAppEventParameterName = 98166;
        v = (force + 47) % 128;
    }

    public AFb1gSDK(AFd1mSDK aFd1mSDK) {
        this.AFLogger = aFd1mSDK;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final boolean values() {
        int i2 = force + 59;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            values(values(this.AFLogger.registerClient().AFInAppEventParameterName.valueOf), values(this.AFLogger.registerClient().AFInAppEventParameterName.AFKeystoreWrapper));
            throw null;
        }
        boolean zValues = values(values(this.AFLogger.registerClient().AFInAppEventParameterName.valueOf), values(this.AFLogger.registerClient().AFInAppEventParameterName.AFKeystoreWrapper));
        if (zValues) {
            AFLogger();
        } else {
            valueOf();
            AFInAppEventParameterName();
            v = (force + 119) % 128;
        }
        return zValues;
    }

    private void AFLogger() {
        synchronized (this) {
            force = (v + 81) % 128;
            if (this.d) {
                return;
            }
            this.d = true;
            values("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            int i2 = force + 101;
            v = i2 % 128;
            if (i2 % 2 == 0) {
            } else {
                throw new NullPointerException();
            }
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventParameterName() {
        synchronized (this) {
            int i2 = force;
            int i3 = i2 + 19;
            v = i3 % 128;
            if (i3 % 2 != 0) {
                throw new ArithmeticException();
            }
            if (!this.d) {
                int i4 = i2 + 25;
                int i5 = i4 % 128;
                v = i5;
                if (i4 % 2 != 0) {
                    throw new NullPointerException();
                }
                if (!this.AFInAppEventType) {
                    force = (i5 + 55) % 128;
                    return;
                }
            }
            values("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
            this.d = false;
            this.AFInAppEventType = false;
            return;
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFKeystoreWrapper() {
        List<String> list;
        synchronized (this) {
            int i2 = force + 45;
            v = i2 % 128;
            if (i2 % 2 != 0) {
                this.valueOf.clear();
                list = this.values;
            } else {
                this.valueOf.clear();
                list = this.values;
            }
            list.clear();
            this.AFKeystoreWrapper = 0;
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventType(String str, PackageManager packageManager) {
        v = (force + 21) % 128;
        try {
            final AFe1vSDK aFe1vSDKAFKeystoreWrapper = this.AFLogger.AFKeystoreWrapper().AFKeystoreWrapper(values(str, packageManager), this.AFLogger.force().unregisterClient);
            if (aFe1vSDKAFKeystoreWrapper == null) {
                AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
                v = (force + 93) % 128;
            } else {
                ExecutorService executorServiceAFInAppEventParameterName = this.AFLogger.AFInAppEventParameterName();
                Objects.requireNonNull(aFe1vSDKAFKeystoreWrapper);
                executorServiceAFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFb1gSDK$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        aFe1vSDKAFKeystoreWrapper.values();
                    }
                });
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventType(String str, String... strArr) {
        v = (force + 25) % 128;
        values("public_api_call", str, strArr);
        force = (v + 87) % 128;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFKeystoreWrapper(Throwable th) {
        String message;
        StackTraceElement[] stackTrace;
        int i2 = v + 101;
        force = i2 % 128;
        if (i2 % 2 != 0) {
            Throwable cause = th.getCause();
            String simpleName = th.getClass().getSimpleName();
            if (cause == null) {
                message = th.getMessage();
            } else {
                message = cause.getMessage();
                force = (v + 83) % 128;
            }
            if (cause == null) {
                stackTrace = th.getStackTrace();
                v = (force + 31) % 128;
            } else {
                stackTrace = cause.getStackTrace();
            }
            values(Constants.EXCEPTION, simpleName, AFKeystoreWrapper(message, stackTrace));
            return;
        }
        th.getCause();
        throw null;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventParameterName(String str, String str2) {
        force = (v + 1) % 128;
        values("server_request", str, str2);
        v = (force + 3) % 128;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventParameterName(String str, int i2, String str2) {
        int i3 = force + 117;
        v = i3 % 128;
        if (i3 % 2 != 0) {
            String[] strArr = new String[4];
            strArr[0] = String.valueOf(i2);
            strArr[1] = str2;
            values("server_response", str, strArr);
        } else {
            values("server_response", str, String.valueOf(i2), str2);
        }
        int i4 = v + 99;
        force = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void values(String str, String str2) {
        force = (v + 75) % 128;
        values((String) null, str, str2);
        force = (v + 77) % 128;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void valueOf() {
        synchronized (this) {
            v = (force + 3) % 128;
            this.AFInAppEventType = false;
            AFKeystoreWrapper();
            afInfoLog();
            force = (v + 39) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void AFInAppEventType() {
        int i2 = force;
        v = (i2 + 71) % 128;
        this.registerClient = false;
        v = (i2 + 67) % 128;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final boolean d() {
        int i2 = (force + 67) % 128;
        v = i2;
        boolean z = this.d;
        int i3 = i2 + 37;
        force = i3 % 128;
        if (i3 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private static float unregisterClient() {
        float fNextFloat = new Random().nextFloat();
        int i2 = v + 65;
        force = i2 % 128;
        if (i2 % 2 != 0) {
            return fNextFloat;
        }
        throw null;
    }

    private Map<String, Object> values(String str, PackageManager packageManager) {
        v = (force + 65) % 128;
        valueOf(str, packageManager, this.AFLogger.force(), this.AFLogger.AFLogger$LogLevel());
        Map<String, Object> mapW = w();
        int i2 = force + 75;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return mapW;
        }
        throw null;
    }

    private static String registerClient() {
        int i2 = (force + 73) % 128;
        v = i2;
        force = (i2 + 35) % 128;
        return "6.12.6";
    }

    private boolean i() {
        if (this.registerClient) {
            int i2 = v + 83;
            force = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this.AFInAppEventType || this.d) {
                return true;
            }
        }
        v = (force + 103) % 128;
        return false;
    }

    private void values(String str, String str2, String str3) {
        synchronized (this) {
            try {
                Map<String, Object> map = this.valueOf;
                Object[] objArr = new Object[1];
                a("\uefadዐ呒ꆤ藏但", KeyEvent.normalizeMetaState(0) + 5, objArr);
                map.put(((String) objArr[0]).intern(), Build.BRAND);
                this.valueOf.put("model", Build.MODEL);
                this.valueOf.put("platform", EventMetricsAggregator.OS_NAME);
                this.valueOf.put("platform_version", Build.VERSION.RELEASE);
                if (str != null && str.length() > 0) {
                    this.valueOf.put("advertiserId", str);
                }
                if (str2 != null && str2.length() > 0) {
                    this.valueOf.put("imei", str2);
                }
                if (str3 != null) {
                    force = (v + 47) % 128;
                    if (str3.length() > 0) {
                        force = (v + 125) % 128;
                        this.valueOf.put("android_id", str3);
                        force = (v + 63) % 128;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void values(String str, String str2, String str3, String str4) {
        synchronized (this) {
            try {
                this.valueOf.put("sdk_version", str);
                if (str2 != null && str2.length() > 0) {
                    this.valueOf.put("devkey", str2);
                }
                if (str3 != null) {
                    try {
                        int i2 = v + 7;
                        force = i2 % 128;
                        if (i2 % 2 == 0) {
                            throw new ArithmeticException();
                        }
                        if (str3.length() > 0) {
                            int i3 = v + 97;
                            force = i3 % 128;
                            if (i3 % 2 != 0) {
                                this.valueOf.put("originalAppsFlyerId", str3);
                            } else {
                                this.valueOf.put("originalAppsFlyerId", str3);
                                throw new ArithmeticException();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str4 != null && str4.length() > 0) {
                    this.valueOf.put("uid", str4);
                }
                v = (force + 49) % 128;
            } catch (Throwable unused) {
            }
        }
    }

    private void valueOf(String str, String str2, String str3, String str4) {
        synchronized (this) {
            if (str != null) {
                try {
                    v = (force + 47) % 128;
                    try {
                        if (str.length() > 0) {
                            this.valueOf.put("app_id", str);
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (str2 != null && str2.length() > 0) {
                int i2 = v + 57;
                force = i2 % 128;
                if (i2 % 2 == 0) {
                    this.valueOf.put("app_version", str2);
                    throw new NullPointerException();
                }
                this.valueOf.put("app_version", str2);
            }
            if (str3 != null && str3.length() > 0) {
                this.valueOf.put(AppsFlyerProperties.CHANNEL, str3);
            }
            if (str4 != null) {
                v = (force + 109) % 128;
                if (str4.length() > 0) {
                    this.valueOf.put("preInstall", str4);
                }
            }
            force = (v + 101) % 128;
        }
    }

    private void values(String str, String str2, String... strArr) {
        String string;
        synchronized (this) {
            v = (force + 9) % 128;
            if ((!i()) || this.AFKeystoreWrapper >= 98304) {
                return;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strJoin = TextUtils.join(", ", strArr);
                if (str != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(jCurrentTimeMillis);
                    sb.append(" ");
                    sb.append(Thread.currentThread().getId());
                    sb.append(" _/AppsFlyer_6.12.6 [");
                    sb.append(str);
                    sb.append("] ");
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(strJoin);
                    string = sb.toString();
                    force = (v + 121) % 128;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(jCurrentTimeMillis);
                    sb2.append(" ");
                    sb2.append(Thread.currentThread().getId());
                    sb2.append(" ");
                    sb2.append(str2);
                    sb2.append("/AppsFlyer_6.12.6 ");
                    sb2.append(strJoin);
                    string = sb2.toString();
                }
                int i2 = this.AFKeystoreWrapper;
                int length = string.length();
                int i3 = AFInAppEventParameterName;
                int i4 = i2 + (length << 1);
                boolean z = false;
                if (i4 > i3) {
                    int i5 = v + 19;
                    force = i5 % 128;
                    if (i5 % 2 == 0) {
                        string = string.substring(0, (i3 - this.AFKeystoreWrapper) + 4);
                    } else {
                        string = string.substring(0, (i3 - this.AFKeystoreWrapper) / 2);
                        z = true;
                    }
                }
                this.values.add(string);
                this.AFKeystoreWrapper += string.length() << 1;
                if (z) {
                    this.values.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                    this.AFKeystoreWrapper += TsExtractor.TS_STREAM_TYPE_DTS;
                }
            } catch (Throwable unused) {
            }
        }
    }

    private Map<String, Object> w() {
        Map<String, Object> map;
        synchronized (this) {
            v = (force + 99) % 128;
            this.valueOf.put("data", this.values);
            afInfoLog();
            map = this.valueOf;
            int i2 = force + 45;
            v = i2 % 128;
            if (i2 % 2 != 0) {
                throw new NullPointerException();
            }
        }
        return map;
    }

    private void valueOf(String str, PackageManager packageManager, AFg1xSDK aFg1xSDK, AFd1qSDK aFd1qSDK) {
        synchronized (this) {
            int i2 = v + 21;
            force = i2 % 128;
            if (i2 % 2 == 0) {
                AppsFlyerProperties.getInstance().getString("remote_debug_static_data");
                this.valueOf.clear();
                throw new NullPointerException();
            }
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            String string = appsFlyerProperties.getString("remote_debug_static_data");
            this.valueOf.clear();
            if (string != null) {
                try {
                    this.valueOf.putAll(AFa1oSDK.AFInAppEventParameterName(new JSONObject(string)));
                } catch (Throwable unused) {
                }
            } else {
                AFb1tSDK aFb1tSDKAFInAppEventType = AFb1tSDK.AFInAppEventType();
                values(appsFlyerProperties.getString("advertiserId"), aFg1xSDK.AFLogger, aFd1qSDK.values);
                StringBuilder sb = new StringBuilder("6.12.6.");
                sb.append(AFb1tSDK.AFInAppEventParameterName);
                values(sb.toString(), aFb1tSDKAFInAppEventType.values().force().unregisterClient, appsFlyerProperties.getString("KSAppsFlyerId"), appsFlyerProperties.getString("uid"));
                try {
                    int i3 = packageManager.getPackageInfo(str, 0).versionCode;
                    valueOf(str, String.valueOf(i3), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                    force = (v + 41) % 128;
                } catch (Throwable unused2) {
                }
                appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.valueOf).toString());
            }
            this.valueOf.put("launch_counter", String.valueOf(this.AFLogger.values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0)));
        }
    }

    private static String[] AFKeystoreWrapper(String str, StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null) {
            String[] strArr = new String[stackTraceElementArr.length + 1];
            strArr[0] = str;
            for (int i2 = 1; i2 < stackTraceElementArr.length; i2++) {
                force = (v + 95) % 128;
                strArr[i2] = stackTraceElementArr[i2].toString();
            }
            return strArr;
        }
        v = (force + 91) % 128;
        return new String[]{str};
    }

    private void afInfoLog() {
        synchronized (this) {
            this.values = new ArrayList();
            this.AFKeystoreWrapper = 0;
            int i2 = v + 1;
            force = i2 % 128;
            if (i2 % 2 == 0) {
                throw new NullPointerException();
            }
        }
    }

    private boolean values(AFh1sSDK aFh1sSDK, AFh1sSDK aFh1sSDK2) {
        synchronized (this) {
            int i2 = force + 93;
            v = i2 % 128;
            if (i2 % 2 != 0) {
                throw new NullPointerException();
            }
            if (aFh1sSDK == null) {
                force();
                return false;
            }
            if (!aFh1sSDK.valueOf()) {
                return false;
            }
            if (this.AFLogger.values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0) > aFh1sSDK.values) {
                int i3 = v + 101;
                force = i3 % 128;
                return i3 % 2 == 0;
            }
            if (!AFInAppEventType(aFh1sSDK, aFh1sSDK2)) {
                int i4 = force + 73;
                v = i4 % 128;
                return i4 % 2 != 0;
            }
            if (!AFInAppEventParameterName(aFh1sSDK.valueOf)) {
                return false;
            }
            return valueOf(aFh1sSDK.AFInAppEventParameterName);
        }
    }

    private boolean AFInAppEventType(AFh1sSDK aFh1sSDK, AFh1sSDK aFh1sSDK2) {
        v = (force + 33) % 128;
        if (!aFh1sSDK.equals(aFh1sSDK2)) {
            boolean zValues = values(aFh1sSDK.AFInAppEventType);
            AFInAppEventType(zValues);
            force = (v + 93) % 128;
            return zValues;
        }
        int i2 = v + 63;
        force = i2 % 128;
        if (i2 % 2 != 0) {
            return v();
        }
        v();
        throw null;
    }

    private static boolean valueOf(String str) {
        int i2 = v + 19;
        force = i2 % 128;
        if (i2 % 2 == 0) {
            AFc1vSDK.values(str);
            throw new ArithmeticException();
        }
        if (!(!AFc1vSDK.values(str))) {
            int i3 = v + 117;
            force = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            throw null;
        }
        new AFd1dSDK();
        boolean zAFInAppEventType = AFd1dSDK.AFInAppEventType(registerClient(), str);
        int i4 = v + 117;
        force = i4 % 128;
        if (i4 % 2 != 0) {
            return zAFInAppEventType;
        }
        throw new ArithmeticException();
    }

    private boolean AFInAppEventParameterName(String str) {
        if (AFc1vSDK.values(str)) {
            int i2 = force;
            v = (i2 + 29) % 128;
            v = (i2 + 93) % 128;
            return true;
        }
        AFd1pSDK aFd1pSDKValues = this.AFLogger.values();
        return str.equals(AFb1rSDK.AFInAppEventType(aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper, aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName()));
    }

    private static boolean values(float f) {
        force = (v + 25) % 128;
        double d = f;
        if (d >= 1.0d) {
            return true;
        }
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || unregisterClient() > f) {
            return false;
        }
        int i2 = v + 71;
        force = i2 % 128;
        return i2 % 2 != 0;
    }

    private static AFh1sSDK values(AFh1oSDK aFh1oSDK) {
        AFh1qSDK aFh1qSDK;
        int i2 = v + 13;
        force = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (aFh1oSDK == null || (aFh1qSDK = aFh1oSDK.AFInAppEventParameterName) == null) {
            return null;
        }
        v = (force + 93) % 128;
        return aFh1qSDK.values;
    }

    private void force() {
        v = (force + 123) % 128;
        this.AFLogger.valueOf().AFKeystoreWrapper("participantInProxy");
        v = (force + 23) % 128;
    }

    private void AFInAppEventType(boolean z) {
        v = (force + 117) % 128;
        this.AFLogger.valueOf().AFInAppEventParameterName("participantInProxy", z);
        int i2 = v + 121;
        force = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    private boolean v() {
        v = (force + 19) % 128;
        boolean zValues = this.AFLogger.valueOf().values("participantInProxy");
        int i2 = force + 125;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return zValues;
        }
        throw null;
    }

    private static void a(String str, int i2, Object[] objArr) {
        char[] charArray;
        int i3 = $11 + 15;
        int i4 = i3 % 128;
        $10 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            int i5 = i4 + 27;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                throw new ArithmeticException();
            }
            charArray = str.toCharArray();
            $10 = ($11 + 113) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFj1uSDK aFj1uSDK = new AFj1uSDK();
        char[] cArr2 = new char[cArr.length];
        aFj1uSDK.values = 0;
        char[] cArr3 = new char[2];
        while (aFj1uSDK.values < cArr.length) {
            int i6 = $11 + 105;
            $10 = i6 % 128;
            if (i6 % 2 != 0) {
                cArr3[1] = cArr[aFj1uSDK.values];
                cArr3[0] = cArr[aFj1uSDK.values];
            } else {
                cArr3[0] = cArr[aFj1uSDK.values];
                cArr3[1] = cArr[aFj1uSDK.values + 1];
            }
            int i7 = 58224;
            for (int i8 = 0; i8 < 16; i8++) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                char c3 = (char) (c - (((c2 + i7) ^ ((c2 << 4) + ((char) (((long) i) ^ (-7551638670892174108L))))) ^ ((c2 >>> 5) + ((char) (((long) w) ^ (-7551638670892174108L))))));
                cArr3[1] = c3;
                cArr3[0] = (char) (c2 - ((((c3 << 4) + ((char) (((long) e) ^ (-7551638670892174108L)))) ^ (c3 + i7)) ^ ((c3 >>> 5) + ((char) (((long) unregisterClient) ^ (-7551638670892174108L))))));
                i7 -= 40503;
            }
            cArr2[aFj1uSDK.values] = cArr3[0];
            cArr2[aFj1uSDK.values + 1] = cArr3[1];
            aFj1uSDK.values += 2;
            $11 = ($10 + 87) % 128;
        }
        objArr[0] = new String(cArr2, 0, i2);
    }

    static void e() {
        unregisterClient = (char) 54106;
        w = (char) 976;
        e = (char) 10507;
        i = (char) 14993;
    }
}
