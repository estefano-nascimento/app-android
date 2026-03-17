package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "withPermit", ColorUtilsCompanion = "Semaphore.kt", FlutterError = "kotlinx.coroutines.sync.SemaphoreKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {86}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$withPermit", "action"})
final class SemaphoreKt$withPermit$1<T> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return SemaphoreKt.IsEnabledMessage(this);
    }

    SemaphoreKt$withPermit$1(Continuation<? super SemaphoreKt$withPermit$1> continuation) {
        super(continuation);
    }
}
