package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteConnectionSettings;", "", "", "url", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteConnectionSettings;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getToken", "getUrl"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class QuoteConnectionSettings {
    private final String token;
    private final String url;

    public QuoteConnectionSettings(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.url = str;
        this.token = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuoteConnectionSettings(url=");
        sb.append(this.url);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.url.hashCode() * 31) + this.token.hashCode();
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuoteConnectionSettings)) {
            return false;
        }
        QuoteConnectionSettings quoteConnectionSettings = (QuoteConnectionSettings) other;
        return Intrinsics.areEqual(this.url, quoteConnectionSettings.url) && Intrinsics.areEqual(this.token, quoteConnectionSettings.token);
    }

    public final QuoteConnectionSettings copy(String url, String token) {
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(token, "");
        return new QuoteConnectionSettings(url, token);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public static /* synthetic */ QuoteConnectionSettings copy$default(QuoteConnectionSettings quoteConnectionSettings, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quoteConnectionSettings.url;
        }
        if ((i & 2) != 0) {
            str2 = quoteConnectionSettings.token;
        }
        return quoteConnectionSettings.copy(str, str2);
    }
}
