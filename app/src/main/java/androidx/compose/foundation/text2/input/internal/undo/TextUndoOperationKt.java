package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.EditingBuffer;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState;", "Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/TextFieldState;Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;)V", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextUndoOperationKt {
    public static final void FlutterError(TextFieldState textFieldState, TextUndoOperation textUndoOperation) {
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        editingBuffer.ColorUtils(textUndoOperation.getFlutterError(), textUndoOperation.getFlutterError() + textUndoOperation.getColorUtilsCompanion().length(), textUndoOperation.getToggleMessageCompanion());
        editingBuffer.ColorUtilsCompanion(TextRange.Messages_gKt(textUndoOperation.getToggleMessage()), TextRange.IsEnabledMessage(textUndoOperation.getToggleMessage()));
        String string = textFieldState.IsEnabledMessage.toString();
        EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(string, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt), textFieldState.IsEnabledMessage.IsEnabledMessage());
        textFieldState.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion);
        textFieldState.IsEnabledMessageCompanion(textFieldCharSequenceFlutterError, textFieldCharSequenceIsEnabledMessageCompanion);
    }

    public static final void IsEnabledMessageCompanion(TextFieldState textFieldState, TextUndoOperation textUndoOperation) {
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        editingBuffer.ColorUtils(textUndoOperation.getFlutterError(), textUndoOperation.getFlutterError() + textUndoOperation.getToggleMessageCompanion().length(), textUndoOperation.getColorUtilsCompanion());
        editingBuffer.ColorUtilsCompanion(TextRange.Messages_gKt(textUndoOperation.getIsEnabledMessageCompanion()), TextRange.IsEnabledMessage(textUndoOperation.getIsEnabledMessageCompanion()));
        String string = textFieldState.IsEnabledMessage.toString();
        EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(string, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt), textFieldState.IsEnabledMessage.IsEnabledMessage());
        textFieldState.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion);
        textFieldState.IsEnabledMessageCompanion(textFieldCharSequenceFlutterError, textFieldCharSequenceIsEnabledMessageCompanion);
    }
}
