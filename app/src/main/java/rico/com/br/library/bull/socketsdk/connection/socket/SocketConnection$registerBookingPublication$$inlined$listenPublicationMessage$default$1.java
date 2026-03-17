package rico.com.br.library.bull.socketsdk.connection.socket;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$registerBookingPublication$$inlined$listenPublicationMessage$default$1 implements Function1<SocketMessage<?>, Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>> {
    public static final SocketConnection$registerBookingPublication$$inlined$listenPublicationMessage$default$1 IsEnabledMessage = new SocketConnection$registerBookingPublication$$inlined$listenPublicationMessage$default$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>> invoke(SocketMessage<?> socketMessage) {
        SocketMessage<?> socketMessage2 = socketMessage;
        Intrinsics.checkNotNullParameter(socketMessage2, "");
        Object data = socketMessage2.getData();
        if (data != null) {
            return (Pair) data;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Pair<kotlin.collections.List<rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity>, kotlin.collections.List<rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity>>");
    }
}
