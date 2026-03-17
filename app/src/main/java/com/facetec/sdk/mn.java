package com.facetec.sdk;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes4.dex */
public final class mn {
    private final nb a;
    private final List<Certificate> b;
    private final List<Certificate> c;
    public final mc e;

    public final List<Certificate> a() {
        return this.b;
    }

    private mn(nb nbVar, mc mcVar, List<Certificate> list, List<Certificate> list2) {
        this.a = nbVar;
        this.e = mcVar;
        this.b = list;
        this.c = list2;
    }

    public static mn e(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listEmptyList;
        List listEmptyList2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        mc mcVarB = mc.b(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        nb nbVarC = nb.c(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        if (peerCertificates != null) {
            listEmptyList = nh.c(peerCertificates);
        } else {
            listEmptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listEmptyList2 = nh.c(localCertificates);
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        return new mn(nbVarC, mcVarB, listEmptyList, listEmptyList2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof mn)) {
            return false;
        }
        mn mnVar = (mn) obj;
        return this.a.equals(mnVar.a) && this.e.equals(mnVar.e) && this.b.equals(mnVar.b) && this.c.equals(mnVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.e.hashCode();
        return ((((((iHashCode + 527) * 31) + iHashCode2) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
