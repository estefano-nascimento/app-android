package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "", "<init>", "()V", "FeedbackLoading", "FeedbackSuccess", "FeedbackError", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackLoading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanDeactivationReasonViewAction {
    private RotativeLoanDeactivationReasonViewAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackLoading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FeedbackLoading extends RotativeLoanDeactivationReasonViewAction {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final FeedbackLoading INSTANCE = new FeedbackLoading();

        private FeedbackLoading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 85;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackSuccess;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackSuccess extends RotativeLoanDeactivationReasonViewAction {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final RotativeLoanFeedbackVO ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackSuccess(RotativeLoanFeedbackVO rotativeLoanFeedbackVO) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
            this.ColorUtils = rotativeLoanFeedbackVO;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = this.ColorUtils;
            StringBuilder sb = new StringBuilder("FeedbackSuccess(ColorUtils=");
            sb.append(rotativeLoanFeedbackVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanFeedbackVO IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtils;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof FeedbackSuccess)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((FeedbackSuccess) p0).ColorUtils)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction$FeedbackError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeedbackError extends RotativeLoanDeactivationReasonViewAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final NetworkErrorType IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackError(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.IsEnabledMessage = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("FeedbackError(IsEnabledMessage=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = FlutterError + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NetworkErrorType IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            NetworkErrorType networkErrorType = this.IsEnabledMessage;
            int i5 = i2 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 21;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(p0 instanceof FeedbackError)) {
                int i6 = i2 + 97;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((FeedbackError) p0).IsEnabledMessage)) {
                return true;
            }
            int i8 = ColorUtilsCompanion + 13;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    public /* synthetic */ RotativeLoanDeactivationReasonViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
