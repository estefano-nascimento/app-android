package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanActivationTermsViewState {
    private RotativeLoanActivationTermsViewState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanActivationTermsViewState {
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanActivationTermsViewState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final RotativeLoanActivationTermsModel IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsModel, "");
            this.IsEnabledMessage = rotativeLoanActivationTermsModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(rotativeLoanActivationTermsModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel = this.IsEnabledMessage;
            if (i3 == 0) {
                return rotativeLoanActivationTermsModel.hashCode();
            }
            rotativeLoanActivationTermsModel.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final RotativeLoanActivationTermsModel IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel = this.IsEnabledMessage;
            int i5 = i3 + 9;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanActivationTermsModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 75;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof Success) {
                return Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage);
            }
            int i4 = ColorUtils + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanActivationTermsViewState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final NetworkErrorType IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.IsEnabledMessageCompanion = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Error(IsEnabledMessageCompanion=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = ColorUtils + 85;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NetworkErrorType FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 73;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            NetworkErrorType networkErrorType = this.IsEnabledMessageCompanion;
            int i4 = i2 + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i4 = i3 + 79;
                ColorUtils = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Error) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i5 = ColorUtils + 89;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    public /* synthetic */ RotativeLoanActivationTermsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
