package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFi1pSDK;
import com.dynatrace.android.agent.Global;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class AFc1oSDK extends AFh1zSDK {
    private int AFLogger$LogLevel;
    private final ExecutorService afDebugLog;
    private final AFc1pSDK afErrorLog;
    private boolean afErrorLogForExcManagerOnly;
    private final CountDownLatch afInfoLog;
    private int afLogForce;
    private final AFb1bSDK afRDLog;
    private final AFd1qSDK afVerboseLog;
    private final AFi1rSDK afWarnLog;
    private final AFg1gSDK force;
    private int getLevel;
    private final AFd1pSDK i;
    private final AFg1xSDK v;
    private final List<AFi1pSDK> w;

    public AFc1oSDK(AFd1mSDK aFd1mSDK) {
        super(null, "https://%sdlsdk.%s/v1.0/android/", Boolean.FALSE, Boolean.TRUE, null);
        this.w = new ArrayList();
        this.afInfoLog = new CountDownLatch(1);
        this.force = aFd1mSDK.d();
        this.i = aFd1mSDK.values();
        this.v = aFd1mSDK.force();
        this.afWarnLog = aFd1mSDK.w();
        this.afDebugLog = aFd1mSDK.AFInAppEventParameterName();
        this.afRDLog = aFd1mSDK.afInfoLog();
        this.afErrorLog = aFd1mSDK.afVerboseLog();
        this.afVerboseLog = aFd1mSDK.AFLogger$LogLevel();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.appsflyer.deeplink.DeepLinkResult registerClient() {
        /*
            r10 = this;
            com.appsflyer.AFLogger r0 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1jSDK r1 = com.appsflyer.internal.AFg1jSDK.DDL
            java.lang.String r2 = "start"
            r0.d(r1, r2)
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            com.appsflyer.internal.AFc1oSDK$3 r1 = new com.appsflyer.internal.AFc1oSDK$3
            r1.<init>()
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r1 = r10.afDebugLog
            r1.execute(r0)
            r1 = 0
            com.appsflyer.internal.AFc1pSDK r2 = r10.afErrorLog     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            long r2 = r2.d     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            java.lang.Object r0 = r0.get(r2, r4)     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            com.appsflyer.deeplink.DeepLinkResult r0 = (com.appsflyer.deeplink.DeepLinkResult) r0     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            com.appsflyer.internal.AFg1gSDK r2 = r10.force     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            com.appsflyer.internal.AFc1pSDK r3 = r10.afErrorLog     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            long r3 = r3.d     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            r2.AFKeystoreWrapper(r0, r3)     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            com.appsflyer.internal.AFc1pSDK r2 = r10.afErrorLog     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            r2.AFInAppEventType(r0)     // Catch: java.util.concurrent.TimeoutException -> L34 java.lang.InterruptedException -> L78 java.util.concurrent.ExecutionException -> L7a
            return r0
        L34:
            r0 = move-exception
            java.lang.String r2 = "[DDL] Timeout"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r2, r0)
            com.appsflyer.AFLogger r0 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1jSDK r2 = com.appsflyer.internal.AFg1jSDK.DDL
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Timeout, didn't manage to find deferred deep link after "
            r3.<init>(r4)
            int r4 = r10.getLevel
            r3.append(r4)
            java.lang.String r4 = " attempt(s) within "
            r3.append(r4)
            com.appsflyer.internal.AFc1pSDK r4 = r10.afErrorLog
            long r4 = r4.d
            r3.append(r4)
            java.lang.String r4 = " milliseconds"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.d(r2, r3)
            com.appsflyer.deeplink.DeepLinkResult r0 = new com.appsflyer.deeplink.DeepLinkResult
            com.appsflyer.deeplink.DeepLinkResult$Error r2 = com.appsflyer.deeplink.DeepLinkResult.Error.TIMEOUT
            r0.<init>(r1, r2)
            com.appsflyer.internal.AFg1gSDK r1 = r10.force
            com.appsflyer.internal.AFc1pSDK r2 = r10.afErrorLog
            long r2 = r2.d
            r1.AFKeystoreWrapper(r0, r2)
            com.appsflyer.internal.AFc1pSDK r1 = r10.afErrorLog
            r1.AFInAppEventType(r0)
            goto Laa
        L78:
            r0 = move-exception
            goto L7b
        L7a:
            r0 = move-exception
        L7b:
            com.appsflyer.AFLogger r2 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1jSDK r3 = com.appsflyer.internal.AFg1jSDK.DDL
            java.lang.String r4 = "AppsFlyer SDK is stopped: the request was not sent to the server"
            r6 = 1
            r7 = 1
            r8 = 0
            r9 = 1
            r5 = r0
            r2.e(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Throwable r0 = r0.getCause()
            boolean r0 = r0 instanceof java.io.IOException
            if (r0 == 0) goto L94
            com.appsflyer.deeplink.DeepLinkResult$Error r0 = com.appsflyer.deeplink.DeepLinkResult.Error.NETWORK
            goto L96
        L94:
            com.appsflyer.deeplink.DeepLinkResult$Error r0 = com.appsflyer.deeplink.DeepLinkResult.Error.UNEXPECTED
        L96:
            com.appsflyer.deeplink.DeepLinkResult r2 = new com.appsflyer.deeplink.DeepLinkResult
            r2.<init>(r1, r0)
            com.appsflyer.internal.AFg1gSDK r0 = r10.force
            com.appsflyer.internal.AFc1pSDK r1 = r10.afErrorLog
            long r3 = r1.d
            r0.AFKeystoreWrapper(r2, r3)
            com.appsflyer.internal.AFc1pSDK r0 = r10.afErrorLog
            r0.AFInAppEventType(r2)
            r0 = r2
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.registerClient():com.appsflyer.deeplink.DeepLinkResult");
    }

    private boolean force() {
        List list = (List) this.AFKeystoreWrapper.get("referrers");
        return (list != null ? list.size() : 0) < this.afLogForce && !this.AFKeystoreWrapper.containsKey("referrers");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        String[] strArr;
        this.getLevel++;
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1jSDK aFg1jSDK = AFg1jSDK.DDL;
        StringBuilder sb = new StringBuilder("Preparing request ");
        sb.append(this.getLevel);
        aFLogger.d(aFg1jSDK, sb.toString());
        if (this.getLevel == 1) {
            this.AFKeystoreWrapper.put("is_first", Boolean.valueOf(this.i.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) == 0));
            Map<String, Object> map = this.AFKeystoreWrapper;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Locale.getDefault().getLanguage());
            sb2.append(Global.HYPHEN);
            sb2.append(Locale.getDefault().getCountry());
            map.put("lang", sb2.toString());
            this.AFKeystoreWrapper.put("os", Build.VERSION.RELEASE);
            this.AFKeystoreWrapper.put("type", Build.MODEL);
            Map<String, Object> map2 = this.AFKeystoreWrapper;
            AFd1pSDK aFd1pSDK = this.i;
            map2.put("request_id", AFb1iSDK.AFKeystoreWrapper(aFd1pSDK.AFInAppEventParameterName, aFd1pSDK.valueOf));
            AFd1zSDK aFd1zSDK = this.afVerboseLog.AFInAppEventType;
            if (aFd1zSDK != null && (strArr = aFd1zSDK.AFInAppEventType) != null) {
                this.AFKeystoreWrapper.put("sharing_filter", strArr);
            }
            Map<String, Object> mapValues = values(AFb1qSDK.values(this.i.AFInAppEventParameterName.AFKeystoreWrapper, new HashMap()));
            Map<String, Object> mapValues2 = values(AFb1qSDK.AFInAppEventType(this.i.AFInAppEventParameterName.AFKeystoreWrapper));
            if (mapValues != null) {
                this.AFKeystoreWrapper.put("gaid", mapValues);
            }
            if (mapValues2 != null) {
                this.AFKeystoreWrapper.put("oaid", mapValues2);
            }
        }
        Map<String, Object> map3 = this.AFKeystoreWrapper;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map3.put(Constants.TIMESTAMP, simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        this.AFKeystoreWrapper.put("request_count", Integer.valueOf(this.getLevel));
        ArrayList arrayList = new ArrayList();
        Iterator<AFi1pSDK> it = this.w.iterator();
        while (it.hasNext()) {
            Map<String, String> mapValues3 = values(it.next());
            if (mapValues3 != null) {
                arrayList.add(mapValues3);
            }
        }
        if (!arrayList.isEmpty()) {
            this.AFKeystoreWrapper.put("referrers", arrayList);
        }
        values(afRDLog());
    }

    private String afRDLog() {
        return new AFi1fSDK(this.i).values(this.v.unregisterClient, (String) this.AFKeystoreWrapper.get(Constants.TIMESTAMP));
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFc1oSDK$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void AFKeystoreWrapper(AFi1pSDK aFi1pSDK) {
        if (!AFInAppEventType(aFi1pSDK)) {
            int i = this.AFLogger$LogLevel + 1;
            this.AFLogger$LogLevel = i;
            if (i == this.afLogForce) {
                this.afInfoLog.countDown();
                return;
            }
            return;
        }
        this.w.add(aFi1pSDK);
        this.afInfoLog.countDown();
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1jSDK aFg1jSDK = AFg1jSDK.DDL;
        StringBuilder sb = new StringBuilder("Added non-organic ");
        sb.append(aFi1pSDK.getClass().getSimpleName());
        aFLogger.d(aFg1jSDK, sb.toString());
    }

    private static boolean AFInAppEventType(AFi1pSDK aFi1pSDK) {
        Long l = (Long) aFi1pSDK.values.get("click_ts");
        return l != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l.longValue()) < TimeUnit.DAYS.toMillis(1L);
    }

    @Override // com.appsflyer.internal.AFa1rSDK
    public final AFe1eSDK valueOf() {
        return AFe1eSDK.DLSDK;
    }

    private Map<String, Object> values(final AFa1bSDK aFa1bSDK) {
        if (aFa1bSDK == null || aFa1bSDK.valueOf == null) {
            return null;
        }
        Boolean bool = aFa1bSDK.AFInAppEventType;
        if (bool == null || !bool.booleanValue()) {
            return new HashMap<String, Object>() { // from class: com.appsflyer.internal.AFc1oSDK.2
                {
                    put("type", "unhashed");
                    put("value", aFa1bSDK.valueOf);
                }
            };
        }
        return null;
    }

    private static Map<String, String> values(AFi1pSDK aFi1pSDK) {
        if (aFi1pSDK.registerClient != AFi1pSDK.AFa1tSDK.FINISHED) {
            return null;
        }
        HashMap map = new HashMap();
        String str = (String) aFi1pSDK.values.get("referrer");
        if (str == null) {
            return null;
        }
        map.put("source", (String) aFi1pSDK.values.get("source"));
        map.put("value", str);
        return map;
    }

    static /* synthetic */ void values(AFc1oSDK aFc1oSDK) {
        ArrayList<AFi1pSDK> arrayList = new ArrayList();
        for (AFi1pSDK aFi1pSDK : aFc1oSDK.afWarnLog.AFKeystoreWrapper()) {
            if (aFi1pSDK != null && aFi1pSDK.registerClient != AFi1pSDK.AFa1tSDK.NOT_STARTED) {
                arrayList.add(aFi1pSDK);
            }
        }
        aFc1oSDK.afLogForce = arrayList.size();
        for (final AFi1pSDK aFi1pSDK2 : arrayList) {
            int i = AnonymousClass1.AFInAppEventParameterName[aFi1pSDK2.registerClient.ordinal()];
            if (i == 1) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1jSDK aFg1jSDK = AFg1jSDK.DDL;
                StringBuilder sb = new StringBuilder();
                sb.append(aFi1pSDK2.values.get("source"));
                sb.append(" referrer collected earlier");
                aFLogger.d(aFg1jSDK, sb.toString());
                aFc1oSDK.AFKeystoreWrapper(aFi1pSDK2);
            } else if (i == 2) {
                aFi1pSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.AFc1oSDK.5
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        AFLogger aFLogger2 = AFLogger.INSTANCE;
                        AFg1jSDK aFg1jSDK2 = AFg1jSDK.DDL;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(aFi1pSDK2.values.get("source"));
                        sb2.append(" referrer collected via observer");
                        aFLogger2.d(aFg1jSDK2, sb2.toString());
                        AFc1oSDK.this.AFKeystoreWrapper((AFi1pSDK) observable);
                    }
                });
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x017a, code lost:
    
        return new com.appsflyer.deeplink.DeepLinkResult(null, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ com.appsflyer.deeplink.DeepLinkResult AFInAppEventParameterName(com.appsflyer.internal.AFc1oSDK r13) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.AFInAppEventParameterName(com.appsflyer.internal.AFc1oSDK):com.appsflyer.deeplink.DeepLinkResult");
    }
}
