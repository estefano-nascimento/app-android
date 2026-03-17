package br.com.xpinc.stock.management.position.positiontab.presentation;

import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\u000e\u000f\u0010"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState;", "", "", "p0", "<init>", "(I)V", "ColorUtilsCompanion", "I", "IsEnabledMessage", "()I", "FlutterError", "Success", "Loading", "Error", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Error;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Loading;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockPositionFragmentViewFlipperState {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Success;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockPositionFragmentViewFlipperState {
        private static int FlutterError = 0;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessage = 1;

        private Success() {
            super(0, null);
        }

        static {
            int i = FlutterError + 77;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private StockPositionFragmentViewFlipperState(int i) {
        this.FlutterError = i;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Loading;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockPositionFragmentViewFlipperState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(1, null);
        }

        static {
            int i = ColorUtilsCompanion + 39;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState$Error;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState;", "", "p0", "p1", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "p2", "Lkotlin/Function0;", "", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;Lkotlin/jvm/functions/Function0;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "()Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends StockPositionFragmentViewFlipperState {
        private static int ColorUtilsCompanion = 0;
        private static int Messages_gKt = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaXpFeedbackMessageView.State IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;
        private final Function0<Unit> IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2, SomaXpFeedbackMessageView.State state, Function0<Unit> function0) {
            super(2, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(state, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.ColorUtilsCompanion = str;
            this.ColorUtils = str2;
            this.IsEnabledMessageCompanion = state;
            this.IsEnabledMessage = function0;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.ColorUtils;
            SomaXpFeedbackMessageView.State state = this.IsEnabledMessageCompanion;
            Function0<Unit> function0 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Error(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(state);
            sb.append(", IsEnabledMessage=");
            sb.append(function0);
            sb.append(")");
            String string = sb.toString();
            int i2 = Messages_gKt + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.ColorUtilsCompanion.hashCode() * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
            int i4 = Messages_gKt + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 80 / 0;
            }
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final SomaXpFeedbackMessageView.State FlutterError() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 75;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.IsEnabledMessageCompanion;
            }
            throw null;
        }

        public final Function0<Unit> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 1;
            Messages_gKt = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            Function0<Unit> function0 = this.IsEnabledMessage;
            int i4 = i2 + 25;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return function0;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i2 = ColorUtilsCompanion + 5;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Error error = (Error) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, error.ColorUtilsCompanion) || !Intrinsics.areEqual(this.ColorUtils, error.ColorUtils) || this.IsEnabledMessageCompanion != error.IsEnabledMessageCompanion) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, error.IsEnabledMessage)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 113;
            int i5 = i4 % 128;
            Messages_gKt = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 111;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.FlutterError;
        int i6 = i3 + 65;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ StockPositionFragmentViewFlipperState(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
