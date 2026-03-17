package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.net.http.SslCertificate;
import android.os.Build;
import com.pichillilorenzo.flutter_inappwebview_android.Util;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SslCertificateExt extends SslCertificate {
    public static Map<String, Object> toMap(SslCertificate sslCertificate) {
        HashMap map;
        HashMap map2;
        X509Certificate x509CertFromSslCertHack;
        byte[] encoded = null;
        if (sslCertificate == null) {
            return null;
        }
        SslCertificate.DName issuedBy = sslCertificate.getIssuedBy();
        if (issuedBy != null) {
            map = new HashMap();
            map.put("CName", issuedBy.getCName());
            map.put("DName", issuedBy.getDName());
            map.put("OName", issuedBy.getOName());
            map.put("UName", issuedBy.getUName());
        } else {
            map = null;
        }
        SslCertificate.DName issuedTo = sslCertificate.getIssuedTo();
        if (issuedTo != null) {
            map2 = new HashMap();
            map2.put("CName", issuedTo.getCName());
            map2.put("DName", issuedTo.getDName());
            map2.put("OName", issuedTo.getOName());
            map2.put("UName", issuedTo.getUName());
        } else {
            map2 = null;
        }
        try {
        } catch (CertificateEncodingException e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            x509CertFromSslCertHack = sslCertificate.getX509Certificate();
            if (x509CertFromSslCertHack != null) {
            }
            long time = sslCertificate.getValidNotAfterDate().getTime();
            long time2 = sslCertificate.getValidNotBeforeDate().getTime();
            HashMap map3 = new HashMap();
            map3.put("issuedBy", map);
            map3.put("issuedTo", map2);
            map3.put("validNotAfterDate", Long.valueOf(time));
            map3.put("validNotBeforeDate", Long.valueOf(time2));
            map3.put("x509Certificate", encoded);
            return map3;
        }
        x509CertFromSslCertHack = Util.getX509CertFromSslCertHack(sslCertificate);
        encoded = x509CertFromSslCertHack.getEncoded();
        long time3 = sslCertificate.getValidNotAfterDate().getTime();
        long time22 = sslCertificate.getValidNotBeforeDate().getTime();
        HashMap map32 = new HashMap();
        map32.put("issuedBy", map);
        map32.put("issuedTo", map2);
        map32.put("validNotAfterDate", Long.valueOf(time3));
        map32.put("validNotBeforeDate", Long.valueOf(time22));
        map32.put("x509Certificate", encoded);
        return map32;
    }

    private SslCertificateExt(X509Certificate x509Certificate) {
        super(x509Certificate);
    }
}
