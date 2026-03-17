package io.grpc.okhttp.internal;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.security.ProviderInstaller;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public class Platform {
    public final Provider ColorUtilsCompanion;
    public static final Logger IsEnabledMessage = Logger.getLogger(Platform.class.getName());
    private static final String[] ColorUtils = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    private static final Platform FlutterError = IsEnabledMessage();

    public enum TlsExtensionType {
        ALPN_AND_NPN,
        NPN,
        NONE
    }

    public String FlutterError(SSLSocket sSLSocket) {
        return null;
    }

    public void IsEnabledMessageCompanion(SSLSocket sSLSocket) {
    }

    public void IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, List<Protocol> list) {
    }

    public Platform(Provider provider) {
        this.ColorUtilsCompanion = provider;
    }

    public TlsExtensionType IsEnabledMessageCompanion() {
        return TlsExtensionType.NONE;
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.internal.Platform$1 */
    class AnonymousClass1 implements PrivilegedExceptionAction<Method> {
        AnonymousClass1() {
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* synthetic */ Method run() throws Exception {
            return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.internal.Platform$2 */
    class AnonymousClass2 implements PrivilegedExceptionAction<Method> {
        AnonymousClass2() {
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* synthetic */ Method run() throws Exception {
            return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.internal.Platform$3 */
    class AnonymousClass3 implements PrivilegedExceptionAction<Method> {
        AnonymousClass3() {
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* synthetic */ Method run() throws Exception {
            return SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
        }
    }

    private static boolean ColorUtils() {
        try {
            Platform.class.getClassLoader().loadClass("android.net.Network");
            return true;
        } catch (ClassNotFoundException e) {
            IsEnabledMessage.log(Level.FINE, "Can't find class", (Throwable) e);
            return false;
        }
    }

    private static boolean ColorUtilsCompanion() {
        try {
            Platform.class.getClassLoader().loadClass("android.app.ActivityOptions");
            return true;
        } catch (ClassNotFoundException e) {
            IsEnabledMessage.log(Level.FINE, "Can't find class", (Throwable) e);
            return false;
        }
    }

    static class Android extends Platform {
        private final OptionalMethod<Socket> ColorUtils;
        private final OptionalMethod<Socket> FlutterError;
        private final OptionalMethod<Socket> IsEnabledMessageCompanion;
        private final Method Messages_gKt;
        private final Method ToggleMessage;
        private final TlsExtensionType WakelockPlusApi;
        private final OptionalMethod<Socket> WakelockPlusApiCompanion;

        public Android(OptionalMethod<Socket> optionalMethod, OptionalMethod<Socket> optionalMethod2, Method method, Method method2, OptionalMethod<Socket> optionalMethod3, OptionalMethod<Socket> optionalMethod4, Provider provider, TlsExtensionType tlsExtensionType) {
            super(provider);
            this.WakelockPlusApiCompanion = optionalMethod;
            this.IsEnabledMessageCompanion = optionalMethod2;
            this.Messages_gKt = method;
            this.ToggleMessage = method2;
            this.FlutterError = optionalMethod3;
            this.ColorUtils = optionalMethod4;
            this.WakelockPlusApi = tlsExtensionType;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final void IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, List<Protocol> list) {
            if (str != null) {
                this.WakelockPlusApiCompanion.FlutterError(sSLSocket, Boolean.TRUE);
                this.IsEnabledMessageCompanion.FlutterError(sSLSocket, str);
            }
            if (this.ColorUtils.ColorUtils(sSLSocket.getClass()) != null) {
                this.ColorUtils.IsEnabledMessageCompanion(sSLSocket, ColorUtils(list));
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final String FlutterError(SSLSocket sSLSocket) {
            byte[] bArr;
            if (this.FlutterError.ColorUtils(sSLSocket.getClass()) == null || (bArr = (byte[]) this.FlutterError.IsEnabledMessageCompanion(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, Util.ColorUtils);
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final TlsExtensionType IsEnabledMessageCompanion() {
            return this.WakelockPlusApi;
        }
    }

    static class JdkAlpnPlatform extends Platform {
        private final Method ColorUtils;
        private final Method IsEnabledMessageCompanion;

        /* synthetic */ JdkAlpnPlatform(Provider provider, Method method, Method method2, byte b) {
            this(provider, method, method2);
        }

        private JdkAlpnPlatform(Provider provider, Method method, Method method2) {
            super(provider);
            this.IsEnabledMessageCompanion = method;
            this.ColorUtils = method2;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final TlsExtensionType IsEnabledMessageCompanion() {
            return TlsExtensionType.ALPN_AND_NPN;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final void IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, List<Protocol> list) {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            for (Protocol protocol : list) {
                if (protocol != Protocol.HTTP_1_0) {
                    arrayList.add(protocol.toString());
                }
            }
            try {
                this.IsEnabledMessageCompanion.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
                sSLSocket.setSSLParameters(sSLParameters);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final String FlutterError(SSLSocket sSLSocket) {
            try {
                return (String) this.ColorUtils.invoke(sSLSocket, new Object[0]);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    static class JdkWithJettyBootPlatform extends Platform {
        private final Method ColorUtils;
        private final Class<?> FlutterError;
        private final Method IsEnabledMessageCompanion;
        private final Method ToggleMessageCompanion;
        private final Class<?> WakelockPlusApiCompanion;

        public JdkWithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2, Provider provider) {
            super(provider);
            this.ColorUtils = method;
            this.IsEnabledMessageCompanion = method2;
            this.ToggleMessageCompanion = method3;
            this.FlutterError = cls;
            this.WakelockPlusApiCompanion = cls2;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final TlsExtensionType IsEnabledMessageCompanion() {
            return TlsExtensionType.ALPN_AND_NPN;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final void IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Protocol protocol = list.get(i);
                if (protocol != Protocol.HTTP_1_0) {
                    arrayList.add(protocol.toString());
                }
            }
            try {
                this.ColorUtils.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.FlutterError, this.WakelockPlusApiCompanion}, new JettyNegoProvider(arrayList)));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final void IsEnabledMessageCompanion(SSLSocket sSLSocket) {
            try {
                this.ToggleMessageCompanion.invoke(null, sSLSocket);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e) {
                IsEnabledMessage.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public final String FlutterError(SSLSocket sSLSocket) {
            try {
                JettyNegoProvider jettyNegoProvider = (JettyNegoProvider) Proxy.getInvocationHandler(this.IsEnabledMessageCompanion.invoke(null, sSLSocket));
                if (!jettyNegoProvider.ColorUtils && jettyNegoProvider.FlutterError == null) {
                    IsEnabledMessage.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (jettyNegoProvider.ColorUtils) {
                    return null;
                }
                return jettyNegoProvider.FlutterError;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                throw new AssertionError();
            }
        }
    }

    static class JettyNegoProvider implements InvocationHandler {
        private boolean ColorUtils;
        private String FlutterError;
        private final List<String> IsEnabledMessage;

        public JettyNegoProvider(List<String> list) {
            this.IsEnabledMessage = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.IsEnabledMessage;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.ColorUtils = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.IsEnabledMessage;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.IsEnabledMessage.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.FlutterError = str;
                            return str;
                        }
                    }
                    String str2 = this.IsEnabledMessage.get(0);
                    this.FlutterError = str2;
                    return str2;
                }
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.FlutterError = (String) objArr[0];
                return null;
            }
            return method.invoke(this, objArr);
        }
    }

    public static byte[] ColorUtils(List<Protocol> list) {
        Buffer buffer = new Buffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                buffer.FlutterError(protocol.toString().length());
                String string = protocol.toString();
                Intrinsics.checkNotNullParameter(string, "");
                buffer.FlutterError(string, 0, string.length());
            }
        }
        return buffer.IsEnabledMessage(buffer.size);
    }

    private static Platform IsEnabledMessage() {
        Method method;
        Provider provider;
        Method method2;
        TlsExtensionType tlsExtensionType;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i = 0;
        loop0: while (true) {
            method = null;
            if (i >= length) {
                IsEnabledMessage.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
            Provider provider2 = providers[i];
            for (String str : ColorUtils) {
                if (str.equals(provider2.getClass().getName())) {
                    IsEnabledMessage.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider2;
                    break loop0;
                }
            }
            i++;
        }
        if (provider != null) {
            OptionalMethod optionalMethod = new OptionalMethod(null, "setUseSessionTickets", Boolean.TYPE);
            OptionalMethod optionalMethod2 = new OptionalMethod(null, "setHostname", String.class);
            OptionalMethod optionalMethod3 = new OptionalMethod(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            OptionalMethod optionalMethod4 = new OptionalMethod(null, "setAlpnProtocols", byte[].class);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                method2 = cls.getMethod("tagSocket", Socket.class);
                try {
                    method = cls.getMethod("untagSocket", Socket.class);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method2 = null;
            }
            Method method3 = method2;
            Method method4 = method;
            if (provider.getName().equals(ProviderInstaller.PROVIDER_NAME) || provider.getName().equals("Conscrypt") || provider.getName().equals("Ssl_Guard") || ColorUtils()) {
                tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
            } else if (ColorUtilsCompanion()) {
                tlsExtensionType = TlsExtensionType.NPN;
            } else {
                tlsExtensionType = TlsExtensionType.NONE;
            }
            return new Android(optionalMethod, optionalMethod2, method3, method4, optionalMethod3, optionalMethod4, provider, tlsExtensionType);
        }
        try {
            Provider provider3 = SSLContext.getDefault().getProvider();
            try {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider3);
                    sSLContext.init(null, null, null);
                    ((Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.grpc.okhttp.internal.Platform.1
                        AnonymousClass1() {
                        }

                        @Override // java.security.PrivilegedExceptionAction
                        public /* synthetic */ Method run() throws Exception {
                            return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
                        }
                    })).invoke(sSLContext.createSSLEngine(), new Object[0]);
                    return new JdkAlpnPlatform(provider3, (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.grpc.okhttp.internal.Platform.2
                        AnonymousClass2() {
                        }

                        @Override // java.security.PrivilegedExceptionAction
                        public /* synthetic */ Method run() throws Exception {
                            return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                        }
                    }), (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.grpc.okhttp.internal.Platform.3
                        AnonymousClass3() {
                        }

                        @Override // java.security.PrivilegedExceptionAction
                        public /* synthetic */ Method run() throws Exception {
                            return SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
                        }
                    }), (byte) 0);
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    return new Platform(provider3);
                }
            } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused4) {
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                return new JdkWithJettyBootPlatform(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod(ProductAction.ACTION_REMOVE, SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider3);
            }
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static Platform FlutterError() {
        return FlutterError;
    }
}
