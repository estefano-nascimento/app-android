package br.com.xpinc.stock.services.survey.presentation.viewmodel;

import br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \n2\u00020\u0001:\u0004\u000b\f\r\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\u000e\u000f\u0010"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "", "", "p0", "<init>", "(I)V", "FlutterError", "I", "ColorUtils", "()I", "Companion", "Loading", "Success", "Error", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int FlutterError;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(0, null);
        }

        static {
            int i = ColorUtils + 87;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private ScreenState(int i) {
        this.FlutterError = i;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;", "()Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final QuestionScreen ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(QuestionScreen questionScreen) {
            super(1, null);
            Intrinsics.checkNotNullParameter(questionScreen, "");
            this.ColorUtils = questionScreen;
        }

        public final String toString() {
            int i = 2 % 2;
            QuestionScreen questionScreen = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(questionScreen);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final QuestionScreen FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            QuestionScreen questionScreen = this.ColorUtils;
            int i4 = i3 + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return questionScreen;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = i2 + 43;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((Success) p0).ColorUtils)) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends ScreenState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2) {
            super(2, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(IsEnabledMessage=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 31;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 101;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 77;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, ((Error) p0).IsEnabledMessage)) {
                int i4 = ColorUtilsCompanion + 109;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, r6.ColorUtilsCompanion))) {
                return true;
            }
            int i6 = ColorUtilsCompanion + 41;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ ScreenState(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    static {
        int i = ColorUtilsCompanion + 113;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 86 / 0;
        }
    }
}
