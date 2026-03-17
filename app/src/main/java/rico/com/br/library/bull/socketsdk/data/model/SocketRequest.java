package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/SocketRequest;", "T", "", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "responseType", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "requestMapper", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;)V", "component1", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "component2", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "copy", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;)Lrico/com/br/library/bull/socketsdk/data/model/SocketRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getResponseType", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "getRequestMapper"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SocketRequest<T> {
    private final SocketRequestMapper requestMapper;
    private final MessageType responseType;

    public SocketRequest(MessageType messageType, SocketRequestMapper socketRequestMapper) {
        Intrinsics.checkNotNullParameter(socketRequestMapper, "");
        this.responseType = messageType;
        this.requestMapper = socketRequestMapper;
    }

    public /* synthetic */ SocketRequest(MessageType messageType, SocketRequestMapper socketRequestMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : messageType, socketRequestMapper);
    }

    public final String toString() {
        MessageType messageType = this.responseType;
        SocketRequestMapper socketRequestMapper = this.requestMapper;
        StringBuilder sb = new StringBuilder("SocketRequest(responseType=");
        sb.append(messageType);
        sb.append(", requestMapper=");
        sb.append(socketRequestMapper);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        MessageType messageType = this.responseType;
        return ((messageType == null ? 0 : messageType.hashCode()) * 31) + this.requestMapper.hashCode();
    }

    public final MessageType getResponseType() {
        return this.responseType;
    }

    public final SocketRequestMapper getRequestMapper() {
        return this.requestMapper;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocketRequest)) {
            return false;
        }
        SocketRequest socketRequest = (SocketRequest) other;
        return this.responseType == socketRequest.responseType && Intrinsics.areEqual(this.requestMapper, socketRequest.requestMapper);
    }

    public final SocketRequest<T> copy(MessageType responseType, SocketRequestMapper requestMapper) {
        Intrinsics.checkNotNullParameter(requestMapper, "");
        return new SocketRequest<>(responseType, requestMapper);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SocketRequestMapper getRequestMapper() {
        return this.requestMapper;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageType getResponseType() {
        return this.responseType;
    }

    public static /* synthetic */ SocketRequest copy$default(SocketRequest socketRequest, MessageType messageType, SocketRequestMapper socketRequestMapper, int i, Object obj) {
        if ((i & 1) != 0) {
            messageType = socketRequest.responseType;
        }
        if ((i & 2) != 0) {
            socketRequestMapper = socketRequest.requestMapper;
        }
        return socketRequest.copy(messageType, socketRequestMapper);
    }
}
