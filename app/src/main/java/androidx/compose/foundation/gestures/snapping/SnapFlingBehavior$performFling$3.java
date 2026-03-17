package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "performFling", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", IsEnabledMessage = {}, IsEnabledMessageCompanion = {151}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SnapFlingBehavior$performFling$3 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int IsEnabledMessage;
    final /* synthetic */ SnapFlingBehavior IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtils(null, 0.0f, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$performFling$3(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$performFling$3> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = snapFlingBehavior;
    }
}
