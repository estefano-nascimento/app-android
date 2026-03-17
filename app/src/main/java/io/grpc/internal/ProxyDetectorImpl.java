package io.grpc.internal;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.ProxiedSocketAddress;
import io.grpc.ProxyDetector;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
class ProxyDetectorImpl implements ProxyDetector {
    private final AuthenticationProvider ColorUtils;
    private final InetSocketAddress ColorUtilsCompanion;
    private final Supplier<ProxySelector> Messages_gKt;
    private static final Logger IsEnabledMessage = Logger.getLogger(ProxyDetectorImpl.class.getName());
    private static final AuthenticationProvider FlutterError = new AuthenticationProvider() { // from class: io.grpc.internal.ProxyDetectorImpl.1
        @Override // io.grpc.internal.ProxyDetectorImpl.AuthenticationProvider
        public final PasswordAuthentication IsEnabledMessage(String str, InetAddress inetAddress, int i, String str2, String str3) {
            URL url;
            try {
                url = new URL(str2, str, i, "");
            } catch (MalformedURLException unused) {
                ProxyDetectorImpl.IsEnabledMessage.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{str2, str});
                url = null;
            }
            return Authenticator.requestPasswordAuthentication(str, inetAddress, i, str2, str3, null, url, Authenticator.RequestorType.PROXY);
        }
    };
    private static final Supplier<ProxySelector> IsEnabledMessageCompanion = new Supplier<ProxySelector>() { // from class: io.grpc.internal.ProxyDetectorImpl.2
        @Override // com.google.common.base.Supplier
        public /* synthetic */ ProxySelector get() {
            return ProxySelector.getDefault();
        }
    };

    interface AuthenticationProvider {
        PasswordAuthentication IsEnabledMessage(String str, InetAddress inetAddress, int i, String str2, String str3);
    }

    public ProxyDetectorImpl() {
        this(IsEnabledMessageCompanion, FlutterError, System.getenv("GRPC_PROXY_EXP"));
    }

    private ProxyDetectorImpl(Supplier<ProxySelector> supplier, AuthenticationProvider authenticationProvider, @Nullable String str) {
        this.Messages_gKt = (Supplier) Preconditions.checkNotNull(supplier);
        this.ColorUtils = (AuthenticationProvider) Preconditions.checkNotNull(authenticationProvider);
        InetSocketAddress inetSocketAddress = null;
        if (str == null) {
            this.ColorUtilsCompanion = null;
            return;
        }
        if (str != null) {
            String[] strArrSplit = str.split(Global.COLON, 2);
            int i = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
            IsEnabledMessage.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            inetSocketAddress = new InetSocketAddress(strArrSplit[0], i);
        }
        this.ColorUtilsCompanion = inetSocketAddress;
    }

    @Override // io.grpc.ProxyDetector
    @Nullable
    public final ProxiedSocketAddress ColorUtils(SocketAddress socketAddress) throws IOException {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return null;
        }
        if (this.ColorUtilsCompanion != null) {
            HttpConnectProxiedSocketAddress.Builder builderIsEnabledMessageCompanion = HttpConnectProxiedSocketAddress.IsEnabledMessageCompanion();
            builderIsEnabledMessageCompanion.ColorUtils = (SocketAddress) Preconditions.checkNotNull(this.ColorUtilsCompanion, "proxyAddress");
            builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = (InetSocketAddress) Preconditions.checkNotNull((InetSocketAddress) socketAddress, "targetAddress");
            return new HttpConnectProxiedSocketAddress(builderIsEnabledMessageCompanion.ColorUtils, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, (byte) 0);
        }
        return IsEnabledMessage((InetSocketAddress) socketAddress);
    }

    private ProxiedSocketAddress IsEnabledMessage(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            try {
                URI uri = new URI("https", null, GrpcUtil.ColorUtilsCompanion(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = this.Messages_gKt.get();
                if (proxySelector == null) {
                    IsEnabledMessage.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> listSelect = proxySelector.select(uri);
                if (listSelect.size() > 1) {
                    IsEnabledMessage.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = listSelect.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                PasswordAuthentication passwordAuthenticationIsEnabledMessage = this.ColorUtils.IsEnabledMessage(GrpcUtil.ColorUtilsCompanion(inetSocketAddress2), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), "https", "");
                if (inetSocketAddress2.isUnresolved()) {
                    inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                }
                HttpConnectProxiedSocketAddress.Builder builderIsEnabledMessageCompanion = HttpConnectProxiedSocketAddress.IsEnabledMessageCompanion();
                builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = (InetSocketAddress) Preconditions.checkNotNull(inetSocketAddress, "targetAddress");
                builderIsEnabledMessageCompanion.ColorUtils = (SocketAddress) Preconditions.checkNotNull(inetSocketAddress2, "proxyAddress");
                if (passwordAuthenticationIsEnabledMessage == null) {
                    return new HttpConnectProxiedSocketAddress(builderIsEnabledMessageCompanion.ColorUtils, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, (byte) 0);
                }
                builderIsEnabledMessageCompanion.ColorUtilsCompanion = passwordAuthenticationIsEnabledMessage.getUserName();
                builderIsEnabledMessageCompanion.IsEnabledMessage = passwordAuthenticationIsEnabledMessage.getPassword() != null ? new String(passwordAuthenticationIsEnabledMessage.getPassword()) : null;
                return new HttpConnectProxiedSocketAddress(builderIsEnabledMessageCompanion.ColorUtils, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, (byte) 0);
            } catch (URISyntaxException e) {
                IsEnabledMessage.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e);
                return null;
            }
        } catch (Throwable th) {
            IsEnabledMessage.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
            return null;
        }
    }
}
