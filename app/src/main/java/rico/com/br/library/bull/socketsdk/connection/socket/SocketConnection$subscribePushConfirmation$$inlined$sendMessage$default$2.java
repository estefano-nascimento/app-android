package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection$subscribePushConfirmation$$inlined$sendMessage$default$2 implements Function1<Unit, MaybeSource<? extends Unit>> {
    final /* synthetic */ Maybe IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ MaybeSource<? extends Unit> invoke(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return this.IsEnabledMessageCompanion;
    }
}
