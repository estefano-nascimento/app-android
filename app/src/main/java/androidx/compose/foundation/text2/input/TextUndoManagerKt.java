package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text.UndoManagerKt;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text2.input.internal.undo.TextEditType;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a3\u0010\f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u000e\u001a\u00020\t*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "p0", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;)Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "Landroidx/compose/foundation/text2/input/TextUndoManager;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "p1", "Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "p2", "", "p3", "", "FlutterError", "(Landroidx/compose/foundation/text2/input/TextUndoManager;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;Z)V", "ColorUtils", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextUndoManagerKt {
    public static final TextUndoOperation IsEnabledMessageCompanion(TextUndoOperation textUndoOperation, TextUndoOperation textUndoOperation2) {
        if (!textUndoOperation.getColorUtils() || !textUndoOperation2.getColorUtils() || textUndoOperation2.getWakelockPlusApiCompanion() < textUndoOperation.getWakelockPlusApiCompanion() || textUndoOperation2.getWakelockPlusApiCompanion() - textUndoOperation.getWakelockPlusApiCompanion() >= UndoManagerKt.IsEnabledMessageCompanion() || ColorUtils(textUndoOperation) || ColorUtils(textUndoOperation2) || textUndoOperation.getMessages_gKt() != textUndoOperation2.getMessages_gKt()) {
            return null;
        }
        if (textUndoOperation.getMessages_gKt() == TextEditType.Insert && textUndoOperation.getFlutterError() + textUndoOperation.getColorUtilsCompanion().length() == textUndoOperation2.getFlutterError()) {
            int flutterError = textUndoOperation.getFlutterError();
            StringBuilder sb = new StringBuilder();
            sb.append(textUndoOperation.getColorUtilsCompanion());
            sb.append(textUndoOperation2.getColorUtilsCompanion());
            return new TextUndoOperation(flutterError, "", sb.toString(), textUndoOperation.getToggleMessage(), textUndoOperation2.getIsEnabledMessageCompanion(), textUndoOperation.getWakelockPlusApiCompanion(), false, 64, null);
        }
        if (textUndoOperation.getMessages_gKt() == TextEditType.Delete && textUndoOperation.ColorUtilsCompanion() == textUndoOperation2.ColorUtilsCompanion() && (textUndoOperation.ColorUtilsCompanion() == TextDeleteType.Start || textUndoOperation.ColorUtilsCompanion() == TextDeleteType.End)) {
            if (textUndoOperation.getFlutterError() == textUndoOperation2.getFlutterError() + textUndoOperation2.getToggleMessageCompanion().length()) {
                int flutterError2 = textUndoOperation2.getFlutterError();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(textUndoOperation2.getToggleMessageCompanion());
                sb2.append(textUndoOperation.getToggleMessageCompanion());
                return new TextUndoOperation(flutterError2, sb2.toString(), "", textUndoOperation.getToggleMessage(), textUndoOperation2.getIsEnabledMessageCompanion(), textUndoOperation.getWakelockPlusApiCompanion(), false, 64, null);
            }
            if (textUndoOperation.getFlutterError() == textUndoOperation2.getFlutterError()) {
                int flutterError3 = textUndoOperation.getFlutterError();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(textUndoOperation.getToggleMessageCompanion());
                sb3.append(textUndoOperation2.getToggleMessageCompanion());
                return new TextUndoOperation(flutterError3, sb3.toString(), "", textUndoOperation.getToggleMessage(), textUndoOperation2.getIsEnabledMessageCompanion(), textUndoOperation.getWakelockPlusApiCompanion(), false, 64, null);
            }
        }
        return null;
    }

    public static final void FlutterError(TextUndoManager textUndoManager, TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, TextFieldBuffer.ChangeList changeList, boolean z) {
        if (changeList.ColorUtilsCompanion() > 1) {
            textUndoManager.FlutterError(new TextUndoOperation(0, textFieldCharSequence.toString(), textFieldCharSequence2.toString(), textFieldCharSequence.getColorUtilsCompanion(), textFieldCharSequence2.getColorUtilsCompanion(), 0L, false, 32, null));
            return;
        }
        if (changeList.ColorUtilsCompanion() == 1) {
            long jIsEnabledMessage = changeList.IsEnabledMessage(0);
            long jColorUtils = changeList.ColorUtils(0);
            if (TextRange.ColorUtils(jIsEnabledMessage) && TextRange.ColorUtils(jColorUtils)) {
                return;
            }
            textUndoManager.FlutterError(new TextUndoOperation(TextRange.ToggleMessageCompanion(jIsEnabledMessage), TextRangeKt.ColorUtilsCompanion(textFieldCharSequence, jIsEnabledMessage), TextRangeKt.ColorUtilsCompanion(textFieldCharSequence2, jColorUtils), textFieldCharSequence.getColorUtilsCompanion(), textFieldCharSequence2.getColorUtilsCompanion(), 0L, z, 32, null));
        }
    }

    private static final boolean ColorUtils(TextUndoOperation textUndoOperation) {
        return Intrinsics.areEqual(textUndoOperation.getColorUtilsCompanion(), Global.NEWLINE) || Intrinsics.areEqual(textUndoOperation.getColorUtilsCompanion(), "\r\n");
    }
}
