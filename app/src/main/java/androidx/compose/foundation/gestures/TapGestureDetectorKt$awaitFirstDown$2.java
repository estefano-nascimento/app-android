package androidx.compose.foundation.gestures;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitFirstDown", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {279}, ToggleMessage = {"L$0", "L$1", "Z$0"}, ToggleMessageCompanion = {"$this$awaitFirstDown", StateEvent.ActionValue.STAGE_PASS, "requireUnconsumed"})
final class TapGestureDetectorKt$awaitFirstDown$2 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    boolean IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.ColorUtils(null, false, null, this);
    }

    TapGestureDetectorKt$awaitFirstDown$2(Continuation<? super TapGestureDetectorKt$awaitFirstDown$2> continuation) {
        super(continuation);
    }
}
