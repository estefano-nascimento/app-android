package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFc1sSDK {
    static JSONObject valueOf(String str) {
        JSONObject jSONObjectValueOf = AFa1oSDK.valueOf(str);
        if (jSONObjectValueOf != null) {
            try {
                if (jSONObjectValueOf.has("ol_id")) {
                    String strOptString = jSONObjectValueOf.optString("ol_scheme", null);
                    String strOptString2 = jSONObjectValueOf.optString("ol_domain", null);
                    String strOptString3 = jSONObjectValueOf.optString("ol_ver", null);
                    if (strOptString != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_SCHEME, strOptString);
                    }
                    if (strOptString2 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_DOMAIN, strOptString2);
                    }
                    if (strOptString3 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_VERSION, strOptString3);
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder("Error in handleResponse: ");
                sb.append(th.getMessage());
                AFLogger.afErrorLogForExcManagerOnly(sb.toString(), th);
                AFb1tSDK.AFInAppEventType().values().afInfoLog().valueOf();
                AFb1tSDK.AFInAppEventType().values().afInfoLog().AFInAppEventParameterName();
            }
        }
        return jSONObjectValueOf;
    }
}
