package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$sendMessage$$inlined$listenResponseMessage$default$1<T> implements Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends T>> {
    final /* synthetic */ boolean IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(SocketMessage.RequestResponse<?> requestResponse) {
        Maybe map;
        final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
        Intrinsics.checkNotNullParameter(requestResponse2, "");
        if (!requestResponse2.getIsSuccess() && this.IsEnabledMessage) {
            map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
        } else {
            Maybe maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$sendMessage$$inlined$listenResponseMessage$default$1.1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return requestResponse2.getData();
                }
            });
            Intrinsics.needClassReification();
            map = maybeFromCallable.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$sendMessage$$inlined$listenResponseMessage$default$1.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Function
                public final T apply(Object obj) {
                    Intrinsics.checkNotNullParameter(obj, "");
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return obj;
                }
            });
        }
        return map;
    }
}
