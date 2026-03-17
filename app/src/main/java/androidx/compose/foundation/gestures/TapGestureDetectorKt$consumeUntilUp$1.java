package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "consumeUntilUp", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {195}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$consumeUntilUp"})
final class TapGestureDetectorKt$consumeUntilUp$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.FlutterError(null, this);
    }

    TapGestureDetectorKt$consumeUntilUp$1(Continuation<? super TapGestureDetectorKt$consumeUntilUp$1> continuation) {
        super(continuation);
    }
}
