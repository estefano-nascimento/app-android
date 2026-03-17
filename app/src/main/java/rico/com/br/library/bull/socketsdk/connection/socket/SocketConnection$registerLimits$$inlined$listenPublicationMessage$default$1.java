package rico.com.br.library.bull.socketsdk.connection.socket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.model.Limit;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$registerLimits$$inlined$listenPublicationMessage$default$1 implements Function1<SocketMessage<?>, Limit> {
    public static final SocketConnection$registerLimits$$inlined$listenPublicationMessage$default$1 IsEnabledMessage = new SocketConnection$registerLimits$$inlined$listenPublicationMessage$default$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Limit invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        Object data = socketMessage2.getData();
        if (data != null) {
            return (Limit) data;
        }
        throw new NullPointerException("null cannot be cast to non-null type rico.com.br.library.bull.socketsdk.data.model.Limit");
    }
}
