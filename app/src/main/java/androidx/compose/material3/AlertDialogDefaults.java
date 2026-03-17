package androidx.compose.material3;

import androidx.compose.material3.tokens.DialogTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000bR\u0014\u0010\f\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/AlertDialogDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "FlutterError", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;)J", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/Shape;", "ColorUtils", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AlertDialogDefaults {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float FlutterError;
    public static final AlertDialogDefaults INSTANCE = new AlertDialogDefaults();

    private AlertDialogDefaults() {
    }

    public static Shape IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-331760525);
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(DialogTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-285850401);
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(DialogTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long FlutterError(Composer composer) {
        composer.IsEnabledMessage(1074292351);
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(DialogTokens.Messages_gKt(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long ColorUtils(Composer composer) {
        composer.IsEnabledMessage(11981687);
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(DialogTokens.WakelockPlusApiCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-1352479489);
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(DialogTokens.ToggleMessage(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    static {
        DialogTokens dialogTokens = DialogTokens.INSTANCE;
        FlutterError = DialogTokens.IsEnabledMessage();
    }

    public static float IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
