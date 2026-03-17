package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.functions.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final /* synthetic */ class BaseSocket$sam$i$io_reactivex_functions_Predicate$0 implements Predicate {
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return ((Boolean) this.IsEnabledMessageCompanion.invoke(obj)).booleanValue();
    }

    public BaseSocket$sam$i$io_reactivex_functions_Predicate$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
