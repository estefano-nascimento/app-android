package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models;

import com.appsflyer.AppsFlyerProperties;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR,\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteSession;", "", "Lio/flutter/plugin/common/MethodChannel;", AppsFlyerProperties.CHANNEL, "", "", "", "", "sessions", "<init>", "(Lio/flutter/plugin/common/MethodChannel;Ljava/util/Map;)V", "component1", "()Lio/flutter/plugin/common/MethodChannel;", "component2", "()Ljava/util/Map;", "copy", "(Lio/flutter/plugin/common/MethodChannel;Ljava/util/Map;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteSession;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lio/flutter/plugin/common/MethodChannel;", "getChannel", "Ljava/util/Map;", "getSessions"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class QuoteSession {
    private final MethodChannel channel;
    private final Map<Integer, List<String>> sessions;

    public QuoteSession(MethodChannel methodChannel, Map<Integer, List<String>> map) {
        Intrinsics.checkNotNullParameter(methodChannel, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.channel = methodChannel;
        this.sessions = map;
    }

    public /* synthetic */ QuoteSession(MethodChannel methodChannel, LinkedHashMap linkedHashMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(methodChannel, (i & 2) != 0 ? new LinkedHashMap() : linkedHashMap);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuoteSession(channel=");
        sb.append(this.channel);
        sb.append(", sessions=");
        sb.append(this.sessions);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.channel.hashCode() * 31) + this.sessions.hashCode();
    }

    public final Map<Integer, List<String>> getSessions() {
        return this.sessions;
    }

    public final MethodChannel getChannel() {
        return this.channel;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuoteSession)) {
            return false;
        }
        QuoteSession quoteSession = (QuoteSession) other;
        return Intrinsics.areEqual(this.channel, quoteSession.channel) && Intrinsics.areEqual(this.sessions, quoteSession.sessions);
    }

    public final QuoteSession copy(MethodChannel channel, Map<Integer, List<String>> sessions) {
        Intrinsics.checkNotNullParameter(channel, "");
        Intrinsics.checkNotNullParameter(sessions, "");
        return new QuoteSession(channel, sessions);
    }

    public final Map<Integer, List<String>> component2() {
        return this.sessions;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MethodChannel getChannel() {
        return this.channel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuoteSession copy$default(QuoteSession quoteSession, MethodChannel methodChannel, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            methodChannel = quoteSession.channel;
        }
        if ((i & 2) != 0) {
            map = quoteSession.sessions;
        }
        return quoteSession.copy(methodChannel, map);
    }
}
