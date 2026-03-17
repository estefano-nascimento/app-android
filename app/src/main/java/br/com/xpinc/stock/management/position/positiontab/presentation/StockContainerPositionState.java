package br.com.xpinc.stock.management.position.positiontab.presentation;

import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState;", "", "<init>", "()V", "Loading", "ShowTable", "ShowGraph", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$Loading;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowGraph;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowTable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockContainerPositionState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$Loading;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockContainerPositionState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 71;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 9 / 0;
            }
        }
    }

    private StockContainerPositionState() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowTable;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTable extends StockContainerPositionState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<StockPositionTypeColumnEnum> IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowTable(List<? extends StockPositionTypeColumnEnum> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockPositionTypeColumnEnum> list = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ShowTable(IsEnabledMessageCompanion=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final List<StockPositionTypeColumnEnum> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessageCompanion;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 5;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i5 = i2 + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof ShowTable)) {
                int i7 = i4 + 3;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ShowTable) p0).IsEnabledMessageCompanion)) {
                return false;
            }
            int i9 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 76 / 0;
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowGraph;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowGraph extends StockContainerPositionState {
        private static int ColorUtilsCompanion = 1;
        public static final ShowGraph INSTANCE = new ShowGraph();
        private static int IsEnabledMessageCompanion;

        private ShowGraph() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockContainerPositionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
