package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/ProduceFrameSignal;", "", "<init>", "()V", "p0", "", "ColorUtils", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ProduceFrameSignal {
    Object ColorUtilsCompanion;

    public final Object ColorUtils(Object obj, Continuation<? super Unit> continuation) {
        synchronized (obj) {
            if (this.ColorUtilsCompanion != RecomposerKt.ColorUtilsCompanion) {
                Unit unit = Unit.INSTANCE;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                cancellableContinuationImpl.WakelockPlusApi();
                CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                synchronized (obj) {
                    if (this.ColorUtilsCompanion == RecomposerKt.ColorUtilsCompanion) {
                        this.ColorUtilsCompanion = RecomposerKt.ColorUtils;
                    } else {
                        this.ColorUtilsCompanion = cancellableContinuationImpl2;
                        cancellableContinuationImpl2 = null;
                    }
                }
                if (cancellableContinuationImpl2 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                }
                Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
                if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
            }
            this.ColorUtilsCompanion = RecomposerKt.ColorUtils;
            return Unit.INSTANCE;
        }
    }
}
