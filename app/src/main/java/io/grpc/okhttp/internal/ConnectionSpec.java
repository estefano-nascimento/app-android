package io.grpc.okhttp.internal;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectionSpec {
    public static final ConnectionSpec FlutterError;
    public static final ConnectionSpec IsEnabledMessage;
    public static final ConnectionSpec IsEnabledMessageCompanion;
    private static final CipherSuite[] Messages_gKt;
    public final boolean ColorUtils;
    public final String[] ColorUtilsCompanion;
    final boolean ToggleMessage;
    public final String[] ToggleMessageCompanion;

    public /* synthetic */ ConnectionSpec(Builder builder, byte b) {
        this(builder);
    }

    static {
        byte b = 0;
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        Messages_gKt = cipherSuiteArr;
        Builder builderColorUtilsCompanion = new Builder(true).IsEnabledMessageCompanion(cipherSuiteArr).ColorUtilsCompanion(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2);
        if (!builderColorUtilsCompanion.IsEnabledMessage) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        builderColorUtilsCompanion.IsEnabledMessageCompanion = true;
        ConnectionSpec connectionSpec = new ConnectionSpec(builderColorUtilsCompanion, b);
        IsEnabledMessageCompanion = connectionSpec;
        Builder builderColorUtilsCompanion2 = new Builder(connectionSpec).ColorUtilsCompanion(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        if (builderColorUtilsCompanion2.IsEnabledMessage) {
            builderColorUtilsCompanion2.IsEnabledMessageCompanion = true;
            FlutterError = new ConnectionSpec(builderColorUtilsCompanion2, b);
            IsEnabledMessage = new ConnectionSpec(new Builder(false), b);
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    private ConnectionSpec(Builder builder) {
        this.ToggleMessage = builder.IsEnabledMessage;
        this.ColorUtilsCompanion = builder.ColorUtils;
        this.ToggleMessageCompanion = builder.ColorUtilsCompanion;
        this.ColorUtils = builder.IsEnabledMessageCompanion;
    }

    public final ConnectionSpec IsEnabledMessage(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        if (this.ColorUtilsCompanion != null) {
            strArr = (String[]) Util.ColorUtilsCompanion(String.class, this.ColorUtilsCompanion, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        return new ConnectionSpec(new Builder(this).FlutterError(strArr).ColorUtils((String[]) Util.ColorUtilsCompanion(String.class, this.ToggleMessageCompanion, sSLSocket.getEnabledProtocols())), (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z = this.ToggleMessage;
        if (z != connectionSpec.ToggleMessage) {
            return false;
        }
        return !z || (Arrays.equals(this.ColorUtilsCompanion, connectionSpec.ColorUtilsCompanion) && Arrays.equals(this.ToggleMessageCompanion, connectionSpec.ToggleMessageCompanion) && this.ColorUtils == connectionSpec.ColorUtils);
    }

    public final int hashCode() {
        if (!this.ToggleMessage) {
            return 17;
        }
        return ((((Arrays.hashCode(this.ColorUtilsCompanion) + 527) * 31) + Arrays.hashCode(this.ToggleMessageCompanion)) * 31) + (!this.ColorUtils ? 1 : 0);
    }

    public final String toString() {
        List listFlutterError;
        String string;
        if (!this.ToggleMessage) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.ColorUtilsCompanion;
        int i = 0;
        if (strArr == null) {
            listFlutterError = null;
        } else {
            CipherSuite[] cipherSuiteArr = new CipherSuite[strArr.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.ColorUtilsCompanion;
                if (i2 >= strArr2.length) {
                    break;
                }
                cipherSuiteArr[i2] = CipherSuite.IsEnabledMessageCompanion(strArr2[i2]);
                i2++;
            }
            listFlutterError = Util.FlutterError(cipherSuiteArr);
        }
        if (listFlutterError == null) {
            string = "[use default]";
        } else {
            string = listFlutterError.toString();
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(string);
        sb.append(", tlsVersions=");
        TlsVersion[] tlsVersionArr = new TlsVersion[this.ToggleMessageCompanion.length];
        while (true) {
            String[] strArr3 = this.ToggleMessageCompanion;
            if (i >= strArr3.length) {
                sb.append(Util.FlutterError(tlsVersionArr));
                sb.append(", supportsTlsExtensions=");
                sb.append(this.ColorUtils);
                sb.append(")");
                return sb.toString();
            }
            tlsVersionArr[i] = TlsVersion.IsEnabledMessage(strArr3[i]);
            i++;
        }
    }

    public static final class Builder {
        private String[] ColorUtils;
        private String[] ColorUtilsCompanion;
        public boolean IsEnabledMessage;
        public boolean IsEnabledMessageCompanion;

        public Builder(boolean z) {
            this.IsEnabledMessage = z;
        }

        public Builder(ConnectionSpec connectionSpec) {
            this.IsEnabledMessage = connectionSpec.ToggleMessage;
            this.ColorUtils = connectionSpec.ColorUtilsCompanion;
            this.ColorUtilsCompanion = connectionSpec.ToggleMessageCompanion;
            this.IsEnabledMessageCompanion = connectionSpec.ColorUtils;
        }

        public final Builder IsEnabledMessageCompanion(CipherSuite... cipherSuiteArr) {
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[cipherSuiteArr.length];
            for (int i = 0; i < cipherSuiteArr.length; i++) {
                strArr[i] = cipherSuiteArr[i].MediaMetadataCompat;
            }
            this.ColorUtils = strArr;
            return this;
        }

        public final Builder FlutterError(String... strArr) {
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr == null) {
                this.ColorUtils = null;
            } else {
                this.ColorUtils = (String[]) strArr.clone();
            }
            return this;
        }

        public final Builder ColorUtilsCompanion(TlsVersion... tlsVersionArr) {
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (tlsVersionArr.length == 0) {
                throw new IllegalArgumentException("At least one TlsVersion is required");
            }
            String[] strArr = new String[tlsVersionArr.length];
            for (int i = 0; i < tlsVersionArr.length; i++) {
                strArr[i] = tlsVersionArr[i].ToggleMessageCompanion;
            }
            this.ColorUtilsCompanion = strArr;
            return this;
        }

        public final Builder ColorUtils(String... strArr) {
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr == null) {
                this.ColorUtilsCompanion = null;
            } else {
                this.ColorUtilsCompanion = (String[]) strArr.clone();
            }
            return this;
        }
    }
}
