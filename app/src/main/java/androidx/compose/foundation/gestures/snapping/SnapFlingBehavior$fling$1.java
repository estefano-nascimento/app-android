package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "fling", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {165}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"onRemainingScrollOffsetUpdate"})
final class SnapFlingBehavior$fling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ SnapFlingBehavior ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.ColorUtilsCompanion(null, 0.0f, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$fling$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$fling$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = snapFlingBehavior;
    }
}
