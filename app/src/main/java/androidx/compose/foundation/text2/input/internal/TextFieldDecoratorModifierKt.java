package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/KeyboardOptions;", "p0", "IsEnabledMessage", "(Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardOptions;)Landroidx/compose/foundation/text/KeyboardOptions;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDecoratorModifierKt {
    public static final KeyboardOptions IsEnabledMessage(KeyboardOptions keyboardOptions, KeyboardOptions keyboardOptions2) {
        int isEnabledMessageCompanion;
        int colorUtils;
        int isEnabledMessage;
        if (keyboardOptions2 == null) {
            return keyboardOptions;
        }
        int isEnabledMessageCompanion2 = keyboardOptions.getIsEnabledMessageCompanion();
        KeyboardCapitalization.Companion companion = KeyboardCapitalization.INSTANCE;
        if (!KeyboardCapitalization.ColorUtilsCompanion(isEnabledMessageCompanion2, KeyboardCapitalization.Companion.IsEnabledMessageCompanion())) {
            isEnabledMessageCompanion = keyboardOptions.getIsEnabledMessageCompanion();
        } else {
            isEnabledMessageCompanion = keyboardOptions2.getIsEnabledMessageCompanion();
        }
        int i = isEnabledMessageCompanion;
        boolean z = keyboardOptions.getFlutterError() && keyboardOptions2.getFlutterError();
        int colorUtils2 = keyboardOptions.getColorUtils();
        KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
        if (!KeyboardType.FlutterError(colorUtils2, KeyboardType.Companion.ToggleMessageCompanion())) {
            colorUtils = keyboardOptions.getColorUtils();
        } else {
            colorUtils = keyboardOptions2.getColorUtils();
        }
        int i2 = colorUtils;
        int isEnabledMessage2 = keyboardOptions.getIsEnabledMessage();
        ImeAction.Companion companion3 = ImeAction.INSTANCE;
        if (!ImeAction.FlutterError(isEnabledMessage2, ImeAction.Companion.FlutterError())) {
            isEnabledMessage = keyboardOptions.getIsEnabledMessage();
        } else {
            isEnabledMessage = keyboardOptions2.getIsEnabledMessage();
        }
        return new KeyboardOptions(i, z, i2, isEnabledMessage, null, 16, null);
    }
}
