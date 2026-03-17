package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class AFg1rSDK extends AFe1dSDK<Void> {
    private final Throwable d;
    private final AFe1pSDK<String> registerClient;
    private final AFd1xSDK unregisterClient;

    @Override // com.appsflyer.internal.AFe1dSDK
    public final long AFInAppEventParameterName() {
        return 1000L;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    public AFg1rSDK(AFf1iSDK aFf1iSDK, AFd1xSDK aFd1xSDK) {
        super(AFe1eSDK.GCDSDK, new AFe1eSDK[]{AFe1eSDK.RC_CDN}, "GCD-CHECK");
        this.d = aFf1iSDK.AFLogger();
        this.registerClient = ((AFf1rSDK) aFf1iSDK).d;
        this.unregisterClient = aFd1xSDK;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFe1bSDK values() throws Exception {
        AFLogger.afDebugLog("[GCD-A01] Loading conversion data. Counter: ".concat(String.valueOf(this.unregisterClient.AFKeystoreWrapper("appsFlyerCount", 0))));
        long jAFInAppEventType = this.unregisterClient.AFInAppEventType("appsflyerConversionDataCacheExpiration", 0L);
        if (jAFInAppEventType != 0 && System.currentTimeMillis() - jAFInAppEventType > 5184000000L) {
            AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
            this.unregisterClient.AFInAppEventParameterName("sixtyDayConversionData", true);
            this.unregisterClient.valueOf("attributionId", null);
            this.unregisterClient.AFInAppEventParameterName("appsflyerConversionDataCacheExpiration", 0L);
        }
        Map<String, Object> mapUnregisterClient = unregisterClient();
        if (mapUnregisterClient != null) {
            try {
                if (!mapUnregisterClient.containsKey("is_first_launch")) {
                    mapUnregisterClient.put("is_first_launch", Boolean.FALSE);
                }
                AFg1vSDK.AFInAppEventParameterName(mapUnregisterClient);
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("[GCD] Error executing conversion data callback: ");
                sb.append(e.getLocalizedMessage());
                AFLogger.afErrorLog(sb.toString(), e);
            }
            return AFe1bSDK.SUCCESS;
        }
        try {
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder("[GCD] Error executing conversion data callback: ");
            sb2.append(e2.getLocalizedMessage());
            AFLogger.afErrorLog(sb2.toString(), e2);
        }
        if (this.d != null) {
            StringBuilder sb3 = new StringBuilder("Launch exception: ");
            sb3.append(this.d.getMessage());
            AFg1vSDK.AFInAppEventParameterName(sb3.toString());
            return AFe1bSDK.SUCCESS;
        }
        AFe1pSDK<String> aFe1pSDK = this.registerClient;
        if (aFe1pSDK != null && !aFe1pSDK.isSuccessful()) {
            StringBuilder sb4 = new StringBuilder("Launch status code: ");
            sb4.append(this.registerClient.getStatusCode());
            AFg1vSDK.AFInAppEventParameterName(sb4.toString());
            return AFe1bSDK.SUCCESS;
        }
        return AFe1bSDK.FAILURE;
    }

    private Map<String, Object> unregisterClient() {
        String strAFInAppEventType = this.unregisterClient.AFInAppEventType("attributionId", (String) null);
        if (strAFInAppEventType == null) {
            return null;
        }
        try {
            new AFe1qSDK();
            return AFe1qSDK.AFInAppEventParameterName(strAFInAppEventType);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("[GCD] Failed to parse GCD response: ");
            sb.append(e.getMessage());
            AFLogger.afErrorLog(sb.toString(), e);
            return null;
        }
    }
}
