package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanAutomaticPaymentViewState {
    private RotativeLoanAutomaticPaymentViewState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanAutomaticPaymentViewState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 79;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanAutomaticPaymentViewState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RotativeLoanAutomaticPaymentModel ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentModel, "");
            this.ColorUtilsCompanion = rotativeLoanAutomaticPaymentModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(rotativeLoanAutomaticPaymentModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 11;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtils + 41;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanAutomaticPaymentModel ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 125;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = this.ColorUtilsCompanion;
            int i4 = i2 + 1;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return rotativeLoanAutomaticPaymentModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 53;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 11;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            if (p0 instanceof Success) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((Success) p0).ColorUtilsCompanion);
            }
            int i5 = i2 + 33;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanAutomaticPaymentViewState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final NetworkErrorType ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.ColorUtils = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtils.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = ColorUtilsCompanion + 121;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final NetworkErrorType FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if ((!(r5 instanceof br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error)) == true) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4.ColorUtils, ((br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error) r5).ColorUtils) != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        
            r5 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.FlutterError + 123;
            br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.ColorUtilsCompanion = r5 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        
            if ((r5 % 2) != 0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        
            r5 = null;
            r5.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.ColorUtilsCompanion
                int r1 = r1 + 7
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.FlutterError = r2
                int r1 = r1 % r0
                r2 = 0
                r3 = 1
                if (r1 != 0) goto L16
                r1 = 72
                int r1 = r1 / r2
                if (r4 != r5) goto L19
                goto L18
            L16:
                if (r4 != r5) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r5 instanceof br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error
                r1 = r1 ^ r3
                if (r1 == r3) goto L3c
                br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState$Error r5 = (br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error) r5
                br.com.xpinc.credit.network.model.NetworkErrorType r1 = r4.ColorUtils
                br.com.xpinc.credit.network.model.NetworkErrorType r5 = r5.ColorUtils
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L2b
                return r2
            L2b:
                int r5 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.FlutterError
                int r5 = r5 + 123
                int r1 = r5 % 128
                br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.ColorUtilsCompanion = r1
                int r5 = r5 % r0
                if (r5 != 0) goto L37
                return r3
            L37:
                r5 = 0
                r5.hashCode()
                throw r5
            L3c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState.Error.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ RotativeLoanAutomaticPaymentViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
