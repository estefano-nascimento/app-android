package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class RxObservableCoroutine$onSend$1 extends FunctionReferenceImpl implements Function3<RxObservableCoroutine<?>, SelectInstance<?>, Object, Unit> {
    public static final RxObservableCoroutine$onSend$1 FlutterError = new RxObservableCoroutine$onSend$1();

    public final void ColorUtils(RxObservableCoroutine<?> rxObservableCoroutine, SelectInstance<?> selectInstance, Object obj) {
        RxObservableCoroutine.FlutterError((RxObservableCoroutine) rxObservableCoroutine, (SelectInstance) selectInstance, obj);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(RxObservableCoroutine<?> rxObservableCoroutine, SelectInstance<?> selectInstance, Object obj) {
        ColorUtils(rxObservableCoroutine, selectInstance, obj);
        return Unit.INSTANCE;
    }

    RxObservableCoroutine$onSend$1() {
        super(3, RxObservableCoroutine.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }
}
