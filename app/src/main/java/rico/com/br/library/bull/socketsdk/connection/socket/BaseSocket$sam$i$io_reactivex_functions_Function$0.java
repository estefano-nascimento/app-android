package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final /* synthetic */ class BaseSocket$sam$i$io_reactivex_functions_Function$0 implements Function {
    private final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.FlutterError.invoke(obj);
    }

    public BaseSocket$sam$i$io_reactivex_functions_Function$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
