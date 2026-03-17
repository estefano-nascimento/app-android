package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction;", "", "<init>", "()V", "FeedbackLoading", "FeedbackSuccess", "FeedbackError", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackLoading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanActivationTermsViewAction {
    private RotativeLoanActivationTermsViewAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackLoading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FeedbackLoading extends RotativeLoanActivationTermsViewAction {
        private static int ColorUtilsCompanion = 0;
        public static final FeedbackLoading INSTANCE = new FeedbackLoading();
        private static int IsEnabledMessage = 1;

        private FeedbackLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 57;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackSuccess;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "IsEnabledMessage", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackSuccess extends RotativeLoanActivationTermsViewAction {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final RotativeLoanFeedbackVO IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackSuccess(RotativeLoanFeedbackVO rotativeLoanFeedbackVO) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
            this.IsEnabledMessageCompanion = rotativeLoanFeedbackVO;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("FeedbackSuccess(IsEnabledMessageCompanion=");
            sb.append(rotativeLoanFeedbackVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.IsEnabledMessageCompanion.hashCode();
                int i3 = 27 / 0;
            } else {
                iHashCode = this.IsEnabledMessageCompanion.hashCode();
            }
            int i4 = IsEnabledMessage + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanFeedbackVO IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = this.IsEnabledMessageCompanion;
            int i5 = i3 + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanFeedbackVO;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 123;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this != p0) {
                return (p0 instanceof FeedbackSuccess) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((FeedbackSuccess) p0).IsEnabledMessageCompanion);
            }
            int i5 = i2 + 61;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 109;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                return true;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackError extends RotativeLoanActivationTermsViewAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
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
            int i2 = IsEnabledMessage + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            if (i3 == 0) {
                return networkErrorType.hashCode();
            }
            networkErrorType.hashCode();
            throw null;
        }

        public final NetworkErrorType ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            int i5 = i2 + 49;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return networkErrorType;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 89;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 47 / 0;
                }
                return true;
            }
            if (!(p0 instanceof FeedbackError)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((FeedbackError) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i4 = IsEnabledMessage + 33;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    public /* synthetic */ RotativeLoanActivationTermsViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
