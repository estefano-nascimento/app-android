package br.com.xpi.nativerealtimeconnection.native_realtime_connection.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "", "", "url", "token", "", "headers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/Map;", "getHeaders", "Ljava/lang/String;", "getToken", "getUrl"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConnectionSettings {
    private final Map<String, String> headers;
    private final String token;
    private final String url;

    public ConnectionSettings(String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.url = str;
        this.token = str2;
        this.headers = map;
    }

    public /* synthetic */ ConnectionSettings(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? MapsKt.emptyMap() : map);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionSettings(url=");
        sb.append(this.url);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.url.hashCode() * 31) + this.token.hashCode()) * 31) + this.headers.hashCode();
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
        if (!(other instanceof ConnectionSettings)) {
            return false;
        }
        ConnectionSettings connectionSettings = (ConnectionSettings) other;
        return Intrinsics.areEqual(this.url, connectionSettings.url) && Intrinsics.areEqual(this.token, connectionSettings.token) && Intrinsics.areEqual(this.headers, connectionSettings.headers);
    }

    public final ConnectionSettings copy(String url, String token, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(token, "");
        Intrinsics.checkNotNullParameter(headers, "");
        return new ConnectionSettings(url, token, headers);
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConnectionSettings copy$default(ConnectionSettings connectionSettings, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = connectionSettings.url;
        }
        if ((i & 2) != 0) {
            str2 = connectionSettings.token;
        }
        if ((i & 4) != 0) {
            map = connectionSettings.headers;
        }
        return connectionSettings.copy(str, str2, map);
    }
}
