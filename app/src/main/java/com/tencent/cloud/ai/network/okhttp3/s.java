package com.tencent.cloud.ai.network.okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class s {
    public final InetSocketAddress ColorUtilsCompanion;
    public final a FlutterError;
    public final Proxy IsEnabledMessageCompanion;

    public s(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.FlutterError = aVar;
        this.IsEnabledMessageCompanion = proxy;
        this.ColorUtilsCompanion = inetSocketAddress;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (sVar.FlutterError.equals(this.FlutterError) && sVar.IsEnabledMessageCompanion.equals(this.IsEnabledMessageCompanion) && sVar.ColorUtilsCompanion.equals(this.ColorUtilsCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        return ((((iHashCode + 527) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Route{");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }
}
