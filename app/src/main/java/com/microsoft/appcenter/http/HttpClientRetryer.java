package com.microsoft.appcenter.http;

import android.os.Handler;
import android.os.Looper;
import com.microsoft.appcenter.http.HttpClient;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.io.IOException;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class HttpClientRetryer extends HttpClientDecorator {
    static final long[] FlutterError = {TimeUnit.SECONDS.toMillis(10), TimeUnit.MINUTES.toMillis(5), TimeUnit.MINUTES.toMillis(20)};
    private final Handler ColorUtils;
    private final Random IsEnabledMessageCompanion;

    @Override // com.microsoft.appcenter.http.HttpClientDecorator, com.microsoft.appcenter.http.HttpClient
    public final /* bridge */ /* synthetic */ void FlutterError() {
        super.FlutterError();
    }

    @Override // com.microsoft.appcenter.http.HttpClientDecorator, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() throws IOException {
        super.close();
    }

    public HttpClientRetryer(HttpClient httpClient) {
        this(httpClient, new Handler(Looper.getMainLooper()));
    }

    private HttpClientRetryer(HttpClient httpClient, Handler handler) {
        super(httpClient);
        this.IsEnabledMessageCompanion = new Random();
        this.ColorUtils = handler;
    }

    @Override // com.microsoft.appcenter.http.HttpClient
    public final ServiceCall IsEnabledMessage(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback) {
        RetryableCall retryableCall = new RetryableCall(this.ColorUtilsCompanion, str, str2, map, callTemplate, serviceCallback);
        retryableCall.run();
        return retryableCall;
    }

    class RetryableCall extends HttpClientCallDecorator {
        private int WakelockPlusApi;

        RetryableCall(HttpClient httpClient, String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback) {
            super(httpClient, str, str2, map, callTemplate, serviceCallback);
        }

        @Override // com.microsoft.appcenter.http.HttpClientCallDecorator, com.microsoft.appcenter.http.ServiceCall
        public final void IsEnabledMessage() {
            synchronized (this) {
                HttpClientRetryer.this.ColorUtils.removeCallbacks(this);
                super.IsEnabledMessage();
            }
        }

        @Override // com.microsoft.appcenter.http.ServiceCallback
        public final void FlutterError(Exception exc) {
            if (this.WakelockPlusApi < HttpClientRetryer.FlutterError.length && HttpUtils.ColorUtils(exc)) {
                long[] jArr = HttpClientRetryer.FlutterError;
                int i = this.WakelockPlusApi;
                this.WakelockPlusApi = i + 1;
                long j = jArr[i] / 2;
                long jNextInt = j + ((long) HttpClientRetryer.this.IsEnabledMessageCompanion.nextInt((int) j));
                AppCenterLog.WakelockPlusApi();
                HttpClientRetryer.this.ColorUtils.postDelayed(this, jNextInt);
                return;
            }
            this.ToggleMessageCompanion.FlutterError(exc);
        }
    }
}
