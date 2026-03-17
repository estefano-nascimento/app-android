package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.NavigationDrawerTokens;
import androidx.compose.material3.tokens.ScrimTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0005\u001a\u00020\f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u000e\u001a\u00020\f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DrawerDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;)J", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/Shape;", "ToggleMessageCompanion", "Landroidx/compose/foundation/layout/WindowInsets;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsets;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawerDefaults {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float ColorUtils;
    public static final DrawerDefaults INSTANCE = new DrawerDefaults();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage;

    private DrawerDefaults() {
    }

    static {
        NavigationDrawerTokens navigationDrawerTokens = NavigationDrawerTokens.INSTANCE;
        IsEnabledMessage = NavigationDrawerTokens.WakelockPlusApiCompanioncodec2();
        NavigationDrawerTokens navigationDrawerTokens2 = NavigationDrawerTokens.INSTANCE;
        IsEnabledMessageCompanion = NavigationDrawerTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        NavigationDrawerTokens navigationDrawerTokens3 = NavigationDrawerTokens.INSTANCE;
        ColorUtils = NavigationDrawerTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        NavigationDrawerTokens navigationDrawerTokens4 = NavigationDrawerTokens.INSTANCE;
        ColorUtilsCompanion = NavigationDrawerTokens.WakelockPlusApi();
    }

    public static Shape FlutterError(Composer composer) {
        composer.IsEnabledMessage(928378975);
        NavigationDrawerTokens navigationDrawerTokens = NavigationDrawerTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(NavigationDrawerTokens.ToggleMessage(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-1055074989);
        ScrimTokens scrimTokens = ScrimTokens.INSTANCE;
        long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(ScrimTokens.FlutterError(), composer), 0.32f);
        composer.Messages_gKt();
        return jFlutterError;
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1797317261);
        NavigationDrawerTokens navigationDrawerTokens = NavigationDrawerTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(NavigationDrawerTokens.Messages_gKt(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static WindowInsets ColorUtils(Composer composer) {
        composer.IsEnabledMessage(-909973510);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WindowInsetsSides.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessageCompanion = WindowInsetsKt.IsEnabledMessageCompanion(windowInsetsColorUtilsCompanion, WindowInsetsSides.FlutterError(iWakelockPlusApiCompanionExternalSyntheticLambda0, WindowInsetsSides.Companion.ToggleMessageCompanion()));
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessageCompanion;
    }

    public static float ColorUtils() {
        return IsEnabledMessageCompanion;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static float FlutterError() {
        return ColorUtilsCompanion;
    }

    public static float IsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
