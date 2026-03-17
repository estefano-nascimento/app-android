package br.com.xpinc.stock.management.position.graph.presentation;

import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionMaxMinGraph;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphState;", "", "<init>", "()V", "ShowGraph", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphState$ShowGraph;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockPositionGraphState {
    private StockPositionGraphState() {
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0016\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphState$ShowGraph;", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphState;", "", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "p0", "", "p1", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "p2", "<init>", "(Ljava/util/List;ZLbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;", "ColorUtilsCompanion", "Z", "FlutterError", "()Z", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "()Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowGraph extends StockPositionGraphState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final StockPositionMaxMinGraph IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<StockPositionGraph> ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowGraph(List<StockPositionGraph> list, boolean z, StockPositionMaxMinGraph stockPositionMaxMinGraph) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(stockPositionMaxMinGraph, "");
            this.ColorUtilsCompanion = list;
            this.ColorUtils = z;
            this.IsEnabledMessageCompanion = stockPositionMaxMinGraph;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockPositionGraph> list = this.ColorUtilsCompanion;
            boolean z = this.ColorUtils;
            StockPositionMaxMinGraph stockPositionMaxMinGraph = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ShowGraph(ColorUtilsCompanion=");
            sb.append(list);
            sb.append(", ColorUtils=");
            sb.append(z);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(stockPositionMaxMinGraph);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iM;
            StockPositionMaxMinGraph stockPositionMaxMinGraph;
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            if (i3 == 0) {
                iM = ((iHashCode >> 71) << UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) - 57;
                stockPositionMaxMinGraph = this.IsEnabledMessageCompanion;
            } else {
                iM = ((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31;
                stockPositionMaxMinGraph = this.IsEnabledMessageCompanion;
            }
            return iM + stockPositionMaxMinGraph.hashCode();
        }

        public final StockPositionMaxMinGraph IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            StockPositionMaxMinGraph stockPositionMaxMinGraph = this.IsEnabledMessageCompanion;
            int i4 = i2 + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockPositionMaxMinGraph;
        }

        public final List<StockPositionGraph> ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<StockPositionGraph> list = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 71 / 0;
            }
            return list;
        }

        public final boolean FlutterError() {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                z = this.ColorUtils;
                int i4 = 17 / 0;
            } else {
                z = this.ColorUtils;
            }
            int i5 = i2 + 33;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 117;
                int i3 = i2 % 128;
                FlutterError = i3;
                boolean z = i2 % 2 == 0;
                int i4 = i3 + 19;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 26 / 0;
                }
                return z;
            }
            if (!(p0 instanceof ShowGraph)) {
                int i6 = IsEnabledMessageCompanion + 45;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            ShowGraph showGraph = (ShowGraph) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, showGraph.ColorUtilsCompanion) || this.ColorUtils != showGraph.ColorUtils) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, showGraph.IsEnabledMessageCompanion)) {
                return true;
            }
            int i8 = FlutterError + 87;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    public /* synthetic */ StockPositionGraphState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
