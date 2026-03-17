package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models;

import com.appsflyer.AppsFlyerProperties;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderSession;", "", "Lio/flutter/plugin/common/MethodChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Lio/flutter/plugin/common/MethodChannel;)V", "Lio/flutter/plugin/common/MethodChannel;", "getChannel", "()Lio/flutter/plugin/common/MethodChannel;", "", "", "", "sessions", "Ljava/util/Map;", "getSessions", "()Ljava/util/Map;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderSession {
    private final MethodChannel channel;
    private final Map<Integer, Boolean> sessions;

    public OrderSession(MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "");
        this.channel = methodChannel;
        this.sessions = new LinkedHashMap();
    }

    public final Map<Integer, Boolean> getSessions() {
        return this.sessions;
    }

    public final MethodChannel getChannel() {
        return this.channel;
    }
}
