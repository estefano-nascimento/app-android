package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000b\u0010\u000fR$\u0010\u000b\u001a\u0004\u0018\u00010\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u0010\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/text/selection/HandleImageCache;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Canvas;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Canvas;", "FlutterError", "()Landroidx/compose/ui/graphics/Canvas;", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "ColorUtils", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap;", "()Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/ui/graphics/ImageBitmap;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class HandleImageCache {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static ImageBitmap IsEnabledMessageCompanion;
    public static final HandleImageCache INSTANCE = new HandleImageCache();
    private static Canvas IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static CanvasDrawScope ColorUtilsCompanion;

    private HandleImageCache() {
    }

    public static void ColorUtilsCompanion(ImageBitmap imageBitmap) {
        IsEnabledMessageCompanion = imageBitmap;
    }

    public static void IsEnabledMessageCompanion(CanvasDrawScope canvasDrawScope) {
        ColorUtilsCompanion = canvasDrawScope;
    }

    public static void FlutterError(Canvas canvas) {
        IsEnabledMessage = canvas;
    }

    public static ImageBitmap ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static CanvasDrawScope ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static Canvas FlutterError() {
        return IsEnabledMessage;
    }
}
