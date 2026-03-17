package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "typeChannel", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "state", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;)V", "component1", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "component2", "()Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "copy", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;)Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "getTypeChannel", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectionStateResult {
    private final ConnectionState state;
    private final TypeChannel typeChannel;

    public ConnectionStateResult(TypeChannel typeChannel, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(connectionState, "");
        this.typeChannel = typeChannel;
        this.state = connectionState;
    }

    public final String toString() {
        TypeChannel typeChannel = this.typeChannel;
        ConnectionState connectionState = this.state;
        StringBuilder sb = new StringBuilder("ConnectionStateResult(typeChannel=");
        sb.append(typeChannel);
        sb.append(", state=");
        sb.append(connectionState);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (this.typeChannel.hashCode() * 31) + this.state.hashCode();
    }

    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
    }

    public final ConnectionState getState() {
        return this.state;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionStateResult)) {
            return false;
        }
        ConnectionStateResult connectionStateResult = (ConnectionStateResult) other;
        return this.typeChannel == connectionStateResult.typeChannel && Intrinsics.areEqual(this.state, connectionStateResult.state);
    }

    public final ConnectionStateResult copy(TypeChannel typeChannel, ConnectionState state) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(state, "");
        return new ConnectionStateResult(typeChannel, state);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectionState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
    }

    public static /* synthetic */ ConnectionStateResult copy$default(ConnectionStateResult connectionStateResult, TypeChannel typeChannel, ConnectionState connectionState, int i, Object obj) {
        if ((i & 1) != 0) {
            typeChannel = connectionStateResult.typeChannel;
        }
        if ((i & 2) != 0) {
            connectionState = connectionStateResult.state;
        }
        return connectionStateResult.copy(typeChannel, connectionState);
    }
}
