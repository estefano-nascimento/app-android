package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AFf1nSDK extends AFf1rSDK<String> {
    private static final AFe1eSDK[] afVerboseLog = {AFe1eSDK.DLSDK, AFe1eSDK.ONELINK, AFe1eSDK.REGISTER};
    private final AFd1pSDK afInfoLog;
    private final AFd1nSDK afWarnLog;
    public final AFa1rSDK e;
    protected final AFg1sSDK force;
    private final AFf1eSDK i;
    private final AFe1gSDK v;
    protected final AFd1xSDK w;

    @Override // com.appsflyer.internal.AFf1rSDK
    protected boolean unregisterClient() {
        return true;
    }

    public AFf1nSDK(AFa1rSDK aFa1rSDK, AFd1mSDK aFd1mSDK) {
        this(aFa1rSDK, aFd1mSDK, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1nSDK(AFa1rSDK aFa1rSDK, AFd1mSDK aFd1mSDK, String str) {
        super(aFa1rSDK.valueOf(), new AFe1eSDK[]{AFe1eSDK.RC_CDN}, aFd1mSDK, str);
        this.e = aFa1rSDK;
        this.v = aFd1mSDK.afErrorLog();
        this.w = aFd1mSDK.valueOf();
        this.i = aFd1mSDK.registerClient();
        this.afWarnLog = aFd1mSDK.v();
        this.afInfoLog = aFd1mSDK.values();
        this.force = aFd1mSDK.unregisterClient();
        for (AFe1eSDK aFe1eSDK : afVerboseLog) {
            if (this.AFInAppEventType == aFe1eSDK) {
                return;
            }
        }
        int i = this.e.AFLogger;
        AFe1eSDK aFe1eSDK2 = this.AFInAppEventType;
        if (i <= 0) {
            if (aFe1eSDK2 != AFe1eSDK.CONVERSION) {
                this.AFInAppEventParameterName.add(AFe1eSDK.CONVERSION);
                return;
            }
            return;
        }
        this.valueOf.add(AFe1eSDK.CONVERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    @Override // com.appsflyer.internal.AFf1rSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final com.appsflyer.internal.AFe1xSDK<java.lang.String> values(java.lang.String r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1nSDK.values(java.lang.String):com.appsflyer.internal.AFe1xSDK");
    }

    protected void AFInAppEventParameterName(AFa1rSDK aFa1rSDK) {
        this.force.valueOf(aFa1rSDK.AFKeystoreWrapper());
    }

    protected void values(AFa1rSDK aFa1rSDK) {
        this.force.AFInAppEventParameterName(aFa1rSDK);
    }

    private static Map<String, Object> AFInAppEventType(AFa1rSDK aFa1rSDK) {
        Map<String, Object> map = (Map) aFa1rSDK.AFKeystoreWrapper().get("meta");
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        aFa1rSDK.AFKeystoreWrapper().put("meta", map2);
        return map2;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AppsFlyerRequestListener registerClient() {
        return this.e.valueOf;
    }

    protected void AFKeystoreWrapper(AFa1rSDK aFa1rSDK) throws Throwable {
        AFe1kSDK aFe1kSDK;
        boolean z = true;
        try {
            AFInAppEventParameterName(aFa1rSDK);
            values(aFa1rSDK);
        } catch (Throwable th) {
            AFLogger.afErrorLog("Error while collecting payload params", th, true, false);
        }
        if (aFa1rSDK.e()) {
            aFa1rSDK.values(new AFd1rSDK(aFa1rSDK.AFKeystoreWrapper(), ((AFf1rSDK) this).unregisterClient.AFKeystoreWrapper.AFKeystoreWrapper));
            aFa1rSDK.values((Map<String, ?>) ((AFf1rSDK) this).unregisterClient.AFInAppEventType(aFa1rSDK.AFKeystoreWrapper()));
            if (this.afInfoLog.AFKeystoreWrapper("com.appsflyer.security.enable")) {
                AFg1xSDK aFg1xSDK = ((AFf1rSDK) this).unregisterClient;
                try {
                    new AFb1sSDK(aFa1rSDK).afInfoLog();
                } catch (Exception e) {
                    AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e);
                }
            }
        }
        if (aFa1rSDK.d()) {
            aFa1rSDK.values((Map<String, ?>) ((AFf1rSDK) this).unregisterClient.values());
        }
        Set<AFe1eSDK> set = this.AFInAppEventParameterName;
        if (!set.contains(AFe1eSDK.LAUNCH) && !set.contains(AFe1eSDK.CONVERSION)) {
            z = false;
        }
        if (d() && z) {
            aFa1rSDK.AFInAppEventParameterName(this.w.AFKeystoreWrapper("appsFlyerCount", 0));
        }
        if (aFa1rSDK.unregisterClient()) {
            Map<String, Object> mapAFInAppEventType = AFInAppEventType(aFa1rSDK);
            AFe1gSDK aFe1gSDK = this.v;
            String strAFKeystoreWrapper = aFe1gSDK.AFKeystoreWrapper();
            String strAFInAppEventParameterName = aFe1gSDK.AFInAppEventParameterName();
            if (AFe1gSDK.AFInAppEventType()) {
                aFe1kSDK = AFe1kSDK.DEFAULT;
            } else {
                aFe1kSDK = AFe1kSDK.API;
            }
            AFe1iSDK aFe1iSDK = new AFe1iSDK(strAFKeystoreWrapper, strAFInAppEventParameterName, aFe1kSDK);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", aFe1iSDK.valueOf);
            if (aFe1iSDK.values != AFe1kSDK.DEFAULT) {
                jSONObject.put("method", aFe1iSDK.values.AFInAppEventParameterName);
            }
            String str = aFe1iSDK.AFInAppEventParameterName;
            if (str != null && !StringsKt.isBlank(str)) {
                jSONObject.put("prefix", aFe1iSDK.AFInAppEventParameterName);
            }
            mapAFInAppEventType.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, jSONObject);
        }
        if (this.afInfoLog.AFKeystoreWrapper("AF_PREINSTALL_DISABLED")) {
            AFInAppEventType(aFa1rSDK).put("preinstall_disabled", Boolean.TRUE);
        }
    }
}
