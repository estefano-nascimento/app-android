package com.tencent.cloud.ai.network.okhttp3.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends c {
    public final e FlutterError;

    public a(e eVar) {
        this.FlutterError = eVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.tls.c
    public final List<Certificate> IsEnabledMessage(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Certificate) arrayDeque.removeFirst());
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate x509CertificateIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(x509Certificate);
            if (x509CertificateIsEnabledMessageCompanion == null) {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (ColorUtils(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z) {
                    return arrayList;
                }
                StringBuilder sb = new StringBuilder("Failed to find a trusted cert that signed ");
                sb.append(x509Certificate);
                throw new SSLPeerUnverifiedException(sb.toString());
            }
            if (arrayList.size() > 1 || !x509Certificate.equals(x509CertificateIsEnabledMessageCompanion)) {
                arrayList.add(x509CertificateIsEnabledMessageCompanion);
            }
            if (ColorUtils(x509CertificateIsEnabledMessageCompanion, x509CertificateIsEnabledMessageCompanion)) {
                return arrayList;
            }
            z = true;
        }
        StringBuilder sb2 = new StringBuilder("Certificate chain too long: ");
        sb2.append(arrayList);
        throw new SSLPeerUnverifiedException(sb2.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && ((a) obj).FlutterError.equals(this.FlutterError);
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    private static boolean ColorUtils(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
