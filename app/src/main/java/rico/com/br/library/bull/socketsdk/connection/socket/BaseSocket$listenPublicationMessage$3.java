package rico.com.br.library.bull.socketsdk.connection.socket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$listenPublicationMessage$3 implements Function1<SocketMessage<?>, Boolean> {
    final /* synthetic */ MessageType FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        return Boolean.valueOf(socketMessage2.getType() == this.FlutterError && socketMessage2.getIsSuccess() && socketMessage2.getData() != null);
    }

    public BaseSocket$listenPublicationMessage$3(MessageType messageType) {
        this.FlutterError = messageType;
    }
}
