package androidx.compose.foundation.gestures;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "waitForUpOrCancellation", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {305, 320}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$waitForUpOrCancellation", StateEvent.ActionValue.STAGE_PASS, "$this$waitForUpOrCancellation", StateEvent.ActionValue.STAGE_PASS})
final class TapGestureDetectorKt$waitForUpOrCancellation$2 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.FlutterError(null, null, this);
    }

    TapGestureDetectorKt$waitForUpOrCancellation$2(Continuation<? super TapGestureDetectorKt$waitForUpOrCancellation$2> continuation) {
        super(continuation);
    }
}
