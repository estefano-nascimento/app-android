package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanActivationLandingPageViewState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanActivationLandingPageViewState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 19;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private RotativeLoanActivationLandingPageViewState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "ColorUtils", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanActivationLandingPageViewState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final RotativeLoanActivationLandingPageModel IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageModel, "");
            this.IsEnabledMessageCompanion = rotativeLoanActivationLandingPageModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessageCompanion=");
            sb.append(rotativeLoanActivationLandingPageModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final RotativeLoanActivationLandingPageModel ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel = this.IsEnabledMessageCompanion;
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanActivationLandingPageModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Success) p0).IsEnabledMessageCompanion)) {
                int i2 = IsEnabledMessageCompanion + 63;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            int i3 = IsEnabledMessageCompanion + 97;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtils", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanActivationLandingPageViewState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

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
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final NetworkErrorType ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
            if (i3 != 0) {
                int i4 = 76 / 0;
            }
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i5 = i2 + 71;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Error) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i6 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    public /* synthetic */ RotativeLoanActivationLandingPageViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
