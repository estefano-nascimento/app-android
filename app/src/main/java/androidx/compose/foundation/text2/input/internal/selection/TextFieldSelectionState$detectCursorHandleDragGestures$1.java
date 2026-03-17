package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "detectCursorHandleDragGestures", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {498}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "cursorDragStart", "cursorDragDelta"})
final class TextFieldSelectionState$detectCursorHandleDragGestures$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ TextFieldSelectionState WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion((PointerInputScope) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectCursorHandleDragGestures$1(TextFieldSelectionState textFieldSelectionState, Continuation<? super TextFieldSelectionState$detectCursorHandleDragGestures$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = textFieldSelectionState;
    }
}
