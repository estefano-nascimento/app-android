package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@DrawScopeMarker
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0011H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0012J*\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0011H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0015H&ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\u0010ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "", "Landroidx/compose/ui/graphics/Path;", "p0", "Landroidx/compose/ui/graphics/ClipOp;", "p1", "", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/Path;I)V", "", "p2", "p3", "p4", "IsEnabledMessageCompanion", "(FFFFI)V", "FlutterError", "(FF)V", "Landroidx/compose/ui/geometry/Offset;", "(FJ)V", "ColorUtils", "(FFJ)V", "Landroidx/compose/ui/graphics/Matrix;", "ColorUtilsCompanion", "([F)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DrawTransform {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(float p0, float p1, long p2);

    void ColorUtilsCompanion(float[] p0);

    void FlutterError(float f, float f2);

    void IsEnabledMessage(float p0, float p1);

    void IsEnabledMessage(float p0, long p1);

    void IsEnabledMessage(Path p0, int p1);

    void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3, int p4);

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.DrawTransform$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void IsEnabledMessageCompanion(DrawTransform drawTransform, Path path) {
            ClipOp.Companion companion = ClipOp.INSTANCE;
            drawTransform.IsEnabledMessage(path, ClipOp.Companion.ColorUtilsCompanion());
        }
    }
}
