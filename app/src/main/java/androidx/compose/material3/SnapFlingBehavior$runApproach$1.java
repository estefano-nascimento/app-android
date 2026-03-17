package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "runApproach", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {154}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SnapFlingBehavior$runApproach$1 extends ContinuationImpl {
    final /* synthetic */ SnapFlingBehavior ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.ColorUtils.IsEnabledMessage(null, 0.0f, 0.0f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$runApproach$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$runApproach$1> continuation) {
        super(continuation);
        this.ColorUtils = snapFlingBehavior;
    }
}
