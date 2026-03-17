package kotlinx.coroutines.rx2;

import io.reactivex.ObservableSource;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lio/reactivex/ObservableSource;", "Lkotlinx/coroutines/flow/Flow;", "FlutterError", "(Lio/reactivex/ObservableSource;)Lkotlinx/coroutines/flow/Flow;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RxConvertKt {
    public static final <T> Flow<T> FlutterError(ObservableSource<T> observableSource) {
        return FlowKt.ColorUtils(new RxConvertKt$asFlow$1(observableSource, null));
    }
}
