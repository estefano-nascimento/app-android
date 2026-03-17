package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "typeChannel", "", "connected", "", "serverName", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;ZLjava/lang/String;)V", "component1", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "component2", "()Z", "component3", "()Ljava/lang/String;", "copy", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;ZLjava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "getTypeChannel", "Z", "getConnected", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectionResult {
    private final boolean connected;
    private final String serverName;
    private final TypeChannel typeChannel;

    public ConnectionResult(TypeChannel typeChannel, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.typeChannel = typeChannel;
        this.connected = z;
        this.serverName = str;
    }

    public /* synthetic */ ConnectionResult(TypeChannel typeChannel, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : typeChannel, z, (i & 4) != 0 ? "" : str);
    }

    public final String toString() {
        TypeChannel typeChannel = this.typeChannel;
        boolean z = this.connected;
        String str = this.serverName;
        StringBuilder sb = new StringBuilder("ConnectionResult(typeChannel=");
        sb.append(typeChannel);
        sb.append(", connected=");
        sb.append(z);
        sb.append(", serverName=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        TypeChannel typeChannel = this.typeChannel;
        return ((((typeChannel == null ? 0 : typeChannel.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.connected)) * 31) + this.serverName.hashCode();
    }

    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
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
        if (!(other instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) other;
        return this.typeChannel == connectionResult.typeChannel && this.connected == connectionResult.connected && Intrinsics.areEqual(this.serverName, connectionResult.serverName);
    }

    public final ConnectionResult copy(TypeChannel typeChannel, boolean connected, String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "");
        return new ConnectionResult(typeChannel, connected, serverName);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
    }

    public static /* synthetic */ ConnectionResult copy$default(ConnectionResult connectionResult, TypeChannel typeChannel, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            typeChannel = connectionResult.typeChannel;
        }
        if ((i & 2) != 0) {
            z = connectionResult.connected;
        }
        if ((i & 4) != 0) {
            str = connectionResult.serverName;
        }
        return connectionResult.copy(typeChannel, z, str);
    }
}
