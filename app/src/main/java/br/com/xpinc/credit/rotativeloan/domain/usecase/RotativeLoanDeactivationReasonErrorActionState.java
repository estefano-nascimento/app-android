package br.com.xpinc.credit.rotativeloan.domain.usecase;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonErrorModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;", "", "<init>", "()V", "OpenContractsError", "Error", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState$Error;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState$OpenContractsError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanDeactivationReasonErrorActionState {
    private RotativeLoanDeactivationReasonErrorActionState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState$OpenContractsError;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenContractsError extends RotativeLoanDeactivationReasonErrorActionState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RotativeLoanDeactivationReasonErrorModel FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenContractsError(RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonErrorModel, "");
            this.FlutterError = rotativeLoanDeactivationReasonErrorModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = this.FlutterError;
            StringBuilder sb = new StringBuilder("OpenContractsError(FlutterError=");
            sb.append(rotativeLoanDeactivationReasonErrorModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.FlutterError.hashCode();
                int i3 = 58 / 0;
            } else {
                iHashCode = this.FlutterError.hashCode();
            }
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final RotativeLoanDeactivationReasonErrorModel IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = this.FlutterError;
            if (i3 == 0) {
                int i4 = 87 / 0;
            }
            return rotativeLoanDeactivationReasonErrorModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this != p0) {
                return (p0 instanceof OpenContractsError) && Intrinsics.areEqual(this.FlutterError, ((OpenContractsError) p0).FlutterError);
            }
            int i5 = i3 + 119;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState$Error;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "IsEnabledMessage", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanDeactivationReasonErrorActionState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final NetworkErrorType ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.ColorUtilsCompanion = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(ColorUtilsCompanion=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = IsEnabledMessage + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final NetworkErrorType IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 63;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            int i4 = i2 + 43;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i2 = IsEnabledMessage + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Error) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i4 = IsEnabledMessage + 25;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 45;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    public /* synthetic */ RotativeLoanDeactivationReasonErrorActionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
