package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitFirstOrElse", ColorUtilsCompanion = "RxAwait.kt", FlutterError = "kotlinx.coroutines.rx2.RxAwaitKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {200}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"defaultValue"})
final class RxAwaitKt$awaitFirstOrElse$1<T> extends ContinuationImpl {
    int ColorUtilsCompanion;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return RxAwaitKt.ColorUtilsCompanion((Function0) null, this);
    }

    RxAwaitKt$awaitFirstOrElse$1(Continuation<? super RxAwaitKt$awaitFirstOrElse$1> continuation) {
        super(continuation);
    }
}
