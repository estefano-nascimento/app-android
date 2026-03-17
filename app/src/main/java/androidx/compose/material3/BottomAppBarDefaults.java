package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.BottomAppBarTokens;
import androidx.compose.runtime.Composer;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JK\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!H\u0007¢\u0006\u0002\u0010\"R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\r8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/BottomAppBarDefaults;", "", "()V", "ContainerElevation", "Landroidx/compose/ui/unit/Dp;", "getContainerElevation-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "ContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "bottomAppBarFabColor", "Landroidx/compose/ui/graphics/Color;", "getBottomAppBarFabColor", "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "getContainerColor", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "exitAlwaysScrollBehavior", "Landroidx/compose/material3/BottomAppBarScrollBehavior;", "state", "Landroidx/compose/material3/BottomAppBarState;", "canScroll", "Lkotlin/Function0;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "(Landroidx/compose/material3/BottomAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomAppBarScrollBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomAppBarDefaults {
    public static final BottomAppBarDefaults ColorUtilsCompanion = new BottomAppBarDefaults();
    private static final float FlutterError;
    private static final PaddingValues IsEnabledMessageCompanion;

    private BottomAppBarDefaults() {
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-368340078);
        BottomAppBarTokens bottomAppBarTokens = BottomAppBarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(BottomAppBarTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    static {
        BottomAppBarTokens bottomAppBarTokens = BottomAppBarTokens.INSTANCE;
        FlutterError = BottomAppBarTokens.FlutterError();
        IsEnabledMessageCompanion = PaddingKt.ColorUtils(AppBarKt.IsEnabledMessageCompanion, AppBarKt.ColorUtilsCompanion(), AppBarKt.IsEnabledMessageCompanion, 0.0f, 8);
    }

    public static WindowInsets IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(688896409);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
        int iWakelockPlusApi = WindowInsetsSides.Companion.WakelockPlusApi();
        WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsIsEnabledMessageCompanion = WindowInsetsKt.IsEnabledMessageCompanion(windowInsetsColorUtilsCompanion, WindowInsetsSides.FlutterError(iWakelockPlusApi, WindowInsetsSides.Companion.ColorUtilsCompanion()));
        composer.Messages_gKt();
        return windowInsetsIsEnabledMessageCompanion;
    }

    public static PaddingValues IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static float IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
