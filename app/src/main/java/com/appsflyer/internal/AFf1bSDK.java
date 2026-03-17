package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.appsflyer.internal.AFe1cSDK.AnonymousClass5;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1bSDK {
    public static String AFInAppEventParameterName;
    public final AFd1xSDK AFKeystoreWrapper;

    static {
        StringBuilder sb = new StringBuilder("https://%sregister.%s/api/v");
        sb.append(AFb1tSDK.values);
        AFInAppEventParameterName = sb.toString();
    }

    public AFf1bSDK(Context context) {
        this.AFKeystoreWrapper = AFb1tSDK.AFInAppEventType().values(context);
    }

    public static boolean values(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            return false;
        }
        try {
            Class.forName("com.google.firebase.messaging.FirebaseMessagingService");
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1jSDK.UNINSTALL, "An error occurred while trying to verify manifest declarations: ", th);
        }
        return AFb1rSDK.values(context, new Intent("com.google.firebase.MESSAGING_EVENT", null, context, FirebaseMessagingServiceListener.class));
    }

    public static boolean values(AFd1xSDK aFd1xSDK) {
        return aFd1xSDK.values("sentRegisterRequestToAF");
    }

    public static void AFInAppEventParameterName(String str) {
        AFd1mSDK aFd1mSDKValues = AFb1tSDK.AFInAppEventType().values();
        AFf1hSDK aFf1hSDK = new AFf1hSDK(str, aFd1mSDKValues);
        AFe1cSDK aFe1cSDKI = aFd1mSDKValues.i();
        aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(aFf1hSDK));
    }

    public final AFg1ySDK valueOf() {
        String string;
        String string2;
        String strAFInAppEventType = this.AFKeystoreWrapper.AFInAppEventType("afUninstallToken", (String) null);
        long jAFInAppEventType = this.AFKeystoreWrapper.AFInAppEventType("afUninstallToken_received_time", 0L);
        boolean zValues = this.AFKeystoreWrapper.values("afUninstallToken_queued");
        this.AFKeystoreWrapper.AFInAppEventParameterName("afUninstallToken_queued", false);
        if (strAFInAppEventType == null && (string2 = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            strAFInAppEventType = string2.split(",")[r0.length - 1];
        }
        if (jAFInAppEventType == 0 && (string = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length >= 2) {
                try {
                    jAFInAppEventType = Long.parseLong(strArrSplit[strArrSplit.length - 2]);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (strAFInAppEventType != null) {
            return new AFg1ySDK(strAFInAppEventType, jAFInAppEventType, zValues);
        }
        return null;
    }
}
