package androidx.compose.foundation.text2.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "detectSelectionHandleDragGestures", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {740}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"this", "dragBeginPosition", "dragTotalDistance", "handle"})
final class TextFieldSelectionState$detectSelectionHandleDragGestures$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object Messages_gKt;
    final /* synthetic */ TextFieldSelectionState WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.Messages_gKt = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.IsEnabledMessage(null, false, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectSelectionHandleDragGestures$1(TextFieldSelectionState textFieldSelectionState, Continuation<? super TextFieldSelectionState$detectSelectionHandleDragGestures$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = textFieldSelectionState;
    }
}
