package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.NavigationRailTokens;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/NavigationRailDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)J", "Landroidx/compose/foundation/layout/WindowInsets;", "FlutterError", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationRailDefaults {
    public static final NavigationRailDefaults INSTANCE = new NavigationRailDefaults();

    private NavigationRailDefaults() {
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1949394041);
        NavigationRailTokens navigationRailTokens = NavigationRailTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(NavigationRailTokens.Messages_gKt(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static WindowInsets FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1546379058);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WindowInsetsSides.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessageCompanion = WindowInsetsKt.IsEnabledMessageCompanion(windowInsetsColorUtilsCompanion, WindowInsetsSides.FlutterError(iWakelockPlusApiCompanionExternalSyntheticLambda0, WindowInsetsSides.Companion.ToggleMessageCompanion()));
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessageCompanion;
    }
}
