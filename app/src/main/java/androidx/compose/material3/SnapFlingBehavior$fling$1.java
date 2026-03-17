package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "fling", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior", IsEnabledMessage = {}, IsEnabledMessageCompanion = {95}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SnapFlingBehavior$fling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ SnapFlingBehavior FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessage(null, 0.0f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$fling$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$fling$1> continuation) {
        super(continuation);
        this.FlutterError = snapFlingBehavior;
    }
}
