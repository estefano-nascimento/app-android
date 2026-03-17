package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;", "", "", "connected", "", "serverName", "<init>", "(ZLjava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getConnected", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HandshakeResponse {
    private final boolean connected;
    private final String serverName;

    public HandshakeResponse(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.connected = z;
        this.serverName = str;
    }

    public /* synthetic */ HandshakeResponse(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str);
    }

    public final String toString() {
        boolean z = this.connected;
        String str = this.serverName;
        StringBuilder sb = new StringBuilder("HandshakeResponse(connected=");
        sb.append(z);
        sb.append(", serverName=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (UByte$$ExternalSyntheticBackport0.m(this.connected) * 31) + this.serverName.hashCode();
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandshakeResponse)) {
            return false;
        }
        HandshakeResponse handshakeResponse = (HandshakeResponse) other;
        return this.connected == handshakeResponse.connected && Intrinsics.areEqual(this.serverName, handshakeResponse.serverName);
    }

    public final HandshakeResponse copy(boolean connected, String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "");
        return new HandshakeResponse(connected, serverName);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    public static /* synthetic */ HandshakeResponse copy$default(HandshakeResponse handshakeResponse, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = handshakeResponse.connected;
        }
        if ((i & 2) != 0) {
            str = handshakeResponse.serverName;
        }
        return handshakeResponse.copy(z, str);
    }
}
