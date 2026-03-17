package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "touchSelection", ColorUtilsCompanion = "SelectionGestures.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionGesturesKt", IsEnabledMessage = {0, 0, 0, 1, 1}, IsEnabledMessageCompanion = {119, 123}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$touchSelection", "observer", "firstDown", "$this$touchSelection", "observer"})
final class SelectionGesturesKt$touchSelection$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return SelectionGesturesKt.FlutterError(null, null, null, this);
    }

    SelectionGesturesKt$touchSelection$1(Continuation<? super SelectionGesturesKt$touchSelection$1> continuation) {
        super(continuation);
    }
}
