package br.com.xpinc.stock.services.feedback.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction;", "", "<init>", "()V", "NavigateLink", "Close", "ShowErrorSnackAlert", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$Close;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$NavigateLink;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$ShowErrorSnackAlert;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FeedbackAction {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$NavigateLink;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateLink extends FeedbackAction {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateLink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("NavigateLink(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 83;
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
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 != 0) {
                return str.hashCode();
            }
            str.hashCode();
            throw null;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 111;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof NavigateLink)) {
                int i4 = FlutterError + 121;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.FlutterError, ((NavigateLink) p0).FlutterError))) {
                return true;
            }
            int i6 = FlutterError;
            int i7 = i6 + 59;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 105;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 70 / 0;
            }
            return false;
        }
    }

    private FeedbackAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$Close;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Close extends FeedbackAction {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Close INSTANCE = new Close();

        private Close() {
            super(null);
        }

        static {
            int i = ColorUtils + 57;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction$ShowErrorSnackAlert;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowErrorSnackAlert extends FeedbackAction {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final ShowErrorSnackAlert INSTANCE = new ShowErrorSnackAlert();

        private ShowErrorSnackAlert() {
            super(null);
        }

        static {
            int i = FlutterError + 67;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ FeedbackAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
