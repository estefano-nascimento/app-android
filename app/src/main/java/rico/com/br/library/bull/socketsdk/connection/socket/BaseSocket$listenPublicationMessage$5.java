package rico.com.br.library.bull.socketsdk.connection.socket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$listenPublicationMessage$5<T> implements Function1<SocketMessage<?>, T> {
    public static final BaseSocket$listenPublicationMessage$5 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        Object data = socketMessage2.getData();
        Intrinsics.reifiedOperationMarker(1, "T");
        return data;
    }

    static {
        Intrinsics.needClassReification();
        IsEnabledMessageCompanion = new BaseSocket$listenPublicationMessage$5();
    }
}
