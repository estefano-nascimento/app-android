package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\t\n\u000bJ#\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "", "Landroidx/compose/ui/unit/Density;", "", "p0", "p1", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;II)[I", "Adaptive", "Fixed", "FixedSize"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface StaggeredGridCells {
    int[] ColorUtils(Density density, int i, int i2);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Fixed;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;II)[I", "IsEnabledMessageCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Fixed implements StaggeredGridCells {
        private final int IsEnabledMessageCompanion;

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public final int[] ColorUtils(Density density, int i, int i2) {
            return LazyStaggeredGridCellsKt.FlutterError(i, this.IsEnabledMessageCompanion, i2);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Fixed) && this.IsEnabledMessageCompanion == ((Fixed) p0).IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return -this.IsEnabledMessageCompanion;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u000f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Adaptive;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;II)[I", "Landroidx/compose/ui/unit/Dp;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adaptive implements StaggeredGridCells {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtils;

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public final int[] ColorUtils(Density density, int i, int i2) {
            return LazyStaggeredGridCellsKt.FlutterError(i, Math.max((i + i2) / (density.ColorUtils(this.ColorUtils) + i2), 1), i2);
        }

        public final int hashCode() {
            return Dp.IsEnabledMessage(this.ColorUtils);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Adaptive) && Dp.ColorUtils(this.ColorUtils, ((Adaptive) p0).ColorUtils);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u000f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$FixedSize;", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;II)[I", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FixedSize implements StaggeredGridCells {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        @Override // androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
        public final int[] ColorUtils(Density density, int i, int i2) {
            int iColorUtils = density.ColorUtils(this.ColorUtils);
            int i3 = iColorUtils + i2;
            int i4 = i2 + i;
            if (i3 >= i4) {
                return new int[]{i};
            }
            int i5 = i4 / i3;
            int[] iArr = new int[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                iArr[i6] = iColorUtils;
            }
            return iArr;
        }

        public final int hashCode() {
            return Dp.IsEnabledMessage(this.ColorUtils);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof FixedSize) && Dp.ColorUtils(this.ColorUtils, ((FixedSize) p0).ColorUtils);
        }
    }
}
