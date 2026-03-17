package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "snapToFraction", ColorUtilsCompanion = "Transition.kt", FlutterError = "androidx.compose.animation.core.SeekableTransitionState", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {228}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SeekableTransitionState$snapToFraction$1 extends ContinuationImpl {
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ SeekableTransitionState<S> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$snapToFraction$1(SeekableTransitionState<S> seekableTransitionState, Continuation<? super SeekableTransitionState$snapToFraction$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = seekableTransitionState;
    }
}
