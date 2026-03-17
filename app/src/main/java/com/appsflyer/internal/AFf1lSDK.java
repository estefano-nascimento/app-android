package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1lSDK extends AFe1dSDK<AFf1kSDK> {
    private final AFf1fSDK AFLogger;
    private final AFf1cSDK afInfoLog;
    public AFf1kSDK d;
    public final AFf1jSDK e;
    private final AFf1gSDK force;
    private final String i;
    private final AFd1pSDK registerClient;
    public AFh1jSDK unregisterClient;
    private final AFe1wSDK v;
    private final AFg1xSDK w;

    @Override // com.appsflyer.internal.AFe1dSDK
    public final long AFInAppEventParameterName() {
        return 1500L;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    public AFf1lSDK(AFf1fSDK aFf1fSDK, AFd1pSDK aFd1pSDK, AFg1xSDK aFg1xSDK, AFf1cSDK aFf1cSDK, AFe1wSDK aFe1wSDK, AFf1gSDK aFf1gSDK, String str, AFf1jSDK aFf1jSDK) {
        super(AFe1eSDK.RC_CDN, new AFe1eSDK[0], "UpdateRemoteConfiguration");
        this.d = null;
        this.AFLogger = aFf1fSDK;
        this.registerClient = aFd1pSDK;
        this.w = aFg1xSDK;
        this.afInfoLog = aFf1cSDK;
        this.v = aFe1wSDK;
        this.force = aFf1gSDK;
        this.i = str;
        this.e = aFf1jSDK;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFe1bSDK values() throws Exception {
        try {
            AFf1kSDK aFf1kSDKUnregisterClient = unregisterClient();
            this.d = aFf1kSDKUnregisterClient;
            if (aFf1kSDKUnregisterClient == AFf1kSDK.FAILURE) {
                return AFe1bSDK.FAILURE;
            }
            return AFe1bSDK.SUCCESS;
        } catch (SocketTimeoutException unused) {
            this.d = AFf1kSDK.FAILURE;
            return AFe1bSDK.TIMEOUT;
        } catch (InterruptedIOException e) {
            e = e;
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
            this.d = AFf1kSDK.FAILURE;
            return AFe1bSDK.TIMEOUT;
        } catch (InterruptedException e2) {
            e = e2;
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
            this.d = AFf1kSDK.FAILURE;
            return AFe1bSDK.TIMEOUT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.appsflyer.internal.AFf1kSDK unregisterClient() throws java.lang.InterruptedException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1lSDK.unregisterClient():com.appsflyer.internal.AFf1kSDK");
    }

    private void AFInAppEventType(String str, long j, AFh1kSDK aFh1kSDK, String str2, AFe1pSDK<AFh1oSDK> aFe1pSDK) {
        values(str, j, aFe1pSDK, aFe1pSDK != null ? aFe1pSDK.getBody() : null, aFh1kSDK, str2 == null ? null : str2, null);
    }

    private void values(String str, long j, AFe1pSDK<?> aFe1pSDK, AFh1oSDK aFh1oSDK, AFh1kSDK aFh1kSDK, String str2, Throwable th) {
        long j2;
        int statusCode;
        Throwable cause;
        long j3;
        if (aFe1pSDK != null) {
            j2 = aFe1pSDK.AFInAppEventType.AFInAppEventType;
            statusCode = aFe1pSDK.getStatusCode();
        } else {
            j2 = 0;
            statusCode = 0;
        }
        int i = statusCode;
        if (th instanceof HttpException) {
            cause = th.getCause();
            j3 = ((HttpException) th).getMetrics().AFInAppEventType;
        } else {
            cause = th;
            j3 = j2;
        }
        this.unregisterClient = new AFh1jSDK(aFh1oSDK != null ? aFh1oSDK.valueOf : null, str, j3, System.currentTimeMillis() - j, i, aFh1kSDK, str2, cause);
    }
}
