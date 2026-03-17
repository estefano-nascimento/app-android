package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonErrorModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "", "<init>", "()V", "Loading", "Success", "DeactivationError", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$DeactivationError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanDeactivationReasonViewState {
    private RotativeLoanDeactivationReasonViewState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanDeactivationReasonViewState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 11;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanDeactivationReasonViewState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final RotativeLoanDeactivationReasonModel IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonModel, "");
            this.IsEnabledMessage = rotativeLoanDeactivationReasonModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(rotativeLoanDeactivationReasonModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanDeactivationReasonModel IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel = this.IsEnabledMessage;
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanDeactivationReasonModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 87;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i4 + 57;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            if (p0 instanceof Success) {
                return Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage);
            }
            int i7 = i2 + 117;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$DeactivationError;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "ColorUtils", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DeactivationError extends RotativeLoanDeactivationReasonViewState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RotativeLoanDeactivationReasonErrorModel ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeactivationError(RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonErrorModel, "");
            this.ColorUtilsCompanion = rotativeLoanDeactivationReasonErrorModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("DeactivationError(ColorUtilsCompanion=");
            sb.append(rotativeLoanDeactivationReasonErrorModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanDeactivationReasonErrorModel ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = this.ColorUtilsCompanion;
            int i5 = i3 + 7;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 52 / 0;
            }
            return rotativeLoanDeactivationReasonErrorModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 75;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(!(p0 instanceof DeactivationError))) {
                return !(Intrinsics.areEqual(this.ColorUtilsCompanion, ((DeactivationError) p0).ColorUtilsCompanion) ^ true);
            }
            int i7 = i2 + 121;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtils", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanDeactivationReasonViewState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final NetworkErrorType FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.FlutterError = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.FlutterError;
            StringBuilder sb = new StringBuilder("Error(FlutterError=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            NetworkErrorType networkErrorType = this.FlutterError;
            if (i3 == 0) {
                return networkErrorType.hashCode();
            }
            networkErrorType.hashCode();
            throw null;
        }

        public final NetworkErrorType ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            NetworkErrorType networkErrorType = this.FlutterError;
            int i5 = i2 + 83;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 51 / 0;
            }
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 83;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 82 / 0;
                }
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i7 = i2 + 79;
                ColorUtils = i7 % 128;
                return i7 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((Error) p0).FlutterError)) {
                return true;
            }
            int i8 = ColorUtilsCompanion + 109;
            ColorUtils = i8 % 128;
            return i8 % 2 != 0;
        }
    }

    public /* synthetic */ RotativeLoanDeactivationReasonViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
