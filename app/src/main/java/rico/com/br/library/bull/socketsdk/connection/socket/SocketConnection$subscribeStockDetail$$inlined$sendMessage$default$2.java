package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.StockDetail;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$subscribeStockDetail$$inlined$sendMessage$default$2 implements Function1<Unit, MaybeSource<? extends List<? extends StockDetail>>> {
    final /* synthetic */ Maybe ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ MaybeSource<? extends List<? extends StockDetail>> invoke(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return this.ColorUtils;
    }
}
