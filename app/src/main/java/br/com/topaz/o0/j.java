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
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private long a;
    private long b;
    private long c;
    private br.com.topaz.a1.a d;
    private int e;

    public interface a {
        void a(b bVar);

        void b(b bVar);
    }

    public void a(List<String> list, Map<String, String> map, byte[] bArr, a aVar) {
        HttpURLConnection httpURLConnectionA;
        b bVarA;
        this.c = System.currentTimeMillis();
        int i = 0;
        do {
            httpURLConnectionA = a("POST", list.get(i), map, bArr);
            bVarA = a(httpURLConnectionA);
            i++;
            if (a(bVarA)) {
                break;
            }
        } while (i < list.size());
        if (this.d != null) {
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("rtdbs", Long.valueOf(this.b));
            map2.put("rtdhs", Long.valueOf(this.a));
            map2.put("rtdrt", Long.valueOf(System.currentTimeMillis() - this.c));
            this.d.a(map2);
        }
        if (a(bVarA)) {
            aVar.b(bVarA);
        } else {
            aVar.a(bVarA);
        }
        if (httpURLConnectionA != null) {
            httpURLConnectionA.disconnect();
        }
    }

    public void a(String str, Map<String, String> map, byte[] bArr, a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        a(arrayList, map, bArr, aVar);
    }

    public void a(String str, HashMap<String, String> map, a aVar) {
        b(str, map, aVar);
    }

    private void b(String str, HashMap<String, String> map, a aVar) {
        b bVar;
        HttpURLConnection httpURLConnectionA = a("GET", str, map, (byte[]) null);
        if (httpURLConnectionA != null) {
            bVar = a(httpURLConnectionA);
            if (a(bVar)) {
                aVar.b(bVar);
                return;
            }
        } else {
            bVar = new b();
            bVar.a = -55;
        }
        aVar.a(bVar);
    }

    private HttpsURLConnection b(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setReadTimeout(this.e);
        httpsURLConnection.setConnectTimeout(this.e);
        httpsURLConnection.setRequestMethod(str);
        return httpsURLConnection;
    }

    private byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i = inputStream.read();
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(i);
            } catch (IOException unused) {
                return new byte[0];
            }
        }
    }

    private boolean a(b bVar) {
        return bVar != null && bVar.c() >= 200 && bVar.c() < 300;
    }

    public static class b {
        int a = 0;
        byte[] b;
        Map<String, List<String>> c;

        public int c() {
            return this.a;
        }

        public byte[] b() {
            return this.b;
        }

        public Map<String, List<String>> a() {
            return this.c;
        }
    }

    private HttpURLConnection a(String str, String str2, Map<String, String> map, byte[] bArr) {
        HttpURLConnection httpURLConnectionB;
        try {
            httpURLConnectionB = new URL(str2).getProtocol().equals("https") ? b(str, str2) : a(str, str2);
            if (map != null) {
                try {
                    for (String str3 : new ArrayList(map.keySet())) {
                        httpURLConnectionB.setRequestProperty(str3, map.get(str3));
                    }
                    this.a = httpURLConnectionB.getRequestProperties().toString().length();
                } catch (IOException unused) {
                    if (httpURLConnectionB == null) {
                        return null;
                    }
                    httpURLConnectionB.disconnect();
                    return null;
                }
            }
            if (str.equals("POST")) {
                this.b = bArr.length;
                DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream((URLConnection) httpURLConnectionB));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
            }
            return httpURLConnectionB;
        } catch (IOException unused2) {
            httpURLConnectionB = null;
        }
    }

    private HttpURLConnection a(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setReadTimeout(this.e);
        httpURLConnection.setConnectTimeout(this.e);
        httpURLConnection.setRequestMethod(str);
        return httpURLConnection;
    }

    private b a(HttpURLConnection httpURLConnection) {
        b bVar = new b();
        try {
            bVar.c = httpURLConnection.getHeaderFields();
            bVar.a = Callback.getResponseCode(httpURLConnection);
            if (a(bVar)) {
                bVar.b = a(Callback.getInputStream((URLConnection) httpURLConnection));
            } else {
                bVar.b = a(httpURLConnection.getErrorStream());
            }
        } catch (Exception unused) {
            if (bVar.a == 0) {
                bVar.a = -55;
            }
        }
        return bVar;
    }

    public j(int i, br.com.topaz.a1.a aVar) {
        this.e = i == 0 ? 10000 : i;
        this.d = aVar;
    }

    public j(int i) {
        this.e = i == 0 ? 10000 : i;
    }
}
