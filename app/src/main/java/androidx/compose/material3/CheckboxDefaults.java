package androidx.compose.material3;

import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJN\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/CheckboxDefaults;", "", "()V", "defaultCheckboxColors", "Landroidx/compose/material3/CheckboxColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCheckboxColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CheckboxColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CheckboxColors;", "checkedColor", "Landroidx/compose/ui/graphics/Color;", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", "colors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CheckboxColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CheckboxDefaults {
    public static final CheckboxDefaults ColorUtilsCompanion = new CheckboxDefaults();

    private CheckboxDefaults() {
    }

    public static CheckboxColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(-9530498);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        CheckboxColors checkboxColors = colorSchemeFlutterError.ToggleMessageCompanion;
        if (checkboxColors == null) {
            CheckboxTokens checkboxTokens = CheckboxTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.ColorUtils());
            Color.Companion companion = Color.INSTANCE;
            long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
            CheckboxTokens checkboxTokens2 = CheckboxTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.ColorUtilsCompanion());
            Color.Companion companion2 = Color.INSTANCE;
            long jIsEnabledMessage2 = Color.Companion.IsEnabledMessage();
            CheckboxTokens checkboxTokens3 = CheckboxTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.FlutterError()), 0.38f);
            Color.Companion companion3 = Color.INSTANCE;
            long jIsEnabledMessage3 = Color.Companion.IsEnabledMessage();
            CheckboxTokens checkboxTokens4 = CheckboxTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.FlutterError()), 0.38f);
            CheckboxTokens checkboxTokens5 = CheckboxTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.ColorUtilsCompanion());
            CheckboxTokens checkboxTokens6 = CheckboxTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.WakelockPlusApi());
            CheckboxTokens checkboxTokens7 = CheckboxTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.FlutterError()), 0.38f);
            CheckboxTokens checkboxTokens8 = CheckboxTokens.INSTANCE;
            long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.IsEnabledMessageCompanion()), 0.38f);
            CheckboxTokens checkboxTokens9 = CheckboxTokens.INSTANCE;
            checkboxColors = new CheckboxColors(jColorUtilsCompanion, jIsEnabledMessage, jColorUtilsCompanion2, jIsEnabledMessage2, jFlutterError, jIsEnabledMessage3, jFlutterError2, jColorUtilsCompanion3, jColorUtilsCompanion4, jFlutterError3, jFlutterError4, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, CheckboxTokens.FlutterError()), 0.38f), null);
            colorSchemeFlutterError.ToggleMessageCompanion = checkboxColors;
        }
        composer.Messages_gKt();
        return checkboxColors;
    }
}
