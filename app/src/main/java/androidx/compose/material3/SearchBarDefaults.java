package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.material3.tokens.SearchBarTokens;
import androidx.compose.material3.tokens.SearchViewTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u008a\u0001\u0010 \u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020\u001e2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u001e2\b\b\u0002\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010+\u001a\u00020\u001e2\b\b\u0002\u0010,\u001a\u00020\u001e2\b\b\u0002\u0010-\u001a\u00020\u001e2\b\b\u0002\u0010.\u001a\u00020\u001e2\b\b\u0002\u0010/\u001a\u00020\u001e2\b\b\u0002\u00100\u001a\u00020\u001eH\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u009e\u0001\u0010 \u001a\u00020!2\b\b\u0002\u00103\u001a\u00020\u001e2\b\b\u0002\u00104\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020\u001e2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u001e2\b\b\u0002\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010+\u001a\u00020\u001e2\b\b\u0002\u0010,\u001a\u00020\u001e2\b\b\u0002\u0010-\u001a\u00020\u001e2\b\b\u0002\u0010.\u001a\u00020\u001e2\b\b\u0002\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020\u001e2\b\b\u0002\u00100\u001a\u00020\u001eH\u0007ø\u0001\u0000¢\u0006\u0004\b7\u00108R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0019\u0010\r\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, d2 = {"Landroidx/compose/material3/SearchBarDefaults;", "", "()V", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM$annotations", "getElevation-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "InputFieldHeight", "getInputFieldHeight-D9Ej5fM", "ShadowElevation", "getShadowElevation-D9Ej5fM", "TonalElevation", "getTonalElevation-D9Ej5fM", "dockedShape", "Landroidx/compose/ui/graphics/Shape;", "getDockedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "fullScreenShape", "getFullScreenShape", "inputFieldShape", "getInputFieldShape", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "colors", "Landroidx/compose/material3/SearchBarColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "dividerColor", "inputFieldColors", "Landroidx/compose/material3/TextFieldColors;", "colors-Klgx-Pg", "(JJLandroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SearchBarColors;", "textColor", "disabledTextColor", "cursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "placeholderColor", "disabledPlaceholderColor", "inputFieldColors--u-KgnY", "(JJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "unfocusedTextColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "inputFieldColors-ITpI4ow", "(JJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TextFieldColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SearchBarDefaults {
    public static final SearchBarDefaults ColorUtils = new SearchBarDefaults();
    private static final float ColorUtilsCompanion;
    private static final float FlutterError;
    private static final float IsEnabledMessage;
    private static final float IsEnabledMessageCompanion;

    private SearchBarDefaults() {
    }

    static {
        SearchBarTokens searchBarTokens = SearchBarTokens.INSTANCE;
        float fFlutterError = SearchBarTokens.FlutterError();
        IsEnabledMessageCompanion = fFlutterError;
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        IsEnabledMessage = ElevationTokens.IsEnabledMessage();
        FlutterError = fFlutterError;
        SearchBarTokens searchBarTokens2 = SearchBarTokens.INSTANCE;
        ColorUtilsCompanion = SearchBarTokens.IsEnabledMessageCompanion();
    }

    public static Shape IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-971556142);
        SearchBarTokens searchBarTokens = SearchBarTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(SearchBarTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape FlutterError(Composer composer) {
        composer.IsEnabledMessage(1665502056);
        SearchViewTokens searchViewTokens = SearchViewTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(SearchViewTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1006952150);
        SearchViewTokens searchViewTokens = SearchViewTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(SearchViewTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static WindowInsets ColorUtils(Composer composer) {
        composer.IsEnabledMessage(2112270157);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessage = WindowInsets_androidKt.IsEnabledMessage(composer);
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessage;
    }

    public static SearchBarColors ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1216168196);
        SearchBarTokens searchBarTokens = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.ColorUtilsCompanion(), composer);
        SearchViewTokens searchViewTokens = SearchViewTokens.INSTANCE;
        SearchBarColors searchBarColors = new SearchBarColors(jColorUtilsCompanion, ColorSchemeKt.ColorUtilsCompanion(SearchViewTokens.IsEnabledMessageCompanion(), composer), FlutterError(composer, 24576), null);
        composer.Messages_gKt();
        return searchBarColors;
    }

    public static TextFieldColors FlutterError(Composer composer, int i) {
        composer.IsEnabledMessage(-602148837);
        SearchBarTokens searchBarTokens = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.IsEnabledMessage(), composer);
        SearchBarTokens searchBarTokens2 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.IsEnabledMessage(), composer);
        FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTextFieldTokens.ToggleMessageCompanion(), composer), 0.38f);
        FilledTextFieldTokens filledTextFieldTokens2 = FilledTextFieldTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(FilledTextFieldTokens.ColorUtils(), composer);
        TextSelectionColors textSelectionColors = (TextSelectionColors) composer.IsEnabledMessage((CompositionLocal) TextSelectionColorsKt.ColorUtils());
        SearchBarTokens searchBarTokens3 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.ToggleMessageCompanion(), composer);
        SearchBarTokens searchBarTokens4 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.ToggleMessageCompanion(), composer);
        FilledTextFieldTokens filledTextFieldTokens3 = FilledTextFieldTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTextFieldTokens.WakelockPlusApiCompanion(), composer), 0.38f);
        SearchBarTokens searchBarTokens5 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.WakelockPlusApi(), composer);
        SearchBarTokens searchBarTokens6 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.WakelockPlusApi(), composer);
        FilledTextFieldTokens filledTextFieldTokens4 = FilledTextFieldTokens.INSTANCE;
        long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTextFieldTokens.Messages_gKt(), composer), 0.38f);
        SearchBarTokens searchBarTokens7 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.ToggleMessage(), composer);
        SearchBarTokens searchBarTokens8 = SearchBarTokens.INSTANCE;
        long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(SearchBarTokens.ToggleMessage(), composer);
        FilledTextFieldTokens filledTextFieldTokens5 = FilledTextFieldTokens.INSTANCE;
        long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(FilledTextFieldTokens.ToggleMessageCompanion(), composer), 0.38f);
        TextFieldDefaults textFieldDefaults = TextFieldDefaults.ColorUtilsCompanion;
        TextFieldColors textFieldColorsColorUtils = TextFieldDefaults.ColorUtils(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError, jColorUtilsCompanion3, textSelectionColors, jColorUtilsCompanion4, jColorUtilsCompanion5, jFlutterError2, jColorUtilsCompanion6, jColorUtilsCompanion7, jFlutterError3, jColorUtilsCompanion8, jColorUtilsCompanion9, jFlutterError4, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 0, 0, 0, 3072, 1204058872, 4095);
        composer.Messages_gKt();
        return textFieldColorsColorUtils;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static float FlutterError() {
        return IsEnabledMessage;
    }

    public static float IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
