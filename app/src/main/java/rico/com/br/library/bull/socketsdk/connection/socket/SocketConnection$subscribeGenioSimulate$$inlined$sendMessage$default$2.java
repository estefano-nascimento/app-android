package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.GenioSimulateResponse;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$subscribeGenioSimulate$$inlined$sendMessage$default$2 implements Function1<Unit, MaybeSource<? extends GenioSimulateResponse>> {
    final /* synthetic */ Maybe ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ MaybeSource<? extends GenioSimulateResponse> invoke(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return this.ColorUtils;
    }
}
