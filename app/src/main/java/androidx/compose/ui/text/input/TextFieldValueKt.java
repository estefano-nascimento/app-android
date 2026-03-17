package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/ui/text/AnnotatedString;", "FlutterError", "(Landroidx/compose/ui/text/input/TextFieldValue;)Landroidx/compose/ui/text/AnnotatedString;", "", "p0", "ColorUtils", "(Landroidx/compose/ui/text/input/TextFieldValue;I)Landroidx/compose/ui/text/AnnotatedString;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldValueKt {
    public static final AnnotatedString IsEnabledMessageCompanion(TextFieldValue textFieldValue, int i) {
        return textFieldValue.getColorUtilsCompanion().subSequence(Math.max(0, TextRange.ToggleMessageCompanion(textFieldValue.getIsEnabledMessage()) - i), TextRange.ToggleMessageCompanion(textFieldValue.getIsEnabledMessage()));
    }

    public static final AnnotatedString ColorUtils(TextFieldValue textFieldValue, int i) {
        return textFieldValue.getColorUtilsCompanion().subSequence(TextRange.ToggleMessage(textFieldValue.getIsEnabledMessage()), Math.min(TextRange.ToggleMessage(textFieldValue.getIsEnabledMessage()) + i, textFieldValue.ColorUtilsCompanion.getColorUtils().length()));
    }

    public static final AnnotatedString FlutterError(TextFieldValue textFieldValue) {
        AnnotatedString colorUtilsCompanion = textFieldValue.getColorUtilsCompanion();
        long isEnabledMessage = textFieldValue.getIsEnabledMessage();
        return colorUtilsCompanion.subSequence(TextRange.ToggleMessageCompanion(isEnabledMessage), TextRange.ToggleMessage(isEnabledMessage));
    }
}
