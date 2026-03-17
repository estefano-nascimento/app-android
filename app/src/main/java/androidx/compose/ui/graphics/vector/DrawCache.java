package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0019\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\u001c\u001a\u0004\u0018\u00010 8\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0019\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/DrawCache;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "Landroidx/compose/ui/unit/Density;", "p2", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "p4", "ColorUtilsCompanion", "(IJLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Lkotlin/jvm/functions/Function1;)V", "", "Landroidx/compose/ui/graphics/ColorFilter;", "FlutterError", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "ColorUtils", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/Canvas;", "Landroidx/compose/ui/graphics/Canvas;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap;", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/Density;", "Messages_gKt", "WakelockPlusApi", "J", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawCache {
    private final CanvasDrawScope ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Canvas FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    ImageBitmap IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private LayoutDirection IsEnabledMessageCompanion = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Density Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private long WakelockPlusApiCompanion;

    public DrawCache() {
        IntSize.Companion companion = IntSize.INSTANCE;
        this.WakelockPlusApiCompanion = IntSize.Companion.IsEnabledMessage();
        ImageBitmapConfig.Companion companion2 = ImageBitmapConfig.INSTANCE;
        this.ColorUtilsCompanion = ImageBitmapConfig.Companion.FlutterError();
        this.ColorUtils = new CanvasDrawScope();
    }

    public final void ColorUtilsCompanion(int p0, long p1, Density p2, LayoutDirection p3, Function1<? super DrawScope, Unit> p4) {
        this.Messages_gKt = p2;
        this.IsEnabledMessageCompanion = p3;
        ImageBitmap imageBitmapColorUtils = this.IsEnabledMessage;
        Canvas canvasIsEnabledMessage = this.FlutterError;
        if (imageBitmapColorUtils == null || canvasIsEnabledMessage == null || IntSize.ColorUtilsCompanion(p1) > imageBitmapColorUtils.IsEnabledMessageCompanion() || IntSize.IsEnabledMessageCompanion(p1) > imageBitmapColorUtils.IsEnabledMessage() || !ImageBitmapConfig.FlutterError(this.ColorUtilsCompanion, p0)) {
            imageBitmapColorUtils = ImageBitmapKt.ColorUtils(IntSize.ColorUtilsCompanion(p1), IntSize.IsEnabledMessageCompanion(p1), p0);
            canvasIsEnabledMessage = CanvasKt.IsEnabledMessage(imageBitmapColorUtils);
            this.IsEnabledMessage = imageBitmapColorUtils;
            this.FlutterError = canvasIsEnabledMessage;
            this.ColorUtilsCompanion = p0;
        }
        this.WakelockPlusApiCompanion = p1;
        CanvasDrawScope canvasDrawScope = this.ColorUtils;
        long jIsEnabledMessageCompanion = IntSizeKt.IsEnabledMessageCompanion(p1);
        CanvasDrawScope.DrawParams isEnabledMessageCompanion = canvasDrawScope.getIsEnabledMessageCompanion();
        Density density = isEnabledMessageCompanion.IsEnabledMessage;
        LayoutDirection layoutDirection = isEnabledMessageCompanion.IsEnabledMessageCompanion;
        Canvas canvas = isEnabledMessageCompanion.ColorUtils;
        long j = isEnabledMessageCompanion.ColorUtilsCompanion;
        CanvasDrawScope.DrawParams isEnabledMessageCompanion2 = canvasDrawScope.getIsEnabledMessageCompanion();
        isEnabledMessageCompanion2.IsEnabledMessage = p2;
        isEnabledMessageCompanion2.IsEnabledMessageCompanion = p3;
        isEnabledMessageCompanion2.ColorUtils = canvasIsEnabledMessage;
        isEnabledMessageCompanion2.ColorUtilsCompanion = jIsEnabledMessageCompanion;
        canvasIsEnabledMessage.IsEnabledMessage();
        CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessageCompanion2 = Color.Companion.IsEnabledMessageCompanion();
        BlendMode.Companion companion2 = BlendMode.INSTANCE;
        DrawScope.CC.FlutterError(canvasDrawScope2, jIsEnabledMessageCompanion2, 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.IsEnabledMessage(), 62);
        p4.invoke(canvasDrawScope2);
        canvasIsEnabledMessage.ColorUtilsCompanion();
        CanvasDrawScope.DrawParams isEnabledMessageCompanion3 = canvasDrawScope.getIsEnabledMessageCompanion();
        isEnabledMessageCompanion3.IsEnabledMessage = density;
        isEnabledMessageCompanion3.IsEnabledMessageCompanion = layoutDirection;
        isEnabledMessageCompanion3.ColorUtils = canvas;
        isEnabledMessageCompanion3.ColorUtilsCompanion = j;
        imageBitmapColorUtils.FlutterError();
    }

    public final void FlutterError(DrawScope p0, float p1, ColorFilter p2) {
        ImageBitmap imageBitmap = this.IsEnabledMessage;
        if (imageBitmap == null) {
            throw new IllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination".toString());
        }
        DrawScope.CC.ColorUtils(p0, imageBitmap, 0L, this.WakelockPlusApiCompanion, 0L, p1, null, p2, 0, 0, 858);
    }
}
