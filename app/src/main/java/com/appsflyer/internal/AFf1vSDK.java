package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.google.common.net.HttpHeaders;

/* JADX INFO: loaded from: classes9.dex */
public final class AFf1vSDK extends AFf1rSDK<String> {
    private final String e;
    private final AFi1aSDK v;

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AppsFlyerRequestListener registerClient() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final boolean unregisterClient() {
        return false;
    }

    public AFf1vSDK(AFd1mSDK aFd1mSDK, String str, AFi1aSDK aFi1aSDK) {
        super(AFe1eSDK.IMPRESSIONS, new AFe1eSDK[]{AFe1eSDK.RC_CDN}, aFd1mSDK, str);
        this.e = str;
        this.v = aFi1aSDK;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AFe1xSDK<String> values(String str) {
        return this.AFLogger.AFInAppEventParameterName(this.e);
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        AFe1pSDK<Result> aFe1pSDK = ((AFf1rSDK) this).d;
        if (aFe1pSDK != 0) {
            int statusCode = aFe1pSDK.getStatusCode();
            if (statusCode == 200) {
                StringBuilder sb = new StringBuilder("Cross promotion impressions success: ");
                sb.append(this.e);
                AFLogger.afInfoLog(sb.toString(), false);
                return;
            }
            if (statusCode == 301 || statusCode == 302) {
                StringBuilder sb2 = new StringBuilder("Cross promotion redirection success: ");
                sb2.append(this.e);
                AFLogger.afInfoLog(sb2.toString(), false);
                String strValueOf = aFe1pSDK.valueOf(HttpHeaders.LOCATION);
                AFi1aSDK aFi1aSDK = this.v;
                if (aFi1aSDK == null || strValueOf == null) {
                    return;
                }
                aFi1aSDK.AFInAppEventParameterName = strValueOf;
                AFi1aSDK aFi1aSDK2 = this.v;
                Context context = aFi1aSDK2.valueOf.get();
                if (context != null) {
                    try {
                        if (aFi1aSDK2.AFInAppEventParameterName != null) {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aFi1aSDK2.AFInAppEventParameterName)).setFlags(268435456));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e)), e);
                        return;
                    }
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder("call to ");
            sb3.append(this.e);
            sb3.append(" failed: ");
            sb3.append(statusCode);
            AFLogger.afInfoLog(sb3.toString());
        }
    }
}
