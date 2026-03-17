package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import com.facetec.sdk.mj;
import com.facetec.sdk.mm;
import com.facetec.sdk.mo;
import com.facetec.sdk.mw;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class ms implements Cloneable {
    static final List<na> a = nh.c(na.HTTP_2, na.HTTP_1_1);
    static final List<mj> c = nh.c(mj.a, mj.e);
    private lx A;
    private boolean B;
    private mk C;
    private mq D;
    final List<mu> b;
    final List<mu> d;
    final mo.c e;

    @Nullable
    final ly f;
    public final lx g;

    @Nullable
    final no h;
    public final boolean i;
    public final boolean j;
    final int k;
    final int l;
    final int m;
    final int n;

    /* JADX INFO: renamed from: o */
    public final int f198o;
    private List<mj> p;

    @Nullable
    private Proxy q;
    private mh r;
    private ProxySelector s;
    private List<na> t;
    private SSLSocketFactory u;
    private HostnameVerifier v;
    private mi w;

    /* JADX INFO: renamed from: x */
    private pg f199x;
    private SocketFactory y;
    private me z;

    public final SocketFactory a() {
        return this.y;
    }

    public final ProxySelector b() {
        return this.s;
    }

    public final mi c() {
        return this.w;
    }

    public final mq d() {
        return this.D;
    }

    @Nullable
    public final Proxy e() {
        return this.q;
    }

    public final HostnameVerifier f() {
        return this.v;
    }

    public final lx g() {
        return this.A;
    }

    public final me h() {
        return this.z;
    }

    public final SSLSocketFactory i() {
        return this.u;
    }

    public final mk j() {
        return this.C;
    }

    public final List<na> k() {
        return this.t;
    }

    public final boolean l() {
        return this.B;
    }

    public final mh m() {
        return this.r;
    }

    public final List<mj> o() {
        return this.p;
    }

    static {
        nd.d = new nd() { // from class: com.facetec.sdk.ms.5
            AnonymousClass5() {
            }

            @Override // com.facetec.sdk.nd
            public final void c(mm.b bVar, String str, String str2) {
                bVar.a(str, str2);
            }

            @Override // com.facetec.sdk.nd
            public final boolean e(lz lzVar, lz lzVar2) {
                return lzVar.d(lzVar2);
            }

            @Override // com.facetec.sdk.nd
            public final nr c(mk mkVar) {
                return mkVar.c;
            }

            @Override // com.facetec.sdk.nd
            public final int d(mw.c cVar) {
                return cVar.d;
            }

            @Override // com.facetec.sdk.nd
            @Nullable
            public final IOException a(md mdVar, @Nullable IOException iOException) {
                return ((mz) mdVar).a(iOException);
            }

            @Override // com.facetec.sdk.nd
            public final void c(mm.b bVar, String str) {
                int iIndexOf = str.indexOf(Global.COLON, 1);
                if (iIndexOf != -1) {
                    bVar.a(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
                } else if (str.startsWith(Global.COLON)) {
                    bVar.a("", str.substring(1));
                } else {
                    bVar.a("", str);
                }
            }

            @Override // com.facetec.sdk.nd
            public final boolean c(mk mkVar, nl nlVar) {
                if (!mk.i && !Thread.holdsLock(mkVar)) {
                    throw new AssertionError();
                }
                if (nlVar.g || mkVar.d == 0) {
                    mkVar.a.remove(nlVar);
                    return true;
                }
                mkVar.notifyAll();
                return false;
            }

            @Override // com.facetec.sdk.nd
            public final nl a(mk mkVar, lz lzVar, nu nuVar, nc ncVar) {
                if (!mk.i && !Thread.holdsLock(mkVar)) {
                    throw new AssertionError();
                }
                for (nl nlVar : mkVar.a) {
                    if (nlVar.a(lzVar, ncVar)) {
                        nuVar.e(nlVar, true);
                        return nlVar;
                    }
                }
                return null;
            }

            @Override // com.facetec.sdk.nd
            public final Socket e(mk mkVar, lz lzVar, nu nuVar) {
                if (!mk.i && !Thread.holdsLock(mkVar)) {
                    throw new AssertionError();
                }
                for (nl nlVar : mkVar.a) {
                    if (nlVar.a(lzVar, null) && nlVar.b() && nlVar != nuVar.a()) {
                        if (!nu.g && !Thread.holdsLock(nuVar.e)) {
                            throw new AssertionError();
                        }
                        if (nuVar.j != null || nuVar.a.f204o.size() != 1) {
                            throw new IllegalStateException();
                        }
                        Reference<nu> reference = nuVar.a.f204o.get(0);
                        Socket socketD = nuVar.d(true, false, false);
                        nuVar.a = nlVar;
                        nlVar.f204o.add(reference);
                        return socketD;
                    }
                }
                return null;
            }

            @Override // com.facetec.sdk.nd
            public final void d(mk mkVar, nl nlVar) {
                if (!mk.i && !Thread.holdsLock(mkVar)) {
                    throw new AssertionError();
                }
                if (!mkVar.h) {
                    mkVar.h = true;
                    mk.e.execute(mkVar.b);
                }
                mkVar.a.add(nlVar);
            }

            @Override // com.facetec.sdk.nd
            public final void b(mj mjVar, SSLSocket sSLSocket, boolean z) throws Throwable {
                String[] enabledCipherSuites;
                String[] enabledProtocols;
                if (mjVar.b != null) {
                    enabledCipherSuites = nh.c(mc.e, sSLSocket.getEnabledCipherSuites(), mjVar.b);
                } else {
                    enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                }
                if (mjVar.h != null) {
                    enabledProtocols = nh.c(nh.i, sSLSocket.getEnabledProtocols(), mjVar.h);
                } else {
                    enabledProtocols = sSLSocket.getEnabledProtocols();
                }
                String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                int iA = nh.a(mc.e, supportedCipherSuites, "TLS_FALLBACK_SCSV");
                if (z && iA != -1) {
                    enabledCipherSuites = nh.c(enabledCipherSuites, supportedCipherSuites[iA]);
                }
                mj mjVarE = new mj.b(mjVar).c(enabledCipherSuites).b(enabledProtocols).e();
                if (mjVarE.h != null) {
                    sSLSocket.setEnabledProtocols(mjVarE.h);
                }
                if (mjVarE.b != null) {
                    sSLSocket.setEnabledCipherSuites(mjVarE.b);
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ms$5 */
    final class AnonymousClass5 extends nd {
        AnonymousClass5() {
        }

        @Override // com.facetec.sdk.nd
        public final void c(mm.b bVar, String str, String str2) {
            bVar.a(str, str2);
        }

        @Override // com.facetec.sdk.nd
        public final boolean e(lz lzVar, lz lzVar2) {
            return lzVar.d(lzVar2);
        }

        @Override // com.facetec.sdk.nd
        public final nr c(mk mkVar) {
            return mkVar.c;
        }

        @Override // com.facetec.sdk.nd
        public final int d(mw.c cVar) {
            return cVar.d;
        }

        @Override // com.facetec.sdk.nd
        @Nullable
        public final IOException a(md mdVar, @Nullable IOException iOException) {
            return ((mz) mdVar).a(iOException);
        }

        @Override // com.facetec.sdk.nd
        public final void c(mm.b bVar, String str) {
            int iIndexOf = str.indexOf(Global.COLON, 1);
            if (iIndexOf != -1) {
                bVar.a(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            } else if (str.startsWith(Global.COLON)) {
                bVar.a("", str.substring(1));
            } else {
                bVar.a("", str);
            }
        }

        @Override // com.facetec.sdk.nd
        public final boolean c(mk mkVar, nl nlVar) {
            if (!mk.i && !Thread.holdsLock(mkVar)) {
                throw new AssertionError();
            }
            if (nlVar.g || mkVar.d == 0) {
                mkVar.a.remove(nlVar);
                return true;
            }
            mkVar.notifyAll();
            return false;
        }

        @Override // com.facetec.sdk.nd
        public final nl a(mk mkVar, lz lzVar, nu nuVar, nc ncVar) {
            if (!mk.i && !Thread.holdsLock(mkVar)) {
                throw new AssertionError();
            }
            for (nl nlVar : mkVar.a) {
                if (nlVar.a(lzVar, ncVar)) {
                    nuVar.e(nlVar, true);
                    return nlVar;
                }
            }
            return null;
        }

        @Override // com.facetec.sdk.nd
        public final Socket e(mk mkVar, lz lzVar, nu nuVar) {
            if (!mk.i && !Thread.holdsLock(mkVar)) {
                throw new AssertionError();
            }
            for (nl nlVar : mkVar.a) {
                if (nlVar.a(lzVar, null) && nlVar.b() && nlVar != nuVar.a()) {
                    if (!nu.g && !Thread.holdsLock(nuVar.e)) {
                        throw new AssertionError();
                    }
                    if (nuVar.j != null || nuVar.a.f204o.size() != 1) {
                        throw new IllegalStateException();
                    }
                    Reference<nu> reference = nuVar.a.f204o.get(0);
                    Socket socketD = nuVar.d(true, false, false);
                    nuVar.a = nlVar;
                    nlVar.f204o.add(reference);
                    return socketD;
                }
            }
            return null;
        }

        @Override // com.facetec.sdk.nd
        public final void d(mk mkVar, nl nlVar) {
            if (!mk.i && !Thread.holdsLock(mkVar)) {
                throw new AssertionError();
            }
            if (!mkVar.h) {
                mkVar.h = true;
                mk.e.execute(mkVar.b);
            }
            mkVar.a.add(nlVar);
        }

        @Override // com.facetec.sdk.nd
        public final void b(mj mjVar, SSLSocket sSLSocket, boolean z) throws Throwable {
            String[] enabledCipherSuites;
            String[] enabledProtocols;
            if (mjVar.b != null) {
                enabledCipherSuites = nh.c(mc.e, sSLSocket.getEnabledCipherSuites(), mjVar.b);
            } else {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            if (mjVar.h != null) {
                enabledProtocols = nh.c(nh.i, sSLSocket.getEnabledProtocols(), mjVar.h);
            } else {
                enabledProtocols = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            int iA = nh.a(mc.e, supportedCipherSuites, "TLS_FALLBACK_SCSV");
            if (z && iA != -1) {
                enabledCipherSuites = nh.c(enabledCipherSuites, supportedCipherSuites[iA]);
            }
            mj mjVarE = new mj.b(mjVar).c(enabledCipherSuites).b(enabledProtocols).e();
            if (mjVarE.h != null) {
                sSLSocket.setEnabledProtocols(mjVarE.h);
            }
            if (mjVarE.b != null) {
                sSLSocket.setEnabledCipherSuites(mjVarE.b);
            }
        }
    }

    public ms() {
        this(new a());
    }

    ms(a aVar) {
        boolean z;
        this.r = aVar.a;
        this.q = aVar.d;
        this.t = aVar.b;
        this.p = aVar.c;
        this.b = nh.e(aVar.e);
        this.d = nh.e(aVar.f);
        this.e = aVar.j;
        this.s = aVar.i;
        this.w = aVar.g;
        this.f = aVar.h;
        this.h = aVar.k;
        this.y = aVar.f200o;
        Iterator<mj> it = this.p.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().d;
            }
        }
        if (aVar.n != null || !z) {
            this.u = aVar.n;
            this.f199x = aVar.m;
        } else {
            X509TrustManager x509TrustManagerE = nh.e();
            this.u = a(x509TrustManagerE);
            this.f199x = pa.d().a(x509TrustManagerE);
        }
        if (this.u != null) {
            pa.d().e(this.u);
        }
        this.v = aVar.l;
        me meVar = aVar.t;
        pg pgVar = this.f199x;
        this.z = nh.d(meVar.d, pgVar) ? meVar : new me(meVar.e, pgVar);
        this.A = aVar.p;
        this.g = aVar.r;
        this.C = aVar.q;
        this.D = aVar.s;
        this.i = aVar.v;
        this.j = aVar.w;
        this.B = aVar.f201x;
        this.l = aVar.y;
        this.n = aVar.u;
        this.m = aVar.C;
        this.k = aVar.A;
        this.f198o = aVar.B;
        if (this.b.contains(null)) {
            StringBuilder sb = new StringBuilder("Null interceptor: ");
            sb.append(this.b);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d.contains(null)) {
            StringBuilder sb2 = new StringBuilder("Null network interceptor: ");
            sb2.append(this.d);
            throw new IllegalStateException(sb2.toString());
        }
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextB = pa.d().b();
            sSLContextB.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextB.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw nh.d("No System TLS", (Exception) e);
        }
    }

    public final md d(mx mxVar) {
        return mz.a(this, mxVar, false);
    }

    public static final class a {
        public int A;
        int B;
        public int C;

        @Nullable
        Proxy d;
        mi g;

        @Nullable
        ly h;
        ProxySelector i;

        @Nullable
        no k;
        HostnameVerifier l;

        @Nullable
        pg m;

        @Nullable
        SSLSocketFactory n;

        /* JADX INFO: renamed from: o */
        SocketFactory f200o;
        lx p;
        mk q;
        lx r;
        mq s;
        public me t;
        public int u;
        boolean v;
        boolean w;

        /* JADX INFO: renamed from: x */
        boolean f201x;
        int y;
        final List<mu> e = new ArrayList();
        final List<mu> f = new ArrayList();
        mh a = new mh();
        List<na> b = ms.a;
        List<mj> c = ms.c;
        mo.c j = mo.a(mo.c);

        public a() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.i = proxySelector;
            if (proxySelector == null) {
                this.i = new pc();
            }
            this.g = mi.a;
            this.f200o = SocketFactory.getDefault();
            this.l = pf.d;
            this.t = me.c;
            this.p = lx.c;
            this.r = lx.c;
            this.q = new mk();
            this.s = mq.b;
            this.v = true;
            this.w = true;
            this.f201x = true;
            this.y = 0;
            this.u = 10000;
            this.C = 10000;
            this.A = 10000;
            this.B = 0;
        }

        public final ms b() {
            return new ms(this);
        }
    }
}
