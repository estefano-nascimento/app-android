package br.com.xpinc.credit.rotativeloan.presentation.home;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RotativeLoanHomeViewState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Loading;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RotativeLoanHomeViewState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 117;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private RotativeLoanHomeViewState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Success;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RotativeLoanHomeViewState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final RotativeLoanHomeModel IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RotativeLoanHomeModel rotativeLoanHomeModel) {
            super(null);
            Intrinsics.checkNotNullParameter(rotativeLoanHomeModel, "");
            this.IsEnabledMessage = rotativeLoanHomeModel;
        }

        public final String toString() {
            int i = 2 % 2;
            RotativeLoanHomeModel rotativeLoanHomeModel = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(rotativeLoanHomeModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            if (i3 == 0) {
                int i4 = 71 / 0;
            }
            return iHashCode;
        }

        public final RotativeLoanHomeModel IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 97;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            RotativeLoanHomeModel rotativeLoanHomeModel = this.IsEnabledMessage;
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 24 / 0;
            }
            return rotativeLoanHomeModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage)) {
                int i7 = ColorUtilsCompanion + 63;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return true;
            }
            int i9 = ColorUtilsCompanion + 63;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState$Error;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RotativeLoanHomeViewState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final NetworkErrorType IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(NetworkErrorType networkErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            this.IsEnabledMessage = networkErrorType;
        }

        public final String toString() {
            int i = 2 % 2;
            NetworkErrorType networkErrorType = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Error(IsEnabledMessage=");
            sb.append(networkErrorType);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessage.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = ColorUtilsCompanion + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final NetworkErrorType FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 113;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            NetworkErrorType networkErrorType = this.IsEnabledMessage;
            int i4 = i2 + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return networkErrorType;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i4 = i3 + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Error) p0).IsEnabledMessage)) {
                return true;
            }
            int i6 = FlutterError + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    public /* synthetic */ RotativeLoanHomeViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
