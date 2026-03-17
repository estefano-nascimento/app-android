package io.ktor.util.network;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\"\u0019\u0010\u0001\u001a\u00020\u0000*\u00060\u0004j\u0002`\u00058G¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0019\u0010\u0003\u001a\u00020\u0002*\u00060\u0004j\u0002`\u00058G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b*\n\u0010\f\"\u00020\u00042\u00020\u0004*\n\u0010\u000e\"\u00020\r2\u00020\r"}, d2 = {"", "hostname", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "NetworkAddress", "(Ljava/lang/String;I)Ljava/net/SocketAddress;", "getHostname", "(Ljava/net/SocketAddress;)Ljava/lang/String;", "getPort", "(Ljava/net/SocketAddress;)I", "ColorUtilsCompanion", "Ljava/nio/channels/UnresolvedAddressException;", "IsEnabledMessage"}, k = 2, mv = {1, 4, 1})
public final class NetworkAddressJvmKt {
    public static /* synthetic */ void NetworkAddress$annotations() {
    }

    public static final String getHostname(SocketAddress socketAddress) {
        String hostName;
        Intrinsics.checkNotNullParameter(socketAddress, "");
        if (!(socketAddress instanceof InetSocketAddress)) {
            socketAddress = null;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        return (inetSocketAddress == null || (hostName = inetSocketAddress.getHostName()) == null) ? "" : hostName;
    }

    public static final int getPort(SocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(socketAddress, "");
        if (!(socketAddress instanceof InetSocketAddress)) {
            socketAddress = null;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        if (inetSocketAddress != null) {
            return inetSocketAddress.getPort();
        }
        return 0;
    }

    public static final SocketAddress NetworkAddress(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        return new InetSocketAddress(str, i);
    }
}
