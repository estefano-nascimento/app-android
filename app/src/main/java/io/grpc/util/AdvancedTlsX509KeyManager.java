package io.grpc.util;

import com.google.common.base.Preconditions;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;

/* JADX INFO: loaded from: classes10.dex */
public final class AdvancedTlsX509KeyManager extends X509ExtendedKeyManager {
    private static final Logger IsEnabledMessageCompanion = Logger.getLogger(AdvancedTlsX509KeyManager.class.getName());
    private volatile KeyInfo IsEnabledMessage;

    public interface Closeable extends java.io.Closeable {
    }

    @Override // javax.net.ssl.X509KeyManager
    public final PrivateKey getPrivateKey(String str) {
        if (str.equals("default")) {
            return this.IsEnabledMessage.ColorUtilsCompanion;
        }
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public final X509Certificate[] getCertificateChain(String str) {
        if (str.equals("default")) {
            return (X509Certificate[]) Arrays.copyOf(this.IsEnabledMessage.IsEnabledMessage, this.IsEnabledMessage.IsEnabledMessage.length);
        }
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public final String[] getClientAliases(String str, Principal[] principalArr) {
        return new String[]{"default"};
    }

    @Override // javax.net.ssl.X509KeyManager
    public final String[] getServerAliases(String str, Principal[] principalArr) {
        return new String[]{"default"};
    }

    /* JADX INFO: renamed from: io.grpc.util.AdvancedTlsX509KeyManager$1, reason: invalid class name */
    class AnonymousClass1 implements Closeable {
        final /* synthetic */ ScheduledFuture ColorUtils;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.ColorUtils.cancel(false);
        }
    }

    static class KeyInfo {
        final PrivateKey ColorUtilsCompanion;
        final X509Certificate[] IsEnabledMessage;

        public KeyInfo(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.ColorUtilsCompanion = privateKey;
            this.IsEnabledMessage = x509CertificateArr;
        }
    }

    class LoadFilePathExecution implements Runnable {
        final /* synthetic */ AdvancedTlsX509KeyManager ColorUtils;
        File ColorUtilsCompanion;
        long FlutterError;
        File IsEnabledMessage;
        long IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            try {
                UpdateResult updateResultIsEnabledMessage = this.ColorUtils.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError);
                if (updateResultIsEnabledMessage.IsEnabledMessageCompanion) {
                    this.IsEnabledMessageCompanion = updateResultIsEnabledMessage.ColorUtils;
                    this.FlutterError = updateResultIsEnabledMessage.FlutterError;
                }
            } catch (IOException | GeneralSecurityException e) {
                AdvancedTlsX509KeyManager.IsEnabledMessageCompanion.log(Level.SEVERE, "Failed refreshing private key and certificate chain from files. Using previous ones", e);
            }
        }
    }

    static class UpdateResult {
        long ColorUtils;
        long FlutterError;
        boolean IsEnabledMessageCompanion;

        public UpdateResult(boolean z, long j, long j2) {
            this.IsEnabledMessageCompanion = z;
            this.ColorUtils = j;
            this.FlutterError = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UpdateResult IsEnabledMessage(File file, File file2, long j, long j2) throws Throwable {
        long jLastModified = file.lastModified();
        long jLastModified2 = file2.lastModified();
        if (jLastModified != j && jLastModified2 != j2) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                try {
                    PrivateKey privateKeyIsEnabledMessage = CertificateUtils.IsEnabledMessage(fileInputStream);
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        try {
                            this.IsEnabledMessage = new KeyInfo((PrivateKey) Preconditions.checkNotNull(privateKeyIsEnabledMessage, Constants.KEY), (X509Certificate[]) Preconditions.checkNotNull(CertificateUtils.ColorUtilsCompanion(fileInputStream2), "certs"));
                            UpdateResult updateResult = new UpdateResult(true, jLastModified, jLastModified2);
                            fileInputStream2.close();
                            fileInputStream.close();
                            return updateResult;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream.close();
                throw th;
            }
        } else {
            return new UpdateResult(false, j, j2);
        }
    }

    @Override // javax.net.ssl.X509KeyManager
    public final String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
        return "default";
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public final String chooseEngineServerAlias(String str, Principal[] principalArr, SSLEngine sSLEngine) {
        return "default";
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public final String chooseEngineClientAlias(String[] strArr, Principal[] principalArr, SSLEngine sSLEngine) {
        return "default";
    }

    @Override // javax.net.ssl.X509KeyManager
    public final String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
        return "default";
    }
}
