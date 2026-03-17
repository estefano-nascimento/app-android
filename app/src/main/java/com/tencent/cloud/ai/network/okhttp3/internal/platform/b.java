package com.tencent.cloud.ai.network.okhttp3.internal.platform;

import android.os.Build;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.cloud.ai.network.okhttp3.internal.tls.e;
import com.tencent.cloud.ai.network.okhttp3.q;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.tencent.cloud.ai.network.okhttp3.internal.platform.c {
    public final Method ColorUtils;
    public final Class<?> ColorUtilsCompanion;
    public final Method FlutterError;
    public final Class<?> IsEnabledMessage;
    public final Method IsEnabledMessageCompanion;
    public final Method WakelockPlusApi;
    public final C0255b WakelockPlusApiCompanion = C0255b.IsEnabledMessage();

    public static final class a extends com.tencent.cloud.ai.network.okhttp3.internal.tls.c {
        public final Method ColorUtils;
        public final Object FlutterError;

        public a(Object obj, Method method) {
            this.FlutterError = obj;
            this.ColorUtils = method;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.tls.c
        public final List<Certificate> IsEnabledMessage(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.ColorUtils.invoke(this.FlutterError, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }

        public final int hashCode() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.tencent.cloud.ai.network.okhttp3.internal.platform.b$b, reason: collision with other inner class name */
    public static final class C0255b {
        public final Method ColorUtils;
        public final Method IsEnabledMessage;
        public final Method IsEnabledMessageCompanion;

        private C0255b(Method method, Method method2, Method method3) {
            this.ColorUtils = method;
            this.IsEnabledMessage = method2;
            this.IsEnabledMessageCompanion = method3;
        }

        public final boolean IsEnabledMessage(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.IsEnabledMessageCompanion.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        public static C0255b IsEnabledMessage() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method = cls.getMethod("get", new Class[0]);
                method3 = cls.getMethod(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new C0255b(method, method3, method2);
        }
    }

    public static final class c implements e {
        public final Method ColorUtils;
        public final X509TrustManager FlutterError;

        public c(X509TrustManager x509TrustManager, Method method) {
            this.ColorUtils = method;
            this.FlutterError = x509TrustManager;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.tls.e
        public final X509Certificate IsEnabledMessageCompanion(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.ColorUtils.invoke(this.FlutterError, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.FlutterError.equals(cVar.FlutterError) && this.ColorUtils.equals(cVar.ColorUtils);
        }

        public final int hashCode() {
            return this.FlutterError.hashCode() + (this.ColorUtils.hashCode() * 31);
        }
    }

    public b(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        this.ColorUtilsCompanion = cls;
        this.IsEnabledMessage = cls2;
        this.IsEnabledMessageCompanion = method;
        this.ColorUtils = method2;
        this.FlutterError = method3;
        this.WakelockPlusApi = method4;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final void ColorUtilsCompanion(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final boolean ColorUtilsCompanion(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return ColorUtilsCompanion(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e) {
            e = e;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final void IsEnabledMessage(int i, String str, @Nullable Throwable th) {
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final e IsEnabledMessage(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new com.tencent.cloud.ai.network.okhttp3.internal.tls.b(x509TrustManager.getAcceptedIssuers());
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final SSLContext FlutterError() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public void IsEnabledMessage(SSLSocket sSLSocket, String str, List<q> list) {
        if (this.IsEnabledMessage.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.IsEnabledMessageCompanion.invoke(sSLSocket, Boolean.TRUE);
                    this.ColorUtils.invoke(sSLSocket, str);
                } catch (IllegalAccessException e) {
                    e = e;
                    throw new AssertionError(e);
                } catch (InvocationTargetException e2) {
                    e = e2;
                    throw new AssertionError(e);
                }
            }
            Method method = this.WakelockPlusApi;
            Object[] objArr = new Object[1];
            com.tencent.cloud.ai.network.okio.e eVar = new com.tencent.cloud.ai.network.okio.e();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                q qVar = list.get(i);
                if (qVar != q.HTTP_1_0) {
                    eVar.IsEnabledMessage(qVar.WakelockPlusApi.length());
                    String str2 = qVar.WakelockPlusApi;
                    eVar.ColorUtils(str2, 0, str2.length());
                }
            }
            objArr[0] = eVar.ToggleMessage();
            method.invoke(sSLSocket, objArr);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    @Nullable
    public String ColorUtilsCompanion(SSLSocket sSLSocket) {
        if (!this.IsEnabledMessage.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.FlutterError.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    @Nullable
    public final Object FlutterError(String str) {
        C0255b c0255b = this.WakelockPlusApiCompanion;
        Method method = c0255b.ColorUtils;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            c0255b.IsEnabledMessage.invoke(objInvoke, str);
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final void ColorUtils(String str, Object obj) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(obj);
    }

    private static boolean ColorUtilsCompanion(String str, Class<?> cls, Object obj) {
        try {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
            } catch (NoSuchMethodException unused) {
                return true;
            }
        } catch (NoSuchMethodException unused2) {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.platform.c
    public final com.tencent.cloud.ai.network.okhttp3.internal.tls.c ColorUtilsCompanion(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return new com.tencent.cloud.ai.network.okhttp3.internal.tls.a(IsEnabledMessage(x509TrustManager));
        }
    }
}
