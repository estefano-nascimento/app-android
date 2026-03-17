package br.com.topaz.x0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.utils.OFDException;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b implements e {
    private Context a;
    private OFDException b;

    public String d(Signature signature) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(signature.toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : messageDigest.digest()) {
                stringBuffer.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return stringBuffer.toString().toUpperCase();
        } catch (Exception unused) {
            return null;
        }
    }

    public String c(Signature signature) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(signature.toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(String.format("%02X", Byte.valueOf(b)));
            }
            return sb.toString().toUpperCase();
        } catch (Exception unused) {
            return null;
        }
    }

    public String b(Signature signature) {
        try {
            return ((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()))).getIssuerDN().getName();
        } catch (CertificateException e) {
            this.b.b(e, "077");
            return "";
        }
    }

    @Override // br.com.topaz.x0.e
    public Signature[] a() {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
                return null;
            }
            return signatureArr;
        } catch (PackageManager.NameNotFoundException e) {
            this.b.b(e, "201");
            return null;
        }
    }

    @Override // br.com.topaz.x0.e
    public boolean a(Signature[] signatureArr, List<String> list) {
        boolean zB = b(signatureArr, new a(new v()).a());
        return !zB ? b(signatureArr, list) : zB;
    }

    @Override // br.com.topaz.x0.e
    public d a(Signature signature) {
        d dVar = new d();
        dVar.b(c(signature));
        dVar.c(d(signature));
        dVar.a(b(signature));
        dVar.a(1);
        return dVar;
    }

    private boolean b(Signature[] signatureArr, List<String> list) {
        if (list == null || list.isEmpty() || signatureArr == null || signatureArr.length == 0) {
            return false;
        }
        for (Signature signature : signatureArr) {
            if (!list.contains(d(signature)) && !list.contains(c(signature))) {
                return false;
            }
        }
        return true;
    }

    public b(Context context, OFDException oFDException) {
        this.a = context;
        this.b = oFDException;
    }
}
