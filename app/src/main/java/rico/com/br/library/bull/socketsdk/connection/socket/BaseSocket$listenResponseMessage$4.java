package rico.com.br.library.bull.socketsdk.connection.socket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$listenResponseMessage$4 implements Function1<SocketMessage<?>, SocketMessage.RequestResponse<?>> {
    public static final BaseSocket$listenResponseMessage$4 FlutterError = new BaseSocket$listenResponseMessage$4();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ SocketMessage.RequestResponse<?> invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        return (SocketMessage.RequestResponse) socketMessage2;
    }
}
