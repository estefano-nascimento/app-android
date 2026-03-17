package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0019\u0010\u0006\u001a\u00060\u0005j\u0002`\n*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f*\n\u0010\u000b\"\u00020\u00052\u00020\u0005"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmap;", "p0", "Landroidx/compose/ui/graphics/Canvas;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/ImageBitmap;)Landroidx/compose/ui/graphics/Canvas;", "Landroid/graphics/Canvas;", "FlutterError", "(Landroid/graphics/Canvas;)Landroidx/compose/ui/graphics/Canvas;", "IsEnabledMessage", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/Canvas;)Landroid/graphics/Canvas;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidCanvas_androidKt {
    private static final android.graphics.Canvas IsEnabledMessage = new android.graphics.Canvas();

    public static final Canvas IsEnabledMessageCompanion(ImageBitmap imageBitmap) {
        AndroidCanvas androidCanvas = new AndroidCanvas();
        androidCanvas.IsEnabledMessage = new android.graphics.Canvas(AndroidImageBitmap_androidKt.FlutterError(imageBitmap));
        return androidCanvas;
    }

    public static final Canvas FlutterError(android.graphics.Canvas canvas) {
        AndroidCanvas androidCanvas = new AndroidCanvas();
        androidCanvas.IsEnabledMessage = canvas;
        return androidCanvas;
    }

    public static final android.graphics.Canvas ColorUtilsCompanion(Canvas canvas) {
        Intrinsics.checkNotNull(canvas, "");
        return ((AndroidCanvas) canvas).IsEnabledMessage;
    }
}
