package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;", "", "<init>", "()V", "FeedbackSuccess", "FeedbackError", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction$FeedbackSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanPaymentResumeViewAction {
    private RotativeLoanPaymentResumeViewAction() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction$FeedbackSuccess;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "IsEnabledMessage", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackSuccess extends RotativeLoanPaymentResumeViewAction {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final RotativeLoanFeedbackVO FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackSuccess(RotativeLoanFeedbackVO rotativeLoanFeedbackVO) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
            this.FlutterError = rotativeLoanFeedbackVO;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = this.FlutterError;
            StringBuilder sb = new StringBuilder("FeedbackSuccess(FlutterError=");
            sb.append(rotativeLoanFeedbackVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            int i3 = ColorUtils + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final RotativeLoanFeedbackVO IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = this.FlutterError;
            int i5 = i3 + 79;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return rotativeLoanFeedbackVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 111;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof FeedbackSuccess)) {
                int i4 = IsEnabledMessageCompanion + 97;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.FlutterError, ((FeedbackSuccess) p0).FlutterError)) {
                return false;
            }
            int i6 = ColorUtils + 93;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackError extends RotativeLoanPaymentResumeViewAction {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final NetworkErrorType ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackError(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.ColorUtilsCompanion = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("FeedbackError(ColorUtilsCompanion=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 0;
            }
            return iHashCode;
        }

        public final NetworkErrorType IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            int i5 = i2 + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            Object obj = null;
            if (p0 instanceof FeedbackError) {
                if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, ((FeedbackError) p0).ColorUtilsCompanion))) {
                    return true;
                }
                int i2 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return false;
                }
                obj.hashCode();
                throw null;
            }
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 75;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    public /* synthetic */ RotativeLoanPaymentResumeViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
