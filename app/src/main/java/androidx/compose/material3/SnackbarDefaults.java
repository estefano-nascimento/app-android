package androidx.compose.material3;

import androidx.compose.material3.tokens.SnackbarTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000e\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/SnackbarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)J", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Shape;", "WakelockPlusApi", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/Shape;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnackbarDefaults {
    public static final SnackbarDefaults INSTANCE = new SnackbarDefaults();

    private SnackbarDefaults() {
    }

    public static Shape WakelockPlusApi(Composer composer) {
        composer.IsEnabledMessage(-551629101);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(SnackbarTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static long FlutterError(Composer composer) {
        composer.IsEnabledMessage(987938253);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SnackbarTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1021310823);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SnackbarTokens.ToggleMessageCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(743425465);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SnackbarTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-1313141593);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SnackbarTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-528602817);
        SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(SnackbarTokens.ToggleMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }
}
