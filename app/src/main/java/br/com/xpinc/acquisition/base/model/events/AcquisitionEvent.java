package br.com.xpinc.acquisition.base.model.events;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "", "<init>", "()V", "Idle", "RequestScreen", "TryAgainOrder", "ActionEvent", "Analytics", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$ActionEvent;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$RequestScreen;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$TryAgainOrder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcquisitionEvent {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Idle;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle extends AcquisitionEvent {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        static {
            int i = ColorUtils + 111;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 57 / 0;
            }
        }
    }

    private AcquisitionEvent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$RequestScreen;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RequestScreen extends AcquisitionEvent {
        public static final RequestScreen INSTANCE = new RequestScreen();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private RequestScreen() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$TryAgainOrder;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "orderRequest", "<init>", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "copy", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$TryAgainOrder;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "getOrderRequest"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TryAgainOrder extends AcquisitionEvent {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final AcquisitionOrderRequest orderRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TryAgainOrder(AcquisitionOrderRequest acquisitionOrderRequest) {
            super(null);
            Intrinsics.checkNotNullParameter(acquisitionOrderRequest, "");
            this.orderRequest = acquisitionOrderRequest;
        }

        public final String toString() {
            int i = 2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            StringBuilder sb = new StringBuilder("TryAgainOrder(orderRequest=");
            sb.append(acquisitionOrderRequest);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.orderRequest.hashCode();
            int i4 = FlutterError + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final AcquisitionOrderRequest getOrderRequest() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            int i5 = i3 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionOrderRequest;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r2 = r2 + 31;
            br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder.IsEnabledMessageCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.orderRequest, ((br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder) r6).orderRequest) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder.IsEnabledMessageCompanion
                int r1 = r1 + 113
                int r2 = r1 % 128
                br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder.FlutterError = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 85
                int r1 = r1 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder
                if (r1 != 0) goto L25
                int r2 = r2 + 31
                int r6 = r2 % 128
                br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder.IsEnabledMessageCompanion = r6
                int r2 = r2 % r0
                return r4
            L25:
                br.com.xpinc.acquisition.base.model.events.AcquisitionEvent$TryAgainOrder r6 = (br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder) r6
                br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest r0 = r5.orderRequest
                br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest r6 = r6.orderRequest
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L32
                return r4
            L32:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.events.AcquisitionEvent.TryAgainOrder.equals(java.lang.Object):boolean");
        }

        public final TryAgainOrder copy(AcquisitionOrderRequest orderRequest) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(orderRequest, "");
            TryAgainOrder tryAgainOrder = new TryAgainOrder(orderRequest);
            int i2 = IsEnabledMessageCompanion + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return tryAgainOrder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final AcquisitionOrderRequest component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionOrderRequest acquisitionOrderRequest = this.orderRequest;
            if (i3 != 0) {
                int i4 = 75 / 0;
            }
            return acquisitionOrderRequest;
        }

        public static /* synthetic */ TryAgainOrder copy$default(TryAgainOrder tryAgainOrder, AcquisitionOrderRequest acquisitionOrderRequest, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 49;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 89;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                acquisitionOrderRequest = tryAgainOrder.orderRequest;
                if (i7 == 0) {
                    int i8 = 12 / 0;
                }
            }
            return tryAgainOrder.copy(acquisitionOrderRequest);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$ActionEvent;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "copy", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$ActionEvent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ActionEvent extends AcquisitionEvent {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final AcquisitionActionVO action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionEvent(AcquisitionActionVO acquisitionActionVO) {
            super(null);
            Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
            this.action = acquisitionActionVO;
        }

        public final String toString() {
            int i = 2 % 2;
            AcquisitionActionVO acquisitionActionVO = this.action;
            StringBuilder sb = new StringBuilder("ActionEvent(action=");
            sb.append(acquisitionActionVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 95 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.action.hashCode();
            int i4 = ColorUtilsCompanion + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final AcquisitionActionVO getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AcquisitionActionVO acquisitionActionVO = this.action;
            int i4 = i2 + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionActionVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 13;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof ActionEvent) {
                return Intrinsics.areEqual(this.action, ((ActionEvent) other).action);
            }
            int i4 = FlutterError + 95;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }

        public final ActionEvent copy(AcquisitionActionVO action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            ActionEvent actionEvent = new ActionEvent(action);
            int i2 = ColorUtilsCompanion + 3;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return actionEvent;
        }

        public final AcquisitionActionVO component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            AcquisitionActionVO acquisitionActionVO = this.action;
            int i5 = i2 + 51;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionActionVO;
        }

        public static /* synthetic */ ActionEvent copy$default(ActionEvent actionEvent, AcquisitionActionVO acquisitionActionVO, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 43;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                acquisitionActionVO = actionEvent.action;
                int i6 = i4 + 89;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 4 % 3;
                }
            }
            return actionEvent.copy(acquisitionActionVO);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent;", "<init>", "()V", "ScreenView", "BeginCheckout", "Purchase", "Ecommerce", "SelectContent", "Error", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$BeginCheckout;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Ecommerce;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Error;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Purchase;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$SelectContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Analytics extends AcquisitionEvent {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "event", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$ScreenView;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getEvent"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ScreenView extends Analytics {
            private static int ColorUtils = 1;
            private static int FlutterError;
            private final AcquisitionAnalyticsEventVO event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenView(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
                super(null);
                Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
                this.event = acquisitionAnalyticsEventVO;
            }

            public final String toString() {
                int i = 2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                StringBuilder sb = new StringBuilder("ScreenView(event=");
                sb.append(acquisitionAnalyticsEventVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 91;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtils + 71;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    iHashCode = this.event.hashCode();
                    int i3 = 5 / 0;
                } else {
                    iHashCode = this.event.hashCode();
                }
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 22 / 0;
                }
                return iHashCode;
            }

            public final AcquisitionAnalyticsEventVO getEvent() {
                int i = 2 % 2;
                int i2 = FlutterError + 79;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i3 + 33;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionAnalyticsEventVO;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    int i2 = FlutterError + 31;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (other instanceof ScreenView) {
                    if (!Intrinsics.areEqual(this.event, ((ScreenView) other).event)) {
                        return false;
                    }
                    int i4 = FlutterError + 3;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return true;
                }
                int i6 = FlutterError + 41;
                int i7 = i6 % 128;
                ColorUtils = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 3;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 24 / 0;
                }
                return false;
            }

            public final ScreenView copy(AcquisitionAnalyticsEventVO event) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(event, "");
                ScreenView screenView = new ScreenView(event);
                int i2 = FlutterError + 23;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return screenView;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final AcquisitionAnalyticsEventVO component1() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i2 + 51;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return acquisitionAnalyticsEventVO;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public static /* synthetic */ ScreenView copy$default(ScreenView screenView, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 == 0 && (i & 1) != 0) {
                    int i5 = i4 + 77;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    acquisitionAnalyticsEventVO = screenView.event;
                }
                ScreenView screenViewCopy = screenView.copy(acquisitionAnalyticsEventVO);
                int i7 = FlutterError + 105;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return screenViewCopy;
            }
        }

        private Analytics() {
            super(null);
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$BeginCheckout;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class BeginCheckout extends Analytics {
            private static int FlutterError = 1;
            public static final BeginCheckout INSTANCE = new BeginCheckout();
            private static int IsEnabledMessage;

            private BeginCheckout() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 79;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 54 / 0;
                }
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Purchase;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "event", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Purchase;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getEvent"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Purchase extends Analytics {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;
            private final AcquisitionAnalyticsEventVO event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Purchase(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
                super(null);
                Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
                this.event = acquisitionAnalyticsEventVO;
            }

            public final String toString() {
                int i = 2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                StringBuilder sb = new StringBuilder("Purchase(event=");
                sb.append(acquisitionAnalyticsEventVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.event.hashCode();
                int i4 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return iHashCode;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final AcquisitionAnalyticsEventVO getEvent() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 5;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i3 + 115;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionAnalyticsEventVO;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (this == other) {
                    int i5 = i2 + 121;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(!(other instanceof Purchase))) {
                    return Intrinsics.areEqual(this.event, ((Purchase) other).event);
                }
                int i7 = i2 + 5;
                IsEnabledMessageCompanion = i7 % 128;
                return i7 % 2 != 0;
            }

            public final Purchase copy(AcquisitionAnalyticsEventVO event) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(event, "");
                Purchase purchase = new Purchase(event);
                int i2 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return purchase;
            }

            public final AcquisitionAnalyticsEventVO component1() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i2 + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionAnalyticsEventVO;
            }

            public static /* synthetic */ Purchase copy$default(Purchase purchase, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                if ((i & 1) != 0) {
                    int i6 = i4 + 35;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    acquisitionAnalyticsEventVO = purchase.event;
                    int i8 = i4 + 11;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                }
                return purchase.copy(acquisitionAnalyticsEventVO);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Ecommerce;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "event", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Ecommerce;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getEvent"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Ecommerce extends Analytics {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            private final AcquisitionAnalyticsEventVO event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ecommerce(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
                super(null);
                Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
                this.event = acquisitionAnalyticsEventVO;
            }

            public final String toString() {
                int i = 2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                StringBuilder sb = new StringBuilder("Ecommerce(event=");
                sb.append(acquisitionAnalyticsEventVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 107;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.event.hashCode();
                int i4 = ColorUtilsCompanion + 29;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final AcquisitionAnalyticsEventVO getEvent() {
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO;
                int i = 2 % 2;
                int i2 = FlutterError + 13;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                if (i2 % 2 == 0) {
                    acquisitionAnalyticsEventVO = this.event;
                    int i4 = 61 / 0;
                } else {
                    acquisitionAnalyticsEventVO = this.event;
                }
                int i5 = i3 + 123;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionAnalyticsEventVO;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    int i2 = FlutterError + 123;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(other instanceof Ecommerce)) {
                    int i4 = FlutterError + 85;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.event, ((Ecommerce) other).event)) {
                    return false;
                }
                int i6 = FlutterError + 85;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 86 / 0;
                }
                return true;
            }

            public final Ecommerce copy(AcquisitionAnalyticsEventVO event) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(event, "");
                Ecommerce ecommerce = new Ecommerce(event);
                int i2 = FlutterError + 35;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 85 / 0;
                }
                return ecommerce;
            }

            public final AcquisitionAnalyticsEventVO component1() {
                int i = 2 % 2;
                int i2 = FlutterError + 9;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i3 + 29;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 18 / 0;
                }
                return acquisitionAnalyticsEventVO;
            }

            public static /* synthetic */ Ecommerce copy$default(Ecommerce ecommerce, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0 && (i & 1) != 0) {
                    acquisitionAnalyticsEventVO = ecommerce.event;
                }
                Ecommerce ecommerceCopy = ecommerce.copy(acquisitionAnalyticsEventVO);
                int i4 = FlutterError + 7;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return ecommerceCopy;
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$SelectContent;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "event", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$SelectContent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getEvent"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class SelectContent extends Analytics {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private final AcquisitionAnalyticsEventVO event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectContent(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
                super(null);
                Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
                this.event = acquisitionAnalyticsEventVO;
            }

            public final String toString() {
                int i = 2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                StringBuilder sb = new StringBuilder("SelectContent(event=");
                sb.append(acquisitionAnalyticsEventVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 73;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 69;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.event.hashCode();
                int i4 = IsEnabledMessage + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 83 / 0;
                }
                return iHashCode;
            }

            public final AcquisitionAnalyticsEventVO getEvent() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i5 = i3 + 83;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return acquisitionAnalyticsEventVO;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this != other) {
                    return !((other instanceof SelectContent) ^ true) && Intrinsics.areEqual(this.event, ((SelectContent) other).event);
                }
                int i2 = IsEnabledMessage + 87;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }

            public final SelectContent copy(AcquisitionAnalyticsEventVO event) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(event, "");
                SelectContent selectContent = new SelectContent(event);
                int i2 = IsEnabledMessage + 43;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return selectContent;
            }

            public final AcquisitionAnalyticsEventVO component1() {
                int i = 2 % 2;
                int i2 = FlutterError + 63;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                if (i3 != 0) {
                    int i4 = 26 / 0;
                }
                return acquisitionAnalyticsEventVO;
            }

            public static /* synthetic */ SelectContent copy$default(SelectContent selectContent, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 79;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0 && (i & 1) != 0) {
                    acquisitionAnalyticsEventVO = selectContent.event;
                    int i5 = i3 + 31;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                }
                return selectContent.copy(acquisitionAnalyticsEventVO);
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Error;", "Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "event", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/base/model/events/AcquisitionEvent$Analytics$Error;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getEvent"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Error extends Analytics {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private final AcquisitionAnalyticsEventVO event;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
                super(null);
                Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
                this.event = acquisitionAnalyticsEventVO;
            }

            public final String toString() {
                int i = 2 % 2;
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                StringBuilder sb = new StringBuilder("Error(event=");
                sb.append(acquisitionAnalyticsEventVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.event.hashCode();
                int i4 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final AcquisitionAnalyticsEventVO getEvent() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 59;
                IsEnabledMessage = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    throw null;
                }
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.event;
                int i4 = i2 + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return acquisitionAnalyticsEventVO;
                }
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object other) {
                int i = 2 % 2;
                if (this == other) {
                    int i2 = ColorUtilsCompanion + 121;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.event, ((Error) other).event)) {
                    return true;
                }
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }

            public final Error copy(AcquisitionAnalyticsEventVO event) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(event, "");
                Error error = new Error(event);
                int i2 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return error;
            }

            public final AcquisitionAnalyticsEventVO component1() {
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 11;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    acquisitionAnalyticsEventVO = this.event;
                    int i4 = 70 / 0;
                } else {
                    acquisitionAnalyticsEventVO = this.event;
                }
                int i5 = i2 + 47;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return acquisitionAnalyticsEventVO;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public static /* synthetic */ Error copy$default(Error error, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0 && (i & 1) != 0) {
                    acquisitionAnalyticsEventVO = error.event;
                }
                Error errorCopy = error.copy(acquisitionAnalyticsEventVO);
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return errorCopy;
            }
        }

        public /* synthetic */ Analytics(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ AcquisitionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
