package com.microsoft.appcenter.http;

import com.microsoft.appcenter.http.HttpClient;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.NetworkStateHelper;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class HttpClientNetworkStateHandler extends HttpClientDecorator implements NetworkStateHelper.Listener {
    private final Set<Call> FlutterError;
    private final NetworkStateHelper IsEnabledMessage;

    static /* synthetic */ void ColorUtils(HttpClientNetworkStateHandler httpClientNetworkStateHandler, Call call) {
        synchronized (httpClientNetworkStateHandler) {
            call.IsEnabledMessage = call.IsEnabledMessageCompanion.IsEnabledMessage(call.Messages_gKt, call.ColorUtils, call.ColorUtilsCompanion, call.FlutterError, call);
        }
    }

    static /* synthetic */ void FlutterError(HttpClientNetworkStateHandler httpClientNetworkStateHandler, Call call, Exception exc) {
        synchronized (httpClientNetworkStateHandler) {
            if (httpClientNetworkStateHandler.FlutterError.contains(call)) {
                call.ToggleMessageCompanion.FlutterError(exc);
                httpClientNetworkStateHandler.FlutterError.remove(call);
            }
        }
    }

    static /* synthetic */ void FlutterError(HttpClientNetworkStateHandler httpClientNetworkStateHandler, Call call, String str) {
        synchronized (httpClientNetworkStateHandler) {
            if (httpClientNetworkStateHandler.FlutterError.contains(call)) {
                call.ToggleMessageCompanion.FlutterError(str);
                httpClientNetworkStateHandler.FlutterError.remove(call);
            }
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(HttpClientNetworkStateHandler httpClientNetworkStateHandler, Call call) {
        synchronized (httpClientNetworkStateHandler) {
            httpClientNetworkStateHandler.FlutterError.remove(call);
            synchronized (httpClientNetworkStateHandler) {
                if (call.IsEnabledMessage != null) {
                    call.IsEnabledMessage.IsEnabledMessage();
                }
            }
        }
    }

    public HttpClientNetworkStateHandler(HttpClient httpClient, NetworkStateHelper networkStateHelper) {
        super(httpClient);
        this.FlutterError = new HashSet();
        this.IsEnabledMessage = networkStateHelper;
        networkStateHelper.IsEnabledMessage.add(this);
    }

    @Override // com.microsoft.appcenter.http.HttpClient
    public final ServiceCall IsEnabledMessage(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback) {
        Call call;
        synchronized (this) {
            call = new Call(this.ColorUtilsCompanion, str, str2, map, callTemplate, serviceCallback);
            this.FlutterError.add(call);
            NetworkStateHelper networkStateHelper = this.IsEnabledMessage;
            if (networkStateHelper.ColorUtilsCompanion != null || !networkStateHelper.IsEnabledMessageCompanion.isEmpty()) {
                call.run();
            } else {
                AppCenterLog.FlutterError();
            }
        }
        return call;
    }

    @Override // com.microsoft.appcenter.http.HttpClientDecorator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this) {
            this.IsEnabledMessage.IsEnabledMessage.remove(this);
            for (Call call : this.FlutterError) {
                synchronized (this) {
                    if (call.IsEnabledMessage != null) {
                        call.IsEnabledMessage.IsEnabledMessage();
                    }
                }
            }
            this.FlutterError.clear();
            super.close();
        }
    }

    @Override // com.microsoft.appcenter.http.HttpClientDecorator, com.microsoft.appcenter.http.HttpClient
    public final void FlutterError() {
        this.IsEnabledMessage.IsEnabledMessage.add(this);
        super.FlutterError();
    }

    @Override // com.microsoft.appcenter.utils.NetworkStateHelper.Listener
    public final void IsEnabledMessageCompanion(boolean z) {
        synchronized (this) {
            if (z) {
                this.FlutterError.size();
                AppCenterLog.FlutterError();
            } else {
                this.FlutterError.size();
                AppCenterLog.FlutterError();
            }
            for (Call call : this.FlutterError) {
                if (z) {
                    call.run();
                } else {
                    synchronized (this) {
                        if (call.IsEnabledMessage != null) {
                            call.IsEnabledMessage.IsEnabledMessage();
                        }
                    }
                }
            }
        }
    }

    class Call extends HttpClientCallDecorator implements Runnable, ServiceCallback {
        Call(HttpClient httpClient, String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback) {
            super(httpClient, str, str2, map, callTemplate, serviceCallback);
        }

        @Override // com.microsoft.appcenter.http.HttpClientCallDecorator, java.lang.Runnable
        public void run() {
            HttpClientNetworkStateHandler.ColorUtils(HttpClientNetworkStateHandler.this, this);
        }

        @Override // com.microsoft.appcenter.http.HttpClientCallDecorator, com.microsoft.appcenter.http.ServiceCall
        public final void IsEnabledMessage() {
            HttpClientNetworkStateHandler.IsEnabledMessageCompanion(HttpClientNetworkStateHandler.this, this);
        }

        @Override // com.microsoft.appcenter.http.HttpClientCallDecorator, com.microsoft.appcenter.http.ServiceCallback
        public final void FlutterError(String str) {
            HttpClientNetworkStateHandler.FlutterError(HttpClientNetworkStateHandler.this, this, str);
        }

        @Override // com.microsoft.appcenter.http.ServiceCallback
        public final void FlutterError(Exception exc) {
            HttpClientNetworkStateHandler.FlutterError(HttpClientNetworkStateHandler.this, this, exc);
        }
    }
}
