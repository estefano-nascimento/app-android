package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Single;
import io.reactivex.SingleSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$listenResponseMessage$2 implements Function1<SocketMessage<?>, SingleSource<? extends SocketMessage<?>>> {
    public static final BaseSocket$listenResponseMessage$2 ColorUtils = new BaseSocket$listenResponseMessage$2();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ SingleSource<? extends SocketMessage<?>> invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        return socketMessage2 instanceof SocketMessage.DisconnectionMessage ? Single.error(((SocketMessage.DisconnectionMessage) socketMessage2).getError()) : Single.just(socketMessage2);
    }
}
