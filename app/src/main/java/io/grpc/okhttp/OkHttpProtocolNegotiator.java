package io.grpc.okhttp;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Preconditions;
import io.grpc.internal.GrpcUtil;
import io.grpc.okhttp.internal.OptionalMethod;
import io.grpc.okhttp.internal.Platform;
import io.grpc.okhttp.internal.Protocol;
import io.grpc.okhttp.internal.Util;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpProtocolNegotiator {
    protected final Platform ColorUtils;
    private static final Logger IsEnabledMessage = Logger.getLogger(OkHttpProtocolNegotiator.class.getName());
    private static final Platform ColorUtilsCompanion = Platform.FlutterError();
    private static OkHttpProtocolNegotiator FlutterError = IsEnabledMessage(OkHttpProtocolNegotiator.class.getClassLoader());

    OkHttpProtocolNegotiator(Platform platform) {
        this.ColorUtils = (Platform) Preconditions.checkNotNull(platform, "platform");
    }

    private static OkHttpProtocolNegotiator IsEnabledMessage(ClassLoader classLoader) {
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            IsEnabledMessage.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                IsEnabledMessage.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e2);
                return new OkHttpProtocolNegotiator(ColorUtilsCompanion);
            }
        }
        return new AndroidNegotiator(ColorUtilsCompanion);
    }

    public String IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, @Nullable List<Protocol> list) throws IOException {
        if (list != null) {
            ColorUtils(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strFlutterError = FlutterError(sSLSocket);
            if (strFlutterError != null) {
                return strFlutterError;
            }
            StringBuilder sb = new StringBuilder("TLS ALPN negotiation failed with protocols: ");
            sb.append(list);
            throw new RuntimeException(sb.toString());
        } finally {
            this.ColorUtils.IsEnabledMessageCompanion(sSLSocket);
        }
    }

    protected void ColorUtils(SSLSocket sSLSocket, String str, List<Protocol> list) {
        this.ColorUtils.IsEnabledMessageCompanion(sSLSocket, str, list);
    }

    public String FlutterError(SSLSocket sSLSocket) {
        return this.ColorUtils.FlutterError(sSLSocket);
    }

    static final class AndroidNegotiator extends OkHttpProtocolNegotiator {
        private static final Constructor<?> ArtificialStackFrames;
        private static final Method ColorUtilsCompanion;
        private static final Method IsEnabledMessageCompanion;
        private static final Method ToggleMessage;
        private static final Method WakelockPlusApiCompanion;
        private static final Method WakelockPlusApiCompanionExternalSyntheticLambda0;
        private static final Method WakelockPlusApiCompanionExternalSyntheticLambda1;
        private static final OptionalMethod<Socket> WakelockPlusApiCompanioncodec2 = new OptionalMethod<>(null, "setUseSessionTickets", Boolean.TYPE);
        private static final OptionalMethod<Socket> WakelockPlusApi = new OptionalMethod<>(null, "setHostname", String.class);
        private static final OptionalMethod<Socket> FlutterError = new OptionalMethod<>(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
        private static final OptionalMethod<Socket> ToggleMessageCompanion = new OptionalMethod<>(null, "setAlpnProtocols", byte[].class);
        private static final OptionalMethod<Socket> IsEnabledMessage = new OptionalMethod<>(byte[].class, "getNpnSelectedProtocol", new Class[0]);
        private static final OptionalMethod<Socket> Messages_gKt = new OptionalMethod<>(null, "setNpnProtocols", byte[].class);

        /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|61|3|63|4|(7:51|5|57|6|7|53|8)|35|59|36|55|37|49|50|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00fa, code lost:
        
            r2 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00fc, code lost:
        
            r2 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00fe, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00ff, code lost:
        
            r2 = r1;
            r1 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0101, code lost:
        
            io.grpc.okhttp.OkHttpProtocolNegotiator.IsEnabledMessage.log(java.util.logging.Level.FINER, "Failed to find Android 7.0+ APIs", (java.lang.Throwable) r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x010c, code lost:
        
            r2 = r1;
            r1 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
        
            io.grpc.okhttp.OkHttpProtocolNegotiator.IsEnabledMessage.log(java.util.logging.Level.FINER, "Failed to find Android 7.0+ APIs", (java.lang.Throwable) r2);
         */
        static {
            /*
                Method dump skipped, instruction units count: 284
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.OkHttpProtocolNegotiator.AndroidNegotiator.<clinit>():void");
        }

        AndroidNegotiator(Platform platform) {
            super(platform);
        }

        @Override // io.grpc.okhttp.OkHttpProtocolNegotiator
        public final String IsEnabledMessageCompanion(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
            String strFlutterError = FlutterError(sSLSocket);
            return strFlutterError == null ? super.IsEnabledMessageCompanion(sSLSocket, str, list) : strFlutterError;
        }

        @Override // io.grpc.okhttp.OkHttpProtocolNegotiator
        public final String FlutterError(SSLSocket sSLSocket) {
            Method method = ColorUtilsCompanion;
            if (method != null) {
                try {
                    return (String) method.invoke(sSLSocket, new Object[0]);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    if (!(e2.getTargetException() instanceof UnsupportedOperationException)) {
                        throw new RuntimeException(e2);
                    }
                    OkHttpProtocolNegotiator.IsEnabledMessage.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                }
            }
            if (this.ColorUtils.IsEnabledMessageCompanion() == Platform.TlsExtensionType.ALPN_AND_NPN) {
                try {
                    byte[] bArr = (byte[]) FlutterError.IsEnabledMessageCompanion(sSLSocket, new Object[0]);
                    if (bArr != null) {
                        return new String(bArr, Util.ColorUtils);
                    }
                } catch (Exception e3) {
                    OkHttpProtocolNegotiator.IsEnabledMessage.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e3);
                }
            }
            if (this.ColorUtils.IsEnabledMessageCompanion() == Platform.TlsExtensionType.NONE) {
                return null;
            }
            try {
                byte[] bArr2 = (byte[]) IsEnabledMessage.IsEnabledMessageCompanion(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, Util.ColorUtils);
                }
                return null;
            } catch (Exception e4) {
                OkHttpProtocolNegotiator.IsEnabledMessage.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e4);
                return null;
            }
        }

        @Override // io.grpc.okhttp.OkHttpProtocolNegotiator
        protected final void ColorUtils(SSLSocket sSLSocket, String str, List<Protocol> list) {
            Constructor<?> constructor;
            boolean z;
            Method method;
            ArrayList arrayList = new ArrayList();
            Iterator<Protocol> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (str != null) {
                try {
                    try {
                        if (ColorUtilsCompanion(str)) {
                            Method method2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
                            if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                WakelockPlusApiCompanioncodec2.FlutterError(sSLSocket, Boolean.TRUE);
                            } else {
                                WakelockPlusApiCompanionExternalSyntheticLambda0.invoke(null, sSLSocket, Boolean.TRUE);
                            }
                            Method method3 = ToggleMessage;
                            if (method3 == null || (constructor = ArtificialStackFrames) == null) {
                                WakelockPlusApi.FlutterError(sSLSocket, str);
                            } else {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            }
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException(e3);
                }
            }
            Method method4 = ColorUtilsCompanion;
            if (method4 != null) {
                try {
                    method4.invoke(sSLSocket, new Object[0]);
                    WakelockPlusApiCompanion.invoke(sSLParameters, strArr);
                    z = true;
                } catch (InvocationTargetException e4) {
                    if (!(e4.getTargetException() instanceof UnsupportedOperationException)) {
                        throw e4;
                    }
                    OkHttpProtocolNegotiator.IsEnabledMessage.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
                    z = false;
                }
            } else {
                z = false;
            }
            sSLSocket.setSSLParameters(sSLParameters);
            if (z && (method = IsEnabledMessageCompanion) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), new Object[0]))) {
                return;
            }
            Object[] objArr = {Platform.ColorUtils(list)};
            if (this.ColorUtils.IsEnabledMessageCompanion() == Platform.TlsExtensionType.ALPN_AND_NPN) {
                ToggleMessageCompanion.IsEnabledMessageCompanion(sSLSocket, objArr);
            }
            if (this.ColorUtils.IsEnabledMessageCompanion() != Platform.TlsExtensionType.NONE) {
                Messages_gKt.IsEnabledMessageCompanion(sSLSocket, objArr);
                return;
            }
            throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
        }
    }

    static boolean ColorUtilsCompanion(String str) {
        if (str.contains(Global.UNDERSCORE)) {
            return false;
        }
        try {
            GrpcUtil.IsEnabledMessageCompanion(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static OkHttpProtocolNegotiator ColorUtilsCompanion() {
        return FlutterError;
    }
}
