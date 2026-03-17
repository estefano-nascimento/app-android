package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderConnectionSettings;", "", "", "url", "", "headers", "token", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderConnectionSettings;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/Map;", "getHeaders", "Ljava/lang/String;", "getToken", "getUrl"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OrderConnectionSettings {
    private final Map<String, String> headers;
    private final String token;
    private final String url;

    public OrderConnectionSettings(String str, Map<String, String> map, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.url = str;
        this.headers = map;
        this.token = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderConnectionSettings(url=");
        sb.append(this.url);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.url.hashCode() * 31) + this.headers.hashCode()) * 31) + this.token.hashCode();
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getToken() {
        return this.token;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderConnectionSettings)) {
            return false;
        }
        OrderConnectionSettings orderConnectionSettings = (OrderConnectionSettings) other;
        return Intrinsics.areEqual(this.url, orderConnectionSettings.url) && Intrinsics.areEqual(this.headers, orderConnectionSettings.headers) && Intrinsics.areEqual(this.token, orderConnectionSettings.token);
    }

    public final OrderConnectionSettings copy(String url, Map<String, String> headers, String token) {
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(headers, "");
        Intrinsics.checkNotNullParameter(token, "");
        return new OrderConnectionSettings(url, headers, token);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final Map<String, String> component2() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderConnectionSettings copy$default(OrderConnectionSettings orderConnectionSettings, String str, Map map, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderConnectionSettings.url;
        }
        if ((i & 2) != 0) {
            map = orderConnectionSettings.headers;
        }
        if ((i & 4) != 0) {
            str2 = orderConnectionSettings.token;
        }
        return orderConnectionSettings.copy(str, map, str2);
    }
}
