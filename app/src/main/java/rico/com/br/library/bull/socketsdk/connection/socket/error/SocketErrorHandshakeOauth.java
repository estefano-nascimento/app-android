package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketErrorHandshakeOauth;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketError;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketErrorHandshakeOauth extends SocketError {
    public SocketErrorHandshakeOauth(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        StringBuilder sb = new StringBuilder("Error on Oauth Handshake: ");
        sb.append(str);
        super(sb.toString(), th, null);
    }
}
