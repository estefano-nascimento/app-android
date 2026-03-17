package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1cSDK.AnonymousClass5;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1sSDK extends AFe1dSDK<Boolean> {
    private static volatile boolean AFLogger = false;
    private final AFe1cSDK d;
    private final AFd1mSDK e;
    private Boolean registerClient;
    private final AFb1uSDK unregisterClient;

    @Override // com.appsflyer.internal.AFe1dSDK
    public final long AFInAppEventParameterName() {
        return HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    public AFf1sSDK(AFd1mSDK aFd1mSDK) {
        super(AFe1eSDK.LOAD_CACHE, new AFe1eSDK[0], "LoadCachedRequests");
        this.unregisterClient = aFd1mSDK.afWarnLog();
        this.d = aFd1mSDK.i();
        this.e = aFd1mSDK;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFe1bSDK values() throws Exception {
        for (AFb1mSDK aFb1mSDK : this.unregisterClient.valueOf()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1jSDK aFg1jSDK = AFg1jSDK.CACHE;
            StringBuilder sb = new StringBuilder("resending request: ");
            sb.append(aFb1mSDK.AFInAppEventParameterName);
            aFLogger.i(aFg1jSDK, sb.toString());
            try {
                AFg1cSDK aFg1cSDK = new AFg1cSDK(AFInAppEventParameterName(aFb1mSDK), aFb1mSDK.AFInAppEventType(), aFb1mSDK.valueOf, aFb1mSDK.values);
                AFe1cSDK aFe1cSDK = this.d;
                aFe1cSDK.AFInAppEventParameterName.execute(aFe1cSDK.new AnonymousClass5(new AFf1mSDK(aFg1cSDK, this.e)));
            } catch (Exception e) {
                AFLogger.INSTANCE.e(AFg1jSDK.QUEUE, "Failed to resend cached request", e);
            }
        }
        this.registerClient = Boolean.TRUE;
        AFLogger = true;
        return AFe1bSDK.SUCCESS;
    }

    private static String AFInAppEventParameterName(AFb1mSDK aFb1mSDK) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = Long.parseLong(aFb1mSDK.valueOf, 10);
        String str = aFb1mSDK.AFInAppEventParameterName;
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("isCachedRequest", "true").appendQueryParameter("timeincache", String.valueOf((jCurrentTimeMillis - j) / 1000)).toString();
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("Couldn't parse the uri", e);
            return str;
        }
    }

    public static boolean unregisterClient() {
        return AFLogger;
    }
}
