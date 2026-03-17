package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation;

import br.com.xp.dynamic.data.model.OrderVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModelState;", "", "<init>", "()V", "InflateAdapter", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModelState$InflateAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PushOrderViewModelState {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModelState$InflateAdapter;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModelState;", "orders", "", "Lbr/com/xp/dynamic/data/model/OrderVO;", "<init>", "(Ljava/util/List;)V", "getOrders", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InflateAdapter extends PushOrderViewModelState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final List<OrderVO> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InflateAdapter(List<OrderVO> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessage = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<OrderVO> list = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("InflateAdapter(orders=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = ColorUtilsCompanion + 93;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final List<OrderVO> ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 103;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<OrderVO> list = this.IsEnabledMessage;
            int i5 = i2 + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 113;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i4 + 5;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (other instanceof InflateAdapter) {
                return Intrinsics.areEqual(this.IsEnabledMessage, ((InflateAdapter) other).IsEnabledMessage);
            }
            int i8 = i2 + 87;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        private static InflateAdapter FlutterError(List<OrderVO> list) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(list, "");
            InflateAdapter inflateAdapter = new InflateAdapter(list);
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return inflateAdapter;
        }

        public static /* synthetic */ InflateAdapter copy$default(InflateAdapter inflateAdapter, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 19;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 119;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    List<OrderVO> list2 = inflateAdapter.IsEnabledMessage;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                list = inflateAdapter.IsEnabledMessage;
            }
            return FlutterError(list);
        }
    }

    private PushOrderViewModelState() {
    }

    public /* synthetic */ PushOrderViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
