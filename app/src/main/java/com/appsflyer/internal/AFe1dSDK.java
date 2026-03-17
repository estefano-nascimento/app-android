package com.appsflyer.internal;

import android.net.TrafficStats;
import com.dynatrace.android.agent.Global;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AFe1dSDK<Result> implements Comparable<AFe1dSDK<?>>, Callable<AFe1bSDK> {
    private static final AtomicInteger AFLogger = new AtomicInteger();
    public final Set<AFe1eSDK> AFInAppEventParameterName;
    public final AFe1eSDK AFInAppEventType;
    public AFe1bSDK AFKeystoreWrapper;
    private Throwable d;
    private long e;
    private boolean i;
    private final String registerClient;
    private final int unregisterClient;
    public final Set<AFe1eSDK> valueOf;
    public volatile int values;

    protected abstract long AFInAppEventParameterName();

    protected void AFInAppEventType() {
    }

    protected void AFInAppEventType(Throwable th) {
    }

    protected abstract boolean AFKeystoreWrapper();

    protected abstract AFe1bSDK values() throws Exception;

    public AFe1dSDK(AFe1eSDK aFe1eSDK, AFe1eSDK[] aFe1eSDKArr, String str) {
        HashSet hashSet = new HashSet();
        this.AFInAppEventParameterName = hashSet;
        this.valueOf = new HashSet();
        int iIncrementAndGet = AFLogger.incrementAndGet();
        this.unregisterClient = iIncrementAndGet;
        this.i = false;
        this.values = 0;
        this.AFInAppEventType = aFe1eSDK;
        Collections.addAll(hashSet, aFe1eSDKArr);
        if (str != null) {
            this.registerClient = str;
        } else {
            this.registerClient = String.valueOf(iIncrementAndGet);
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AFe1bSDK call() throws Exception {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.AFKeystoreWrapper = null;
        this.d = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.values++;
        try {
            AFe1bSDK aFe1bSDKValues = values();
            this.AFKeystoreWrapper = aFe1bSDKValues;
            return aFe1bSDKValues;
        } finally {
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AFe1dSDK<?> aFe1dSDK) {
        int i = this.AFInAppEventType.afRDLog - aFe1dSDK.AFInAppEventType.afRDLog;
        if (i != 0) {
            return i;
        }
        if (this.registerClient.equals(aFe1dSDK.registerClient)) {
            return 0;
        }
        return this.unregisterClient - aFe1dSDK.unregisterClient;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFe1dSDK aFe1dSDK = (AFe1dSDK) obj;
        if (this.AFInAppEventType != aFe1dSDK.AFInAppEventType) {
            return false;
        }
        return this.registerClient.equals(aFe1dSDK.registerClient);
    }

    public final int hashCode() {
        return (this.AFInAppEventType.hashCode() * 31) + this.registerClient.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.AFInAppEventType);
        sb.append(Global.HYPHEN);
        sb.append(this.registerClient);
        String string = sb.toString();
        if (String.valueOf(this.unregisterClient).equals(this.registerClient)) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(Global.HYPHEN);
        sb2.append(this.unregisterClient);
        return sb2.toString();
    }

    public void valueOf() {
        this.i = true;
    }

    protected final boolean d() {
        return this.i;
    }

    public final Throwable AFLogger() {
        return this.d;
    }
}
