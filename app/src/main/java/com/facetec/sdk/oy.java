package com.facetec.sdk;

import android.os.Build;
import android.util.Log;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
class oy extends pa {
    private final oz<Socket> a;
    private final oz<Socket> b;
    private final oz<Socket> c;
    private final Class<?> d;
    private final oz<Socket> e;
    private final a f = a.e();

    static int e() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    oy(Class<?> cls, oz<Socket> ozVar, oz<Socket> ozVar2, oz<Socket> ozVar3, oz<Socket> ozVar4) {
        this.d = cls;
        this.b = ozVar;
        this.c = ozVar2;
        this.a = ozVar3;
        this.e = ozVar4;
    }

    @Override // com.facetec.sdk.pa
    public final void c(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e2) {
            if (!nh.b(e2)) {
                throw e2;
            }
            throw new IOException(e2);
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e3);
                throw iOException;
            }
            throw e3;
        } catch (SecurityException e4) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e4);
            throw iOException2;
        }
    }

    @Override // com.facetec.sdk.pa
    public void b(SSLSocket sSLSocket, String str, List<na> list) throws IOException {
        if (str != null) {
            this.b.e(sSLSocket, Boolean.TRUE);
            this.c.e(sSLSocket, str);
        }
        oz<Socket> ozVar = this.e;
        if (ozVar == null || !ozVar.d(sSLSocket)) {
            return;
        }
        Object[] objArr = new Object[1];
        pk pkVar = new pk();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            na naVar = list.get(i);
            if (naVar != na.HTTP_1_0) {
                pkVar.g(naVar.toString().length());
                pkVar.c(naVar.toString());
            }
        }
        objArr[0] = pkVar.n();
        this.e.d(sSLSocket, objArr);
    }

    @Override // com.facetec.sdk.pa
    @Nullable
    public String b(SSLSocket sSLSocket) {
        byte[] bArr;
        oz<Socket> ozVar = this.a;
        if (ozVar == null || !ozVar.d(sSLSocket) || (bArr = (byte[]) this.a.d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, nh.a);
    }

    @Override // com.facetec.sdk.pa
    public final void d(int i, String str, @Nullable Throwable th) {
        int iMin;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append('\n');
            sb.append(Log.getStackTraceString(th));
            str = sb.toString();
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i3 + 4000);
                Log.println(i2, "OkHttp", str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // com.facetec.sdk.pa
    public final Object d(String str) {
        return this.f.a(str);
    }

    @Override // com.facetec.sdk.pa
    public final void a(String str, Object obj) {
        if (this.f.d(obj)) {
            return;
        }
        d(5, str, null);
    }

    @Override // com.facetec.sdk.pa
    public final boolean b(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return a(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.b(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw nh.d("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw nh.d("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw nh.d("unable to determine cleartext support", e);
        }
    }

    private boolean a(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return b(str, cls, obj);
        }
    }

    private boolean b(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.b(str);
        }
    }

    private static boolean c() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.facetec.sdk.pa
    public final pg a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new e(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.a(x509TrustManager);
        }
    }

    public static pa a() {
        Class<?> cls;
        oz ozVar;
        oz ozVar2;
        if (!pa.g()) {
            return null;
        }
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            oz ozVar3 = new oz(null, "setUseSessionTickets", Boolean.TYPE);
            oz ozVar4 = new oz(null, "setHostname", String.class);
            if (c()) {
                oz ozVar5 = new oz(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                ozVar2 = new oz(null, "setAlpnProtocols", byte[].class);
                ozVar = ozVar5;
            } else {
                ozVar = null;
                ozVar2 = null;
            }
            return new oy(cls2, ozVar3, ozVar4, ozVar, ozVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // com.facetec.sdk.pa
    public final pm e(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.e(x509TrustManager);
        }
    }

    static final class e extends pg {
        private final Method c;
        private final Object e;

        public final int hashCode() {
            return 0;
        }

        e(Object obj, Method method) {
            this.e = obj;
            this.c = method;
        }

        @Override // com.facetec.sdk.pg
        public final List<Certificate> e(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.c.invoke(this.e, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof e;
        }
    }

    static final class a {
        private final Method b;
        private final Method c;
        private final Method e;

        private a(Method method, Method method2, Method method3) {
            this.e = method;
            this.c = method2;
            this.b = method3;
        }

        final Object a(String str) {
            Method method = this.e;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.c.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        final boolean d(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.b.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        static a e() {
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
            return new a(method, method3, method2);
        }
    }

    static final class c implements pm {
        private final X509TrustManager a;
        private final Method b;

        c(X509TrustManager x509TrustManager, Method method) {
            this.b = method;
            this.a = x509TrustManager;
        }

        @Override // com.facetec.sdk.pm
        public final X509Certificate e(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.b.invoke(this.a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw nh.d("unable to get issues and signature", (Exception) e);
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
            return this.a.equals(cVar.a) && this.b.equals(cVar.b);
        }

        public final int hashCode() {
            return this.a.hashCode() + (this.b.hashCode() * 31);
        }
    }

    @Override // com.facetec.sdk.pa
    public final SSLContext b() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("No TLS provider", e2);
        }
    }
}
