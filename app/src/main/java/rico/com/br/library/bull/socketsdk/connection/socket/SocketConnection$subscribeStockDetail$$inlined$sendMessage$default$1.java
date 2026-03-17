package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.model.StockDetail;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$subscribeStockDetail$$inlined$sendMessage$default$1 implements Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends List<? extends StockDetail>>> {
    final /* synthetic */ boolean ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ MaybeSource<? extends List<? extends StockDetail>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
        Maybe map;
        final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
        Intrinsics.checkNotNullParameter(requestResponse2, "");
        if (!requestResponse2.getIsSuccess() && this.ColorUtils) {
            map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
        } else {
            map = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStockDetail$$inlined$sendMessage$default$1.1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return requestResponse2.getData();
                }
            }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStockDetail$$inlined$sendMessage$default$1.2
                @Override // io.reactivex.functions.Function
                public final T apply(Object obj) {
                    Intrinsics.checkNotNullParameter(obj, "");
                    return (T) ((List) obj);
                }
            });
        }
        return map;
    }
}
