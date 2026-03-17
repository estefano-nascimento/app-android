package androidx.compose.material3;

import androidx.compose.material3.MenuPosition;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/AnchorAlignmentOffsetPosition;", "", "<init>", "()V", "Horizontal", "Vertical"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnchorAlignmentOffsetPosition {
    public static final AnchorAlignmentOffsetPosition INSTANCE = new AnchorAlignmentOffsetPosition();

    private AnchorAlignmentOffsetPosition() {
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/AnchorAlignmentOffsetPosition$Horizontal;", "Landroidx/compose/material3/MenuPosition$Horizontal;", "Landroidx/compose/ui/Alignment$Horizontal;", "p0", "p1", "", "p2", "<init>", "(Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "IsEnabledMessage", "(Landroidx/compose/ui/unit/IntRect;JILandroidx/compose/ui/unit/LayoutDirection;)I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/Alignment$Horizontal;", "FlutterError", "IsEnabledMessageCompanion", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Horizontal implements MenuPosition.Horizontal {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Alignment.Horizontal FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Alignment.Horizontal ColorUtils;
        private final int IsEnabledMessageCompanion;

        public Horizontal(Alignment.Horizontal horizontal, Alignment.Horizontal horizontal2, int i) {
            this.ColorUtils = horizontal;
            this.FlutterError = horizontal2;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // androidx.compose.material3.MenuPosition.Horizontal
        public final int IsEnabledMessage(IntRect p0, long p1, int p2, LayoutDirection p3) {
            int iIsEnabledMessage = this.FlutterError.IsEnabledMessage(0, p0.IsEnabledMessage - p0.ColorUtilsCompanion, p3);
            return p0.getColorUtilsCompanion() + iIsEnabledMessage + (-this.ColorUtils.IsEnabledMessage(0, p2, p3)) + (p3 == LayoutDirection.Ltr ? this.IsEnabledMessageCompanion : -this.IsEnabledMessageCompanion);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Horizontal(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((this.ColorUtils.hashCode() * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Horizontal)) {
                return false;
            }
            Horizontal horizontal = (Horizontal) p0;
            return Intrinsics.areEqual(this.ColorUtils, horizontal.ColorUtils) && Intrinsics.areEqual(this.FlutterError, horizontal.FlutterError) && this.IsEnabledMessageCompanion == horizontal.IsEnabledMessageCompanion;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/AnchorAlignmentOffsetPosition$Vertical;", "Landroidx/compose/material3/MenuPosition$Vertical;", "Landroidx/compose/ui/Alignment$Vertical;", "p0", "p1", "", "p2", "<init>", "(Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Vertical;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "FlutterError", "(Landroidx/compose/ui/unit/IntRect;JI)I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/Alignment$Vertical;", "IsEnabledMessageCompanion", "ColorUtils", "I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Vertical implements MenuPosition.Vertical {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Alignment.Vertical FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Alignment.Vertical IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        public Vertical(Alignment.Vertical vertical, Alignment.Vertical vertical2, int i) {
            this.FlutterError = vertical;
            this.IsEnabledMessageCompanion = vertical2;
            this.IsEnabledMessage = i;
        }

        @Override // androidx.compose.material3.MenuPosition.Vertical
        public final int FlutterError(IntRect p0, long p1, int p2) {
            int iFlutterError = this.IsEnabledMessageCompanion.FlutterError(0, p0.IsEnabledMessageCompanion - p0.ColorUtils);
            return p0.getColorUtils() + iFlutterError + (-this.FlutterError.FlutterError(0, p2)) + this.IsEnabledMessage;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Vertical(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((this.FlutterError.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.IsEnabledMessage;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Vertical)) {
                return false;
            }
            Vertical vertical = (Vertical) p0;
            return Intrinsics.areEqual(this.FlutterError, vertical.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, vertical.IsEnabledMessageCompanion) && this.IsEnabledMessage == vertical.IsEnabledMessage;
        }
    }
}
