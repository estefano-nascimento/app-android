package com.tencent.cloud.ai.network.okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes10.dex */
public final class n {
    public final List<Certificate> ColorUtils;
    public final List<Certificate> ColorUtilsCompanion;
    public final t IsEnabledMessage;
    public final g IsEnabledMessageCompanion;

    private n(t tVar, g gVar, List<Certificate> list, List<Certificate> list2) {
        this.IsEnabledMessage = tVar;
        this.IsEnabledMessageCompanion = gVar;
        this.ColorUtilsCompanion = list;
        this.ColorUtils = list2;
    }

    public static n IsEnabledMessageCompanion(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        g gVarFlutterError = g.FlutterError(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        t tVarFlutterError = t.FlutterError(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listIsEnabledMessageCompanion = peerCertificates != null ? com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new n(tVarFlutterError, gVarFlutterError, listIsEnabledMessageCompanion, localCertificates != null ? com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(localCertificates) : Collections.emptyList());
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.IsEnabledMessage.equals(nVar.IsEnabledMessage) && this.IsEnabledMessageCompanion.equals(nVar.IsEnabledMessageCompanion) && this.ColorUtilsCompanion.equals(nVar.ColorUtilsCompanion) && this.ColorUtils.equals(nVar.ColorUtils);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        return ((((((iHashCode + 527) * 31) + iHashCode2) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.IsEnabledMessage);
        sb.append(" cipherSuite=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(" peerCertificates=");
        sb.append(ColorUtils(this.ColorUtilsCompanion));
        sb.append(" localCertificates=");
        sb.append(ColorUtils(this.ColorUtils));
        sb.append('}');
        return sb.toString();
    }

    private static List<String> ColorUtils(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }
}
