package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.dynatrace.android.callback.HttpClientCallback;
import java.io.IOException;
import java.net.URI;
import java.util.Map;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpTrace;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class HttpClientStack implements HttpStack {
    protected final HttpClient IsEnabledMessage;

    private static void FlutterError(HttpUriRequest httpUriRequest, Map<String, String> map) {
        for (String str : map.keySet()) {
            httpUriRequest.setHeader(str, map.get(str));
        }
    }

    public static final class HttpPatch extends HttpEntityEnclosingRequestBase {
        public HttpPatch() {
        }

        public HttpPatch(String str) {
            setURI(URI.create(str));
        }
    }

    @Override // com.android.volley.toolbox.HttpStack
    public final org.apache.http.HttpResponse ColorUtilsCompanion(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError {
        HttpUriRequest httpUriRequest;
        switch (request.getMethod()) {
            case -1:
                byte[] postBody = request.getPostBody();
                if (postBody != null) {
                    HttpPost httpPost = new HttpPost(request.getUrl());
                    HttpClientCallback.newInstance(httpPost);
                    httpPost.addHeader("Content-Type", request.getPostBodyContentType());
                    httpPost.setEntity(new ByteArrayEntity(postBody));
                    httpUriRequest = httpPost;
                } else {
                    HttpGet httpGet = new HttpGet(request.getUrl());
                    HttpClientCallback.newInstance(httpGet);
                    httpUriRequest = httpGet;
                }
                break;
            case 0:
                HttpGet httpGet2 = new HttpGet(request.getUrl());
                HttpClientCallback.newInstance(httpGet2);
                httpUriRequest = httpGet2;
                break;
            case 1:
                HttpPost httpPost2 = new HttpPost(request.getUrl());
                HttpClientCallback.newInstance(httpPost2);
                httpPost2.addHeader("Content-Type", request.getBodyContentType());
                byte[] body = request.getBody();
                httpUriRequest = httpPost2;
                if (body != null) {
                    httpPost2.setEntity(new ByteArrayEntity(body));
                    httpUriRequest = httpPost2;
                }
                break;
            case 2:
                HttpPut httpPut = new HttpPut(request.getUrl());
                HttpClientCallback.newInstance(httpPut);
                httpPut.addHeader("Content-Type", request.getBodyContentType());
                byte[] body2 = request.getBody();
                httpUriRequest = httpPut;
                if (body2 != null) {
                    httpPut.setEntity(new ByteArrayEntity(body2));
                    httpUriRequest = httpPut;
                }
                break;
            case 3:
                HttpDelete httpDelete = new HttpDelete(request.getUrl());
                HttpClientCallback.newInstance(httpDelete);
                httpUriRequest = httpDelete;
                break;
            case 4:
                HttpHead httpHead = new HttpHead(request.getUrl());
                HttpClientCallback.newInstance(httpHead);
                httpUriRequest = httpHead;
                break;
            case 5:
                HttpOptions httpOptions = new HttpOptions(request.getUrl());
                HttpClientCallback.newInstance(httpOptions);
                httpUriRequest = httpOptions;
                break;
            case 6:
                HttpTrace httpTrace = new HttpTrace(request.getUrl());
                HttpClientCallback.newInstance(httpTrace);
                httpUriRequest = httpTrace;
                break;
            case 7:
                HttpPatch httpPatch = new HttpPatch(request.getUrl());
                HttpClientCallback.newInstance(httpPatch);
                httpPatch.addHeader("Content-Type", request.getBodyContentType());
                byte[] body3 = request.getBody();
                httpUriRequest = httpPatch;
                if (body3 != null) {
                    httpPatch.setEntity(new ByteArrayEntity(body3));
                    httpUriRequest = httpPatch;
                }
                break;
            default:
                throw new IllegalStateException("Unknown request method.");
        }
        FlutterError(httpUriRequest, map);
        FlutterError(httpUriRequest, request.getHeaders());
        HttpParams params = httpUriRequest.getParams();
        int timeoutMs = request.getTimeoutMs();
        HttpConnectionParams.setConnectionTimeout(params, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        HttpConnectionParams.setSoTimeout(params, timeoutMs);
        return HttpClientCallback.execute(this.IsEnabledMessage, httpUriRequest);
    }
}
