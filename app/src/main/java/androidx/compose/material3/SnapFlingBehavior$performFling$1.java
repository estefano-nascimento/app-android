package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "performFling", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior", IsEnabledMessage = {}, IsEnabledMessageCompanion = {83}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SnapFlingBehavior$performFling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ SnapFlingBehavior FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessageCompanion(null, 0.0f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$performFling$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$performFling$1> continuation) {
        super(continuation);
        this.FlutterError = snapFlingBehavior;
    }
}
