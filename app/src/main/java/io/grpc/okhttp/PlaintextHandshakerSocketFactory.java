package io.grpc.okhttp;

import io.grpc.Attributes;
import io.grpc.Grpc;
import io.grpc.SecurityLevel;
import io.grpc.internal.GrpcAttributes;
import io.grpc.okhttp.HandshakerSocketFactory;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes10.dex */
final class PlaintextHandshakerSocketFactory implements HandshakerSocketFactory {
    PlaintextHandshakerSocketFactory() {
    }

    @Override // io.grpc.okhttp.HandshakerSocketFactory
    public final HandshakerSocketFactory.HandshakeResult ColorUtilsCompanion(Socket socket, Attributes attributes) throws IOException {
        return new HandshakerSocketFactory.HandshakeResult(socket, new Attributes.Builder(attributes, (byte) 0).ColorUtilsCompanion(Grpc.IsEnabledMessage, socket.getLocalSocketAddress()).ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, socket.getRemoteSocketAddress()).ColorUtilsCompanion(GrpcAttributes.ColorUtilsCompanion, SecurityLevel.NONE).IsEnabledMessage(), null);
    }
}
