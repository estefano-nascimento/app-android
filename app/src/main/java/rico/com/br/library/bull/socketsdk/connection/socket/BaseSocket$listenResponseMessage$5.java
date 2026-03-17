package rico.com.br.library.bull.socketsdk.connection.socket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$listenResponseMessage$5 implements Function1<SocketMessage.RequestResponse<?>, Boolean> {
    final /* synthetic */ int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(SocketMessage.RequestResponse<?> requestResponse) {
        SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
        Intrinsics.checkNotNullParameter(requestResponse2, "");
        boolean z = true;
        if (requestResponse2.getRequestId() != this.FlutterError && requestResponse2.getRequestId() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public BaseSocket$listenResponseMessage$5(int i) {
        this.FlutterError = i;
    }
}
