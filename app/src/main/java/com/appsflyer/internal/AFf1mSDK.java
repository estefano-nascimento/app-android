package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.dynatrace.android.agent.Global;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1mSDK extends AFf1rSDK<String> {
    private final AFg1cSDK e;

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final boolean unregisterClient() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AFe1xSDK<String> values(String str) {
        String strEncodeToString = Base64.encodeToString(this.e.values(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(strEncodeToString)));
        ((AFf1rSDK) this).registerClient.AFInAppEventParameterName(this.e.registerClient, strEncodeToString);
        return this.AFLogger.AFInAppEventParameterName(this.e);
    }

    public AFf1mSDK(AFg1cSDK aFg1cSDK, AFd1mSDK aFd1mSDK) {
        AFe1eSDK aFe1eSDK;
        if (aFg1cSDK.afInfoLog != null) {
            aFe1eSDK = aFg1cSDK.afInfoLog;
        } else {
            aFe1eSDK = AFe1eSDK.CACHED_EVENT;
        }
        AFe1eSDK aFe1eSDK2 = aFe1eSDK;
        AFe1eSDK[] aFe1eSDKArr = {AFe1eSDK.RC_CDN};
        StringBuilder sb = new StringBuilder();
        sb.append(aFg1cSDK.AFInAppEventParameterName);
        sb.append(Global.HYPHEN);
        sb.append(AFKeystoreWrapper(aFg1cSDK));
        super(aFe1eSDK2, aFe1eSDKArr, aFd1mSDK, sb.toString(), aFg1cSDK.AFInAppEventParameterName);
        this.e = aFg1cSDK;
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        AFe1eSDK aFe1eSDK;
        AFg1cSDK aFg1cSDK = this.e;
        if (aFg1cSDK.afInfoLog != null) {
            aFe1eSDK = aFg1cSDK.afInfoLog;
        } else {
            aFe1eSDK = AFe1eSDK.CACHED_EVENT;
        }
        return (aFe1eSDK == AFe1eSDK.ARS_VALIDATE && ((AFf1rSDK) this).d != null && ((AFf1rSDK) this).d.getStatusCode() == 424) || super.AFKeystoreWrapper();
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AppsFlyerRequestListener registerClient() {
        return this.e.valueOf;
    }

    private static String AFKeystoreWrapper(AFg1cSDK aFg1cSDK) {
        try {
            return new URL(aFg1cSDK.registerClient).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }
}
