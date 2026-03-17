package br.com.xpinc.acquisition.base.model.order;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "", "Idle", "SendOrder", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent$SendOrder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionOrderEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle implements AcquisitionOrderEvent {
        private static int FlutterError = 0;
        public static final Idle INSTANCE = new Idle();
        private static int IsEnabledMessageCompanion = 1;

        private Idle() {
        }

        static {
            int i = IsEnabledMessageCompanion + 109;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent$SendOrder;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "orderRequest", "<init>", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "copy", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;)Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent$SendOrder;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "getOrderRequest"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SendOrder implements AcquisitionOrderEvent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final AcquisitionOrderRequest orderRequest;

        public SendOrder(AcquisitionOrderRequest acquisitionOrderRequest) {
            Intrinsics.checkNotNullParameter(acquisitionOrderRequest, "");
            this.orderRequest = acquisitionOrderRequest;
        }

        public final String toString() {
            int i = 2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            StringBuilder sb = new StringBuilder("SendOrder(orderRequest=");
            sb.append(acquisitionOrderRequest);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.orderRequest.hashCode();
            if (i3 != 0) {
                int i4 = 37 / 0;
            }
            return iHashCode;
        }

        public final AcquisitionOrderRequest getOrderRequest() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            int i5 = i3 + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionOrderRequest;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this != other) {
                return !((other instanceof SendOrder) ^ true) && Intrinsics.areEqual(this.orderRequest, ((SendOrder) other).orderRequest);
            }
            int i5 = i2 + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }

        public final SendOrder copy(AcquisitionOrderRequest orderRequest) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(orderRequest, "");
            SendOrder sendOrder = new SendOrder(orderRequest);
            int i2 = ColorUtils + 103;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 50 / 0;
            }
            return sendOrder;
        }

        public final AcquisitionOrderRequest component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            int i5 = i3 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return acquisitionOrderRequest;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ SendOrder copy$default(SendOrder sendOrder, AcquisitionOrderRequest acquisitionOrderRequest, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 123;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                acquisitionOrderRequest = sendOrder.orderRequest;
            }
            SendOrder sendOrderCopy = sendOrder.copy(acquisitionOrderRequest);
            int i4 = ColorUtils + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return sendOrderCopy;
        }
    }
}
