package com.qualtrics.digital;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Okio;

/* JADX INFO: loaded from: classes10.dex */
public class RequestInterceptor implements Interceptor {
    public static final String CONTENT_LENGTH = "content-length";
    public static final String CONTENT_TYPE = "content-type";
    public static final String LOG_TAG = "Qualtrics";

    class a implements WebResourceRequest {
        final /* synthetic */ Request a;

        a(Request request) {
            this.a = request;
        }

        @Override // android.webkit.WebResourceRequest
        public String getMethod() {
            return this.a.method();
        }

        @Override // android.webkit.WebResourceRequest
        public Map getRequestHeaders() {
            HashMap map = new HashMap();
            for (String str : this.a.headers().names()) {
                map.put(str, this.a.header(str));
            }
            if (this.a.body() != null && !map.containsKey(RequestInterceptor.CONTENT_TYPE) && this.a.body().contentType() != null) {
                map.put(RequestInterceptor.CONTENT_TYPE, this.a.body().contentType().toString());
            }
            return map;
        }

        @Override // android.webkit.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.a.url().uri().toString());
        }

        @Override // android.webkit.WebResourceRequest
        public boolean hasGesture() {
            return false;
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isForMainFrame() {
            return false;
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isRedirect() {
            return false;
        }
    }

    private Response a(Request request, WebResourceResponse webResourceResponse) {
        Response.Builder builderCode = new Response.Builder().request(request).protocol(Protocol.HTTP_2).message(webResourceResponse.getReasonPhrase()).code(webResourceResponse.getStatusCode());
        for (Map.Entry<String, String> entry : webResourceResponse.getResponseHeaders().entrySet()) {
            builderCode.addHeader(entry.getKey(), entry.getValue());
        }
        builderCode.body(a(webResourceResponse));
        return builderCode.build();
    }

    private WebResourceRequest b(Request request) {
        return new a(request);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        IQualtricsRequestInterceptor requestHandler = RequestInterceptorProvider.getInstance().getRequestHandler();
        Request request = chain.request();
        if (requestHandler == null) {
            return chain.proceed(request);
        }
        WebResourceResponse webResourceResponseHandleRequest = requestHandler.handleRequest(b(request), request.body() != null ? request.body().toString() : null);
        if (webResourceResponseHandleRequest != null) {
            return a(request, webResourceResponseHandleRequest);
        }
        B.a("null response returned from IQualtricsRequestInterceptor.");
        return a(request);
    }

    private ResponseBody a(WebResourceResponse webResourceResponse) {
        InputStream data = webResourceResponse.getData();
        String mimeType = webResourceResponse.getMimeType();
        String value = null;
        for (Map.Entry<String, String> entry : webResourceResponse.getResponseHeaders().entrySet()) {
            if (entry.getKey().equalsIgnoreCase(CONTENT_LENGTH)) {
                value = entry.getValue();
            }
            if (mimeType == null && entry.getKey().equalsIgnoreCase(CONTENT_TYPE)) {
                mimeType = entry.getValue();
            }
        }
        if (data != null) {
            return ResponseBody.create(mimeType != null ? MediaType.parse(mimeType) : null, value != null ? Integer.parseInt(value) : 0L, Okio.IsEnabledMessage(Okio.FlutterError(data)));
        }
        return null;
    }

    private Response a(Request request) {
        return new Response.Builder().request(request).protocol(Protocol.HTTP_2).message("").code(500).body(ResponseBody.create(null, 0L, Okio.IsEnabledMessage(Okio.FlutterError(new ByteArrayInputStream(new byte[0]))))).build();
    }
}
