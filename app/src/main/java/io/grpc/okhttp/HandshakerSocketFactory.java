package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.InternalChannelz;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes10.dex */
interface HandshakerSocketFactory {
    HandshakeResult ColorUtilsCompanion(Socket socket, Attributes attributes) throws IOException;

    public static final class HandshakeResult {
        public final Socket ColorUtils;
        public final Attributes FlutterError;
        public final InternalChannelz.Security IsEnabledMessageCompanion;

        public HandshakeResult(Socket socket, Attributes attributes, InternalChannelz.Security security) {
            this.ColorUtils = (Socket) Preconditions.checkNotNull(socket, "socket");
            this.FlutterError = (Attributes) Preconditions.checkNotNull(attributes, "attributes");
            this.IsEnabledMessageCompanion = security;
        }
    }
}
