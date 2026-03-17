package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.internal.components.queue.exceptions.CreateHttpCallException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AFf1rSDK<Result> extends AFe1dSDK<AFe1pSDK<Result>> {
    protected final AFe1wSDK AFLogger;
    private String afInfoLog;
    public AFe1pSDK<Result> d;
    private AFb1uSDK e;
    protected final AFb1bSDK registerClient;
    public final AFg1xSDK unregisterClient;

    @Override // com.appsflyer.internal.AFe1dSDK
    public long AFInAppEventParameterName() {
        return 60000L;
    }

    protected boolean afInfoLog() {
        return true;
    }

    protected abstract AppsFlyerRequestListener registerClient();

    protected abstract boolean unregisterClient();

    protected abstract AFe1xSDK<Result> values(String str);

    private AFf1rSDK(AFe1eSDK aFe1eSDK, AFe1eSDK[] aFe1eSDKArr, AFe1wSDK aFe1wSDK, AFg1xSDK aFg1xSDK, AFb1bSDK aFb1bSDK, AFb1uSDK aFb1uSDK, String str) {
        super(aFe1eSDK, aFe1eSDKArr, str);
        this.AFLogger = aFe1wSDK;
        this.unregisterClient = aFg1xSDK;
        this.registerClient = aFb1bSDK;
        this.e = aFb1uSDK;
    }

    public AFf1rSDK(AFe1eSDK aFe1eSDK, AFe1eSDK[] aFe1eSDKArr, AFd1mSDK aFd1mSDK, String str) {
        this(aFe1eSDK, aFe1eSDKArr, aFd1mSDK.AFKeystoreWrapper(), aFd1mSDK.force(), aFd1mSDK.afInfoLog(), aFd1mSDK.afWarnLog(), str);
    }

    public AFf1rSDK(AFe1eSDK aFe1eSDK, AFe1eSDK[] aFe1eSDKArr, AFd1mSDK aFd1mSDK, String str, String str2) {
        this(aFe1eSDK, aFe1eSDKArr, aFd1mSDK.AFKeystoreWrapper(), aFd1mSDK.force(), aFd1mSDK.afInfoLog(), aFd1mSDK.afWarnLog(), str);
        this.afInfoLog = str2;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void valueOf() {
        String str;
        super.valueOf();
        if (!unregisterClient() || (str = this.unregisterClient.unregisterClient) == null || str.trim().isEmpty()) {
            return;
        }
        AFe1xSDK<Result> aFe1xSDKValues = values(str);
        if (aFe1xSDKValues != null) {
            AFKeystoreWrapper(aFe1xSDKValues.values);
        } else {
            AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public AFe1bSDK values() throws Exception {
        if (afInfoLog() && this.unregisterClient.AFInAppEventType()) {
            AppsFlyerRequestListener appsFlyerRequestListenerRegisterClient = registerClient();
            if (appsFlyerRequestListenerRegisterClient != null) {
                appsFlyerRequestListenerRegisterClient.onError(11, "Skipping event because 'isStopped' is true");
            }
            throw new AFf1xSDK();
        }
        String str = this.unregisterClient.unregisterClient;
        if (str != null && !str.trim().isEmpty()) {
            AFe1xSDK<Result> aFe1xSDKValues = values(str);
            if (aFe1xSDKValues == null) {
                AFLogger.afErrorLogForExcManagerOnly("Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"));
                return AFe1bSDK.FAILURE;
            }
            if (unregisterClient()) {
                AFKeystoreWrapper(aFe1xSDKValues.values);
            }
            AFe1pSDK<Result> aFe1pSDKAFInAppEventType = aFe1xSDKValues.AFInAppEventType();
            this.d = aFe1pSDKAFInAppEventType;
            this.registerClient.AFInAppEventParameterName(aFe1xSDKValues.values.valueOf, aFe1pSDKAFInAppEventType.getStatusCode(), aFe1pSDKAFInAppEventType.getBody().toString());
            AppsFlyerRequestListener appsFlyerRequestListenerRegisterClient2 = registerClient();
            if (appsFlyerRequestListenerRegisterClient2 != null) {
                if (aFe1pSDKAFInAppEventType.isSuccessful()) {
                    appsFlyerRequestListenerRegisterClient2.onSuccess();
                } else {
                    StringBuilder sb = new StringBuilder("Status code failure ");
                    sb.append(aFe1pSDKAFInAppEventType.getStatusCode());
                    appsFlyerRequestListenerRegisterClient2.onError(50, sb.toString());
                }
            }
            if (aFe1pSDKAFInAppEventType.isSuccessful()) {
                return AFe1bSDK.SUCCESS;
            }
            return AFe1bSDK.FAILURE;
        }
        AppsFlyerRequestListener appsFlyerRequestListenerRegisterClient3 = registerClient();
        if (appsFlyerRequestListenerRegisterClient3 != null) {
            appsFlyerRequestListenerRegisterClient3.onError(41, "No dev key");
        }
        throw new AFf1wSDK();
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public boolean AFKeystoreWrapper() {
        if (AFLogger() instanceof AFf1xSDK) {
            return false;
        }
        if (this.AFKeystoreWrapper == AFe1bSDK.TIMEOUT) {
            return true;
        }
        Throwable thAFLogger = AFLogger();
        return (thAFLogger instanceof IOException) && !(thAFLogger instanceof ParsingException);
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType(Throwable th) {
        boolean z = th instanceof HttpException;
        if (th instanceof AFf1xSDK) {
            AFLogger.INSTANCE.e(AFg1jSDK.HTTP_CLIENT, "AppsFlyer SDK is stopped: the request was not sent to the server", th, true, false);
        } else {
            AFLogger.INSTANCE.e(AFg1jSDK.HTTP_CLIENT, "Error while sending request to server: ".concat(String.valueOf(th)), th, true, true, !z);
        }
        AppsFlyerRequestListener appsFlyerRequestListenerRegisterClient = registerClient();
        if (appsFlyerRequestListenerRegisterClient != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            appsFlyerRequestListenerRegisterClient.onError(40, message);
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public void AFInAppEventType() {
        String str;
        if (this.AFKeystoreWrapper == AFe1bSDK.SUCCESS) {
            String str2 = this.afInfoLog;
            if (str2 != null) {
                this.e.AFInAppEventType(str2);
                return;
            }
            return;
        }
        if (AFKeystoreWrapper() || (str = this.afInfoLog) == null) {
            return;
        }
        this.e.AFInAppEventType(str);
    }

    private void AFKeystoreWrapper(AFe1nSDK aFe1nSDK) {
        String str = this.afInfoLog;
        this.afInfoLog = this.e.AFInAppEventType(new AFb1mSDK(aFe1nSDK.valueOf, aFe1nSDK.AFInAppEventType(), "6.12.6", this.AFInAppEventType));
        if (str != null) {
            this.e.AFInAppEventType(str);
        }
    }
}
