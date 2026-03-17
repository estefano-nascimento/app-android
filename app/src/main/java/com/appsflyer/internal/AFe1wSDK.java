package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.ConnectionResult;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes4.dex */
public final class AFe1wSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] AFLogger = null;
    private static int e = 0;
    private static char registerClient = 0;
    private static int unregisterClient = 1;
    public static String valueOf;
    private static String values;
    private final AFd1pSDK AFInAppEventParameterName;
    private final AppsFlyerProperties AFInAppEventType;
    private final AFe1ySDK AFKeystoreWrapper;
    private final AFe1gSDK d;

    static {
        AFKeystoreWrapper();
        valueOf = "https://%sgcdsdk.%s/install_data/v5.0/";
        values = "https://%sonelink.%s/shortlink-sdk/v2";
        int i = e + 99;
        unregisterClient = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public AFe1wSDK(AFe1ySDK aFe1ySDK, AFd1pSDK aFd1pSDK, AppsFlyerProperties appsFlyerProperties, AFe1gSDK aFe1gSDK) {
        this.AFKeystoreWrapper = aFe1ySDK;
        this.AFInAppEventParameterName = aFd1pSDK;
        this.AFInAppEventType = appsFlyerProperties;
        this.d = aFe1gSDK;
    }

    public final AFe1xSDK<String> AFInAppEventParameterName(Map<String, Object> map, String str, String str2) throws Throwable {
        String strAFKeystoreWrapper;
        int i = unregisterClient + 41;
        e = i % 128;
        try {
            if (i % 2 != 0) {
                try {
                    Object[] objArr = {map, str};
                    Object method = AFa1uSDK.afVerboseLog.get(1743306104);
                    if (method == null) {
                        method = ((Class) AFa1uSDK.valueOf((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 8620), Color.rgb(0, 0, 0) + 16777253, 73 - Color.red(0))).getMethod("values", Map.class, String.class);
                        AFa1uSDK.afVerboseLog.put(1743306104, method);
                    }
                    throw null;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            try {
                Object[] objArr2 = {map, str};
                Object method2 = AFa1uSDK.afVerboseLog.get(1743306104);
                if (method2 == null) {
                    method2 = ((Class) AFa1uSDK.valueOf((char) (ExpandableListView.getPackedPositionGroup(0L) + 8620), 37 - TextUtils.getCapsMode("", 0, 0), 74 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).getMethod("values", Map.class, String.class);
                    AFa1uSDK.afVerboseLog.put(1743306104, method2);
                }
                byte[] bArr = (byte[]) ((Method) method2).invoke(null, objArr2);
                AFi1fSDK aFi1fSDK = new AFi1fSDK(this.AFInAppEventParameterName);
                String str3 = str2;
                if (str3 == null || str3.length() == 0 || new Regex("4.?(\\d+)?.?(\\d+)").matches(str3) || new Regex("3.?(\\d+)?.?(\\d+)").matches(str3)) {
                    int i2 = e + 123;
                    unregisterClient = i2 % 128;
                    if (i2 % 2 == 0) {
                        aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                        throw null;
                    }
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper("https://%sars.%s/api/v2/android/validate_subscription?app_id=");
                } else {
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper("https://%sars.%s/api/v2/android/validate_subscription_v2?app_id=");
                }
                StringBuilder sb = new StringBuilder();
                sb.append(strAFKeystoreWrapper);
                sb.append(aFi1fSDK.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
                AFe1xSDK<String> aFe1xSDKValueOf = valueOf(new AFe1nSDK(aFi1fSDK.AFInAppEventType(sb.toString()), bArr, "POST", Collections.emptyMap(), true), new AFe1lSDK());
                int i3 = unregisterClient + 61;
                e = i3 % 128;
                if (i3 % 2 == 0) {
                    return aFe1xSDKValueOf;
                }
                throw new ArithmeticException();
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th2;
            }
        } catch (Exception e2) {
            AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e2);
            return null;
        }
        AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e2);
        return null;
    }

    public final AFe1xSDK<String> AFInAppEventType(Map<String, Object> map, String str, String str2) throws Throwable {
        String strAFKeystoreWrapper;
        e = (unregisterClient + 11) % 128;
        try {
            boolean z = false;
            Object[] objArr = {map, str};
            Object method = AFa1uSDK.afVerboseLog.get(1743306104);
            if (method == null) {
                method = ((Class) AFa1uSDK.valueOf((char) (8620 - (Process.myPid() >> 22)), TextUtils.lastIndexOf("", '0', 0, 0) + 38, 73 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).getMethod("values", Map.class, String.class);
                AFa1uSDK.afVerboseLog.put(1743306104, method);
            }
            byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
            AFi1fSDK aFi1fSDK = new AFi1fSDK(this.AFInAppEventParameterName);
            String str3 = str2;
            if (str3 == null || str3.length() == 0 || new Regex("4.?(\\d+)?.?(\\d+)").matches(str3) || new Regex("3.?(\\d+)?.?(\\d+)").matches(str3)) {
                e = (unregisterClient + 107) % 128;
                z = true;
            }
            if (!(!z)) {
                unregisterClient = (e + 9) % 128;
                strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper("https://%sviap.%s/api/v1/android/validate_purchase?app_id=");
            } else {
                strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper("https://%sviap.%s/api/v1/android/validate_purchase_v2?app_id=");
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strAFKeystoreWrapper);
            sb.append(aFi1fSDK.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
            return valueOf(new AFe1nSDK(aFi1fSDK.AFInAppEventType(sb.toString()), bArr, "POST", Collections.emptyMap(), true), new AFe1lSDK());
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Exception e2) {
                AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e2);
                return null;
            }
        }
    }

    public final AFe1xSDK<AFh1oSDK> AFInAppEventType(boolean z, boolean z2, String str, int i) {
        String str2;
        String str3;
        AFe1gSDK aFe1gSDK = this.d;
        Intrinsics.checkNotNullParameter(str, "");
        if (z) {
            int i2 = unregisterClient + 11;
            e = i2 % 128;
            if (i2 % 2 != 0) {
                String str4 = AFe1gSDK.AFInAppEventParameterName;
                throw null;
            }
            str2 = AFe1gSDK.AFInAppEventParameterName;
        } else {
            str2 = AFe1gSDK.valueOf;
        }
        if (!(!z2)) {
            int i3 = e + 77;
            unregisterClient = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            str3 = "stg";
        } else {
            str3 = "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = AFe1gSDK.AFInAppEventType() ? (String) aFe1gSDK.AFInAppEventType.getValue() : "";
        objArr[1] = str3;
        objArr[2] = aFe1gSDK.AFKeystoreWrapper();
        objArr[3] = str;
        String str5 = String.format(str2, Arrays.copyOf(objArr, 4));
        Intrinsics.checkNotNullExpressionValue(str5, "");
        AFe1nSDK aFe1nSDK = new AFe1nSDK(str5, "GET");
        aFe1nSDK.d = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        return valueOf(aFe1nSDK, new AFe1mSDK());
    }

    public final AFe1xSDK<String> AFInAppEventParameterName(AFa1rSDK aFa1rSDK, String str, AFd1nSDK aFd1nSDK) {
        e = (unregisterClient + 113) % 128;
        try {
            Object[] objArr = {aFa1rSDK, str, aFd1nSDK};
            Object method = AFa1uSDK.afVerboseLog.get(-1089382969);
            if (method == null) {
                method = ((Class) AFa1uSDK.valueOf((char) (TextUtils.getOffsetAfter("", 0) + 8620), 36 - ImageFormat.getBitsPerPixel(0), ImageFormat.getBitsPerPixel(0) + 74)).getMethod("AFInAppEventType", AFa1rSDK.class, String.class, AFd1nSDK.class);
                AFa1uSDK.afVerboseLog.put(-1089382969, method);
            }
            AFe1xSDK<String> aFe1xSDKValueOf = valueOf(new AFe1nSDK(aFa1rSDK.registerClient, (byte[]) ((Method) method).invoke(null, objArr), "POST", Collections.emptyMap(), aFa1rSDK.AFInAppEventType()), new AFe1lSDK());
            e = (unregisterClient + 5) % 128;
            return aFe1xSDKValueOf;
        } catch (Throwable th) {
            try {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            } catch (Throwable th2) {
                AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", th2);
                return null;
            }
        }
    }

    public final AFe1xSDK<String> AFInAppEventParameterName(AFg1cSDK aFg1cSDK) {
        AFe1xSDK<String> aFe1xSDKValueOf = valueOf(new AFe1nSDK(aFg1cSDK.registerClient, aFg1cSDK.values(), "POST", Collections.emptyMap(), true), new AFe1lSDK());
        int i = e + 43;
        unregisterClient = i % 128;
        if (i % 2 != 0) {
            return aFe1xSDKValueOf;
        }
        throw null;
    }

    public final AFe1xSDK<String> AFInAppEventParameterName(String str, Map<String, String> map, String str2, UUID uuid, String str3) {
        String string = uuid.toString();
        HashMap map2 = new HashMap();
        map2.put("ttl", "-1");
        map2.put(MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, string);
        map2.put("data", map);
        map2.put("meta", AFInAppEventType());
        if (str2 != null) {
            e = (unregisterClient + 1) % 128;
            map2.put("brand_domain", str2);
        }
        String string2 = AFa1oSDK.AFInAppEventParameterName(map2).toString();
        HashMap map3 = new HashMap();
        Object[] objArr = new Object[1];
        a((Process.myPid() >> 22) + 12, "\b\t\u0004\u0005\u0004\u000e\u0006\u000e\r\u0001\u0006\r", (byte) (Drawable.resolveOpacity(0, 0) + 82), objArr);
        map3.put(((String) objArr[0]).intern(), values(str3, string, "POST", string2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFInAppEventType().getHostName()));
        sb.append("/");
        sb.append(str);
        AFe1xSDK<String> aFe1xSDKAFKeystoreWrapper = AFKeystoreWrapper(new AFe1nSDK(sb.toString(), string2.getBytes(Charset.defaultCharset()), "POST", map3, false), new AFe1lSDK(), true);
        e = (unregisterClient + 115) % 128;
        return aFe1xSDKAFKeystoreWrapper;
    }

    public final AFe1xSDK<Map<String, String>> values(String str, String str2, UUID uuid, String str3) {
        String string = uuid.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFInAppEventType().getHostName()));
        sb.append("/");
        sb.append(str);
        sb.append("?id=");
        sb.append(str2);
        String string2 = sb.toString();
        Map<String, Object> mapAFInAppEventType = AFInAppEventType();
        String strValueOf = String.valueOf(mapAFInAppEventType.get("build_number"));
        HashMap map = new HashMap();
        map.put("Af-UUID", uuid.toString());
        map.put("Af-Meta-Sdk-Ver", strValueOf);
        map.put("Af-Meta-Counter", String.valueOf(mapAFInAppEventType.get("counter")));
        map.put("Af-Meta-Model", String.valueOf(mapAFInAppEventType.get("model")));
        map.put("Af-Meta-Platform", String.valueOf(mapAFInAppEventType.get("platformextension")));
        map.put("Af-Meta-System-Version", String.valueOf(mapAFInAppEventType.get("sdk")));
        Object[] objArr = new Object[1];
        a(12 - Color.argb(0, 0, 0, 0), "\b\t\u0004\u0005\u0004\u000e\u0006\u000e\r\u0001\u0006\r", (byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 82), objArr);
        map.put(((String) objArr[0]).intern(), values(str3, string, "GET", string, str, str2, strValueOf));
        AFe1xSDK<Map<String, String>> aFe1xSDKValueOf = valueOf(new AFe1nSDK(string2, null, "GET", map, false), new AFe1oSDK());
        int i = e + 11;
        unregisterClient = i % 128;
        if (i % 2 != 0) {
            return aFe1xSDKValueOf;
        }
        throw new ArithmeticException();
    }

    public final AFe1xSDK<String> AFInAppEventParameterName(String str) {
        AFe1nSDK aFe1nSDK = new AFe1nSDK(str, null, "GET", Collections.emptyMap(), false);
        aFe1nSDK.d = 10000;
        aFe1nSDK.AFInAppEventType = false;
        AFe1xSDK<String> aFe1xSDKValueOf = valueOf(aFe1nSDK, new AFe1lSDK());
        unregisterClient = (e + 57) % 128;
        return aFe1xSDKValueOf;
    }

    public final AFe1vSDK AFKeystoreWrapper(Map<String, Object> map, String str) throws Throwable {
        e = (unregisterClient + 97) % 128;
        try {
            try {
                Object[] objArr = {map, str};
                Object method = AFa1uSDK.afVerboseLog.get(1743306104);
                if (method == null) {
                    method = ((Class) AFa1uSDK.valueOf((char) (8620 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), Drawable.resolveOpacity(0, 0) + 37, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 72)).getMethod("values", Map.class, String.class);
                    AFa1uSDK.afVerboseLog.put(1743306104, method);
                }
                byte[] bArr = (byte[]) ((Method) method).invoke(null, objArr);
                if (bArr == null) {
                    AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: failed to create bytes", new IllegalArgumentException("failed to create bytes from proxyData"));
                    return null;
                }
                AFe1vSDK aFe1vSDK = new AFe1vSDK(this.AFInAppEventParameterName, bArr);
                unregisterClient = (e + 107) % 128;
                return aFe1vSDK;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Exception e2) {
            AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", e2);
            return null;
        }
    }

    private <T> AFe1xSDK<T> valueOf(AFe1nSDK aFe1nSDK, AFe1jSDK<T> aFe1jSDK) {
        unregisterClient = (e + 59) % 128;
        AFe1xSDK<T> aFe1xSDKAFKeystoreWrapper = AFKeystoreWrapper(aFe1nSDK, aFe1jSDK, valueOf());
        int i = unregisterClient + 89;
        e = i % 128;
        if (i % 2 == 0) {
            return aFe1xSDKAFKeystoreWrapper;
        }
        throw new ArithmeticException();
    }

    private Map<String, Object> AFInAppEventType() {
        HashMap map = new HashMap();
        map.put("build_number", "6.12.6");
        map.put("counter", Integer.valueOf(this.AFInAppEventParameterName.valueOf.AFKeystoreWrapper("appsFlyerCount", 0)));
        map.put("model", Build.MODEL);
        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
        Object[] objArr = new Object[1];
        a(absoluteGravity + 5, "\u0005\t\u000e\u0006㘌", (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 13), objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        AFd1pSDK aFd1pSDK = this.AFInAppEventParameterName;
        map.put("app_version_name", AFb1rSDK.AFInAppEventType(aFd1pSDK.AFInAppEventParameterName.AFKeystoreWrapper, aFd1pSDK.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName()));
        map.put("app_id", this.AFInAppEventParameterName.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
        map.put("platformextension", new AFb1aSDK().AFInAppEventParameterName());
        e = (unregisterClient + 53) % 128;
        return map;
    }

    private static String values(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String strJoin = TextUtils.join("\u2063", (String[]) arrayList.toArray(new String[0]));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append("v2");
        String strAFInAppEventParameterName = AFb1lSDK.AFInAppEventParameterName(strJoin, sb.toString());
        e = (unregisterClient + 113) % 128;
        return strAFInAppEventParameterName;
    }

    private boolean valueOf() {
        int i = unregisterClient + 115;
        e = i % 128;
        if (i % 2 == 0 ? this.AFInAppEventType.getBoolean(AppsFlyerProperties.HTTP_CACHE, true) : !(!this.AFInAppEventType.getBoolean(AppsFlyerProperties.HTTP_CACHE, true))) {
            return false;
        }
        int i2 = e + 67;
        unregisterClient = i2 % 128;
        return i2 % 2 != 0;
    }

    public final AFe1xSDK<Map<String, Object>> AFInAppEventParameterName(String str, String str2) {
        String packageName = this.AFInAppEventParameterName.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName();
        AFd1pSDK aFd1pSDK = this.AFInAppEventParameterName;
        AFe1xSDK<Map<String, Object>> aFe1xSDKValueOf = valueOf(AFe1sSDK.AFInAppEventType(packageName, AFb1iSDK.AFKeystoreWrapper(aFd1pSDK.AFInAppEventParameterName, aFd1pSDK.valueOf), str, str2), new AFe1qSDK());
        int i = e + 61;
        unregisterClient = i % 128;
        if (i % 2 != 0) {
            return aFe1xSDKValueOf;
        }
        throw null;
    }

    private <T> AFe1xSDK<T> AFKeystoreWrapper(AFe1nSDK aFe1nSDK, AFe1jSDK<T> aFe1jSDK, boolean z) {
        aFe1nSDK.AFKeystoreWrapper = z;
        AFe1ySDK aFe1ySDK = this.AFKeystoreWrapper;
        AFe1xSDK<T> aFe1xSDK = new AFe1xSDK<>(aFe1nSDK, aFe1ySDK.values, aFe1ySDK.AFKeystoreWrapper, aFe1jSDK);
        int i = e + 69;
        unregisterClient = i % 128;
        if (i % 2 != 0) {
            return aFe1xSDK;
        }
        throw null;
    }

    private static void a(int i, String str, byte b, Object[] objArr) {
        int i2;
        $10 = ($11 + 23) % 128;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFj1qSDK aFj1qSDK = new AFj1qSDK();
        char[] cArr2 = AFLogger;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                cArr3[i3] = (char) (((long) cArr2[i3]) ^ (-5858430825816842367L));
            }
            cArr2 = cArr3;
        }
        char c = (char) ((-5858430825816842367L) ^ ((long) registerClient));
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            aFj1qSDK.values = 0;
            while (aFj1qSDK.values < i2) {
                aFj1qSDK.AFInAppEventType = cArr[aFj1qSDK.values];
                aFj1qSDK.AFKeystoreWrapper = cArr[aFj1qSDK.values + 1];
                if (aFj1qSDK.AFInAppEventType == aFj1qSDK.AFKeystoreWrapper) {
                    cArr4[aFj1qSDK.values] = (char) (aFj1qSDK.AFInAppEventType - b);
                    cArr4[aFj1qSDK.values + 1] = (char) (aFj1qSDK.AFKeystoreWrapper - b);
                } else {
                    aFj1qSDK.valueOf = aFj1qSDK.AFInAppEventType / c;
                    aFj1qSDK.unregisterClient = aFj1qSDK.AFInAppEventType % c;
                    aFj1qSDK.AFInAppEventParameterName = aFj1qSDK.AFKeystoreWrapper / c;
                    aFj1qSDK.e = aFj1qSDK.AFKeystoreWrapper % c;
                    if (aFj1qSDK.unregisterClient == aFj1qSDK.e) {
                        aFj1qSDK.valueOf = ((aFj1qSDK.valueOf + c) - 1) % c;
                        aFj1qSDK.AFInAppEventParameterName = ((aFj1qSDK.AFInAppEventParameterName + c) - 1) % c;
                        int i4 = aFj1qSDK.valueOf;
                        int i5 = aFj1qSDK.unregisterClient;
                        int i6 = aFj1qSDK.AFInAppEventParameterName;
                        int i7 = aFj1qSDK.e;
                        cArr4[aFj1qSDK.values] = cArr2[(i4 * c) + i5];
                        cArr4[aFj1qSDK.values + 1] = cArr2[(i6 * c) + i7];
                    } else if (aFj1qSDK.valueOf == aFj1qSDK.AFInAppEventParameterName) {
                        $10 = ($11 + 65) % 128;
                        aFj1qSDK.unregisterClient = ((aFj1qSDK.unregisterClient + c) - 1) % c;
                        aFj1qSDK.e = ((aFj1qSDK.e + c) - 1) % c;
                        int i8 = aFj1qSDK.valueOf;
                        int i9 = aFj1qSDK.unregisterClient;
                        int i10 = aFj1qSDK.AFInAppEventParameterName;
                        int i11 = aFj1qSDK.e;
                        cArr4[aFj1qSDK.values] = cArr2[(i8 * c) + i9];
                        cArr4[aFj1qSDK.values + 1] = cArr2[(i10 * c) + i11];
                        $10 = ($11 + 101) % 128;
                    } else {
                        int i12 = aFj1qSDK.valueOf;
                        int i13 = aFj1qSDK.e;
                        int i14 = aFj1qSDK.AFInAppEventParameterName;
                        int i15 = aFj1qSDK.unregisterClient;
                        cArr4[aFj1qSDK.values] = cArr2[(i12 * c) + i13];
                        cArr4[aFj1qSDK.values + 1] = cArr2[(i14 * c) + i15];
                    }
                }
                aFj1qSDK.values += 2;
            }
        }
        for (int i16 = 0; i16 < i; i16++) {
            cArr4[i16] = (char) (cArr4[i16] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    static void AFKeystoreWrapper() {
        AFLogger = new char[]{8064, 10873, 10869, 10879, 10824, 10857, 10866, 10806, 10877, 10863, 10874, 10842, 10876, 10862, 10878, 8067};
        registerClient = (char) 8069;
    }
}
