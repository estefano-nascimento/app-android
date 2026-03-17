package com.tencent.turingcam;

import com.dynatrace.android.callback.Callback;
import com.google.common.net.HttpHeaders;
import com.tencent.turingcam.A48DB;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class HnGHR {
    public static A48DB a(com.tencent.turingface.sdk.mfa_pri.SkEpO skEpO, URL url, Map<String, String> map) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, "Turing");
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "utf-8");
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setRequestMethod(skEpO.b);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(skEpO.d);
                httpURLConnection.setReadTimeout(skEpO.e);
                httpURLConnection.setInstanceFollowRedirects(skEpO.f);
                A48DB.spXPg spxpg = new A48DB.spXPg();
                int responseCode = Callback.getResponseCode(httpURLConnection);
                if (responseCode != 200) {
                    if (responseCode != 305) {
                        switch (responseCode) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                spxpg.a = responseCode;
                                A48DB a48db = new A48DB(spxpg);
                                try {
                                    httpURLConnection.disconnect();
                                    break;
                                } catch (Throwable unused) {
                                }
                                return a48db;
                        }
                    }
                    spxpg.a = responseCode;
                    spxpg.d = true;
                    spxpg.c = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                    A48DB a48db2 = new A48DB(spxpg);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused2) {
                    }
                    return a48db2;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(Callback.getInputStream(httpURLConnection));
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    fenkF.a(bufferedInputStream2, byteArrayOutputStream);
                    URL url2 = httpURLConnection.getURL();
                    if (!url.getHost().equals(url2.getHost())) {
                        spxpg.d = true;
                        spxpg.c = url2.toString();
                    }
                    spxpg.b = byteArrayOutputStream.toByteArray();
                    A48DB a48db3 = new A48DB(spxpg);
                    fenkF.a(bufferedInputStream2);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused3) {
                    }
                    return a48db3;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    fenkF.a(bufferedInputStream);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }
}
