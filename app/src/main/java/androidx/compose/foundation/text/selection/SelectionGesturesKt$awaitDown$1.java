package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitDown", ColorUtilsCompanion = "SelectionGestures.kt", FlutterError = "androidx.compose.foundation.text.selection.SelectionGesturesKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {225}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$awaitDown"})
final class SelectionGesturesKt$awaitDown$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return SelectionGesturesKt.IsEnabledMessageCompanion((AwaitPointerEventScope) null, this);
    }

    SelectionGesturesKt$awaitDown$1(Continuation<? super SelectionGesturesKt$awaitDown$1> continuation) {
        super(continuation);
    }
}
