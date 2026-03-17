package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFi1pSDK;
import com.google.firebase.messaging.Constants;
import com.google.zxing.client.android.Intents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1iSDK extends AFf1nSDK {
    private final AFc1qSDK afDebugLog;
    private final AFf1eSDK afErrorLog;
    private final AFd1xSDK afInfoLog;
    private final AppsFlyerProperties afRDLog;
    private final AFg1gSDK afVerboseLog;
    private final AFi1rSDK i;
    public Map<String, Object> v;

    public AFf1iSDK(AFa1rSDK aFa1rSDK, AFd1mSDK aFd1mSDK) {
        super(aFa1rSDK, aFd1mSDK);
        this.i = aFd1mSDK.w();
        this.afInfoLog = aFd1mSDK.valueOf();
        this.afVerboseLog = aFd1mSDK.d();
        this.afErrorLog = aFd1mSDK.registerClient();
        this.afRDLog = AppsFlyerProperties.getInstance();
        this.afDebugLog = aFd1mSDK.init();
        this.valueOf.add(AFe1eSDK.RESOLVE_ESP);
        this.valueOf.add(AFe1eSDK.DLSDK);
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        AFg1gSDK aFg1gSDK = this.afVerboseLog;
        int i = ((AFf1nSDK) this).e.AFLogger;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 1) {
            if (aFg1gSDK.d != 0) {
                aFg1gSDK.AFKeystoreWrapper.put("net", Long.valueOf(jCurrentTimeMillis - aFg1gSDK.d));
                aFg1gSDK.valueOf.valueOf("first_launch", new JSONObject(aFg1gSDK.AFKeystoreWrapper).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: launch start ts is missing");
        }
    }

    @Override // com.appsflyer.internal.AFf1nSDK
    protected final void AFKeystoreWrapper(AFa1rSDK aFa1rSDK) throws Throwable {
        super.AFKeystoreWrapper(aFa1rSDK);
        int i = aFa1rSDK.AFLogger;
        this.afVerboseLog.AFKeystoreWrapper(i);
        Map map = (Map) aFa1rSDK.AFKeystoreWrapper().get("meta");
        if (map == null) {
            map = new HashMap();
            aFa1rSDK.AFKeystoreWrapper().put("meta", map);
        }
        if (!aFa1rSDK.AFKeystoreWrapper().containsKey("af_deeplink")) {
            aFa1rSDK.values(this.afDebugLog.AFInAppEventParameterName());
        }
        AFh1jSDK aFh1jSDKAFKeystoreWrapper = this.afErrorLog.AFKeystoreWrapper();
        if (aFh1jSDKAFKeystoreWrapper != null) {
            HashMap map2 = new HashMap();
            map2.put("cdn_token", aFh1jSDKAFKeystoreWrapper.AFKeystoreWrapper);
            if (aFh1jSDKAFKeystoreWrapper.AFInAppEventType != null) {
                map2.put("c_ver", aFh1jSDKAFKeystoreWrapper.AFInAppEventType);
            }
            if (aFh1jSDKAFKeystoreWrapper.AFInAppEventParameterName > 0) {
                map2.put("latency", Long.valueOf(aFh1jSDKAFKeystoreWrapper.AFInAppEventParameterName));
            }
            if (aFh1jSDKAFKeystoreWrapper.valueOf > 0) {
                map2.put("delay", Long.valueOf(aFh1jSDKAFKeystoreWrapper.valueOf));
            }
            if (aFh1jSDKAFKeystoreWrapper.values > 0) {
                map2.put("res_code", Integer.valueOf(aFh1jSDKAFKeystoreWrapper.values));
            }
            if (aFh1jSDKAFKeystoreWrapper.registerClient != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(aFh1jSDKAFKeystoreWrapper.registerClient.getClass().getSimpleName());
                sb.append(": ");
                sb.append(aFh1jSDKAFKeystoreWrapper.registerClient.getMessage());
                map2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb.toString());
            }
            if (aFh1jSDKAFKeystoreWrapper.e != null) {
                map2.put("sig", aFh1jSDKAFKeystoreWrapper.e.toString());
            }
            if (aFh1jSDKAFKeystoreWrapper.AFLogger != null) {
                map2.put("cdn_cache_status", aFh1jSDKAFKeystoreWrapper.AFLogger);
            }
            map.put("rc", map2);
        }
        if (i == 1) {
            if (this.afRDLog.getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
                aFa1rSDK.AFKeystoreWrapper().put("wait_cid", Boolean.toString(true));
            }
            HashMap map3 = new HashMap(this.afVerboseLog.values);
            this.afVerboseLog.valueOf.AFKeystoreWrapper("ddl");
            if (!map3.isEmpty()) {
                map.put("ddl", map3);
            }
            HashMap map4 = new HashMap(this.afVerboseLog.AFKeystoreWrapper);
            if (!map4.isEmpty()) {
                map.put("first_launch", map4);
            }
        } else if (i == 2) {
            HashMap map5 = new HashMap(this.afVerboseLog.AFKeystoreWrapper);
            if (!map5.isEmpty()) {
                map.put("first_launch", map5);
            }
            this.afVerboseLog.valueOf.AFKeystoreWrapper("first_launch");
        }
        if (map.isEmpty()) {
            aFa1rSDK.AFKeystoreWrapper().remove("meta");
        }
        if (i <= 2) {
            ArrayList arrayList = new ArrayList();
            for (AFi1pSDK aFi1pSDK : this.i.AFKeystoreWrapper()) {
                boolean z = aFi1pSDK instanceof AFi1xSDK;
                int i2 = AnonymousClass2.AFInAppEventParameterName[aFi1pSDK.registerClient.ordinal()];
                if (i2 == 1) {
                    if (z) {
                        aFa1rSDK.valueOf("rfr", ((AFi1xSDK) aFi1pSDK).AFKeystoreWrapper);
                        this.afInfoLog.AFInAppEventParameterName(AppsFlyerProperties.NEW_REFERRER_SENT, true);
                    }
                    arrayList.add(aFi1pSDK.values);
                } else if (i2 == 2 && i == 2 && !z) {
                    HashMap map6 = new HashMap();
                    map6.put("source", aFi1pSDK.AFInAppEventType);
                    map6.put("response", Intents.Scan.TIMEOUT);
                    map6.put("type", aFi1pSDK.unregisterClient);
                    arrayList.add(map6);
                }
            }
            if (!arrayList.isEmpty()) {
                aFa1rSDK.valueOf("referrers", arrayList);
            }
            Object obj = this.v;
            if (obj != null) {
                aFa1rSDK.valueOf("fb_ddl", obj);
            }
        }
        this.force.values(aFa1rSDK);
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1iSDK$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFInAppEventParameterName;

        static {
            int[] iArr = new int[AFi1pSDK.AFa1tSDK.values().length];
            AFInAppEventParameterName = iArr;
            try {
                iArr[AFi1pSDK.AFa1tSDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFInAppEventParameterName[AFi1pSDK.AFa1tSDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
