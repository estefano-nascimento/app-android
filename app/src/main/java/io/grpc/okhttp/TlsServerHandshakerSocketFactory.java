package io.grpc.okhttp;

import io.grpc.Attributes;
import io.grpc.Grpc;
import io.grpc.InternalChannelz;
import io.grpc.SecurityLevel;
import io.grpc.internal.GrpcAttributes;
import io.grpc.okhttp.HandshakerSocketFactory;
import io.grpc.okhttp.internal.ConnectionSpec;
import io.grpc.okhttp.internal.Protocol;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes10.dex */
final class TlsServerHandshakerSocketFactory implements HandshakerSocketFactory {
    private final SSLSocketFactory FlutterError;
    private final PlaintextHandshakerSocketFactory IsEnabledMessage;
    private final ConnectionSpec IsEnabledMessageCompanion;

    @Override // io.grpc.okhttp.HandshakerSocketFactory
    public final HandshakerSocketFactory.HandshakeResult ColorUtilsCompanion(Socket socket, Attributes attributes) throws IOException {
        HandshakerSocketFactory.HandshakeResult handshakeResultColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(socket, attributes);
        Socket socketCreateSocket = this.FlutterError.createSocket(handshakeResultColorUtilsCompanion.ColorUtils, (String) null, -1, true);
        if (!(socketCreateSocket instanceof SSLSocket)) {
            StringBuilder sb = new StringBuilder("SocketFactory ");
            sb.append(this.FlutterError);
            sb.append(" did not produce an SSLSocket: ");
            sb.append(socketCreateSocket.getClass());
            throw new IOException(sb.toString());
        }
        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
        sSLSocket.setUseClientMode(false);
        ConnectionSpec connectionSpecIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(sSLSocket, false);
        sSLSocket.setEnabledProtocols(connectionSpecIsEnabledMessage.ToggleMessageCompanion);
        String[] strArr = connectionSpecIsEnabledMessage.ColorUtilsCompanion;
        if (strArr != null) {
            sSLSocket.setEnabledCipherSuites(strArr);
        }
        Protocol protocol = Protocol.HTTP_2;
        String strIsEnabledMessageCompanion = OkHttpProtocolNegotiator.ColorUtilsCompanion().IsEnabledMessageCompanion(sSLSocket, null, this.IsEnabledMessageCompanion.ColorUtils ? Arrays.asList(protocol) : null);
        if (!protocol.toString().equals(strIsEnabledMessageCompanion)) {
            StringBuilder sb2 = new StringBuilder("Expected NPN/ALPN ");
            sb2.append(protocol);
            sb2.append(": ");
            sb2.append(strIsEnabledMessageCompanion);
            throw new IOException(sb2.toString());
        }
        return new HandshakerSocketFactory.HandshakeResult(socketCreateSocket, new Attributes.Builder(handshakeResultColorUtilsCompanion.FlutterError, (byte) 0).ColorUtilsCompanion(GrpcAttributes.ColorUtilsCompanion, SecurityLevel.PRIVACY_AND_INTEGRITY).ColorUtilsCompanion(Grpc.ColorUtilsCompanion, sSLSocket.getSession()).IsEnabledMessage(), new InternalChannelz.Security(new InternalChannelz.Tls(sSLSocket.getSession())));
    }
}
