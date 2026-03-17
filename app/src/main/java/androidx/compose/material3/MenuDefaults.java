package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\rJN\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/MenuDefaults;", "", "()V", "DropdownMenuItemContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getDropdownMenuItemContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "defaultMenuItemColors", "Landroidx/compose/material3/MenuItemColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultMenuItemColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/MenuItemColors;", "itemColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/MenuItemColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "itemColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/MenuItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuDefaults {
    public static final MenuDefaults IsEnabledMessageCompanion = new MenuDefaults();
    private static final PaddingValues ColorUtilsCompanion = PaddingKt.IsEnabledMessage(MenuKt.IsEnabledMessageCompanion, Dp.FlutterError(0.0f));

    private MenuDefaults() {
    }

    public static MenuItemColors ColorUtils(ColorScheme colorScheme) {
        MenuItemColors menuItemColors = colorScheme._BOUNDARY;
        if (menuItemColors != null) {
            return menuItemColors;
        }
        MenuTokens menuTokens = MenuTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.WakelockPlusApiCompanion());
        MenuTokens menuTokens2 = MenuTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.ToggleMessage());
        MenuTokens menuTokens3 = MenuTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
        MenuTokens menuTokens4 = MenuTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.IsEnabledMessage()), 0.38f);
        MenuTokens menuTokens5 = MenuTokens.INSTANCE;
        long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.ToggleMessageCompanion()), 0.38f);
        MenuTokens menuTokens6 = MenuTokens.INSTANCE;
        MenuItemColors menuItemColors2 = new MenuItemColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jFlutterError, jFlutterError2, Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, MenuTokens.WakelockPlusApi()), 0.38f), null);
        colorScheme._BOUNDARY = menuItemColors2;
        return menuItemColors2;
    }

    public static PaddingValues IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
