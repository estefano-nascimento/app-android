package io.grpc;

import io.grpc.Attributes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.SocketAddress;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public final class Grpc {
    public static final Attributes.Key<SocketAddress> IsEnabledMessageCompanion = Attributes.Key.FlutterError("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");
    public static final Attributes.Key<SocketAddress> IsEnabledMessage = Attributes.Key.FlutterError("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");
    public static final Attributes.Key<SSLSession> ColorUtilsCompanion = Attributes.Key.FlutterError("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    /* JADX INFO: loaded from: classes2.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TransportAttr {
    }

    private Grpc() {
    }
}
