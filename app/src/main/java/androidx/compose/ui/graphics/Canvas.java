package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ClipOp;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0012H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0013J\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u0014JO\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u001dJ*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u001fJB\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\r\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\"J*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010#J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010$J0\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020%2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001c0&2\u0006\u0010\r\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010'J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\n\u0010(J7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0018H&¢\u0006\u0004\b\n\u0010)JG\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010*J\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010+\u001a\u00020\u0006H&¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u0007\u0010,J\u000f\u0010\u001a\u001a\u00020\u0006H&¢\u0006\u0004\b\u001a\u0010\u0014J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u0007\u0010(J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH&¢\u0006\u0004\b\u0007\u0010-J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010-ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Canvas;", "", "Landroidx/compose/ui/graphics/Path;", "p0", "Landroidx/compose/ui/graphics/ClipOp;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/graphics/Path;I)V", "Landroidx/compose/ui/geometry/Rect;", "FlutterError", "(Landroidx/compose/ui/geometry/Rect;I)V", "", "p2", "p3", "p4", "IsEnabledMessageCompanion", "(FFFFI)V", "Landroidx/compose/ui/graphics/Matrix;", "([F)V", "()V", "p5", "", "p6", "Landroidx/compose/ui/graphics/Paint;", "p7", "IsEnabledMessage", "(FFFFFFZLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/geometry/Offset;", "(JFLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "(JJLandroidx/compose/ui/graphics/Paint;)V", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/PointMode;", "", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Paint;)V", "(FFFFLandroidx/compose/ui/graphics/Paint;)V", "(FFFFFFLandroidx/compose/ui/graphics/Paint;)V", "ColorUtilsCompanion", "(F)V", "(FF)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Canvas {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(float p0);

    void ColorUtils(float p0, float p1);

    void ColorUtils(long p0, float p1, Paint p2);

    void ColorUtils(long p0, long p1, Paint p2);

    void ColorUtils(Rect p0, Paint p1);

    void ColorUtils(ImageBitmap p0, long p1, long p2, long p3, long p4, Paint p5);

    void ColorUtils(ImageBitmap p0, long p1, Paint p2);

    void ColorUtils(Path p0, int p1);

    void ColorUtilsCompanion();

    void FlutterError();

    void FlutterError(float p0, float p1);

    void FlutterError(float p0, float p1, float p2, float p3, Paint p4);

    void FlutterError(Rect p0, int p1);

    void FlutterError(Rect p0, Paint p1);

    void FlutterError(float[] p0);

    void IsEnabledMessage();

    void IsEnabledMessage(float p0, float p1, float p2, float p3, float p4, float p5, Paint p6);

    void IsEnabledMessage(float p0, float p1, float p2, float p3, float p4, float p5, boolean p6, Paint p7);

    void IsEnabledMessage(int p0, List<Offset> p1, Paint p2);

    void IsEnabledMessage(Path p0, Paint p1);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3, int p4);

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.Canvas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void IsEnabledMessageCompanion(Canvas canvas, Rect rect) {
            ClipOp.Companion companion = ClipOp.INSTANCE;
            canvas.FlutterError(rect, ClipOp.Companion.ColorUtilsCompanion());
        }

        public static void ColorUtilsCompanion(Canvas canvas, Rect rect, int i) {
            canvas.IsEnabledMessageCompanion(rect.getColorUtils(), rect.getFlutterError(), rect.getIsEnabledMessageCompanion(), rect.getIsEnabledMessage(), i);
        }

        public static /* synthetic */ void ColorUtils(Canvas canvas, float f, float f2, float f3, float f4) {
            ClipOp.Companion companion = ClipOp.INSTANCE;
            canvas.IsEnabledMessageCompanion(f, f2, f3, f4, ClipOp.Companion.ColorUtilsCompanion());
        }

        public static /* synthetic */ void ColorUtils(Canvas canvas, Path path) {
            ClipOp.Companion companion = ClipOp.INSTANCE;
            canvas.ColorUtils(path, ClipOp.Companion.ColorUtilsCompanion());
        }

        public static void ColorUtils(Canvas canvas, Rect rect, Paint paint) {
            canvas.FlutterError(rect.getColorUtils(), rect.getFlutterError(), rect.getIsEnabledMessageCompanion(), rect.getIsEnabledMessage(), paint);
        }
    }
}
