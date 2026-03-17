package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.PointMode;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0003JO\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u001cJ*\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u001eJB\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010!J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\"J-\u0010\u0012\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001b0#2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020$H\u0002¢\u0006\u0004\b\u0012\u0010%J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010&J0\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020'2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001b0#2\u0006\u0010\f\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010(J7\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0012\u0010)JG\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010*J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010,J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020-2\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\t\u0010.J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010/J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010/R\u0018\u0010+\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00101R\u001a\u0010\u0019\u001a\u000602j\u0002`38\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\t\u00104R\u0018\u0010\u0012\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/AndroidCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "<init>", "()V", "Landroidx/compose/ui/graphics/Path;", "p0", "Landroidx/compose/ui/graphics/ClipOp;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/graphics/Path;I)V", "", "p2", "p3", "p4", "IsEnabledMessageCompanion", "(FFFFI)V", "Landroidx/compose/ui/graphics/Matrix;", "FlutterError", "([F)V", "p5", "", "p6", "Landroidx/compose/ui/graphics/Paint;", "p7", "IsEnabledMessage", "(FFFFFFZLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/geometry/Offset;", "(JFLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "(JJLandroidx/compose/ui/graphics/Paint;)V", "", "", "(Ljava/util/List;Landroidx/compose/ui/graphics/Paint;I)V", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/PointMode;", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", "(FFFFLandroidx/compose/ui/graphics/Paint;)V", "(FFFFFFLandroidx/compose/ui/graphics/Paint;)V", "ColorUtilsCompanion", "(F)V", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Paint;)V", "(FF)V", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "Landroid/graphics/Canvas;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidCanvas implements Canvas {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public android.graphics.Canvas IsEnabledMessage = AndroidCanvas_androidKt.IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Rect ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Rect FlutterError;

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessage() {
        this.IsEnabledMessage.save();
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessage.restore();
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(androidx.compose.ui.geometry.Rect p0, Paint p1) {
        this.IsEnabledMessage.saveLayer(p0.getColorUtils(), p0.getFlutterError(), p0.getIsEnabledMessageCompanion(), p0.getIsEnabledMessage(), p1.FlutterError(), 31);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void FlutterError(float p0, float p1) {
        this.IsEnabledMessage.translate(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(float p0, float p1) {
        this.IsEnabledMessage.scale(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(float p0) {
        this.IsEnabledMessage.rotate(p0);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void FlutterError(float[] p0) {
        if (MatrixKt.IsEnabledMessageCompanion(p0)) {
            return;
        }
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        AndroidMatrixConversions_androidKt.ColorUtils(matrix, p0);
        this.IsEnabledMessage.concat(matrix);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(long p0, long p1, Paint p2) {
        this.IsEnabledMessage.drawLine(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0), Offset.ToggleMessage(p1), Offset.Messages_gKt(p1), p2.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void FlutterError(float p0, float p1, float p2, float p3, Paint p4) {
        this.IsEnabledMessage.drawRect(p0, p1, p2, p3, p4.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessage(float p0, float p1, float p2, float p3, float p4, float p5, Paint p6) {
        this.IsEnabledMessage.drawRoundRect(p0, p1, p2, p3, p4, p5, p6.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(long p0, float p1, Paint p2) {
        this.IsEnabledMessage.drawCircle(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0), p1, p2.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessage(float p0, float p1, float p2, float p3, float p4, float p5, boolean p6, Paint p7) {
        this.IsEnabledMessage.drawArc(p0, p1, p2, p3, p4, p5, p6, p7.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(ImageBitmap p0, long p1, Paint p2) {
        this.IsEnabledMessage.drawBitmap(AndroidImageBitmap_androidKt.FlutterError(p0), Offset.ToggleMessage(p1), Offset.Messages_gKt(p1), p2.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(ImageBitmap p0, long p1, long p2, long p3, long p4, Paint p5) {
        if (this.FlutterError == null) {
            this.FlutterError = new Rect();
            this.ColorUtilsCompanion = new Rect();
        }
        android.graphics.Canvas canvas = this.IsEnabledMessage;
        Bitmap bitmapFlutterError = AndroidImageBitmap_androidKt.FlutterError(p0);
        Rect rect = this.FlutterError;
        Intrinsics.checkNotNull(rect);
        rect.left = IntOffset.ColorUtilsCompanion(p1);
        rect.top = IntOffset.ToggleMessageCompanion(p1);
        rect.right = IntOffset.ColorUtilsCompanion(p1) + IntSize.ColorUtilsCompanion(p2);
        rect.bottom = IntOffset.ToggleMessageCompanion(p1) + IntSize.IsEnabledMessageCompanion(p2);
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(rect2);
        rect2.left = IntOffset.ColorUtilsCompanion(p3);
        rect2.top = IntOffset.ToggleMessageCompanion(p3);
        rect2.right = IntOffset.ColorUtilsCompanion(p3) + IntSize.ColorUtilsCompanion(p4);
        rect2.bottom = IntOffset.ToggleMessageCompanion(p3) + IntSize.IsEnabledMessageCompanion(p4);
        Unit unit2 = Unit.INSTANCE;
        canvas.drawBitmap(bitmapFlutterError, rect, rect2, p5.FlutterError());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessage(int p0, List<Offset> p1, Paint p2) {
        PointMode.Companion companion = PointMode.INSTANCE;
        if (PointMode.IsEnabledMessage(p0, PointMode.Companion.ColorUtils())) {
            FlutterError(p1, p2, 2);
            return;
        }
        PointMode.Companion companion2 = PointMode.INSTANCE;
        if (PointMode.IsEnabledMessage(p0, PointMode.Companion.FlutterError())) {
            FlutterError(p1, p2, 1);
            return;
        }
        PointMode.Companion companion3 = PointMode.INSTANCE;
        if (PointMode.IsEnabledMessage(p0, PointMode.Companion.ColorUtilsCompanion())) {
            int size = p1.size();
            for (int i = 0; i < size; i++) {
                long j = p1.get(i).ColorUtils;
                this.IsEnabledMessage.drawPoint(Offset.ToggleMessage(j), Offset.Messages_gKt(j), p2.FlutterError());
            }
        }
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessageCompanion() {
        CanvasUtils canvasUtils = CanvasUtils.INSTANCE;
        CanvasUtils.IsEnabledMessage(this.IsEnabledMessage, true);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void FlutterError() {
        CanvasUtils canvasUtils = CanvasUtils.INSTANCE;
        CanvasUtils.IsEnabledMessage(this.IsEnabledMessage, false);
    }

    private final void FlutterError(List<Offset> p0, Paint p1, int p2) {
        if (p0.size() >= 2) {
            android.graphics.Paint paintFlutterError = p1.FlutterError();
            int i = 0;
            while (i < p0.size() - 1) {
                long j = p0.get(i).ColorUtils;
                long j2 = p0.get(i + 1).ColorUtils;
                this.IsEnabledMessage.drawLine(Offset.ToggleMessage(j), Offset.Messages_gKt(j), Offset.ToggleMessage(j2), Offset.Messages_gKt(j2), paintFlutterError);
                i += p2;
            }
        }
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void ColorUtils(Path p0, int p1) {
        android.graphics.Canvas canvas = this.IsEnabledMessage;
        if (p0 instanceof AndroidPath) {
            android.graphics.Path isEnabledMessageCompanion = ((AndroidPath) p0).getIsEnabledMessageCompanion();
            ClipOp.Companion companion = ClipOp.INSTANCE;
            canvas.clipPath(isEnabledMessageCompanion, ClipOp.ColorUtils(p1, ClipOp.Companion.IsEnabledMessage()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessage(Path p0, Paint p1) {
        android.graphics.Canvas canvas = this.IsEnabledMessage;
        if (p0 instanceof AndroidPath) {
            canvas.drawPath(((AndroidPath) p0).getIsEnabledMessageCompanion(), p1.FlutterError());
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3, int p4) {
        android.graphics.Canvas canvas = this.IsEnabledMessage;
        ClipOp.Companion companion = ClipOp.INSTANCE;
        canvas.clipRect(p0, p1, p2, p3, ClipOp.ColorUtils(p4, ClipOp.Companion.IsEnabledMessage()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final /* synthetic */ void FlutterError(androidx.compose.ui.geometry.Rect rect, Paint paint) {
        Canvas.CC.ColorUtils(this, rect, paint);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final /* synthetic */ void FlutterError(androidx.compose.ui.geometry.Rect rect, int i) {
        Canvas.CC.ColorUtilsCompanion(this, rect, i);
    }
}
