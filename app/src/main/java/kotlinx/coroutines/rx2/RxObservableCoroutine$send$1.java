package kotlinx.coroutines.rx2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "send", ColorUtilsCompanion = "RxObservable.kt", FlutterError = "kotlinx.coroutines.rx2.RxObservableCoroutine", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {117}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "element"})
final class RxObservableCoroutine$send$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ RxObservableCoroutine<T> FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessage((Object) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RxObservableCoroutine$send$1(RxObservableCoroutine<T> rxObservableCoroutine, Continuation<? super RxObservableCoroutine$send$1> continuation) {
        super(continuation);
        this.FlutterError = rxObservableCoroutine;
    }
}
