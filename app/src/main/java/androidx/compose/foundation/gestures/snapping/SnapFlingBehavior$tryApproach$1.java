package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "tryApproach", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", IsEnabledMessage = {}, IsEnabledMessageCompanion = {213}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SnapFlingBehavior$tryApproach$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ SnapFlingBehavior IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return SnapFlingBehavior.IsEnabledMessageCompanion(this.IsEnabledMessage, null, 0.0f, 0.0f, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$tryApproach$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$tryApproach$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = snapFlingBehavior;
    }
}
