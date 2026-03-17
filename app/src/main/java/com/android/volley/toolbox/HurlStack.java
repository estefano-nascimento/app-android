package com.android.volley.toolbox;

import com.android.volley.Header;
import com.android.volley.Request;
import com.dynatrace.android.callback.Callback;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class HurlStack extends BaseHttpStack {
    private final SSLSocketFactory ColorUtilsCompanion;
    private final UrlRewriter FlutterError;

    public interface UrlRewriter extends com.android.volley.toolbox.UrlRewriter {
    }

    public HurlStack() {
        this((byte) 0);
    }

    private HurlStack(byte b) {
        this((UrlRewriter) null);
    }

    private HurlStack(UrlRewriter urlRewriter) {
        this.FlutterError = null;
        this.ColorUtilsCompanion = null;
    }

    @Override // com.android.volley.toolbox.BaseHttpStack
    public final HttpResponse IsEnabledMessageCompanion(Request<?> request, Map<String, String> map) throws Throwable {
        SSLSocketFactory sSLSocketFactory;
        String url = request.getUrl();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(request.getHeaders());
        UrlRewriter urlRewriter = this.FlutterError;
        if (urlRewriter != null) {
            String strIsEnabledMessage = urlRewriter.IsEnabledMessage();
            if (strIsEnabledMessage == null) {
                StringBuilder sb = new StringBuilder("URL blocked by rewriter: ");
                sb.append(url);
                throw new IOException(sb.toString());
            }
            url = strIsEnabledMessage;
        }
        URL url2 = new URL(url);
        URLConnection uRLConnectionOpenConnection = url2.openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int timeoutMs = request.getTimeoutMs();
        httpURLConnection.setConnectTimeout(timeoutMs);
        httpURLConnection.setReadTimeout(timeoutMs);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url2.getProtocol()) && (sSLSocketFactory = this.ColorUtilsCompanion) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            switch (request.getMethod()) {
                case -1:
                    byte[] postBody = request.getPostBody();
                    if (postBody != null) {
                        httpURLConnection.setRequestMethod("POST");
                        ColorUtils(httpURLConnection, request, postBody);
                    }
                    break;
                case 0:
                    httpURLConnection.setRequestMethod("GET");
                    break;
                case 1:
                    httpURLConnection.setRequestMethod("POST");
                    byte[] body = request.getBody();
                    if (body != null) {
                        ColorUtils(httpURLConnection, request, body);
                    }
                    break;
                case 2:
                    httpURLConnection.setRequestMethod("PUT");
                    byte[] body2 = request.getBody();
                    if (body2 != null) {
                        ColorUtils(httpURLConnection, request, body2);
                    }
                    break;
                case 3:
                    httpURLConnection.setRequestMethod("DELETE");
                    break;
                case 4:
                    httpURLConnection.setRequestMethod("HEAD");
                    break;
                case 5:
                    httpURLConnection.setRequestMethod("OPTIONS");
                    break;
                case 6:
                    httpURLConnection.setRequestMethod("TRACE");
                    break;
                case 7:
                    httpURLConnection.setRequestMethod("PATCH");
                    byte[] body3 = request.getBody();
                    if (body3 != null) {
                        ColorUtils(httpURLConnection, request, body3);
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
            int responseCode = Callback.getResponseCode(httpURLConnection);
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (request.getMethod() == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                HttpResponse httpResponse = new HttpResponse(responseCode, ColorUtils(httpURLConnection.getHeaderFields()));
                httpURLConnection.disconnect();
                return httpResponse;
            }
            try {
                return new HttpResponse(responseCode, ColorUtils(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new UrlConnectionInputStream(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static List<Header> ColorUtils(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new Header(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    static class UrlConnectionInputStream extends FilterInputStream {
        private final HttpURLConnection IsEnabledMessage;

        UrlConnectionInputStream(HttpURLConnection httpURLConnection) {
            super(HurlStack.FlutterError(httpURLConnection));
            this.IsEnabledMessage = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.IsEnabledMessage.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream FlutterError(HttpURLConnection httpURLConnection) {
        try {
            return Callback.getInputStream(httpURLConnection);
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private static void ColorUtils(HttpURLConnection httpURLConnection, Request<?> request, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", request.getBodyContentType());
        }
        int length = bArr.length;
        DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream(httpURLConnection));
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }
}
