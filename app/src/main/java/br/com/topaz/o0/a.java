package br.com.topaz.o0;

import br.com.topaz.o0.g;
import com.dynatrace.android.callback.Callback;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class a implements e {
    private long a;
    private long b;
    private long c;

    @Override // br.com.topaz.o0.e
    public long c() {
        return this.b;
    }

    @Override // br.com.topaz.o0.e
    public long b() {
        return this.a;
    }

    protected HttpURLConnection a(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            return (HttpURLConnection) uRLConnectionOpenConnection;
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder("Failed to open HTTP connection to: ");
            sb.append(str);
            throw new f(sb.toString(), e);
        }
    }

    @Override // br.com.topaz.o0.e
    public long a() {
        return this.c;
    }

    @Override // br.com.topaz.o0.e
    public int a(String str, String str2, List<g.a> list, String str3, String str4, int i) throws Exception {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("===");
        sb.append(UUID.randomUUID());
        sb.append("===");
        String string = sb.toString();
        HttpURLConnection httpURLConnectionA = a(str);
        a(httpURLConnectionA, string, str2, str3, str4);
        this.b = httpURLConnectionA.getRequestProperties().toString().length();
        OutputStream outputStream = Callback.getOutputStream((URLConnection) httpURLConnectionA);
        try {
            PrintWriter printWriter = new PrintWriter(outputStream, true);
            try {
                for (g.a aVar : list) {
                    a(printWriter, outputStream, string, aVar);
                    this.a += (long) aVar.a.length;
                }
                printWriter.append("--").append((CharSequence) string).append((CharSequence) "--").append((CharSequence) "\r\n");
                printWriter.flush();
                printWriter.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = Callback.getResponseCode(httpURLConnectionA);
                this.c = System.currentTimeMillis() - jCurrentTimeMillis;
                httpURLConnectionA.disconnect();
                return responseCode;
            } finally {
            }
        } finally {
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str, String str2, String str3, String str4) {
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        StringBuilder sb = new StringBuilder("multipart/form-data; boundary=");
        sb.append(str);
        httpURLConnection.setRequestProperty("Content-Type", sb.toString());
        httpURLConnection.setRequestProperty("x-idn-o", str3);
        httpURLConnection.setRequestProperty("x-idn-u", str2);
        httpURLConnection.setRequestProperty("x-ci-id", "1");
        httpURLConnection.setRequestProperty("x-k-id", str4);
    }

    private void a(PrintWriter printWriter, OutputStream outputStream, String str, g.a aVar) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(str);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(aVar.c);
        sb.append("\"; filename=\"");
        sb.append(aVar.b);
        sb.append("\"\r\nContent-Type: application/octet-stream\r\n\r\n");
        printWriter.append((CharSequence) sb);
        printWriter.flush();
        outputStream.write(aVar.a);
        outputStream.flush();
        printWriter.append("\r\n");
        printWriter.flush();
    }
}
