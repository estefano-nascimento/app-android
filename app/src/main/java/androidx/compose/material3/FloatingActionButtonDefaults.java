package androidx.compose.material3;

import androidx.compose.material3.tokens.ExtendedFabPrimaryTokens;
import androidx.compose.material3.tokens.FabPrimaryLargeTokens;
import androidx.compose.material3.tokens.FabPrimarySmallTokens;
import androidx.compose.material3.tokens.FabPrimaryTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J:\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010 R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonDefaults;", "", "()V", "LargeIconSize", "Landroidx/compose/ui/unit/Dp;", "getLargeIconSize-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "extendedFabShape", "Landroidx/compose/ui/graphics/Shape;", "getExtendedFabShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "largeShape", "getLargeShape", "shape", "getShape", "smallShape", "getSmallShape", "bottomAppBarFabElevation", "Landroidx/compose/material3/FloatingActionButtonElevation;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "bottomAppBarFabElevation-a9UjIt4", "(FFFF)Landroidx/compose/material3/FloatingActionButtonElevation;", "elevation", "elevation-xZ9-QkE", "(FFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/FloatingActionButtonElevation;", "loweredElevation", "loweredElevation-xZ9-QkE", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FloatingActionButtonDefaults {
    public static final FloatingActionButtonDefaults ColorUtils = new FloatingActionButtonDefaults();
    private static final float FlutterError;

    private FloatingActionButtonDefaults() {
    }

    static {
        FabPrimaryLargeTokens fabPrimaryLargeTokens = FabPrimaryLargeTokens.INSTANCE;
        FlutterError = FabPrimaryLargeTokens.IsEnabledMessageCompanion();
    }

    public static Shape ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-53247565);
        FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FabPrimaryTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape ToggleMessage(Composer composer) {
        composer.IsEnabledMessage(394933381);
        FabPrimarySmallTokens fabPrimarySmallTokens = FabPrimarySmallTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FabPrimarySmallTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1835912187);
        FabPrimaryLargeTokens fabPrimaryLargeTokens = FabPrimaryLargeTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FabPrimaryLargeTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static Shape ColorUtils(Composer composer) {
        composer.IsEnabledMessage(-536021915);
        ExtendedFabPrimaryTokens extendedFabPrimaryTokens = ExtendedFabPrimaryTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(ExtendedFabPrimaryTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1855656391);
        FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(FabPrimaryTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static FloatingActionButtonElevation IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-241106249);
        FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.INSTANCE;
        float fFlutterError = FabPrimaryTokens.FlutterError();
        FabPrimaryTokens fabPrimaryTokens2 = FabPrimaryTokens.INSTANCE;
        float fToggleMessageCompanion = FabPrimaryTokens.ToggleMessageCompanion();
        FabPrimaryTokens fabPrimaryTokens3 = FabPrimaryTokens.INSTANCE;
        float fToggleMessage = FabPrimaryTokens.ToggleMessage();
        FabPrimaryTokens fabPrimaryTokens4 = FabPrimaryTokens.INSTANCE;
        FloatingActionButtonElevation floatingActionButtonElevation = new FloatingActionButtonElevation(fFlutterError, fToggleMessageCompanion, fToggleMessage, FabPrimaryTokens.Messages_gKt(), null);
        composer.Messages_gKt();
        return floatingActionButtonElevation;
    }
}
