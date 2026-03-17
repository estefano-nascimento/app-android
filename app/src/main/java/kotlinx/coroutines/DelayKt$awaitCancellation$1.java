package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitCancellation", ColorUtilsCompanion = "Delay.kt", FlutterError = "kotlinx.coroutines.DelayKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {163}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DelayKt$awaitCancellation$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return DelayKt.ColorUtilsCompanion(this);
    }

    DelayKt$awaitCancellation$1(Continuation<? super DelayKt$awaitCancellation$1> continuation) {
        super(continuation);
    }
}
