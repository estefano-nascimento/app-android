package com.tencent.cloud.ai.network.okhttp3;

import com.dynatrace.android.agent.Global;
import com.tencent.cloud.ai.network.okhttp3.p;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    public final Dns ColorUtils;
    public final p ColorUtilsCompanion;
    public final b FlutterError;
    public final SocketFactory IsEnabledMessage;
    public final List<q> IsEnabledMessageCompanion;

    @Nullable
    public final HostnameVerifier Messages_gKt;

    @Nullable
    public final Proxy ToggleMessage;

    @Nullable
    public final SSLSocketFactory ToggleMessageCompanion;
    public final ProxySelector WakelockPlusApi;

    @Nullable
    public final e WakelockPlusApiCodec;
    public final List<j> WakelockPlusApiCompanion;

    public a(String str, int i, Dns dns, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable e eVar, b bVar, @Nullable Proxy proxy, List<q> list, List<j> list2, ProxySelector proxySelector) {
        p.a aVar = new p.a();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            aVar.ColorUtils = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                StringBuilder sb = new StringBuilder("unexpected scheme: ");
                sb.append(str2);
                throw new IllegalArgumentException(sb.toString());
            }
            aVar.ColorUtils = "https";
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strIsEnabledMessage = p.a.IsEnabledMessage(str, 0, str.length());
        if (strIsEnabledMessage == null) {
            StringBuilder sb2 = new StringBuilder("unexpected host: ");
            sb2.append(str);
            throw new IllegalArgumentException(sb2.toString());
        }
        aVar.IsEnabledMessageCompanion = strIsEnabledMessage;
        if (i <= 0 || i > 65535) {
            StringBuilder sb3 = new StringBuilder("unexpected port: ");
            sb3.append(i);
            throw new IllegalArgumentException(sb3.toString());
        }
        aVar.IsEnabledMessage = i;
        this.ColorUtilsCompanion = aVar.ColorUtilsCompanion();
        if (dns == null) {
            throw new NullPointerException("dns == null");
        }
        this.ColorUtils = dns;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.IsEnabledMessage = socketFactory;
        if (bVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.FlutterError = bVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.IsEnabledMessageCompanion = com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.WakelockPlusApiCompanion = com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.WakelockPlusApi = proxySelector;
        this.ToggleMessage = proxy;
        this.ToggleMessageCompanion = sSLSocketFactory;
        this.Messages_gKt = hostnameVerifier;
        this.WakelockPlusApiCodec = eVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.ColorUtilsCompanion.equals(aVar.ColorUtilsCompanion) && FlutterError(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.ColorUtilsCompanion.ColorUtilsCompanion);
        sb.append(Global.COLON);
        sb.append(this.ColorUtilsCompanion.WakelockPlusApiCompanion);
        if (this.ToggleMessage != null) {
            sb.append(", proxy=");
            sb.append(this.ToggleMessage);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.WakelockPlusApi);
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean FlutterError(a aVar) {
        return this.ColorUtils.equals(aVar.ColorUtils) && this.FlutterError.equals(aVar.FlutterError) && this.IsEnabledMessageCompanion.equals(aVar.IsEnabledMessageCompanion) && this.WakelockPlusApiCompanion.equals(aVar.WakelockPlusApiCompanion) && this.WakelockPlusApi.equals(aVar.WakelockPlusApi) && Objects.equals(this.ToggleMessage, aVar.ToggleMessage) && Objects.equals(this.ToggleMessageCompanion, aVar.ToggleMessageCompanion) && Objects.equals(this.Messages_gKt, aVar.Messages_gKt) && Objects.equals(this.WakelockPlusApiCodec, aVar.WakelockPlusApiCodec) && this.ColorUtilsCompanion.WakelockPlusApiCompanion == aVar.ColorUtilsCompanion.WakelockPlusApiCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.ToggleMessageCompanion.hashCode();
        int iHashCode2 = this.ColorUtils.hashCode();
        int iHashCode3 = this.FlutterError.hashCode();
        int iHashCode4 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode5 = this.WakelockPlusApiCompanion.hashCode();
        int iHashCode6 = this.WakelockPlusApi.hashCode();
        int iHashCode7 = Objects.hashCode(this.ToggleMessage);
        int iHashCode8 = Objects.hashCode(this.ToggleMessageCompanion);
        return ((((((((((((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + Objects.hashCode(this.Messages_gKt)) * 31) + Objects.hashCode(this.WakelockPlusApiCodec);
    }
}
