package androidx.compose.ui.graphics.drawscope;

import android.graphics.Shader;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012Jd\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJL\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJD\u0010!\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"Jd\u0010%\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020#2\u0006\u0010\t\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020#2\u0006\u0010\r\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J^\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020'2\b\u0010\u000f\u001a\u0004\u0018\u00010(2\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010)J^\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020'2\b\u0010\u000f\u001a\u0004\u0018\u00010(2\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010*JD\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010,JD\u0010\u0011\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010-Jd\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150.2\u0006\u0010\u0007\u001a\u00020/2\u0006\u0010\t\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020'2\b\u0010\u000f\u001a\u0004\u0018\u00010(2\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u00100JL\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u00101JL\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u00102JT\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u0002032\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u00104JT\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u0002032\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u00105J\u000f\u00106\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u00107J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u00109R\u0014\u0010%\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010:R\u001a\u0010\u0011\u001a\u00020;8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b!\u0010<\u001a\u0004\b\u001e\u0010=R\u001a\u0010\u001e\u001a\u00020>8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\b\u0011\u0010@R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0014\u0010!\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010:R\u0014\u00106\u001a\u00020B8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010A\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "<init>", "()V", "Landroidx/compose/ui/graphics/Brush;", "p0", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p1", "", "p2", "Landroidx/compose/ui/graphics/ColorFilter;", "p3", "Landroidx/compose/ui/graphics/BlendMode;", "p4", "Landroidx/compose/ui/graphics/FilterQuality;", "p5", "Landroidx/compose/ui/graphics/Paint;", "FlutterError", "(Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Color;", "", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Size;", "p6", "p7", "p8", "p9", "", "ColorUtils", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "IsEnabledMessageCompanion", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize;", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "Landroidx/compose/ui/graphics/StrokeCap;", "Landroidx/compose/ui/graphics/PathEffect;", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "", "Landroidx/compose/ui/graphics/PointMode;", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/geometry/CornerRadius;", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "WakelockPlusApi", "()Landroidx/compose/ui/graphics/Paint;", "WakelockPlusApiCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/graphics/Paint;", "()F", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/unit/LayoutDirection;", "ToggleMessage", "()Landroidx/compose/ui/unit/LayoutDirection;", "ToggleMessageCompanion", "DrawParams"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CanvasDrawScope implements DrawScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Paint ColorUtils;
    public final DrawParams IsEnabledMessageCompanion = new DrawParams(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DrawContext FlutterError = new DrawContext() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final DrawTransform ColorUtils = CanvasDrawScopeKt.FlutterError(this);

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final Canvas IsEnabledMessageCompanion() {
            return this.FlutterError.getIsEnabledMessageCompanion().ColorUtils;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final void FlutterError(Canvas canvas) {
            this.FlutterError.getIsEnabledMessageCompanion().ColorUtils = canvas;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final long ColorUtils() {
            return this.FlutterError.getIsEnabledMessageCompanion().ColorUtilsCompanion;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final void FlutterError(long j) {
            this.FlutterError.getIsEnabledMessageCompanion().ColorUtilsCompanion = j;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final LayoutDirection ColorUtilsCompanion() {
            return this.FlutterError.getIsEnabledMessageCompanion().IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final void ColorUtilsCompanion(LayoutDirection layoutDirection) {
            this.FlutterError.getIsEnabledMessageCompanion().IsEnabledMessageCompanion = layoutDirection;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final Density FlutterError() {
            return this.FlutterError.getIsEnabledMessageCompanion().IsEnabledMessage;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public final void ColorUtilsCompanion(Density density) {
            this.FlutterError.getIsEnabledMessageCompanion().IsEnabledMessage = density;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final DrawTransform getColorUtils() {
            return this.ColorUtils;
        }
    };

    private final Paint WakelockPlusApi() {
        Paint paint = this.ColorUtils;
        if (paint != null) {
            return paint;
        }
        Paint paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
        PaintingStyle.Companion companion = PaintingStyle.INSTANCE;
        paintColorUtilsCompanion.ColorUtils(PaintingStyle.Companion.FlutterError());
        this.ColorUtils = paintColorUtilsCompanion;
        return paintColorUtilsCompanion;
    }

    private final Paint WakelockPlusApiCompanion() {
        Paint paint = this.ToggleMessageCompanion;
        if (paint != null) {
            return paint;
        }
        Paint paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
        PaintingStyle.Companion companion = PaintingStyle.INSTANCE;
        paintColorUtilsCompanion.ColorUtils(PaintingStyle.Companion.ColorUtilsCompanion());
        this.ToggleMessageCompanion = paintColorUtilsCompanion;
        return paintColorUtilsCompanion;
    }

    private final Paint ColorUtils(DrawStyle p0) {
        if (Intrinsics.areEqual(p0, Fill.INSTANCE)) {
            return WakelockPlusApi();
        }
        if (p0 instanceof Stroke) {
            Paint paintWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            Stroke stroke = (Stroke) p0;
            if (paintWakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2() != stroke.getColorUtilsCompanion()) {
                paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(stroke.getColorUtilsCompanion());
            }
            if (!StrokeCap.FlutterError(paintWakelockPlusApiCompanion.WakelockPlusApiCompanion(), stroke.getIsEnabledMessageCompanion())) {
                paintWakelockPlusApiCompanion.FlutterError(stroke.getIsEnabledMessageCompanion());
            }
            if (paintWakelockPlusApiCompanion.ArtificialStackFrames() != stroke.getColorUtils()) {
                paintWakelockPlusApiCompanion.FlutterError(stroke.getColorUtils());
            }
            if (!StrokeJoin.ColorUtils(paintWakelockPlusApiCompanion.ToggleMessage(), stroke.getFlutterError())) {
                paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(stroke.getFlutterError());
            }
            if (!Intrinsics.areEqual(paintWakelockPlusApiCompanion.getWakelockPlusApi(), stroke.getIsEnabledMessage())) {
                paintWakelockPlusApiCompanion.IsEnabledMessage(stroke.getIsEnabledMessage());
            }
            return paintWakelockPlusApiCompanion;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Paint FlutterError(Brush p0, DrawStyle p1, float p2, ColorFilter p3, int p4, int p5) {
        Paint paintColorUtils = ColorUtils(p1);
        if (p0 != null) {
            p0.ColorUtils(DrawScope.CC.IsEnabledMessageCompanion(this), paintColorUtils, p2);
        } else {
            if (paintColorUtils.getWakelockPlusApiCompanion() != null) {
                paintColorUtils.IsEnabledMessageCompanion((Shader) null);
            }
            long jColorUtilsCompanion = paintColorUtils.ColorUtilsCompanion();
            Color.Companion companion = Color.INSTANCE;
            if (!Color.ColorUtils(jColorUtilsCompanion, Color.Companion.IsEnabledMessageCompanion())) {
                Color.Companion companion2 = Color.INSTANCE;
                paintColorUtils.IsEnabledMessage(Color.Companion.IsEnabledMessageCompanion());
            }
            if (paintColorUtils.IsEnabledMessage() != p2) {
                paintColorUtils.ColorUtils(p2);
            }
        }
        if (!Intrinsics.areEqual(paintColorUtils.getMessages_gKt(), p3)) {
            paintColorUtils.IsEnabledMessage(p3);
        }
        if (!BlendMode.IsEnabledMessage(paintColorUtils.getColorUtilsCompanion(), p4)) {
            paintColorUtils.IsEnabledMessage(p4);
        }
        if (!FilterQuality.FlutterError(paintColorUtils.Messages_gKt(), p5)) {
            paintColorUtils.ColorUtilsCompanion(p5);
        }
        return paintColorUtils;
    }

    private static /* synthetic */ Paint IsEnabledMessageCompanion(CanvasDrawScope canvasDrawScope, long j, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        int iColorUtils = DrawScope.Companion.ColorUtils();
        Paint paintColorUtils = canvasDrawScope.ColorUtils(drawStyle);
        if (f != 1.0f) {
            j = Color.FlutterError(j, Color.ToggleMessage(j) * f);
        }
        if (!Color.ColorUtils(paintColorUtils.ColorUtilsCompanion(), j)) {
            paintColorUtils.IsEnabledMessage(j);
        }
        if (paintColorUtils.getWakelockPlusApiCompanion() != null) {
            paintColorUtils.IsEnabledMessageCompanion((Shader) null);
        }
        if (!Intrinsics.areEqual(paintColorUtils.getMessages_gKt(), colorFilter)) {
            paintColorUtils.IsEnabledMessage(colorFilter);
        }
        if (!BlendMode.IsEnabledMessage(paintColorUtils.getColorUtilsCompanion(), i)) {
            paintColorUtils.IsEnabledMessage(i);
        }
        if (!FilterQuality.FlutterError(paintColorUtils.Messages_gKt(), iColorUtils)) {
            paintColorUtils.ColorUtilsCompanion(iColorUtils);
        }
        return paintColorUtils;
    }

    private static /* synthetic */ Paint ColorUtils(CanvasDrawScope canvasDrawScope, long j, float f, int i, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3) {
        int iColorUtils = DrawScope.Companion.ColorUtils();
        Paint paintWakelockPlusApiCompanion = canvasDrawScope.WakelockPlusApiCompanion();
        if (f2 != 1.0f) {
            j = Color.FlutterError(j, Color.ToggleMessage(j) * f2);
        }
        if (!Color.ColorUtils(paintWakelockPlusApiCompanion.ColorUtilsCompanion(), j)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(j);
        }
        if (paintWakelockPlusApiCompanion.getWakelockPlusApiCompanion() != null) {
            paintWakelockPlusApiCompanion.IsEnabledMessageCompanion((Shader) null);
        }
        if (!Intrinsics.areEqual(paintWakelockPlusApiCompanion.getMessages_gKt(), colorFilter)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(colorFilter);
        }
        if (!BlendMode.IsEnabledMessage(paintWakelockPlusApiCompanion.getColorUtilsCompanion(), i3)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(i3);
        }
        if (paintWakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2() != f) {
            paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(f);
        }
        if (paintWakelockPlusApiCompanion.ArtificialStackFrames() != 4.0f) {
            paintWakelockPlusApiCompanion.FlutterError(4.0f);
        }
        if (!StrokeCap.FlutterError(paintWakelockPlusApiCompanion.WakelockPlusApiCompanion(), i)) {
            paintWakelockPlusApiCompanion.FlutterError(i);
        }
        if (!StrokeJoin.ColorUtils(paintWakelockPlusApiCompanion.ToggleMessage(), i2)) {
            paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(i2);
        }
        if (!Intrinsics.areEqual(paintWakelockPlusApiCompanion.getWakelockPlusApi(), pathEffect)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(pathEffect);
        }
        if (!FilterQuality.FlutterError(paintWakelockPlusApiCompanion.Messages_gKt(), iColorUtils)) {
            paintWakelockPlusApiCompanion.ColorUtilsCompanion(iColorUtils);
        }
        return paintWakelockPlusApiCompanion;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0015\u001a\u00020\b8\u0007@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "", "Landroidx/compose/ui/unit/Density;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/graphics/Canvas;", "p2", "Landroidx/compose/ui/geometry/Size;", "p3", "<init>", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Canvas;", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/LayoutDirection;", "FlutterError", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DrawParams {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public Density IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public Canvas ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public long ColorUtilsCompanion;
        public LayoutDirection IsEnabledMessageCompanion;

        private DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j) {
            this.IsEnabledMessage = density;
            this.IsEnabledMessageCompanion = layoutDirection;
            this.ColorUtils = canvas;
            this.ColorUtilsCompanion = j;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, EmptyCanvas emptyCanvas, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Density densityColorUtilsCompanion = (i & 1) != 0 ? DrawContextKt.ColorUtilsCompanion() : density;
            LayoutDirection layoutDirection2 = (i & 2) != 0 ? LayoutDirection.Ltr : layoutDirection;
            Canvas emptyCanvas2 = (i & 4) != 0 ? new EmptyCanvas() : emptyCanvas;
            if ((i & 8) != 0) {
                Size.Companion companion = Size.INSTANCE;
                j = Size.Companion.IsEnabledMessageCompanion();
            }
            this(densityColorUtilsCompanion, layoutDirection2, emptyCanvas2, j, null);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DrawParams(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append((Object) Size.ToggleMessage(this.ColorUtilsCompanion));
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode()) * 31) + Size.ToggleMessageCompanion(this.ColorUtilsCompanion);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, drawParams.IsEnabledMessage) && this.IsEnabledMessageCompanion == drawParams.IsEnabledMessageCompanion && Intrinsics.areEqual(this.ColorUtils, drawParams.ColorUtils) && Size.IsEnabledMessageCompanion(this.ColorUtilsCompanion, drawParams.ColorUtilsCompanion);
        }

        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(density, layoutDirection, canvas, j);
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(long p0, float p1, float p2, boolean p3, long p4, long p5, float p6, DrawStyle p7, ColorFilter p8, int p9) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p4);
        float fMessages_gKt = Offset.Messages_gKt(p4);
        float fToggleMessage2 = Offset.ToggleMessage(p4);
        float fIsEnabledMessage = Size.IsEnabledMessage(p5);
        canvas.IsEnabledMessage(fToggleMessage, fMessages_gKt, fToggleMessage2 + fIsEnabledMessage, Offset.Messages_gKt(p4) + Size.FlutterError(p5), p1, p2, p3, IsEnabledMessageCompanion(this, p0, p7, p6, p8, p9));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void IsEnabledMessageCompanion(long p0, float p1, long p2, float p3, DrawStyle p4, ColorFilter p5, int p6) {
        this.IsEnabledMessageCompanion.ColorUtils.ColorUtils(p2, p1, IsEnabledMessageCompanion(this, p0, p4, p3, p5, p6));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void IsEnabledMessage(ImageBitmap p0, long p1, long p2, long p3, long p4, float p5, DrawStyle p6, ColorFilter p7, int p8, int p9) {
        this.IsEnabledMessageCompanion.ColorUtils.ColorUtils(p0, p1, p2, p3, p4, FlutterError((Brush) null, p6, p5, p7, p8, p9));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtilsCompanion(ImageBitmap p0, long p1, float p2, DrawStyle p3, ColorFilter p4, int p5) {
        this.IsEnabledMessageCompanion.ColorUtils.ColorUtils(p0, p1, FlutterError((Brush) null, p3, p2, p4, p5, DrawScope.Companion.ColorUtils()));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void IsEnabledMessageCompanion(Brush p0, long p1, long p2, float p3, int p4, PathEffect p5, float p6, ColorFilter p7, int p8) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        StrokeJoin.Companion companion = StrokeJoin.INSTANCE;
        int iIsEnabledMessage = StrokeJoin.Companion.IsEnabledMessage();
        int iColorUtils = DrawScope.Companion.ColorUtils();
        Paint paintWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (p0 != null) {
            p0.ColorUtils(DrawScope.CC.IsEnabledMessageCompanion(this), paintWakelockPlusApiCompanion, p6);
        } else if (paintWakelockPlusApiCompanion.IsEnabledMessage() != p6) {
            paintWakelockPlusApiCompanion.ColorUtils(p6);
        }
        if (!Intrinsics.areEqual(paintWakelockPlusApiCompanion.getMessages_gKt(), p7)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(p7);
        }
        if (!BlendMode.IsEnabledMessage(paintWakelockPlusApiCompanion.getColorUtilsCompanion(), p8)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(p8);
        }
        if (paintWakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2() != p3) {
            paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(p3);
        }
        if (paintWakelockPlusApiCompanion.ArtificialStackFrames() != 4.0f) {
            paintWakelockPlusApiCompanion.FlutterError(4.0f);
        }
        if (!StrokeCap.FlutterError(paintWakelockPlusApiCompanion.WakelockPlusApiCompanion(), p4)) {
            paintWakelockPlusApiCompanion.FlutterError(p4);
        }
        if (!StrokeJoin.ColorUtils(paintWakelockPlusApiCompanion.ToggleMessage(), iIsEnabledMessage)) {
            paintWakelockPlusApiCompanion.IsEnabledMessageCompanion(iIsEnabledMessage);
        }
        if (!Intrinsics.areEqual(paintWakelockPlusApiCompanion.getWakelockPlusApi(), p5)) {
            paintWakelockPlusApiCompanion.IsEnabledMessage(p5);
        }
        if (!FilterQuality.FlutterError(paintWakelockPlusApiCompanion.Messages_gKt(), iColorUtils)) {
            paintWakelockPlusApiCompanion.ColorUtilsCompanion(iColorUtils);
        }
        canvas.ColorUtils(p1, p2, paintWakelockPlusApiCompanion);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void IsEnabledMessageCompanion(long p0, long p1, long p2, float p3, int p4, PathEffect p5, float p6, ColorFilter p7, int p8) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        StrokeJoin.Companion companion = StrokeJoin.INSTANCE;
        canvas.ColorUtils(p1, p2, ColorUtils(this, p0, p3, p4, StrokeJoin.Companion.IsEnabledMessage(), p5, p6, p7, p8));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(Path p0, Brush p1, float p2, DrawStyle p3, ColorFilter p4, int p5) {
        this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage(p0, FlutterError(p1, p3, p2, p4, p5, DrawScope.Companion.ColorUtils()));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void FlutterError(Path p0, long p1, float p2, DrawStyle p3, ColorFilter p4, int p5) {
        this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage(p0, IsEnabledMessageCompanion(this, p1, p3, p2, p4, p5));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(List<Offset> p0, int p1, long p2, float p3, int p4, PathEffect p5, float p6, ColorFilter p7, int p8) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        StrokeJoin.Companion companion = StrokeJoin.INSTANCE;
        canvas.IsEnabledMessage(p1, p0, ColorUtils(this, p2, p3, p4, StrokeJoin.Companion.IsEnabledMessage(), p5, p6, p7, p8));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(Brush p0, long p1, long p2, float p3, DrawStyle p4, ColorFilter p5, int p6) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p1);
        float fMessages_gKt = Offset.Messages_gKt(p1);
        float fToggleMessage2 = Offset.ToggleMessage(p1);
        float fIsEnabledMessage = Size.IsEnabledMessage(p2);
        canvas.FlutterError(fToggleMessage, fMessages_gKt, fToggleMessage2 + fIsEnabledMessage, Offset.Messages_gKt(p1) + Size.FlutterError(p2), FlutterError(p0, p4, p3, p5, p6, DrawScope.Companion.ColorUtils()));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(long p0, long p1, long p2, float p3, DrawStyle p4, ColorFilter p5, int p6) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p1);
        float fMessages_gKt = Offset.Messages_gKt(p1);
        float fToggleMessage2 = Offset.ToggleMessage(p1);
        float fIsEnabledMessage = Size.IsEnabledMessage(p2);
        canvas.FlutterError(fToggleMessage, fMessages_gKt, fToggleMessage2 + fIsEnabledMessage, Offset.Messages_gKt(p1) + Size.FlutterError(p2), IsEnabledMessageCompanion(this, p0, p4, p3, p5, p6));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void ColorUtils(Brush p0, long p1, long p2, long p3, float p4, DrawStyle p5, ColorFilter p6, int p7) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p1);
        float fMessages_gKt = Offset.Messages_gKt(p1);
        float fToggleMessage2 = Offset.ToggleMessage(p1);
        float fIsEnabledMessage = Size.IsEnabledMessage(p2);
        canvas.IsEnabledMessage(fToggleMessage, fMessages_gKt, fToggleMessage2 + fIsEnabledMessage, Offset.Messages_gKt(p1) + Size.FlutterError(p2), CornerRadius.ColorUtils(p3), CornerRadius.IsEnabledMessage(p3), FlutterError(p0, p5, p4, p6, p7, DrawScope.Companion.ColorUtils()));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void IsEnabledMessageCompanion(long p0, long p1, long p2, long p3, DrawStyle p4, float p5, ColorFilter p6, int p7) {
        Canvas canvas = this.IsEnabledMessageCompanion.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p1);
        float fMessages_gKt = Offset.Messages_gKt(p1);
        float fToggleMessage2 = Offset.ToggleMessage(p1);
        float fIsEnabledMessage = Size.IsEnabledMessage(p2);
        canvas.IsEnabledMessage(fToggleMessage, fMessages_gKt, fToggleMessage2 + fIsEnabledMessage, Offset.Messages_gKt(p1) + Size.FlutterError(p2), CornerRadius.ColorUtils(p3), CornerRadius.IsEnabledMessage(p3), IsEnabledMessageCompanion(this, p0, p4, p5, p6, p7));
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage.getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getFlutterError() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage.getFlutterError();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection ToggleMessage() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final /* synthetic */ long ToggleMessageCompanion() {
        return DrawScope.CC.IsEnabledMessageCompanion(this);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final DrawParams getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final DrawContext getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final /* synthetic */ long IsEnabledMessage() {
        return DrawScope.CC.ColorUtils(this);
    }
}
