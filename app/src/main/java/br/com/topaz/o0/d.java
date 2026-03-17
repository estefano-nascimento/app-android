package br.com.topaz.o0;

import com.dynatrace.android.callback.Callback;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    public interface a {
        void a(int i, byte[] bArr);

        void onFailure(int i);
    }

    public void b(String str, HashMap<String, String> map, String str2, a aVar) {
        a("POST", str, map, str2, aVar);
    }

    public m b(String str, HashMap<String, String> map, String str2) {
        return a("POST", str, map, str2);
    }

    public void a(String str, HashMap<String, String> map, String str2, a aVar) {
        a("GET", str, map, str2, aVar);
    }

    public m a(String str, HashMap<String, String> map, String str2) {
        return a("GET", str, map, str2);
    }

    private HttpsURLConnection b(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setRequestMethod(str);
        return httpsURLConnection;
    }

    private byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i = inputStream.read();
                if (i == -1) {
                    return byteArrayOutputStream.git add .ByteArray();
                }
                byteArrayOutputStream.write(i);
            } catch (IOException unused) {
                return new byte[0];
            }
        }
    }

    private void a(String str, String str2, HashMap<String, String> map, String str3, a aVar) {
        HttpURLConnection httpURLConnectionB = null;
        try {
            try {
                httpURLConnectionB = new URL(str2).getProtocol().equals("https") ? b(str, str2) : a(str, str2);
                if (map != null) {
                    for (String str4 : new ArrayList(map.keySet())) {
                        httpURLConnectionB.setRequestProperty(str4, map.get(str4));
                    }
                }
                if (str.equals("GET")) {
                    httpURLConnectionB.connect();
                }
                if (str.equals("POST")) {
                    DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream((URLConnection) httpURLConnectionB));
                    if (str3 == null) {
                        str3 = "";
                    }
                    dataOutputStream.writeBytes(str3);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                if (Callback.getResponseCode(httpURLConnectionB) < 200 || Callback.getResponseCode(httpURLConnectionB) >= 300) {
                    aVar.onFailure(Callback.getResponseCode(httpURLConnectionB));
                } else {
                    aVar.a(Callback.getResponseCode(httpURLConnectionB), a(Callback.getInputStream((URLConnection) httpURLConnectionB)));
                }
            } catch (IOException | NullPointerException unused) {
                aVar.onFailure(500);
                if (0 == 0) {
                    return;
                }
            }
            httpURLConnectionB.disconnect();
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnectionB.disconnect();
            }
            throw th;
        }
    }

    private HttpURLConnection a(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setRequestMethod(str);
        return httpURLConnection;
    }

    private m a(String str, String str2, HashMap<String, String> map, String str3) {
        HttpURLConnection httpURLConnectionB = null;
        try {
            try {
                httpURLConnectionB = new URL(str2).getProtocol().equals("https") ? b(str, str2) : a(str, str2);
                if (map != null) {
                    for (String str4 : new ArrayList(map.keySet())) {
                        httpURLConnectionB.setRequestProperty(str4, map.get(str4));
                    }
                }
                if (str.equals("GET")) {
                    httpURLConnectionB.connect();
                }
                if (str.equals("POST")) {
                    DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream((URLConnection) httpURLConnectionB));
                    if (str3 == null) {
                        str3 = "";
                    }
                    dataOutputStream.writeBytes(str3);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                m mVar = new m();
                mVar.a(Callback.getResponseCode(httpURLConnectionB));
                mVar.a(a(Callback.getInputStream((URLConnection) httpURLConnectionB)));
                mVar.a(httpURLConnectionB.getHeaderField("ETag"));
                httpURLConnectionB.disconnect();
                return mVar;
            } catch (IOException | NullPointerException unused) {
                m mVar2 = new m();
                mVar2.a(500);
                mVar2.a(new byte[0]);
                if (httpURLConnectionB != null) {
                    httpURLConnectionB.disconnect();
                }
                return mVar2;
            }
        } catch (Throwable th) {
            if (httpURLConnectionB != null) {
                httpURLConnectionB.disconnect();
            }
            throw th;
        }
    }
}
