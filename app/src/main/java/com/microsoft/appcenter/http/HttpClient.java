package com.microsoft.appcenter.http;

import java.io.Closeable;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public interface HttpClient extends Closeable {

    public interface CallTemplate {
        void ColorUtils(URL url, Map<String, String> map);

        String FlutterError() throws JSONException;
    }

    void FlutterError();

    ServiceCall IsEnabledMessage(String str, String str2, Map<String, String> map, CallTemplate callTemplate, ServiceCallback serviceCallback);
}
