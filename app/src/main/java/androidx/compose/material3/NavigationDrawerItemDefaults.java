package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.NavigationDrawerTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jb\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/NavigationDrawerItemDefaults;", "", "()V", "ItemPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getItemPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "colors", "Landroidx/compose/material3/NavigationDrawerItemColors;", "selectedContainerColor", "Landroidx/compose/ui/graphics/Color;", "unselectedContainerColor", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedBadgeColor", "unselectedBadgeColor", "colors-oq7We08", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationDrawerItemColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationDrawerItemDefaults {
    public static final NavigationDrawerItemDefaults ColorUtils = new NavigationDrawerItemDefaults();
    private static final PaddingValues ColorUtilsCompanion = PaddingKt.IsEnabledMessage(Dp.FlutterError(12.0f), 0.0f, 2);

    private NavigationDrawerItemDefaults() {
    }

    public static NavigationDrawerItemColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1574983348);
        NavigationDrawerTokens navigationDrawerTokens = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.FlutterError(), composer);
        NavigationDrawerTokens navigationDrawerTokens2 = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.Messages_gKt(), composer);
        NavigationDrawerTokens navigationDrawerTokens3 = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.IsEnabledMessageCompanion(), composer);
        NavigationDrawerTokens navigationDrawerTokens4 = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.ToggleMessageCompanion(), composer);
        NavigationDrawerTokens navigationDrawerTokens5 = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.ColorUtilsCompanion(), composer);
        NavigationDrawerTokens navigationDrawerTokens6 = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.WakelockPlusApiCompanion(), composer);
        DefaultDrawerItemsColor defaultDrawerItemsColor = new DefaultDrawerItemsColor(jColorUtilsCompanion3, jColorUtilsCompanion4, jColorUtilsCompanion5, jColorUtilsCompanion6, jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion5, jColorUtilsCompanion6, null);
        composer.Messages_gKt();
        return defaultDrawerItemsColor;
    }
}
