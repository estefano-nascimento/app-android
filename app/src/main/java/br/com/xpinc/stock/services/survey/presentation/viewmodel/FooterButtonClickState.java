package br.com.xpinc.stock.services.survey.presentation.viewmodel;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "", "<init>", "()V", "Loading", "GoToNextQuestion", "GoToFeedback", "Error", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$Error;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$GoToFeedback;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$GoToNextQuestion;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FooterButtonClickState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$Loading;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends FooterButtonClickState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 0 / 0;
            }
        }
    }

    private FooterButtonClickState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$GoToNextQuestion;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToNextQuestion extends FooterButtonClickState {
        private static int ColorUtilsCompanion = 0;
        public static final GoToNextQuestion INSTANCE = new GoToNextQuestion();
        private static int IsEnabledMessage = 1;

        private GoToNextQuestion() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 49;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 16 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$GoToFeedback;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToFeedback extends FooterButtonClickState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Feedback FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToFeedback(Feedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "");
            this.FlutterError = feedback;
        }

        public final String toString() {
            int i = 2 % 2;
            Feedback feedback = this.FlutterError;
            StringBuilder sb = new StringBuilder("GoToFeedback(FlutterError=");
            sb.append(feedback);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = FlutterError + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Feedback ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Feedback feedback = this.FlutterError;
            int i5 = i2 + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return feedback;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof GoToFeedback)) {
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((GoToFeedback) p0).FlutterError)) {
                return true;
            }
            int i2 = FlutterError + 23;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState$Error;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends FooterButtonClickState {
        private static int FlutterError = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 91;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ FooterButtonClickState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
