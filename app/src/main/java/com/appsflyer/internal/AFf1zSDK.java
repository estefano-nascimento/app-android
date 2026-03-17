package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AFf1zSDK extends AFf1rSDK<String> {
    private final Map<String, Object> afInfoLog;
    private final String afRDLog;
    private final AFd1pSDK e;
    private final AFd1xSDK force;
    private final String i;
    private final AFg1sSDK v;
    private final PurchaseHandler.PurchaseValidationCallback w;

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AppsFlyerRequestListener registerClient() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final boolean unregisterClient() {
        return true;
    }

    public AFf1zSDK(AFe1eSDK aFe1eSDK, AFe1eSDK[] aFe1eSDKArr, AFd1mSDK aFd1mSDK, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        super(aFe1eSDK, aFe1eSDKArr, aFd1mSDK, null);
        AFd1pSDK aFd1pSDKValues = aFd1mSDK.values();
        this.e = aFd1pSDKValues;
        AFd1xSDK aFd1xSDKValueOf = aFd1mSDK.valueOf();
        this.force = aFd1xSDKValueOf;
        AFg1sSDK aFg1sSDKUnregisterClient = aFd1mSDK.unregisterClient();
        this.v = aFg1sSDKUnregisterClient;
        String str = map.containsKey("billing_library_version") ? (String) map.remove("billing_library_version") : null;
        this.i = str;
        String str2 = map.containsKey("connector_version") ? (String) map.remove("connector_version") : null;
        this.afRDLog = str2;
        HashMap map2 = new HashMap(new HashMap(map));
        map2.put("app_id", aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
        map2.put("event_timestamp", Long.valueOf(aFg1sSDKUnregisterClient.AFKeystoreWrapper()));
        String strAFInAppEventType = AFd1pSDK.AFInAppEventType();
        if (strAFInAppEventType != null) {
            map2.put("cuid", strAFInAppEventType);
        }
        map2.put("app_version_name", AFb1rSDK.AFInAppEventType(aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper, aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName()));
        HashMap map3 = new HashMap();
        AFa1bSDK aFa1bSDKValues = AFb1qSDK.values(aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper, new HashMap());
        String str3 = aFa1bSDKValues != null ? aFa1bSDKValues.valueOf : null;
        if (!AFc1vSDK.AFKeystoreWrapper(str3)) {
            map3.put("advertising_id", str3);
        }
        AFa1bSDK aFa1bSDKAFInAppEventType = AFb1qSDK.AFInAppEventType(aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper.getContentResolver());
        String str4 = aFa1bSDKAFInAppEventType != null ? aFa1bSDKAFInAppEventType.valueOf : null;
        if (!AFc1vSDK.AFKeystoreWrapper(str4)) {
            map3.put("oaid", str4);
        }
        AFa1bSDK aFa1bSDKAFInAppEventType2 = AFb1qSDK.AFInAppEventType(aFd1pSDKValues.AFInAppEventParameterName.AFKeystoreWrapper.getContentResolver());
        String str5 = aFa1bSDKAFInAppEventType2 != null ? aFa1bSDKAFInAppEventType2.valueOf : null;
        if (!AFc1vSDK.AFKeystoreWrapper(str5)) {
            map3.put("amazon_aid", str5);
        }
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            String strValues = ((AFf1rSDK) this).unregisterClient.values(aFd1xSDKValueOf);
            if (!AFc1vSDK.AFKeystoreWrapper(strValues)) {
                map3.put("imei", strValues);
            }
        }
        map3.put("appsflyer_id", AFb1iSDK.AFKeystoreWrapper(aFd1pSDKValues.AFInAppEventParameterName, aFd1pSDKValues.valueOf));
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        map3.put("os_version", sb.toString());
        map3.put("sdk_version", "6.12.6");
        if (!AFc1vSDK.AFKeystoreWrapper(str2)) {
            map3.put("sdk_connector_version", str2);
        }
        map2.put("device_data", map3);
        if (!AFc1vSDK.AFKeystoreWrapper(str)) {
            map2.put("billing_lib_version", str);
        }
        this.afInfoLog = map2;
        this.w = purchaseValidationCallback;
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType() {
        PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback;
        PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback2;
        super.AFInAppEventType();
        Throwable thAFLogger = AFLogger();
        if (thAFLogger != null && (purchaseValidationCallback2 = this.w) != null) {
            purchaseValidationCallback2.onFailure(thAFLogger);
        }
        ResponseNetwork<String> responseNetwork = ((AFf1rSDK) this).d;
        if (responseNetwork == null || (purchaseValidationCallback = this.w) == null) {
            return;
        }
        purchaseValidationCallback.onResponse(responseNetwork);
    }

    protected final void AFInAppEventType(String str) {
        String string = new JSONObject(this.afInfoLog).toString();
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(": preparing data: ");
        sb.append(string);
        AFb1hSDK.AFInAppEventType(sb.toString());
        ((AFf1rSDK) this).registerClient.AFInAppEventParameterName(str, string);
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public boolean AFKeystoreWrapper() {
        if (((AFf1rSDK) this).d == null || ((AFf1rSDK) this).d.getStatusCode() != 503) {
            return super.AFKeystoreWrapper();
        }
        return true;
    }

    public final String v() {
        return this.i;
    }

    protected final Map<String, Object> i() {
        return this.afInfoLog;
    }
}
