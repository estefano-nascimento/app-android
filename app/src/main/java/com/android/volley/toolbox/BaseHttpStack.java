package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.Request;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseHttpStack implements HttpStack {
    public abstract HttpResponse IsEnabledMessageCompanion(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError;

    @Override // com.android.volley.toolbox.HttpStack
    @Deprecated
    public final org.apache.http.HttpResponse ColorUtilsCompanion(Request<?> request, Map<String, String> map) throws IOException, AuthFailureError {
        HttpResponse httpResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(request, map);
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new BasicStatusLine(new ProtocolVersion("HTTP", 1, 1), httpResponseIsEnabledMessageCompanion.ColorUtilsCompanion, ""));
        ArrayList arrayList = new ArrayList();
        for (Header header : Collections.unmodifiableList(httpResponseIsEnabledMessageCompanion.IsEnabledMessageCompanion)) {
            arrayList.add(new BasicHeader(header.getName(), header.getValue()));
        }
        basicHttpResponse.setHeaders((org.apache.http.Header[]) arrayList.toArray(new org.apache.http.Header[0]));
        InputStream byteArrayInputStream = httpResponseIsEnabledMessageCompanion.FlutterError;
        if (byteArrayInputStream == null) {
            byteArrayInputStream = httpResponseIsEnabledMessageCompanion.ColorUtils != null ? new ByteArrayInputStream(httpResponseIsEnabledMessageCompanion.ColorUtils) : null;
        }
        if (byteArrayInputStream != null) {
            BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
            basicHttpEntity.setContent(byteArrayInputStream);
            basicHttpEntity.setContentLength(httpResponseIsEnabledMessageCompanion.IsEnabledMessage);
            basicHttpResponse.setEntity(basicHttpEntity);
        }
        return basicHttpResponse;
    }
}
