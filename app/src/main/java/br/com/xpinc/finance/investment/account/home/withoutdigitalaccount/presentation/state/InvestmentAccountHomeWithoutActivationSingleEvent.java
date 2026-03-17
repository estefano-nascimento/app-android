package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "", "NavigateToWithdrawListEvent", "NavigateToFeedbackByUserEvent", "ToastEvent", "ShowActivationBottomSheetEvent", "NavigateEvent", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateToFeedbackByUserEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateToWithdrawListEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$ShowActivationBottomSheetEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$ToastEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentAccountHomeWithoutActivationSingleEvent {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateToWithdrawListEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToWithdrawListEvent implements InvestmentAccountHomeWithoutActivationSingleEvent {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final FutureWithdrawalVO ColorUtils;

        public NavigateToWithdrawListEvent(FutureWithdrawalVO futureWithdrawalVO) {
            this.ColorUtils = futureWithdrawalVO;
        }

        public final String toString() {
            int i = 2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.ColorUtils;
            StringBuilder sb = new StringBuilder("NavigateToWithdrawListEvent(ColorUtils=");
            sb.append(futureWithdrawalVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            FutureWithdrawalVO futureWithdrawalVO = this.ColorUtils;
            if (futureWithdrawalVO == null) {
                return 0;
            }
            int iHashCode = futureWithdrawalVO.hashCode();
            int i3 = IsEnabledMessageCompanion + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final FutureWithdrawalVO IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            FutureWithdrawalVO futureWithdrawalVO = this.ColorUtils;
            int i5 = i3 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return futureWithdrawalVO;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 89;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof NavigateToWithdrawListEvent)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((NavigateToWithdrawListEvent) p0).ColorUtils)) {
                int i4 = FlutterError + 51;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            int i6 = FlutterError + 111;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateToFeedbackByUserEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NavigateToFeedbackByUserEvent implements InvestmentAccountHomeWithoutActivationSingleEvent {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final NavigateToFeedbackByUserEvent INSTANCE = new NavigateToFeedbackByUserEvent();

        private NavigateToFeedbackByUserEvent() {
        }

        static {
            int i = FlutterError + 11;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 16 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$ToastEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "", "p0", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p1", "<init>", "(ILcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "ColorUtils", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToastEvent implements InvestmentAccountHomeWithoutActivationSingleEvent {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaAlert.Mode.Type IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        public ToastEvent(int i, SomaAlert.Mode.Type type) {
            Intrinsics.checkNotNullParameter(type, "");
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = type;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtilsCompanion;
            SomaAlert.Mode.Type type = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ToastEvent(ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(type);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.ColorUtilsCompanion;
            return i3 != 0 ? (i4 + 14) >>> this.IsEnabledMessageCompanion.hashCode() : (i4 * 31) + this.IsEnabledMessageCompanion.hashCode();
        }

        public final SomaAlert.Mode.Type ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SomaAlert.Mode.Type type = this.IsEnabledMessageCompanion;
            int i5 = i2 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return type;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.ColorUtilsCompanion;
            int i5 = i3 + 9;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ToastEvent)) {
                return false;
            }
            ToastEvent toastEvent = (ToastEvent) p0;
            if (this.ColorUtilsCompanion != toastEvent.ColorUtilsCompanion) {
                int i4 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.IsEnabledMessageCompanion != toastEvent.IsEnabledMessageCompanion) {
                int i6 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$ShowActivationBottomSheetEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtils", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowActivationBottomSheetEvent implements InvestmentAccountHomeWithoutActivationSingleEvent {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final boolean IsEnabledMessage;

        public ShowActivationBottomSheetEvent(boolean z) {
            this.IsEnabledMessage = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("ShowActivationBottomSheetEvent(IsEnabledMessage=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 63;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            boolean z = this.IsEnabledMessage;
            int i4 = i2 + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            int i4 = FlutterError + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0013, code lost:
        
            if (r5 == r6) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0016, code lost:
        
            if (r5 == r6) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0018, code lost:
        
            r1 = r1 + 95;
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent.IsEnabledMessageCompanion = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x001f, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent) != false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x002b, code lost:
        
            if (r5.IsEnabledMessage == ((br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent) r6).IsEnabledMessage) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x002d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x002e, code lost:
        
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
                int r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent.FlutterError
                int r2 = r1 + 17
                int r3 = r2 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent.IsEnabledMessageCompanion = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 20
                int r2 = r2 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r1 = r1 + 95
                int r6 = r1 % 128
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent.IsEnabledMessageCompanion = r6
                int r1 = r1 % r0
                return r3
            L20:
                boolean r0 = r6 instanceof br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent
                if (r0 != 0) goto L25
                return r4
            L25:
                br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent$ShowActivationBottomSheetEvent r6 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent) r6
                boolean r0 = r5.IsEnabledMessage
                boolean r6 = r6.IsEnabledMessage
                if (r0 == r6) goto L2e
                return r4
            L2e:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent$NavigateEvent;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "", "p0", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateEvent implements InvestmentAccountHomeWithoutActivationSingleEvent {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtils;
        private final NavDirection IsEnabledMessage;

        public NavigateEvent(String str, NavDirection navDirection) {
            this.ColorUtils = str;
            this.IsEnabledMessage = navDirection;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ NavigateEvent(String str, NavDirection navDirection, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtils + 103;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                str = null;
            }
            if ((i & 2) != 0) {
                int i4 = ColorUtils + 93;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 85 / 0;
                }
                int i6 = 2 % 2;
                navDirection = null;
            }
            this(str, navDirection);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            NavDirection navDirection = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("NavigateEvent(ColorUtils=");
            sb.append(str);
            sb.append(", IsEnabledMessage=");
            sb.append(navDirection);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 20 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 39;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int iHashCode2 = 0;
            if (str == null) {
                int i5 = i2 + 73;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i7 = IsEnabledMessageCompanion + 23;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            NavDirection navDirection = this.IsEnabledMessage;
            if (navDirection != null) {
                int i9 = IsEnabledMessageCompanion + 89;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                iHashCode2 = navDirection.hashCode();
                int i11 = IsEnabledMessageCompanion + 91;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
            }
            return (iHashCode * 31) + iHashCode2;
        }

        public final NavDirection ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            NavDirection navDirection = this.IsEnabledMessage;
            int i5 = i2 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return navDirection;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 66 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof NavigateEvent)) {
                int i5 = i3 + 101;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((NavigateEvent) p0).ColorUtils)) {
                int i7 = ColorUtils + 43;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 36 / 0;
                }
                return false;
            }
            if (!(!Intrinsics.areEqual(this.IsEnabledMessage, r6.IsEnabledMessage))) {
                return true;
            }
            int i9 = IsEnabledMessageCompanion + 101;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        public NavigateEvent() {
            this(null, null, 3, null);
        }
    }
}
