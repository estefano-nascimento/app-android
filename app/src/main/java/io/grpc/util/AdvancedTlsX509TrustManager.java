package io.grpc.util;

import io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: loaded from: classes10.dex */
public final class AdvancedTlsX509TrustManager extends X509ExtendedTrustManager {
    private static final Logger IsEnabledMessageCompanion = Logger.getLogger(AdvancedTlsX509TrustManager.class.getName());
    private volatile X509ExtendedTrustManager ColorUtilsCompanion;
    private final Verification FlutterError;
    private final SslSocketAndEnginePeerVerifier IsEnabledMessage;

    public interface Closeable extends java.io.Closeable {
    }

    public interface SslSocketAndEnginePeerVerifier {
    }

    public enum Verification {
        CERTIFICATE_AND_HOST_NAME_VERIFICATION,
        CERTIFICATE_ONLY_VERIFICATION,
        INSECURELY_SKIP_ALL_VERIFICATION
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Not enough information to validate peer. SSLEngine or Socket required.");
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        IsEnabledMessageCompanion(x509CertificateArr, str, null, socket, false);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        IsEnabledMessageCompanion(x509CertificateArr, str, sSLEngine, null, false);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        IsEnabledMessageCompanion(x509CertificateArr, str, sSLEngine, null, true);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Not enough information to validate peer. SSLEngine or Socket required.");
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        IsEnabledMessageCompanion(x509CertificateArr, str, null, socket, true);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return this.ColorUtilsCompanion == null ? new X509Certificate[0] : this.ColorUtilsCompanion.getAcceptedIssuers();
    }

    private void IsEnabledMessageCompanion(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine, Socket socket, boolean z) throws CertificateException {
        if (x509CertificateArr == null || x509CertificateArr.length == 0) {
            throw new IllegalArgumentException("Want certificate verification but got null or empty certificates");
        }
        if (sSLEngine == null && socket == null) {
            throw new CertificateException("Not enough information to validate peer. SSLEngine or Socket required.");
        }
        if (this.FlutterError != Verification.INSECURELY_SKIP_ALL_VERIFICATION) {
            X509ExtendedTrustManager x509ExtendedTrustManager = this.ColorUtilsCompanion;
            if (x509ExtendedTrustManager == null) {
                throw new CertificateException("No trust roots configured");
            }
            if (z) {
                String str2 = this.FlutterError == Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION ? "HTTPS" : "";
                if (sSLEngine != null) {
                    SSLParameters sSLParameters = sSLEngine.getSSLParameters();
                    sSLParameters.setEndpointIdentificationAlgorithm(str2);
                    sSLEngine.setSSLParameters(sSLParameters);
                    x509ExtendedTrustManager.checkServerTrusted(x509CertificateArr, str, sSLEngine);
                    return;
                }
                if (!(socket instanceof SSLSocket)) {
                    throw new CertificateException("socket is not a type of SSLSocket");
                }
                SSLSocket sSLSocket = (SSLSocket) socket;
                SSLParameters sSLParameters2 = sSLSocket.getSSLParameters();
                sSLParameters2.setEndpointIdentificationAlgorithm(str2);
                sSLSocket.setSSLParameters(sSLParameters2);
                x509ExtendedTrustManager.checkServerTrusted(x509CertificateArr, str, sSLSocket);
                return;
            }
            x509ExtendedTrustManager.checkClientTrusted(x509CertificateArr, str, sSLEngine);
        }
    }

    /* JADX INFO: renamed from: io.grpc.util.AdvancedTlsX509TrustManager$1, reason: invalid class name */
    class AnonymousClass1 implements Closeable {
        final /* synthetic */ ScheduledFuture IsEnabledMessageCompanion;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.IsEnabledMessageCompanion.cancel(false);
        }
    }

    class LoadFilePathExecution implements Runnable {
        File ColorUtils;
        long IsEnabledMessage;
        final /* synthetic */ AdvancedTlsX509TrustManager IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.IsEnabledMessage = this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils, this.IsEnabledMessage);
            } catch (IOException | GeneralSecurityException e) {
                AdvancedTlsX509TrustManager.IsEnabledMessageCompanion.log(Level.SEVERE, "Failed refreshing trust CAs from file. Using previous CAs", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long ColorUtils(File file, long j) throws GeneralSecurityException, IOException {
        long jLastModified = file.lastModified();
        if (jLastModified == j) {
            return j;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            X509Certificate[] x509CertificateArrColorUtilsCompanion = CertificateUtils.ColorUtilsCompanion(fileInputStream);
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            X509ExtendedTrustManager x509ExtendedTrustManagerM1561m = null;
            keyStore.load(null, null);
            int i = 0;
            int i2 = 1;
            for (X509Certificate x509Certificate : x509CertificateArrColorUtilsCompanion) {
                keyStore.setCertificateEntry(Integer.toString(i2), x509Certificate);
                i2++;
            }
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            while (true) {
                if (i >= trustManagers.length) {
                    break;
                }
                if (NioPathKt$$ExternalSyntheticApiModelOutline0.m1563m((Object) trustManagers[i])) {
                    x509ExtendedTrustManagerM1561m = NioPathKt$$ExternalSyntheticApiModelOutline0.m1561m((Object) trustManagers[i]);
                    break;
                }
                i++;
            }
            if (x509ExtendedTrustManagerM1561m != null) {
                this.ColorUtilsCompanion = x509ExtendedTrustManagerM1561m;
                return jLastModified;
            }
            StringBuilder sb = new StringBuilder("Failed to find X509ExtendedTrustManager with default TrustManager algorithm ");
            sb.append(TrustManagerFactory.getDefaultAlgorithm());
            throw new CertificateException(sb.toString());
        } finally {
            fileInputStream.close();
        }
    }

    public static final class Builder {
        private Verification IsEnabledMessageCompanion = Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION;

        private Builder() {
        }
    }
}
