package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketDisconnectedException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketError;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketDisconnectedException extends SocketError {
    public static final SocketDisconnectedException INSTANCE = new SocketDisconnectedException();

    private SocketDisconnectedException() {
        super("Socket has been disconnected", null, null);
    }
}
