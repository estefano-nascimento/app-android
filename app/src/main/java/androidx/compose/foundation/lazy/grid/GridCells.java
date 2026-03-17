package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\t\n\u000bJ)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridCells;", "", "Landroidx/compose/ui/unit/Density;", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;II)Ljava/util/List;", "Adaptive", "Fixed", "FixedSize"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GridCells {
    List<Integer> IsEnabledMessageCompanion(Density density, int i, int i2);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridCells$Fixed;", "Landroidx/compose/foundation/lazy/grid/GridCells;", "", "p0", "<init>", "()V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;II)Ljava/util/List;", "ColorUtilsCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Fixed implements GridCells {
        private final int ColorUtilsCompanion = 3;

        @Override // androidx.compose.foundation.lazy.grid.GridCells
        public final List<Integer> IsEnabledMessageCompanion(Density density, int i, int i2) {
            return LazyGridDslKt.FlutterError(i, this.ColorUtilsCompanion, i2);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Fixed) && this.ColorUtilsCompanion == ((Fixed) p0).ColorUtilsCompanion;
        }

        public final int hashCode() {
            return -this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u000f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridCells$Adaptive;", "Landroidx/compose/foundation/lazy/grid/GridCells;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;II)Ljava/util/List;", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adaptive implements GridCells {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        @Override // androidx.compose.foundation.lazy.grid.GridCells
        public final List<Integer> IsEnabledMessageCompanion(Density density, int i, int i2) {
            return LazyGridDslKt.FlutterError(i, Math.max((i + i2) / (density.ColorUtils(this.IsEnabledMessageCompanion) + i2), 1), i2);
        }

        public final int hashCode() {
            return Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Adaptive) && Dp.ColorUtils(this.IsEnabledMessageCompanion, ((Adaptive) p0).IsEnabledMessageCompanion);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridCells$FixedSize;", "Landroidx/compose/foundation/lazy/grid/GridCells;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/Density;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;II)Ljava/util/List;", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FixedSize implements GridCells {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        @Override // androidx.compose.foundation.lazy.grid.GridCells
        public final List<Integer> IsEnabledMessageCompanion(Density density, int i, int i2) {
            int iColorUtils = density.ColorUtils(this.IsEnabledMessage);
            int i3 = iColorUtils + i2;
            int i4 = i2 + i;
            if (i3 < i4) {
                int i5 = i4 / i3;
                ArrayList arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 < i5; i6++) {
                    arrayList.add(Integer.valueOf(iColorUtils));
                }
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(Integer.valueOf(i));
            return arrayList2;
        }

        public final int hashCode() {
            return Dp.IsEnabledMessage(this.IsEnabledMessage);
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof FixedSize) && Dp.ColorUtils(this.IsEnabledMessage, ((FixedSize) p0).IsEnabledMessage);
        }
    }
}
