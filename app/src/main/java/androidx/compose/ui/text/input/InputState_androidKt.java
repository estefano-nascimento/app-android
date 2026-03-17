package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "Landroid/view/inputmethod/ExtractedText;", "ColorUtils", "(Landroidx/compose/ui/text/input/TextFieldValue;)Landroid/view/inputmethod/ExtractedText;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InputState_androidKt {
    public static final ExtractedText ColorUtils(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.ColorUtilsCompanion.getColorUtils();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.ColorUtilsCompanion.getColorUtils().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.ToggleMessageCompanion(textFieldValue.getIsEnabledMessage());
        extractedText.selectionEnd = TextRange.ToggleMessage(textFieldValue.getIsEnabledMessage());
        extractedText.flags = !StringsKt.contains$default((CharSequence) textFieldValue.ColorUtilsCompanion.getColorUtils(), '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }
}
