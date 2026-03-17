package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketSendRequestException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketError;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketSendRequestException extends SocketError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketSendRequestException(Throwable th) {
        super("Could not send request message", th, null);
        Intrinsics.checkNotNullParameter(th, "");
    }
}
