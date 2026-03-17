package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AsyncNetwork;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestTask;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.AsyncHttpStack;
import com.android.volley.toolbox.NetworkUtility;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public class BasicAsyncNetwork extends AsyncNetwork {
    private final AsyncHttpStack ColorUtils;
    private final ByteArrayPool IsEnabledMessageCompanion;

    public static class Builder {
    }

    @Override // com.android.volley.AsyncNetwork
    public void setBlockingExecutor(ExecutorService executorService) {
        super.setBlockingExecutor(executorService);
        this.ColorUtils.ColorUtilsCompanion = executorService;
    }

    @Override // com.android.volley.AsyncNetwork
    public void setNonBlockingExecutor(ExecutorService executorService) {
        super.setNonBlockingExecutor(executorService);
        this.ColorUtils.IsEnabledMessage = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(Request<?> request, AsyncNetwork.OnRequestComplete onRequestComplete, IOException iOException, long j, HttpResponse httpResponse, byte[] bArr) {
        try {
            getBlockingExecutor().execute(new InvokeRetryPolicyTask(request, NetworkUtility.IsEnabledMessage(request, iOException, j, httpResponse, bArr), onRequestComplete));
        } catch (VolleyError e) {
            onRequestComplete.onError(e);
        }
    }

    class InvokeRetryPolicyTask<T> extends RequestTask<T> {
        final AsyncNetwork.OnRequestComplete FlutterError;
        final Request<T> IsEnabledMessage;
        final NetworkUtility.RetryInfo IsEnabledMessageCompanion;

        InvokeRetryPolicyTask(Request<T> request, NetworkUtility.RetryInfo retryInfo, AsyncNetwork.OnRequestComplete onRequestComplete) {
            super(request);
            this.IsEnabledMessage = request;
            this.IsEnabledMessageCompanion = retryInfo;
            this.FlutterError = onRequestComplete;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NetworkUtility.IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion);
                BasicAsyncNetwork.this.performRequest(this.IsEnabledMessage, this.FlutterError);
            } catch (VolleyError e) {
                this.FlutterError.onError(e);
            }
        }
    }

    @Override // com.android.volley.AsyncNetwork
    public void performRequest(final Request<?> request, final AsyncNetwork.OnRequestComplete onRequestComplete) {
        if (getBlockingExecutor() == null) {
            throw new IllegalStateException("mBlockingExecuter must be set before making a request");
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        HttpHeaderParser.FlutterError(request.getCacheEntry());
        new AsyncHttpStack.OnRequestComplete() { // from class: com.android.volley.toolbox.BasicAsyncNetwork.1
        };
    }

    class ResponseParsingTask<T> extends RequestTask<T> {
        HttpResponse ColorUtils;
        long ColorUtilsCompanion;
        Request<T> FlutterError;
        InputStream IsEnabledMessage;
        AsyncNetwork.OnRequestComplete IsEnabledMessageCompanion;
        List<Header> Messages_gKt;
        int ToggleMessage;
        final /* synthetic */ BasicAsyncNetwork WakelockPlusApi;

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                BasicAsyncNetwork.IsEnabledMessageCompanion(this.WakelockPlusApi, this.ColorUtilsCompanion, this.ToggleMessage, this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, this.Messages_gKt, NetworkUtility.FlutterError(this.IsEnabledMessage, this.ColorUtils.IsEnabledMessage, this.WakelockPlusApi.IsEnabledMessageCompanion));
            } catch (IOException e) {
                this.WakelockPlusApi.ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion, e, this.ColorUtilsCompanion, this.ColorUtils, null);
            }
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(BasicAsyncNetwork basicAsyncNetwork, long j, int i, HttpResponse httpResponse, Request request, AsyncNetwork.OnRequestComplete onRequestComplete, List list, byte[] bArr) {
        NetworkUtility.IsEnabledMessageCompanion(SystemClock.elapsedRealtime() - j, request, bArr, i);
        if (i < 200 || i > 299) {
            basicAsyncNetwork.ColorUtils(request, onRequestComplete, new IOException(), j, httpResponse, bArr);
        } else {
            onRequestComplete.onSuccess(new NetworkResponse(i, bArr, false, SystemClock.elapsedRealtime() - j, (List<Header>) list));
        }
    }
}
