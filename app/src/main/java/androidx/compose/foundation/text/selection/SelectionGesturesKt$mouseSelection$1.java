package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "mouseSelection", ColorUtilsCompanion = "SelectionGestures.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionGesturesKt", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {153, 176}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$mouseSelection", "observer", "$this$mouseSelection", "observer"})
final class SelectionGesturesKt$mouseSelection$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return SelectionGesturesKt.IsEnabledMessageCompanion(null, null, null, null, this);
    }

    SelectionGesturesKt$mouseSelection$1(Continuation<? super SelectionGesturesKt$mouseSelection$1> continuation) {
        super(continuation);
    }
}
