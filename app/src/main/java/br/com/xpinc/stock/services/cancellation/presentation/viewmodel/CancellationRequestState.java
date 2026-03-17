package br.com.xpinc.stock.services.cancellation.presentation.viewmodel;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Error;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Loading;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CancellationRequestState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Loading;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends CancellationRequestState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 99;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private CancellationRequestState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Success;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends CancellationRequestState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Feedback FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Feedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "");
            this.FlutterError = feedback;
        }

        public final String toString() {
            int i = 2 % 2;
            Feedback feedback = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(feedback);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Feedback feedback = this.FlutterError;
            if (i3 != 0) {
                return feedback.hashCode();
            }
            feedback.hashCode();
            throw null;
        }

        public final Feedback IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Feedback feedback = this.FlutterError;
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 85 / 0;
            }
            return feedback;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 1;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 != 0;
            }
            if (p0 instanceof Success) {
                if (Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError)) {
                    return true;
                }
                int i6 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = i2 + 11;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState$Error;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends CancellationRequestState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtils + 35;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ CancellationRequestState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
