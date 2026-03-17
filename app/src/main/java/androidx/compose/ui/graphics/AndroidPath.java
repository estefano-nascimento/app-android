package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.PathOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u001aJ\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ*\u0010\t\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u001dJ/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\t\u0010\u001eJ?\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\t\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\t\u0010\u001aJ/\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000e\u0010\u001eJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0011J\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\"R'\u0010\t\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8W@WX\u0096\u000eø\u0001\u0001¢\u0006\f\u001a\u0004\b\u000e\u0010$\"\u0004\b\u0010\u0010%R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b\u001f\u0010'R\u0014\u0010\u0018\u001a\u00020\u001c8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010(R\u0014\u0010\u001f\u001a\u00020\u001c8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010(R\u0018\u0010\u0010\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u0018\u0010!\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPath;", "Landroidx/compose/ui/graphics/Path;", "Landroid/graphics/Path;", "p0", "<init>", "(Landroid/graphics/Path;)V", "Landroidx/compose/ui/geometry/Offset;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/graphics/Path;J)V", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;)V", "Landroidx/compose/ui/geometry/RoundRect;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/geometry/RoundRect;)V", "ColorUtilsCompanion", "()V", "", "p2", "p3", "p4", "p5", "(FFFFFF)V", "IsEnabledMessage", "()Landroidx/compose/ui/geometry/Rect;", "(FF)V", "Landroidx/compose/ui/graphics/PathOperation;", "", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;I)Z", "(FFFF)V", "FlutterError", "WakelockPlusApi", "WakelockPlusApiCompanion", "(J)V", "Landroidx/compose/ui/graphics/PathFillType;", "()I", "(I)V", "Landroid/graphics/Path;", "()Landroid/graphics/Path;", "()Z", "ToggleMessage", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "", "[F", "Messages_gKt", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidPath implements Path {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final android.graphics.Path IsEnabledMessageCompanion;
    private android.graphics.Matrix ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float[] Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private RectF WakelockPlusApiCompanion;

    public AndroidPath(android.graphics.Path path) {
        this.IsEnabledMessageCompanion = path;
    }

    public /* synthetic */ AndroidPath(android.graphics.Path path, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new android.graphics.Path() : path);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final int IsEnabledMessageCompanion() {
        if (this.IsEnabledMessageCompanion.getFillType() == Path.FillType.EVEN_ODD) {
            PathFillType.Companion companion = PathFillType.INSTANCE;
            return PathFillType.Companion.IsEnabledMessageCompanion();
        }
        PathFillType.Companion companion2 = PathFillType.INSTANCE;
        return PathFillType.Companion.ColorUtils();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtilsCompanion(int i) {
        Path.FillType fillType;
        android.graphics.Path path = this.IsEnabledMessageCompanion;
        PathFillType.Companion companion = PathFillType.INSTANCE;
        if (PathFillType.IsEnabledMessageCompanion(i, PathFillType.Companion.IsEnabledMessageCompanion())) {
            fillType = Path.FillType.EVEN_ODD;
        } else {
            fillType = Path.FillType.WINDING;
        }
        path.setFillType(fillType);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void IsEnabledMessage(float p0, float p1) {
        this.IsEnabledMessageCompanion.moveTo(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtils(float p0, float p1) {
        this.IsEnabledMessageCompanion.rMoveTo(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtilsCompanion(float p0, float p1) {
        this.IsEnabledMessageCompanion.lineTo(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void FlutterError(float p0, float p1) {
        this.IsEnabledMessageCompanion.rLineTo(p0, p1);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtils(float p0, float p1, float p2, float p3) {
        this.IsEnabledMessageCompanion.quadTo(p0, p1, p2, p3);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3) {
        this.IsEnabledMessageCompanion.rQuadTo(p0, p1, p2, p3);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtilsCompanion(float p0, float p1, float p2, float p3, float p4, float p5) {
        this.IsEnabledMessageCompanion.cubicTo(p0, p1, p2, p3, p4, p5);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtils(float p0, float p1, float p2, float p3, float p4, float p5) {
        this.IsEnabledMessageCompanion.rCubicTo(p0, p1, p2, p3, p4, p5);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void IsEnabledMessageCompanion(RoundRect p0) {
        if (this.WakelockPlusApiCompanion == null) {
            this.WakelockPlusApiCompanion = new RectF();
        }
        RectF rectF = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(rectF);
        rectF.set(p0.getIsEnabledMessage(), p0.getToggleMessageCompanion(), p0.getIsEnabledMessageCompanion(), p0.getColorUtilsCompanion());
        if (this.Messages_gKt == null) {
            this.Messages_gKt = new float[8];
        }
        float[] fArr = this.Messages_gKt;
        Intrinsics.checkNotNull(fArr);
        fArr[0] = CornerRadius.ColorUtils(p0.getWakelockPlusApi());
        fArr[1] = CornerRadius.IsEnabledMessage(p0.getWakelockPlusApi());
        fArr[2] = CornerRadius.ColorUtils(p0.getMessages_gKt());
        fArr[3] = CornerRadius.IsEnabledMessage(p0.getMessages_gKt());
        fArr[4] = CornerRadius.ColorUtils(p0.getFlutterError());
        fArr[5] = CornerRadius.IsEnabledMessage(p0.getFlutterError());
        fArr[6] = CornerRadius.ColorUtils(p0.getColorUtils());
        fArr[7] = CornerRadius.IsEnabledMessage(p0.getColorUtils());
        android.graphics.Path path = this.IsEnabledMessageCompanion;
        RectF rectF2 = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(rectF2);
        float[] fArr2 = this.Messages_gKt;
        Intrinsics.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.close();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void WakelockPlusApi() {
        this.IsEnabledMessageCompanion.reset();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void WakelockPlusApiCompanion() {
        this.IsEnabledMessageCompanion.rewind();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void IsEnabledMessageCompanion(long p0) {
        android.graphics.Matrix matrix = this.ColorUtilsCompanion;
        if (matrix == null) {
            this.ColorUtilsCompanion = new android.graphics.Matrix();
        } else {
            Intrinsics.checkNotNull(matrix);
            matrix.reset();
        }
        android.graphics.Matrix matrix2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setTranslate(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0));
        android.graphics.Path path = this.IsEnabledMessageCompanion;
        android.graphics.Matrix matrix3 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(matrix3);
        path.transform(matrix3);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final Rect IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion == null) {
            this.WakelockPlusApiCompanion = new RectF();
        }
        RectF rectF = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(rectF);
        this.IsEnabledMessageCompanion.computeBounds(rectF, true);
        return new Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final boolean ColorUtils(Path p0, Path p1, int p2) {
        Path.Op op;
        PathOperation.Companion companion = PathOperation.INSTANCE;
        if (PathOperation.IsEnabledMessage(p2, PathOperation.Companion.FlutterError())) {
            op = Path.Op.DIFFERENCE;
        } else {
            PathOperation.Companion companion2 = PathOperation.INSTANCE;
            if (PathOperation.IsEnabledMessage(p2, PathOperation.Companion.IsEnabledMessageCompanion())) {
                op = Path.Op.INTERSECT;
            } else {
                PathOperation.Companion companion3 = PathOperation.INSTANCE;
                if (PathOperation.IsEnabledMessage(p2, PathOperation.Companion.ColorUtilsCompanion())) {
                    op = Path.Op.REVERSE_DIFFERENCE;
                } else {
                    PathOperation.Companion companion4 = PathOperation.INSTANCE;
                    op = PathOperation.IsEnabledMessage(p2, PathOperation.Companion.ColorUtils()) ? Path.Op.UNION : Path.Op.XOR;
                }
            }
        }
        android.graphics.Path path = this.IsEnabledMessageCompanion;
        if (!(p0 instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        android.graphics.Path isEnabledMessageCompanion = ((AndroidPath) p0).getIsEnabledMessageCompanion();
        if (p1 instanceof AndroidPath) {
            return path.op(isEnabledMessageCompanion, ((AndroidPath) p1).getIsEnabledMessageCompanion(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.Path
    public final boolean ColorUtils() {
        return this.IsEnabledMessageCompanion.isConvex();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final boolean ToggleMessage() {
        return this.IsEnabledMessageCompanion.isEmpty();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtils(Path p0, long p1) {
        android.graphics.Path path = this.IsEnabledMessageCompanion;
        if (p0 instanceof AndroidPath) {
            path.addPath(((AndroidPath) p0).getIsEnabledMessageCompanion(), Offset.ToggleMessage(p1), Offset.Messages_gKt(p1));
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void ColorUtils(Rect p0) {
        if (!(!Float.isNaN(p0.getColorUtils()))) {
            throw new IllegalStateException("Rect.left is NaN".toString());
        }
        if (!(!Float.isNaN(p0.getFlutterError()))) {
            throw new IllegalStateException("Rect.top is NaN".toString());
        }
        if (!(!Float.isNaN(p0.getIsEnabledMessageCompanion()))) {
            throw new IllegalStateException("Rect.right is NaN".toString());
        }
        if (!Float.isNaN(p0.getIsEnabledMessage())) {
            if (this.WakelockPlusApiCompanion == null) {
                this.WakelockPlusApiCompanion = new RectF();
            }
            RectF rectF = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(rectF);
            rectF.set(p0.getColorUtils(), p0.getFlutterError(), p0.getIsEnabledMessageCompanion(), p0.getIsEnabledMessage());
            android.graphics.Path path = this.IsEnabledMessageCompanion;
            RectF rectF2 = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(rectF2);
            path.addRect(rectF2, Path.Direction.CCW);
            return;
        }
        throw new IllegalStateException("Rect.bottom is NaN".toString());
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final android.graphics.Path getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public AndroidPath() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
