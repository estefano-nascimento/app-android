package br.com.topaz.o0;

import br.com.topaz.f1.q;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.h0;
import br.com.topaz.o0.l;
import com.dynatrace.android.callback.Callback;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class k implements l {
    private PreferenceStorage a;
    private q b = new q();

    @Override // br.com.topaz.o0.l
    public void h(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("apdw.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void g(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("nfl.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void f(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("configuration.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void e(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("asw.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void d(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("dlr2.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void c(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("bgpList.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void b(String str, l.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("apr.json");
        a(sb.toString(), aVar);
    }

    @Override // br.com.topaz.o0.l
    public void a(String str, l.e eVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("senderWLS.json");
        a(sb.toString(), new b(eVar));
    }

    @Override // br.com.topaz.o0.l
    public void a(String str, l.d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("senderBLS.json");
        a(sb.toString(), new a(dVar));
    }

    @Override // br.com.topaz.o0.l
    public void a(String str, l.c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("urlsWLS.json");
        a(sb.toString(), new d(cVar));
    }

    @Override // br.com.topaz.o0.l
    public void a(String str, l.b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("urlsBLS.json");
        a(sb.toString(), new c(bVar));
    }

    @Override // br.com.topaz.o0.l
    public void a(String str, l.a aVar) {
        a(str, aVar, a(str));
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

    class a implements l.a {
        final /* synthetic */ l.d a;

        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            this.a.a(bArr);
        }

        a(l.d dVar) {
            this.a = dVar;
        }
    }

    class b implements l.a {
        final /* synthetic */ l.e a;

        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            this.a.a(bArr);
        }

        b(l.e eVar) {
            this.a = eVar;
        }
    }

    class c implements l.a {
        final /* synthetic */ l.b a;

        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            this.a.a(bArr);
        }

        c(l.b bVar) {
            this.a = bVar;
        }
    }

    class d implements l.a {
        final /* synthetic */ l.c a;

        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            this.a.a(bArr);
        }

        d(l.c cVar) {
            this.a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, l.a aVar) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                URL url = new URL(str);
                if (url.getProtocol().equals("https")) {
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    Callback.openConnection(uRLConnectionOpenConnection);
                    httpURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                } else {
                    URLConnection uRLConnectionOpenConnection2 = url.openConnection();
                    Callback.openConnection(uRLConnectionOpenConnection2);
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
                }
                httpURLConnection2 = httpURLConnection;
                try {
                    httpURLConnection2.setRequestProperty("If-None-Match", this.a.e(str2));
                } catch (Exception unused) {
                }
                httpURLConnection2.setReadTimeout(10000);
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.connect();
                if (this.b.b(Callback.getResponseCode(httpURLConnection2))) {
                    this.a.a(str2, httpURLConnection2.getHeaderField("ETag"));
                    aVar.b(a(Callback.getInputStream((URLConnection) httpURLConnection2)));
                } else if (this.b.a(Callback.getResponseCode(httpURLConnection2))) {
                    aVar.a(a(Callback.getInputStream((URLConnection) httpURLConnection2)));
                } else {
                    aVar.a();
                }
            } catch (Exception unused2) {
                aVar.a();
                if (0 == 0) {
                    return;
                }
            }
            httpURLConnection2.disconnect();
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    private void a(final String str, final l.a aVar, final String str2) {
        new Thread(new Runnable() { // from class: br.com.topaz.o0.k$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, str2, aVar);
            }
        }).start();
    }

    private String a(String str) {
        try {
            String path = new URI(str).getPath();
            String strSubstring = path.substring(path.lastIndexOf(47) + 1);
            StringBuilder sb = new StringBuilder("etag_");
            sb.append(strSubstring);
            return sb.toString();
        } catch (URISyntaxException unused) {
            return str;
        }
    }

    public k(h0 h0Var) {
        this.a = h0Var;
    }
}
