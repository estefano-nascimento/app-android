package br.com.topaz.o0;

import br.com.topaz.f1.q;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.dynatrace.android.callback.Callback;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class b implements c {
    private q a = new q();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057 A[Catch: all -> 0x005f, IOException -> 0x0061, TryCatch #0 {IOException -> 0x0061, blocks: (B:4:0x0003, B:5:0x000d, B:8:0x0020, B:10:0x0047, B:12:0x0057, B:13:0x005b, B:9:0x0034), top: B:24:0x0003, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x005f, IOException -> 0x0061, TRY_LEAVE, TryCatch #0 {IOException -> 0x0061, blocks: (B:4:0x0003, B:5:0x000d, B:8:0x0020, B:10:0x0047, B:12:0x0057, B:13:0x005b, B:9:0x0034), top: B:24:0x0003, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[Catch: all -> 0x005f, IOException -> 0x0061, TRY_ENTER, TryCatch #0 {IOException -> 0x0061, blocks: (B:4:0x0003, B:5:0x000d, B:8:0x0020, B:10:0x0047, B:12:0x0057, B:13:0x005b, B:9:0x0034), top: B:24:0x0003, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[Catch: all -> 0x005f, IOException -> 0x0061, TryCatch #0 {IOException -> 0x0061, blocks: (B:4:0x0003, B:5:0x000d, B:8:0x0020, B:10:0x0047, B:12:0x0057, B:13:0x005b, B:9:0x0034), top: B:24:0x0003, outer: #1 }] */
    @Override // br.com.topaz.o0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r3, java.lang.String r4, boolean r5, br.com.topaz.o0.c.a r6) {
        /*
            r2 = this;
            r0 = 0
            if (r5 == 0) goto Ld
            java.net.CookieManager r5 = new java.net.CookieManager     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.net.CookiePolicy r1 = java.net.CookiePolicy.ACCEPT_ALL     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.<init>(r0, r1)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.net.CookieHandler.setDefault(r5)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
        Ld:
            java.net.URL r5 = new java.net.URL     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.lang.String r5 = r5.getProtocol()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.lang.String r1 = "https"
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.lang.String r1 = "GET"
            if (r5 == 0) goto L34
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.<init>()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.append(r3)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.append(r4)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            javax.net.ssl.HttpsURLConnection r3 = r2.c(r1, r3)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            goto L47
        L34:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.<init>()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.append(r3)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            r5.append(r4)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            java.net.HttpURLConnection r3 = r2.b(r1, r3)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
        L47:
            r0 = r3
            r0.connect()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            br.com.topaz.f1.q r3 = r2.a     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            int r4 = com.dynatrace.android.callback.Callback.getResponseCode(r0)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            boolean r3 = r3.c(r4)     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            if (r3 == 0) goto L5b
            r6.onSuccess()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            goto L66
        L5b:
            r6.a()     // Catch: java.lang.Throwable -> L5f java.io.IOException -> L61
            goto L66
        L5f:
            r3 = move-exception
            goto L6a
        L61:
            r6.a()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L69
        L66:
            r0.disconnect()
        L69:
            return
        L6a:
            if (r0 == 0) goto L6f
            r0.disconnect()
        L6f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.o0.b.a(java.lang.String, java.lang.String, boolean, br.com.topaz.o0.c$a):void");
    }

    @Override // br.com.topaz.o0.c
    public int a(String str, String str2) {
        HttpURLConnection httpURLConnectionC = null;
        try {
            httpURLConnectionC = new URL(str).getProtocol().equals("https") ? c("POST", str) : b("POST", str);
            httpURLConnectionC.setRequestProperty("Content-Type", NetworkingConstants.HeaderValues.CONTENT_TYPE_URL_ENCODED);
            DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream((URLConnection) httpURLConnectionC));
            dataOutputStream.writeBytes(str2);
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = Callback.getResponseCode(httpURLConnectionC);
            httpURLConnectionC.disconnect();
            return responseCode;
        } catch (IOException unused) {
            if (httpURLConnectionC == null) {
                return 0;
            }
            httpURLConnectionC.disconnect();
            return 0;
        } catch (Throwable th) {
            if (httpURLConnectionC != null) {
                httpURLConnectionC.disconnect();
            }
            throw th;
        }
    }

    private HttpsURLConnection c(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setRequestMethod(str);
        return httpsURLConnection;
    }

    private HttpURLConnection b(String str, String str2) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setRequestMethod(str);
        return httpURLConnection;
    }
}
