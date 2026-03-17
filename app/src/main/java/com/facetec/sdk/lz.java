package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import com.facetec.sdk.mv;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class lz {

    @Nullable
    public final Proxy a;
    private mv b;
    public SocketFactory c;
    public final List<mj> d;

    @Nullable
    final SSLSocketFactory e;
    private List<na> f;
    private lx g;
    private ProxySelector h;

    @Nullable
    private HostnameVerifier i;
    private mq j;

    /* JADX INFO: renamed from: o */
    @Nullable
    private me f194o;

    public final lx a() {
        return this.g;
    }

    public final mv b() {
        return this.b;
    }

    public final ProxySelector c() {
        return this.h;
    }

    public final mq d() {
        return this.j;
    }

    public final List<na> e() {
        return this.f;
    }

    @Nullable
    public final me f() {
        return this.f194o;
    }

    @Nullable
    public final SSLSocketFactory i() {
        return this.e;
    }

    @Nullable
    public final HostnameVerifier j() {
        return this.i;
    }

    public lz(String str, int i, mq mqVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable me meVar, lx lxVar, @Nullable Proxy proxy, List<na> list, List<mj> list2, ProxySelector proxySelector) {
        mv.d dVar = new mv.d();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            dVar.e = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            dVar.e = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String str3 = (String) mv.d.e(ou.d(), ou.d(), -461853234, new Object[]{str, 0, Integer.valueOf(str.length())}, ou.d(), ou.d(), 461853234);
        if (str3 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(String.valueOf(str)));
        }
        dVar.a = str3;
        if (i <= 0 || i > 65535) {
            throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i)));
        }
        dVar.d = i;
        this.b = dVar.a();
        if (mqVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.j = mqVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.c = socketFactory;
        if (lxVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.g = lxVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f = nh.e(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.d = nh.e(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.h = proxySelector;
        this.a = proxy;
        this.e = sSLSocketFactory;
        this.i = hostnameVerifier;
        this.f194o = meVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof lz)) {
            return false;
        }
        lz lzVar = (lz) obj;
        return this.b.equals(lzVar.b) && d(lzVar);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode();
        int iHashCode2 = this.j.hashCode();
        int iHashCode3 = this.g.hashCode();
        int iHashCode4 = this.f.hashCode();
        int iHashCode5 = this.d.hashCode();
        int iHashCode6 = this.h.hashCode();
        Proxy proxy = this.a;
        int iHashCode7 = proxy != null ? proxy.hashCode() : 0;
        SSLSocketFactory sSLSocketFactory = this.e;
        int iHashCode8 = sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0;
        HostnameVerifier hostnameVerifier = this.i;
        int iHashCode9 = hostnameVerifier != null ? hostnameVerifier.hashCode() : 0;
        me meVar = this.f194o;
        return ((((((((((((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (meVar != null ? meVar.hashCode() : 0);
    }

    final boolean d(lz lzVar) {
        return this.j.equals(lzVar.j) && this.g.equals(lzVar.g) && this.f.equals(lzVar.f) && this.d.equals(lzVar.d) && this.h.equals(lzVar.h) && nh.d(this.a, lzVar.a) && nh.d(this.e, lzVar.e) && nh.d(this.i, lzVar.i) && nh.d(this.f194o, lzVar.f194o) && b().h() == lzVar.b().h();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.b.g());
        sb.append(Global.COLON);
        sb.append(this.b.h());
        if (this.a != null) {
            sb.append(", proxy=");
            sb.append(this.a);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
