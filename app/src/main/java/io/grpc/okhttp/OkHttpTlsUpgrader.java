package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.ConnectionSpec;
import io.grpc.okhttp.internal.OkHostnameVerifier;
import io.grpc.okhttp.internal.Protocol;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
final class OkHttpTlsUpgrader {
    static final List<Protocol> FlutterError = Collections.unmodifiableList(Arrays.asList(Protocol.HTTP_2));

    OkHttpTlsUpgrader() {
    }

    public static SSLSocket IsEnabledMessageCompanion(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i, ConnectionSpec connectionSpec) throws IOException {
        Preconditions.checkNotNull(sSLSocketFactory, "sslSocketFactory");
        Preconditions.checkNotNull(socket, "socket");
        Preconditions.checkNotNull(connectionSpec, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        ConnectionSpec connectionSpecIsEnabledMessage = connectionSpec.IsEnabledMessage(sSLSocket, false);
        sSLSocket.setEnabledProtocols(connectionSpecIsEnabledMessage.ToggleMessageCompanion);
        String[] strArr = connectionSpecIsEnabledMessage.ColorUtilsCompanion;
        if (strArr != null) {
            sSLSocket.setEnabledCipherSuites(strArr);
        }
        String strIsEnabledMessageCompanion = OkHttpProtocolNegotiator.ColorUtilsCompanion().IsEnabledMessageCompanion(sSLSocket, str, connectionSpec.ColorUtils ? FlutterError : null);
        List<Protocol> list = FlutterError;
        boolean zContains = list.contains(Protocol.ColorUtils(strIsEnabledMessageCompanion));
        StringBuilder sb = new StringBuilder("Only ");
        sb.append(list);
        sb.append(" are supported, but negotiated protocol is %s");
        Preconditions.checkState(zContains, sb.toString(), strIsEnabledMessageCompanion);
        if (hostnameVerifier == null) {
            hostnameVerifier = OkHostnameVerifier.IsEnabledMessageCompanion;
        }
        if (hostnameVerifier.verify((str.startsWith("[") && str.endsWith("]")) ? str.substring(1, str.length() - 1) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        StringBuilder sb2 = new StringBuilder("Cannot verify hostname: ");
        sb2.append(str);
        throw new SSLPeerUnverifiedException(sb2.toString());
    }
}
