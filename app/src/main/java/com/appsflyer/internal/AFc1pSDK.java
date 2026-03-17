package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1cSDK.AnonymousClass5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFc1pSDK {
    public Map<String, String> AFInAppEventType;
    public DeepLinkListener AFKeystoreWrapper;
    public String[] AFLogger;
    public long d;
    public final AFd1mSDK registerClient;
    public Intent valueOf;
    public String values;
    public List<List<String>> AFInAppEventParameterName = new ArrayList();
    public final List<String> e = new ArrayList();

    public AFc1pSDK(AFd1mSDK aFd1mSDK) {
        this.registerClient = aFd1mSDK;
    }

    public final void valueOf(AFc1kSDK aFc1kSDK, Intent intent, Context context) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) this.registerClient;
        if (context != null) {
            AFd1nSDK aFd1nSDK = aFd1kSDK.values;
            if (context != null) {
                aFd1nSDK.AFKeystoreWrapper = context.getApplicationContext();
            }
        }
        if (!valueOf(intent, context, aFc1kSDK) && this.AFKeystoreWrapper != null && this.registerClient.values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0) == 0 && !this.registerClient.valueOf().values("ddl_sent")) {
            AFc1oSDK aFc1oSDK = new AFc1oSDK(this.registerClient);
            AFe1cSDK aFe1cSDKI = this.registerClient.i();
            aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(new AFf1qSDK(aFc1oSDK)));
        }
        this.registerClient.valueOf().AFInAppEventParameterName("ddl_sent", true);
    }

    public final void values(Context context, AFc1kSDK aFc1kSDK, Uri uri) {
        AFf1pSDK aFf1pSDK = new AFf1pSDK(context, aFc1kSDK, uri, this.e);
        AFe1cSDK aFe1cSDKI = this.registerClient.i();
        aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(aFf1pSDK));
        this.valueOf = null;
    }

    private Uri valueOf(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e);
                return null;
            }
        }
        return null;
    }

    public final void AFKeystoreWrapper(String str, DeepLinkResult.Error error) {
        if (this.AFKeystoreWrapper != null) {
            AFLogger.INSTANCE.d(AFg1jSDK.DDL, "Error occurred: ".concat(String.valueOf(str)));
            AFInAppEventType(new DeepLinkResult(null, error));
        } else {
            AFInAppEventParameterName(str);
        }
    }

    public final void values(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.AFKeystoreWrapper != null) {
            try {
                try {
                    DeepLink deepLinkAFKeystoreWrapper = DeepLink.AFKeystoreWrapper(map);
                    deepLinkAFKeystoreWrapper.values.put("is_deferred", false);
                    deepLinkResult = new DeepLinkResult(deepLinkAFKeystoreWrapper, null);
                } catch (JSONException e) {
                    AFLogger.INSTANCE.e(AFg1jSDK.DDL, "Error occurred", e, true);
                    deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                }
                AFInAppEventType(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFInAppEventType(new DeepLinkResult(null, null));
                throw th;
            }
        }
        AFKeystoreWrapper(map);
    }

    public final void AFInAppEventType(DeepLinkResult deepLinkResult) {
        if (this.AFKeystoreWrapper != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1jSDK aFg1jSDK = AFg1jSDK.DDL;
            StringBuilder sb = new StringBuilder("Calling onDeepLinking with:\n");
            sb.append(deepLinkResult.toString());
            aFLogger.d(aFg1jSDK, sb.toString());
            try {
                this.AFKeystoreWrapper.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
                return;
            }
        }
        AFLogger.INSTANCE.d(AFg1jSDK.DDL, "skipping, no callback registered");
    }

    private static void AFKeystoreWrapper(Map<String, String> map) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1tSDK.AFInAppEventType().valueOf;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb.append(map.toString());
                AFLogger.afDebugLog(sb.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    private static void AFInAppEventParameterName(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1tSDK.AFInAppEventType().valueOf;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[LOOP:0: B:87:0x0047->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean valueOf(android.content.Intent r9, android.content.Context r10, com.appsflyer.internal.AFc1kSDK r11) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1pSDK.valueOf(android.content.Intent, android.content.Context, com.appsflyer.internal.AFc1kSDK):boolean");
    }
}
