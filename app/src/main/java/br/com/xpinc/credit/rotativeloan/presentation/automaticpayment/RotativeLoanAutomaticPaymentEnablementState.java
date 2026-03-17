package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanAutomaticPaymentEnablementState {
    private RotativeLoanAutomaticPaymentEnablementState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanAutomaticPaymentEnablementState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 51;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanAutomaticPaymentEnablementState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final RotativeLoanAutomaticPaymentEnablementModel IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentEnablementModel, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = rotativeLoanAutomaticPaymentEnablementModel;
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel = this.IsEnabledMessage;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(rotativeLoanAutomaticPaymentEnablementModel);
            sb.append(", FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 32 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.FlutterError.hashCode();
            int i4 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 47;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 68 / 0;
            }
            return str;
        }

        public final RotativeLoanAutomaticPaymentEnablementModel ColorUtilsCompanion() {
            RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                rotativeLoanAutomaticPaymentEnablementModel = this.IsEnabledMessage;
                int i4 = 0 / 0;
            } else {
                rotativeLoanAutomaticPaymentEnablementModel = this.IsEnabledMessage;
            }
            int i5 = i3 + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanAutomaticPaymentEnablementModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 39;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i7 = i3 + 15;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            Success success = (Success) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessage, success.IsEnabledMessage)) {
                return !(Intrinsics.areEqual(this.FlutterError, success.FlutterError) ^ true);
            }
            int i9 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends RotativeLoanAutomaticPaymentEnablementState {
        private static int ColorUtilsCompanion = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 61;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ RotativeLoanAutomaticPaymentEnablementState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
