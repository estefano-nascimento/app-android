package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1hSDK extends AFf1nSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char afDebugLog = 18239;
    private static char afErrorLog = 62691;
    private static int afErrorLogForExcManagerOnly = 1;
    private static int afLogForce = 0;
    private static char afRDLog = 54648;
    private static char afWarnLog = 47612;
    private final AFd1nSDK afInfoLog;
    private final AFg1sSDK afVerboseLog;
    private final AFd1pSDK i;
    private final String v;

    public AFf1hSDK(String str, AFd1mSDK aFd1mSDK) {
        super(new AFg1uSDK(aFd1mSDK.v().AFKeystoreWrapper), aFd1mSDK, str);
        this.i = aFd1mSDK.values();
        this.afInfoLog = aFd1mSDK.v();
        this.v = str;
        this.afVerboseLog = aFd1mSDK.unregisterClient();
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType() {
        int i = afLogForce + 51;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 != 0) {
            super.AFInAppEventType();
            ResponseNetwork responseNetwork = ((AFf1rSDK) this).d;
            if (responseNetwork == null || !responseNetwork.isSuccessful()) {
                return;
            }
            w();
            afErrorLogForExcManagerOnly = (afLogForce + 75) % 128;
            return;
        }
        super.AFInAppEventType();
        ResponseNetwork responseNetwork2 = ((AFf1rSDK) this).d;
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1nSDK
    protected final void AFKeystoreWrapper(AFa1rSDK aFa1rSDK) throws Throwable {
        int i = afLogForce + 11;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 != 0) {
            super.AFKeystoreWrapper(aFa1rSDK);
            Context context = this.afInfoLog.AFKeystoreWrapper;
            AFb1tSDK aFb1tSDKAFInAppEventType = AFb1tSDK.AFInAppEventType();
            if (context == null) {
                throw new IllegalStateException("Context is not provided, can't send register request");
            }
            if (aFb1tSDKAFInAppEventType.AFInAppEventParameterName()) {
                AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
                throw new IllegalStateException("CustomerUserId not set, register is not sent");
            }
            PackageManager packageManager = context.getPackageManager();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                aFa1rSDK.valueOf("app_version_code", Integer.toString(packageInfo.versionCode));
                aFa1rSDK.valueOf("app_version_name", packageInfo.versionName);
                aFa1rSDK.valueOf("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
                aFa1rSDK.valueOf("installDate", AFb1tSDK.valueOf(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while collecting application version info.", th);
            }
            this.afVerboseLog.AFKeystoreWrapper(aFa1rSDK.AFKeystoreWrapper());
            aFa1rSDK.AFKeystoreWrapper().remove("ivc");
            String strAFKeystoreWrapper = AFb1tSDK.AFKeystoreWrapper();
            if (strAFKeystoreWrapper != null) {
                aFa1rSDK.valueOf("appUserId", strAFKeystoreWrapper);
                afLogForce = (afErrorLogForExcManagerOnly + 113) % 128;
            }
            try {
                aFa1rSDK.valueOf("model", Build.MODEL);
                Object[] objArr = new Object[1];
                a("貁凧컳怂狉䣆", 5 - TextUtils.indexOf("", ""), objArr);
                aFa1rSDK.valueOf(((String) objArr[0]).intern(), Build.BRAND);
                afErrorLogForExcManagerOnly = (afLogForce + 79) % 128;
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
            }
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
                aFa1rSDK.valueOf(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            }
            AFa1bSDK aFa1bSDKAFInAppEventType = AFb1qSDK.AFInAppEventType(context.getContentResolver());
            if (aFa1bSDKAFInAppEventType != null) {
                aFa1rSDK.valueOf("amazon_aid", aFa1bSDKAFInAppEventType.valueOf);
                aFa1rSDK.valueOf("amazon_aid_limit", String.valueOf(aFa1bSDKAFInAppEventType.AFInAppEventType));
            }
            String string = AppsFlyerProperties.getInstance().getString("advertiserId");
            if (string != null) {
                aFa1rSDK.valueOf("advertiserId", string);
            }
            aFa1rSDK.valueOf("devkey", ((AFf1rSDK) this).unregisterClient.unregisterClient);
            aFa1rSDK.valueOf("uid", AFb1iSDK.AFKeystoreWrapper(this.afInfoLog, this.w));
            aFa1rSDK.valueOf("af_gcm_token", this.v);
            aFa1rSDK.valueOf("launch_counter", Integer.toString(this.w.AFKeystoreWrapper("appsFlyerCount", 0)));
            aFa1rSDK.valueOf("sdk", Integer.toString(Build.VERSION.SDK_INT));
            String strAFInAppEventParameterName = this.i.AFInAppEventParameterName();
            if (strAFInAppEventParameterName != null) {
                aFa1rSDK.valueOf(AppsFlyerProperties.CHANNEL, strAFInAppEventParameterName);
                return;
            }
            return;
        }
        super.AFKeystoreWrapper(aFa1rSDK);
        Context context2 = this.afInfoLog.AFKeystoreWrapper;
        AFb1tSDK.AFInAppEventType();
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1nSDK, com.appsflyer.internal.AFf1rSDK
    protected final boolean unregisterClient() {
        int i = afLogForce;
        afErrorLogForExcManagerOnly = (i + 31) % 128;
        int i2 = i + 119;
        afErrorLogForExcManagerOnly = i2 % 128;
        if (i2 % 2 != 0) {
            return false;
        }
        throw null;
    }

    private void w() {
        AFd1xSDK aFd1xSDK;
        boolean z;
        int i = afErrorLogForExcManagerOnly + 85;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            aFd1xSDK = this.w;
            z = false;
        } else {
            aFd1xSDK = this.w;
            z = true;
        }
        aFd1xSDK.AFInAppEventParameterName("sentRegisterRequestToAF", z);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
    }

    private static void a(String str, int i, Object[] objArr) {
        char[] charArray = str != null ? str.toCharArray() : str;
        AFj1uSDK aFj1uSDK = new AFj1uSDK();
        char[] cArr = new char[charArray.length];
        aFj1uSDK.values = 0;
        char[] cArr2 = new char[2];
        while (aFj1uSDK.values < charArray.length) {
            cArr2[0] = charArray[aFj1uSDK.values];
            cArr2[1] = charArray[aFj1uSDK.values + 1];
            int i2 = 58224;
            int i3 = 0;
            while (i3 < 16) {
                int i4 = $10;
                $11 = (i4 + 121) % 128;
                char c = cArr2[1];
                char c2 = cArr2[0];
                char c3 = (char) (c - (((c2 + i2) ^ ((c2 << 4) + ((char) (((long) afErrorLog) ^ (-7551638670892174108L))))) ^ ((c2 >>> 5) + ((char) (((long) afWarnLog) ^ (-7551638670892174108L))))));
                cArr2[1] = c3;
                cArr2[0] = (char) (c2 - ((((c3 << 4) + ((char) (((long) afDebugLog) ^ (-7551638670892174108L)))) ^ (c3 + i2)) ^ ((c3 >>> 5) + ((char) (((long) afRDLog) ^ (-7551638670892174108L))))));
                i2 -= 40503;
                i3++;
                $11 = (i4 + 27) % 128;
            }
            cArr[aFj1uSDK.values] = cArr2[0];
            cArr[aFj1uSDK.values + 1] = cArr2[1];
            aFj1uSDK.values += 2;
            $11 = ($10 + 49) % 128;
        }
        objArr[0] = new String(cArr, 0, i);
    }

    @Override // com.appsflyer.internal.AFf1nSDK
    protected final void values(AFa1rSDK aFa1rSDK) {
        int i = afErrorLogForExcManagerOnly + 81;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1nSDK
    protected final void AFInAppEventParameterName(AFa1rSDK aFa1rSDK) {
        afLogForce = (afErrorLogForExcManagerOnly + 107) % 128;
    }
}
