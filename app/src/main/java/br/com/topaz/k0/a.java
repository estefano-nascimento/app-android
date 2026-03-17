package br.com.topaz.k0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.k0.e;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private OFDException a;

    public String b(List<byte[]> list) {
        try {
            return (String) ((Map) a(list)).get("s2");
        } catch (Exception unused) {
            return null;
        }
    }

    public String b(String str) {
        try {
            return e.b(str, e.a.SHA256);
        } catch (Exception e) {
            this.a.b(e, "036");
            return "";
        }
    }

    public String a(String str) {
        try {
            return e.b(str, e.a.MD5);
        } catch (Exception e) {
            this.a.b(e, "036");
            return "";
        }
    }

    public Object a(List<byte[]> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (byte[] bArr : list) {
            try {
                X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(bArr));
                map.put("su", x509Certificate.getSubjectX500Principal().toString());
                map.put("is", x509Certificate.getIssuerX500Principal().toString());
                map.put("s2", e.a(bArr));
            } catch (CertificateException unused) {
                return null;
            }
        }
        return map;
    }

    public a(OFDException oFDException) {
        this.a = oFDException;
    }
}
