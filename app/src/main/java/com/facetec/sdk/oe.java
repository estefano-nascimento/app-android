package com.facetec.sdk;

import com.google.common.net.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class oe implements mu {
    private final boolean a;
    public volatile boolean b;
    public volatile nu c;
    private final ms d;
    public Object e;

    public final boolean a() {
        return this.b;
    }

    public oe(ms msVar, boolean z) {
        this.d = msVar;
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0116 A[Catch: IOException -> 0x0244, TryCatch #0 {IOException -> 0x0244, blocks: (B:12:0x0060, B:14:0x0064, B:57:0x0116, B:59:0x011c, B:61:0x0124, B:63:0x0132, B:66:0x013a, B:68:0x0150, B:70:0x0156, B:72:0x0164, B:74:0x0170, B:80:0x0185, B:76:0x0176, B:78:0x0180, B:81:0x0194, B:83:0x019a, B:84:0x019f, B:29:0x008f, B:31:0x0097, B:33:0x00a3, B:35:0x00a9, B:37:0x00b3, B:39:0x00b9, B:40:0x00bf, B:42:0x00cb, B:43:0x00d7, B:44:0x00de, B:45:0x00df, B:47:0x00e5, B:49:0x00ef, B:51:0x00f8, B:52:0x00fe, B:53:0x0108, B:55:0x010e, B:106:0x023e, B:107:0x0243), top: B:129:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b0  */
    @Override // com.facetec.sdk.mu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facetec.sdk.mw e(com.facetec.sdk.mu.e r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oe.e(com.facetec.sdk.mu$e):com.facetec.sdk.mw");
    }

    private lz b(mv mvVar) {
        SSLSocketFactory sSLSocketFactoryI;
        HostnameVerifier hostnameVerifierF;
        me meVarH;
        if (mvVar.a()) {
            sSLSocketFactoryI = this.d.i();
            hostnameVerifierF = this.d.f();
            meVarH = this.d.h();
        } else {
            sSLSocketFactoryI = null;
            hostnameVerifierF = null;
            meVarH = null;
        }
        return new lz(mvVar.g(), mvVar.h(), this.d.d(), this.d.a(), sSLSocketFactoryI, hostnameVerifierF, meVarH, this.d.g(), this.d.e(), this.d.k(), this.d.o(), this.d.b());
    }

    private boolean c(IOException iOException, nu nuVar, boolean z, mx mxVar) {
        nuVar.a(iOException);
        if (this.d.l()) {
            return !(z && d(iOException, mxVar)) && d(iOException, z) && nuVar.c();
        }
        return false;
    }

    private static boolean d(IOException iOException, mx mxVar) {
        return (mxVar.b() instanceof oi) || (iOException instanceof FileNotFoundException);
    }

    private static boolean d(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private static int d(mw mwVar, int i) {
        String strB = mwVar.b(HttpHeaders.RETRY_AFTER);
        if (strB == null) {
            return i;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private static boolean e(mw mwVar, mv mvVar) {
        mv mvVarC = mwVar.d().c();
        return mvVarC.g().equals(mvVar.g()) && mvVarC.h() == mvVar.h() && mvVarC.c().equals(mvVar.c());
    }
}
