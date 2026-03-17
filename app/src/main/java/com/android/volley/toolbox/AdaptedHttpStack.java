package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes9.dex */
class AdaptedHttpStack extends BaseHttpStack {
    private final HttpStack FlutterError;

    @Override // com.android.volley.toolbox.BaseHttpStack
    public final HttpResponse IsEnabledMessageCompanion(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError {
        try {
            org.apache.http.HttpResponse httpResponseColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(request, map);
            int statusCode = httpResponseColorUtilsCompanion.getStatusLine().getStatusCode();
            Header[] allHeaders = httpResponseColorUtilsCompanion.getAllHeaders();
            ArrayList arrayList = new ArrayList(allHeaders.length);
            for (Header header : allHeaders) {
                arrayList.add(new com.android.volley.Header(header.getName(), header.getValue()));
            }
            if (httpResponseColorUtilsCompanion.getEntity() == null) {
                return new HttpResponse(statusCode, arrayList);
            }
            long contentLength = httpResponseColorUtilsCompanion.getEntity().getContentLength();
            if (((int) contentLength) != contentLength) {
                StringBuilder sb = new StringBuilder("Response too large: ");
                sb.append(contentLength);
                throw new IOException(sb.toString());
            }
            return new HttpResponse(statusCode, arrayList, (int) httpResponseColorUtilsCompanion.getEntity().getContentLength(), httpResponseColorUtilsCompanion.getEntity().getContent());
        } catch (ConnectTimeoutException e) {
            throw new SocketTimeoutException(e.getMessage());
        }
    }
}
