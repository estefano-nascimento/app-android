package com.appsflyer.internal;

import android.content.pm.PackageItemInfo;
import android.content.res.Resources;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1pSDK {
    private static String AFKeystoreWrapper = "279";
    public final AFd1nSDK AFInAppEventParameterName;
    public final AFd1xSDK valueOf;
    private Bundle values = null;

    public AFd1pSDK(AFd1nSDK aFd1nSDK, AFd1xSDK aFd1xSDK) {
        this.AFInAppEventParameterName = aFd1nSDK;
        this.valueOf = aFd1xSDK;
    }

    public static String AFInAppEventType() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public final boolean AFKeystoreWrapper(String str) {
        String strAFInAppEventParameterName = AFInAppEventParameterName(str);
        if (strAFInAppEventParameterName != null) {
            return Boolean.parseBoolean(strAFInAppEventParameterName);
        }
        return false;
    }

    public static String valueOf() {
        StringBuilder sb = new StringBuilder("version: 6.12.6 (build ");
        sb.append(AFKeystoreWrapper);
        sb.append(")");
        return sb.toString();
    }

    public final String AFInAppEventParameterName() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = AFInAppEventParameterName("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    public final String AFInAppEventParameterName(String str) {
        Object obj;
        try {
            if (this.values == null) {
                this.values = ((PackageItemInfo) this.AFInAppEventParameterName.AFKeystoreWrapper.getPackageManager().getApplicationInfo(this.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.values;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Could not load manifest metadata!");
            sb.append(th.getMessage());
            AFLogger.afErrorLog(sb.toString(), th);
            return null;
        }
    }

    public final String valueOf(String str) {
        try {
            int identifier = this.AFInAppEventParameterName.AFKeystoreWrapper.getResources().getIdentifier(str, "string", this.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
            if (identifier != 0) {
                return this.AFInAppEventParameterName.AFKeystoreWrapper.getString(identifier);
            }
            return null;
        } catch (Resources.NotFoundException e) {
            StringBuilder sb = new StringBuilder("Could not load string resource!");
            sb.append(e.getMessage());
            AFLogger.afErrorLog(sb.toString(), e);
            return null;
        }
    }
}
