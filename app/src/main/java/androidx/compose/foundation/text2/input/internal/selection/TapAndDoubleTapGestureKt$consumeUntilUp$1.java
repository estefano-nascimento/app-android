package androidx.compose.foundation.text2.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "consumeUntilUp", ColorUtilsCompanion = "TapAndDoubleTapGesture.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {108}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$consumeUntilUp"})
final class TapAndDoubleTapGestureKt$consumeUntilUp$1 extends ContinuationImpl {
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return TapAndDoubleTapGestureKt.IsEnabledMessageCompanion(null, this);
    }

    TapAndDoubleTapGestureKt$consumeUntilUp$1(Continuation<? super TapAndDoubleTapGestureKt$consumeUntilUp$1> continuation) {
        super(continuation);
    }
}
