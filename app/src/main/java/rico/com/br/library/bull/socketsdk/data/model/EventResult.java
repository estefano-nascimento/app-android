package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010&"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/EventResult;", "", "", "result", "", "message", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", "state", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "typeChannel", "serverName", "<init>", "(ZLjava/lang/String;Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Ljava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", "component4", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "component5", "copy", "(ZLjava/lang/String;Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/EventResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getResult", "setResult", "(Z)V", "Ljava/lang/String;", "getMessage", "setMessage", "(Ljava/lang/String;)V", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", "getState", "setState", "(Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;)V", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "getTypeChannel", "setTypeChannel", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)V", "getServerName", "setServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EventResult {
    private String message;
    private boolean result;
    private String serverName;
    private BaseSocket.SocketState state;
    private TypeChannel typeChannel;

    public EventResult(boolean z, String str, BaseSocket.SocketState socketState, TypeChannel typeChannel, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(socketState, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.result = z;
        this.message = str;
        this.state = socketState;
        this.typeChannel = typeChannel;
        this.serverName = str2;
    }

    public /* synthetic */ EventResult(boolean z, String str, BaseSocket.SocketState socketState, TypeChannel typeChannel, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, socketState, (i & 8) != 0 ? null : typeChannel, (i & 16) != 0 ? "" : str2);
    }

    public final String toString() {
        boolean z = this.result;
        String str = this.message;
        BaseSocket.SocketState socketState = this.state;
        TypeChannel typeChannel = this.typeChannel;
        String str2 = this.serverName;
        StringBuilder sb = new StringBuilder("EventResult(result=");
        sb.append(z);
        sb.append(", message=");
        sb.append(str);
        sb.append(", state=");
        sb.append(socketState);
        sb.append(", typeChannel=");
        sb.append(typeChannel);
        sb.append(", serverName=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final void setTypeChannel(TypeChannel typeChannel) {
        this.typeChannel = typeChannel;
    }

    public final void setState(BaseSocket.SocketState socketState) {
        Intrinsics.checkNotNullParameter(socketState, "");
        this.state = socketState;
    }

    public final void setServerName(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.serverName = str;
    }

    public final void setResult(boolean z) {
        this.result = z;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.result);
        int iHashCode = this.message.hashCode();
        int iHashCode2 = this.state.hashCode();
        TypeChannel typeChannel = this.typeChannel;
        return (((((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + (typeChannel == null ? 0 : typeChannel.hashCode())) * 31) + this.serverName.hashCode();
    }

    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
    }

    public final BaseSocket.SocketState getState() {
        return this.state;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final boolean getResult() {
        return this.result;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventResult)) {
            return false;
        }
        EventResult eventResult = (EventResult) other;
        return this.result == eventResult.result && Intrinsics.areEqual(this.message, eventResult.message) && this.state == eventResult.state && this.typeChannel == eventResult.typeChannel && Intrinsics.areEqual(this.serverName, eventResult.serverName);
    }

    public final EventResult copy(boolean result, String message, BaseSocket.SocketState state, TypeChannel typeChannel, String serverName) {
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(serverName, "");
        return new EventResult(result, message, state, typeChannel, serverName);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TypeChannel getTypeChannel() {
        return this.typeChannel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BaseSocket.SocketState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getResult() {
        return this.result;
    }

    public static /* synthetic */ EventResult copy$default(EventResult eventResult, boolean z, String str, BaseSocket.SocketState socketState, TypeChannel typeChannel, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = eventResult.result;
        }
        if ((i & 2) != 0) {
            str = eventResult.message;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            socketState = eventResult.state;
        }
        BaseSocket.SocketState socketState2 = socketState;
        if ((i & 8) != 0) {
            typeChannel = eventResult.typeChannel;
        }
        TypeChannel typeChannel2 = typeChannel;
        if ((i & 16) != 0) {
            str2 = eventResult.serverName;
        }
        return eventResult.copy(z, str3, socketState2, typeChannel2, str2);
    }
}
