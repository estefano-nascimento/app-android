package br.com.topaz.f;

import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private b a;

    interface a {
        void a(b bVar);
    }

    public void a(String str, List<String> list, int i, a aVar) {
        b bVar;
        int i2;
        b bVar2 = new b();
        this.a = bVar2;
        bVar2.b(str);
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            httpsURLConnection.setReadTimeout(i);
            httpsURLConnection.connect();
            a(httpsURLConnection.getServerCertificates(), list, aVar);
        } catch (MalformedURLException unused) {
            bVar = this.a;
            i2 = 23;
            bVar.a(i2);
            aVar.a(this.a);
        } catch (SSLPeerUnverifiedException unused2) {
            bVar = this.a;
            i2 = 25;
            bVar.a(i2);
            aVar.a(this.a);
        } catch (IOException unused3) {
            bVar = this.a;
            i2 = 24;
            bVar.a(i2);
            aVar.a(this.a);
        }
    }

    private void a(Certificate[] certificateArr, List<String> list, a aVar) {
        for (Certificate certificate : certificateArr) {
            if (certificate instanceof X509Certificate) {
                try {
                    String strA = a((X509Certificate) certificate);
                    if (list.contains(strA)) {
                        return;
                    } else {
                        this.a.a(strA);
                    }
                } catch (NoSuchAlgorithmException | CertificateEncodingException unused) {
                    continue;
                }
            }
        }
        aVar.a(this.a);
    }

    private String a(byte[] bArr) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr[i2] = charArray[(b & 255) >>> 4];
            cArr[i2 + 1] = charArray[b & Ascii.SI];
        }
        return new String(cArr);
    }

    private String a(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
        messageDigest.update(x509Certificate.getEncoded());
        return a(messageDigest.digest()).toUpperCase();
    }
}
