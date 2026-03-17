package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u0000 \u00122\u00020\u0001:\u0007\u0013\u0014\u0012\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010\u0082\u0001\u0006\u0019\u001a\u001b\u001c\u001d\u001e"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment;", "", "<init>", "()V", "", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I", "FlutterError", "(Landroidx/compose/ui/layout/Placeable;)Ljava/lang/Integer;", "", "()Z", "ColorUtilsCompanion", "Companion", "AlignmentLineCrossAxisAlignment", "CenterCrossAxisAlignment", "EndCrossAxisAlignment", "HorizontalCrossAxisAlignment", "StartCrossAxisAlignment", "VerticalCrossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment$AlignmentLineCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$CenterCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$EndCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$HorizontalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$StartCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$VerticalCrossAxisAlignment;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CrossAxisAlignment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CrossAxisAlignment IsEnabledMessage = CenterCrossAxisAlignment.INSTANCE;
    private static final CrossAxisAlignment ColorUtils = StartCrossAxisAlignment.INSTANCE;
    private static final CrossAxisAlignment FlutterError = EndCrossAxisAlignment.INSTANCE;

    public Integer FlutterError(Placeable p0) {
        return null;
    }

    public boolean FlutterError() {
        return false;
    }

    public abstract int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3);

    private CrossAxisAlignment() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0011\u0010\r\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "p0", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/layout/AlignmentLineProvider;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/ui/Alignment$Horizontal;", "ColorUtils", "(Landroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/ui/Alignment$Vertical;", "FlutterError", "(Landroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "IsEnabledMessage", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static CrossAxisAlignment IsEnabledMessageCompanion(AlignmentLineProvider p0) {
            return new AlignmentLineCrossAxisAlignment(p0);
        }

        public static CrossAxisAlignment FlutterError(Alignment.Vertical p0) {
            return new VerticalCrossAxisAlignment(p0);
        }

        public static CrossAxisAlignment ColorUtils(Alignment.Horizontal p0) {
            return new HorizontalCrossAxisAlignment(p0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$CenterCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class CenterCrossAxisAlignment extends CrossAxisAlignment {
        public static final CenterCrossAxisAlignment INSTANCE = new CenterCrossAxisAlignment();

        private CenterCrossAxisAlignment() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            return p0 / 2;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$StartCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class StartCrossAxisAlignment extends CrossAxisAlignment {
        public static final StartCrossAxisAlignment INSTANCE = new StartCrossAxisAlignment();

        private StartCrossAxisAlignment() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            if (p1 == LayoutDirection.Ltr) {
                return 0;
            }
            return p0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$EndCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class EndCrossAxisAlignment extends CrossAxisAlignment {
        public static final EndCrossAxisAlignment INSTANCE = new EndCrossAxisAlignment();

        private EndCrossAxisAlignment() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            if (p1 != LayoutDirection.Ltr) {
                return 0;
            }
            return p0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00128QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$AlignmentLineCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "p0", "<init>", "(Landroidx/compose/foundation/layout/AlignmentLineProvider;)V", "", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I", "FlutterError", "(Landroidx/compose/ui/layout/Placeable;)Ljava/lang/Integer;", "ColorUtilsCompanion", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AlignmentLineCrossAxisAlignment extends CrossAxisAlignment {
        private final AlignmentLineProvider ColorUtilsCompanion;

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final boolean FlutterError() {
            return true;
        }

        public AlignmentLineCrossAxisAlignment(AlignmentLineProvider alignmentLineProvider) {
            super(null);
            this.ColorUtilsCompanion = alignmentLineProvider;
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final Integer FlutterError(Placeable p0) {
            return Integer.valueOf(this.ColorUtilsCompanion.ColorUtilsCompanion(p0));
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p2);
            if (iColorUtilsCompanion == Integer.MIN_VALUE) {
                return 0;
            }
            int i = p3 - iColorUtilsCompanion;
            return p1 == LayoutDirection.Rtl ? p0 - i : i;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$VerticalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/ui/Alignment$Vertical;", "p0", "<init>", "(Landroidx/compose/ui/Alignment$Vertical;)V", "", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/Alignment$Vertical;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final /* data */ class VerticalCrossAxisAlignment extends CrossAxisAlignment {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Alignment.Vertical ColorUtils;

        public VerticalCrossAxisAlignment(Alignment.Vertical vertical) {
            super(null);
            this.ColorUtils = vertical;
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            return this.ColorUtils.FlutterError(0, p0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VerticalCrossAxisAlignment(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof VerticalCrossAxisAlignment) && Intrinsics.areEqual(this.ColorUtils, ((VerticalCrossAxisAlignment) p0).ColorUtils);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$HorizontalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/ui/Alignment$Horizontal;", "p0", "<init>", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/layout/Placeable;", "p2", "p3", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/layout/Placeable;I)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/Alignment$Horizontal;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final /* data */ class HorizontalCrossAxisAlignment extends CrossAxisAlignment {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Alignment.Horizontal IsEnabledMessageCompanion;

        public HorizontalCrossAxisAlignment(Alignment.Horizontal horizontal) {
            super(null);
            this.IsEnabledMessageCompanion = horizontal;
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1, Placeable p2, int p3) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(0, p0, p1);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalCrossAxisAlignment(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof HorizontalCrossAxisAlignment) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((HorizontalCrossAxisAlignment) p0).IsEnabledMessageCompanion);
        }
    }

    public /* synthetic */ CrossAxisAlignment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
