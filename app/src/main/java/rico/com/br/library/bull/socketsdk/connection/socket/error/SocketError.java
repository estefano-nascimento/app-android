package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketError;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketDisconnectedException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketErrorHandshakeOauth;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketMapperException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketResponseException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketSendRequestException;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketError extends Throwable {
    private SocketError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ SocketError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }
}
