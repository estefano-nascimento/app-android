package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.dynatrace.android.callback.Callback;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1pSDK extends AFe1dSDK<Map<String, Object>> {
    private static final int AFLogger = (int) TimeUnit.SECONDS.toMillis(2);
    private Map<String, Object> d;
    private final Uri e;
    private final List<String> force;
    private final AFc1kSDK registerClient;
    private final Context unregisterClient;

    @Override // com.appsflyer.internal.AFe1dSDK
    public final long AFInAppEventParameterName() {
        return 60000L;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    public AFf1pSDK(Context context, AFc1kSDK aFc1kSDK, Uri uri, List<String> list) {
        super(AFe1eSDK.RESOLVE_ESP, new AFe1eSDK[]{AFe1eSDK.RC_CDN}, "ResolveEsp");
        this.unregisterClient = context;
        this.registerClient = aFc1kSDK;
        this.e = uri;
        this.force = list;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFe1bSDK values() throws Exception {
        Integer num = null;
        if (!values(this.e.toString())) {
            AFb1tSDK.AFInAppEventType().AFKeystoreWrapper(this.unregisterClient, this.registerClient, this.e, null);
            return AFe1bSDK.SUCCESS;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = this.e.toString();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        String str = null;
        while (i < 5) {
            Map<String, Object> mapValues = values(Uri.parse(string));
            String str2 = (String) mapValues.get("res");
            Integer num2 = (Integer) mapValues.get("status");
            String str3 = (String) mapValues.get(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (str2 == null || !values(str2)) {
                str = str3;
                string = str2;
                num = num2;
                break;
            }
            if (i < 4) {
                arrayList.add(str2);
            }
            i++;
            str = str3;
            string = str2;
            num = num2;
        }
        HashMap map = new HashMap();
        map.put("res", string != null ? string : "");
        map.put("status", Integer.valueOf(num != null ? num.intValue() : -1));
        if (str != null) {
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
        }
        if (!arrayList.isEmpty()) {
            map.put("redirects", arrayList);
        }
        map.put("latency", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        synchronized (this.registerClient) {
            this.registerClient.AFInAppEventType("af_deeplink_r", map);
            this.registerClient.AFInAppEventType("af_deeplink", this.e.toString());
        }
        AFb1tSDK.AFInAppEventType().AFKeystoreWrapper(this.unregisterClient, this.registerClient, string != null ? Uri.parse(string) : this.e, this.e);
        this.d = map;
        return AFe1bSDK.SUCCESS;
    }

    private static Map<String, Object> values(Uri uri) {
        HashMap map = new HashMap();
        try {
            StringBuilder sb = new StringBuilder("ESP deeplink resolving is started: ");
            sb.append(uri.toString());
            AFLogger.afDebugLog(sb.toString());
            URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setInstanceFollowRedirects(false);
            int i = AFLogger;
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection.setRequestProperty("af-esp", "6.12.6");
            int responseCode = Callback.getResponseCode(httpURLConnection);
            map.put("status", Integer.valueOf(responseCode));
            if (300 <= responseCode && responseCode <= 305) {
                map.put("res", httpURLConnection.getHeaderField(HttpHeaders.LOCATION));
            }
            httpURLConnection.disconnect();
            AFLogger.afDebugLog("ESP deeplink resolving is finished");
        } catch (Throwable th) {
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.getLocalizedMessage());
            AFLogger.afErrorLog(th.getMessage(), th);
        }
        return map;
    }

    private boolean values(String str) {
        if (str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Validate if link ");
        sb.append(str);
        sb.append(" belongs to ESP domains: ");
        sb.append(this.force);
        AFLogger.afRDLog(sb.toString());
        try {
            return this.force.contains(new URL(str).getHost());
        } catch (MalformedURLException e) {
            AFLogger.afErrorLogForExcManagerOnly("MalformedURLException ESP link", e);
            return false;
        }
    }
}
