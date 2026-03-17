package com.tencent.could.component.common.ai.net;

import android.net.SSLCertificateSocketFactory;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes10.dex */
public class TxcSniSocketFactory extends SSLSocketFactory {
    public HostnameVerifier a = HttpsURLConnection.getDefaultHostnameVerifier();
    public HttpsURLConnection b;

    public TxcSniSocketFactory(HttpsURLConnection httpsURLConnection) {
        this.b = httpsURLConnection;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        String requestProperty = this.b.getRequestProperty(HttpHeaders.HOST);
        if (requestProperty != null) {
            str = requestProperty;
        }
        TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
        StringBuilder sb = new StringBuilder("customized peerHost host: ");
        sb.append(str);
        txNetWorkHelper.logError("TxcSniSocketFactory", sb.toString());
        InetAddress inetAddress = socket.getInetAddress();
        if (z) {
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i);
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        sSLCertificateSocketFactory.setHostname(sSLSocket, str);
        SSLSession session = sSLSocket.getSession();
        HostnameVerifier hostnameVerifier = this.b.getHostnameVerifier();
        if (hostnameVerifier == null) {
            TxNetWorkHelper.getInstance().logError("TxcSniSocketFactory", "current verifier is null, use default verifier.");
            hostnameVerifier = this.a;
        }
        if (hostnameVerifier.verify(str, session)) {
            return sSLSocket;
        }
        StringBuilder sb2 = new StringBuilder("Cannot verify hostname: ");
        sb2.append(str);
        throw new SSLPeerUnverifiedException(sb2.toString());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }
}
