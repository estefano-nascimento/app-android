package com.facetec.sdk;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class nc {
    private Proxy b;
    private InetSocketAddress c;
    private lz d;

    public final InetSocketAddress b() {
        return this.c;
    }

    public final lz d() {
        return this.d;
    }

    public final Proxy e() {
        return this.b;
    }

    public nc(lz lzVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (lzVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.d = lzVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean a() {
        return this.d.e != null && this.b.type() == Proxy.Type.HTTP;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof nc)) {
            return false;
        }
        nc ncVar = (nc) obj;
        return ncVar.d.equals(this.d) && ncVar.b.equals(this.b) && ncVar.c.equals(this.c);
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode();
        return ((((iHashCode + 527) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Route{");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
