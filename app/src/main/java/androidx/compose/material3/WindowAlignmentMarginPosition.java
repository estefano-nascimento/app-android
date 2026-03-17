package androidx.compose.material3;

import androidx.compose.material3.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/WindowAlignmentMarginPosition;", "", "<init>", "()V", "Horizontal", "Vertical"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowAlignmentMarginPosition {
    public static final WindowAlignmentMarginPosition INSTANCE = new WindowAlignmentMarginPosition();

    private WindowAlignmentMarginPosition() {
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/WindowAlignmentMarginPosition$Horizontal;", "Landroidx/compose/material3/MenuPosition$Horizontal;", "Landroidx/compose/ui/Alignment$Horizontal;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/Alignment$Horizontal;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "p2", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "IsEnabledMessage", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/Alignment$Horizontal;", "FlutterError", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Horizontal implements MenuPosition.Horizontal {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Alignment.Horizontal IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtils = 0;

        public Horizontal(Alignment.Horizontal horizontal, int i) {
            this.IsEnabledMessage = horizontal;
        }

        @Override // androidx.compose.material3.MenuPosition.Horizontal
        public final int IsEnabledMessage(IntRect p0, long p1, int p2, LayoutDirection p3) {
            if (p2 >= IntSize.ColorUtilsCompanion(p1) - (this.ColorUtils * 2)) {
                Alignment.Companion companion = Alignment.INSTANCE;
                return Alignment.Companion.WakelockPlusApiCompanion().IsEnabledMessage(p2, IntSize.ColorUtilsCompanion(p1), p3);
            }
            return RangesKt.coerceIn(this.IsEnabledMessage.IsEnabledMessage(p2, IntSize.ColorUtilsCompanion(p1), p3), this.ColorUtils, (IntSize.ColorUtilsCompanion(p1) - this.ColorUtils) - p2);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Horizontal(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (this.IsEnabledMessage.hashCode() * 31) + this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Horizontal)) {
                return false;
            }
            Horizontal horizontal = (Horizontal) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, horizontal.IsEnabledMessage) && this.ColorUtils == horizontal.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/WindowAlignmentMarginPosition$Vertical;", "Landroidx/compose/material3/MenuPosition$Vertical;", "Landroidx/compose/ui/Alignment$Vertical;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/Alignment$Vertical;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "p2", "FlutterError", "(Landroidx/compose/ui/unit/IntRect;JI)I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/Alignment$Vertical;", "ColorUtils", "ColorUtilsCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Vertical implements MenuPosition.Vertical {
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Alignment.Vertical ColorUtils;

        public Vertical(Alignment.Vertical vertical, int i) {
            this.ColorUtils = vertical;
            this.ColorUtilsCompanion = i;
        }

        @Override // androidx.compose.material3.MenuPosition.Vertical
        public final int FlutterError(IntRect p0, long p1, int p2) {
            if (p2 >= IntSize.IsEnabledMessageCompanion(p1) - (this.ColorUtilsCompanion * 2)) {
                Alignment.Companion companion = Alignment.INSTANCE;
                return Alignment.Companion.ToggleMessage().FlutterError(p2, IntSize.IsEnabledMessageCompanion(p1));
            }
            return RangesKt.coerceIn(this.ColorUtils.FlutterError(p2, IntSize.IsEnabledMessageCompanion(p1)), this.ColorUtilsCompanion, (IntSize.IsEnabledMessageCompanion(p1) - this.ColorUtilsCompanion) - p2);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Vertical(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Vertical)) {
                return false;
            }
            Vertical vertical = (Vertical) p0;
            return Intrinsics.areEqual(this.ColorUtils, vertical.ColorUtils) && this.ColorUtilsCompanion == vertical.ColorUtilsCompanion;
        }
    }
}
