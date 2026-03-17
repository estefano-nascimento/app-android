package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$sendMessage$1<T> implements Function1<Unit, MaybeSource<? extends T>> {
    final /* synthetic */ Maybe<T> FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return this.FlutterError;
    }
}
