package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpConnectProxiedSocketAddress extends ProxiedSocketAddress {
    public final SocketAddress ColorUtils;

    @Nullable
    public final String ColorUtilsCompanion;
    public final InetSocketAddress FlutterError;

    @Nullable
    public final String IsEnabledMessage;

    public /* synthetic */ HttpConnectProxiedSocketAddress(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2, byte b) {
        this(socketAddress, inetSocketAddress, str, str2);
    }

    private HttpConnectProxiedSocketAddress(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, @Nullable String str, @Nullable String str2) {
        Preconditions.checkNotNull(socketAddress, "proxyAddress");
        Preconditions.checkNotNull(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            Preconditions.checkState(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.ColorUtils = socketAddress;
        this.FlutterError = inetSocketAddress;
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HttpConnectProxiedSocketAddress)) {
            return false;
        }
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress = (HttpConnectProxiedSocketAddress) obj;
        return Objects.equal(this.ColorUtils, httpConnectProxiedSocketAddress.ColorUtils) && Objects.equal(this.FlutterError, httpConnectProxiedSocketAddress.FlutterError) && Objects.equal(this.IsEnabledMessage, httpConnectProxiedSocketAddress.IsEnabledMessage) && Objects.equal(this.ColorUtilsCompanion, httpConnectProxiedSocketAddress.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return Objects.hashCode(this.ColorUtils, this.FlutterError, this.IsEnabledMessage, this.ColorUtilsCompanion);
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("proxyAddr", this.ColorUtils).add("targetAddr", this.FlutterError).add(URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME, this.IsEnabledMessage).add("hasPassword", this.ColorUtilsCompanion != null).toString();
    }

    public static Builder IsEnabledMessageCompanion() {
        return new Builder((byte) 0);
    }

    public static final class Builder {
        public SocketAddress ColorUtils;

        @Nullable
        public String ColorUtilsCompanion;

        @Nullable
        public String IsEnabledMessage;
        public InetSocketAddress IsEnabledMessageCompanion;

        /* synthetic */ Builder(byte b) {
            this();
        }

        private Builder() {
        }
    }
}
