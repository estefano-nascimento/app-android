package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.Composer;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/NavigationBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "FlutterError", "Landroidx/compose/ui/graphics/Color;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)J", "Landroidx/compose/foundation/layout/WindowInsets;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationBarDefaults {
    public static final NavigationBarDefaults INSTANCE = new NavigationBarDefaults();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float FlutterError;

    private NavigationBarDefaults() {
    }

    static {
        NavigationBarTokens navigationBarTokens = NavigationBarTokens.INSTANCE;
        FlutterError = NavigationBarTokens.Messages_gKt();
    }

    public static long ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1528098623);
        NavigationBarTokens navigationBarTokens = NavigationBarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(NavigationBarTokens.ToggleMessageCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static WindowInsets IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-1938678202);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        int iWakelockPlusApi = WindowInsetsSides.Companion.WakelockPlusApi();
        WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessageCompanion = WindowInsetsKt.IsEnabledMessageCompanion(windowInsetsColorUtilsCompanion, WindowInsetsSides.FlutterError(iWakelockPlusApi, WindowInsetsSides.Companion.ColorUtilsCompanion()));
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessageCompanion;
    }

    public static float ColorUtilsCompanion() {
        return FlutterError;
    }
}
