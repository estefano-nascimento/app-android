package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements Function3<OnTimeout, SelectInstance<?>, Object, Unit> {
    public static final OnTimeout$selectClause$1 FlutterError = new OnTimeout$selectClause$1();

    public final void IsEnabledMessageCompanion(OnTimeout onTimeout, SelectInstance<?> selectInstance, Object obj) {
        OnTimeout.IsEnabledMessage(onTimeout, selectInstance, obj);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(OnTimeout onTimeout, SelectInstance<?> selectInstance, Object obj) {
        IsEnabledMessageCompanion(onTimeout, selectInstance, obj);
        return Unit.INSTANCE;
    }

    OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register$2be9f883", "register$2be9f883(Lkotlinx/coroutines/selects/SelectInstance;)V", 0);
    }
}
