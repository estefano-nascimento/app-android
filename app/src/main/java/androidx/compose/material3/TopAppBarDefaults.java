package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.TopAppBarLargeTokens;
import androidx.compose.material3.tokens.TopAppBarMediumTokens;
import androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens;
import androidx.compose.material3.tokens.TopAppBarSmallTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0012\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0013JD\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010'H\u0007¢\u0006\u0002\u0010(JK\u0010)\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010'H\u0007¢\u0006\u0002\u0010(J\r\u0010*\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0013JD\u0010*\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u001bJ\r\u0010,\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0013JD\u0010,\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010\u001bJ'\u0010.\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0007¢\u0006\u0002\u0010/JD\u00100\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b1\u0010\u001bJ\r\u00102\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0013JD\u00102\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u0010\u001bR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u000e\u001a\u00020\b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0010\u001a\u00020\b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"Landroidx/compose/material3/TopAppBarDefaults;", "", "()V", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "defaultCenterAlignedTopAppBarColors", "Landroidx/compose/material3/TopAppBarColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCenterAlignedTopAppBarColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/TopAppBarColors;", "defaultLargeTopAppBarColors", "getDefaultLargeTopAppBarColors$material3_release", "defaultMediumTopAppBarColors", "getDefaultMediumTopAppBarColors$material3_release", "defaultTopAppBarColors", "getDefaultTopAppBarColors$material3_release", "centerAlignedTopAppBarColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "centerAlignedTopAppBarColors-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarColors;", "enterAlwaysScrollBehavior", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "state", "Landroidx/compose/material3/TopAppBarState;", "canScroll", "Lkotlin/Function0;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "(Landroidx/compose/material3/TopAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarScrollBehavior;", "exitUntilCollapsedScrollBehavior", "largeTopAppBarColors", "largeTopAppBarColors-zjMxDiM", "mediumTopAppBarColors", "mediumTopAppBarColors-zjMxDiM", "pinnedScrollBehavior", "(Landroidx/compose/material3/TopAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarScrollBehavior;", "smallTopAppBarColors", "smallTopAppBarColors-zjMxDiM", "topAppBarColors", "topAppBarColors-zjMxDiM", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TopAppBarDefaults {
    public static final TopAppBarDefaults IsEnabledMessage = new TopAppBarDefaults();

    private TopAppBarDefaults() {
    }

    public static TopAppBarColors ColorUtilsCompanion(Composer composer) {
        long jColorUtilsCompanion;
        composer.IsEnabledMessage(-1388520854);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        TopAppBarColors topAppBarColors = colorSchemeFlutterError.IEngagementSignalsCallbackStubProxy;
        if (topAppBarColors == null) {
            TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.FlutterError());
            TopAppBarSmallTokens topAppBarSmallTokens2 = TopAppBarSmallTokens.INSTANCE;
            if (Color.ColorUtils(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.FlutterError()), colorSchemeFlutterError.getWrite())) {
                TopAppBarSmallTokens topAppBarSmallTokens3 = TopAppBarSmallTokens.INSTANCE;
                jColorUtilsCompanion = ColorSchemeKt.IsEnabledMessage(colorSchemeFlutterError, TopAppBarSmallTokens.WakelockPlusApiCompanion());
            } else {
                TopAppBarSmallTokens topAppBarSmallTokens4 = TopAppBarSmallTokens.INSTANCE;
                jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.FlutterError());
            }
            long j = jColorUtilsCompanion;
            TopAppBarSmallTokens topAppBarSmallTokens5 = TopAppBarSmallTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.ColorUtilsCompanion());
            TopAppBarSmallTokens topAppBarSmallTokens6 = TopAppBarSmallTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.IsEnabledMessage());
            TopAppBarSmallTokens topAppBarSmallTokens7 = TopAppBarSmallTokens.INSTANCE;
            topAppBarColors = new TopAppBarColors(jColorUtilsCompanion2, j, jColorUtilsCompanion3, jColorUtilsCompanion4, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TopAppBarSmallTokens.Messages_gKt()), null);
            colorSchemeFlutterError.IEngagementSignalsCallbackStubProxy = topAppBarColors;
        }
        composer.Messages_gKt();
        return topAppBarColors;
    }

    public static WindowInsets IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(2143182847);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        int iWakelockPlusApi = WindowInsetsSides.Companion.WakelockPlusApi();
        WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessageCompanion = WindowInsetsKt.IsEnabledMessageCompanion(windowInsetsColorUtilsCompanion, WindowInsetsSides.FlutterError(iWakelockPlusApi, WindowInsetsSides.Companion.ArtificialStackFrames()));
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessageCompanion;
    }

    public static TopAppBarColors ColorUtils(ColorScheme colorScheme) {
        long jColorUtilsCompanion;
        TopAppBarColors topAppBarColors = colorScheme.IsEnabledMessage;
        if (topAppBarColors != null) {
            return topAppBarColors;
        }
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens = TopAppBarSmallCenteredTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.ColorUtils());
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens2 = TopAppBarSmallCenteredTokens.INSTANCE;
        if (Color.ColorUtils(ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.ColorUtils()), colorScheme.getWrite())) {
            TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.IsEnabledMessage(colorScheme, TopAppBarSmallTokens.WakelockPlusApiCompanion());
        } else {
            TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens3 = TopAppBarSmallCenteredTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.ColorUtils());
        }
        long j = jColorUtilsCompanion;
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens4 = TopAppBarSmallCenteredTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.FlutterError());
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens5 = TopAppBarSmallCenteredTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.IsEnabledMessageCompanion());
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens6 = TopAppBarSmallCenteredTokens.INSTANCE;
        TopAppBarColors topAppBarColors2 = new TopAppBarColors(jColorUtilsCompanion2, j, jColorUtilsCompanion3, jColorUtilsCompanion4, ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarSmallCenteredTokens.ColorUtilsCompanion()), null);
        colorScheme.IsEnabledMessage = topAppBarColors2;
        return topAppBarColors2;
    }

    public static TopAppBarColors IsEnabledMessage(ColorScheme colorScheme) {
        long jColorUtilsCompanion;
        TopAppBarColors topAppBarColors = colorScheme.ICustomTabsCallbackDefault;
        if (topAppBarColors != null) {
            return topAppBarColors;
        }
        TopAppBarLargeTokens topAppBarLargeTokens = TopAppBarLargeTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.ColorUtils());
        TopAppBarLargeTokens topAppBarLargeTokens2 = TopAppBarLargeTokens.INSTANCE;
        if (Color.ColorUtils(ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.ColorUtils()), colorScheme.getWrite())) {
            TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.IsEnabledMessage(colorScheme, TopAppBarSmallTokens.WakelockPlusApiCompanion());
        } else {
            TopAppBarLargeTokens topAppBarLargeTokens3 = TopAppBarLargeTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.ColorUtils());
        }
        long j = jColorUtilsCompanion;
        TopAppBarLargeTokens topAppBarLargeTokens4 = TopAppBarLargeTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.IsEnabledMessage());
        TopAppBarLargeTokens topAppBarLargeTokens5 = TopAppBarLargeTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.IsEnabledMessageCompanion());
        TopAppBarLargeTokens topAppBarLargeTokens6 = TopAppBarLargeTokens.INSTANCE;
        TopAppBarColors topAppBarColors2 = new TopAppBarColors(jColorUtilsCompanion2, j, jColorUtilsCompanion3, jColorUtilsCompanion4, ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarLargeTokens.Messages_gKt()), null);
        colorScheme.ICustomTabsCallbackDefault = topAppBarColors2;
        return topAppBarColors2;
    }

    public static TopAppBarColors FlutterError(ColorScheme colorScheme) {
        long jColorUtilsCompanion;
        TopAppBarColors topAppBarColors = colorScheme.ICustomTabsCallback;
        if (topAppBarColors != null) {
            return topAppBarColors;
        }
        TopAppBarMediumTokens topAppBarMediumTokens = TopAppBarMediumTokens.INSTANCE;
        long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.FlutterError());
        TopAppBarMediumTokens topAppBarMediumTokens2 = TopAppBarMediumTokens.INSTANCE;
        if (Color.ColorUtils(ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.FlutterError()), colorScheme.getWrite())) {
            TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.IsEnabledMessage(colorScheme, TopAppBarSmallTokens.WakelockPlusApiCompanion());
        } else {
            TopAppBarMediumTokens topAppBarMediumTokens3 = TopAppBarMediumTokens.INSTANCE;
            jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.FlutterError());
        }
        long j = jColorUtilsCompanion;
        TopAppBarMediumTokens topAppBarMediumTokens4 = TopAppBarMediumTokens.INSTANCE;
        long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.ColorUtilsCompanion());
        TopAppBarMediumTokens topAppBarMediumTokens5 = TopAppBarMediumTokens.INSTANCE;
        long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.IsEnabledMessage());
        TopAppBarMediumTokens topAppBarMediumTokens6 = TopAppBarMediumTokens.INSTANCE;
        TopAppBarColors topAppBarColors2 = new TopAppBarColors(jColorUtilsCompanion2, j, jColorUtilsCompanion3, jColorUtilsCompanion4, ColorSchemeKt.ColorUtilsCompanion(colorScheme, TopAppBarMediumTokens.ToggleMessageCompanion()), null);
        colorScheme.ICustomTabsCallback = topAppBarColors2;
        return topAppBarColors2;
    }
}
