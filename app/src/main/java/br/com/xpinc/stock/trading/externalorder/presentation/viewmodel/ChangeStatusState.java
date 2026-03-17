package br.com.xpinc.stock.trading.externalorder.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState;", "", "<init>", "()V", "Success", "Loading", "Error", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Error;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Loading;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChangeStatusState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Success;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ChangeStatusState {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        public Success(int i) {
            super(null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 73;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.FlutterError;
            if (i3 == 0) {
                int i5 = 67 / 0;
            }
            return i4;
        }

        public final int IsEnabledMessage() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 9;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0) {
                i = this.FlutterError;
                int i5 = 37 / 0;
            } else {
                i = this.FlutterError;
            }
            int i6 = i4 + 13;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 19 / 0;
            }
            return i;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            if (this.FlutterError != ((Success) p0).FlutterError) {
                int i4 = IsEnabledMessageCompanion + 43;
                int i5 = i4 % 128;
                FlutterError = i5;
                z = i4 % 2 == 0;
                int i6 = i5 + 27;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return z;
        }
    }

    private ChangeStatusState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Loading;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ChangeStatusState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 57;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState$Error;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends ChangeStatusState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtils;

        public Error(int i) {
            super(null);
            this.ColorUtils = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 13;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ColorUtils;
            int i6 = i2 + 67;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 73 / 0;
            }
            return i5;
        }

        public final int ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 7;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i4 + 41;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i8 = i4 + 59;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (this.ColorUtils != ((Error) p0).ColorUtils) {
                return false;
            }
            int i10 = i2 + 49;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return true;
        }
    }

    public /* synthetic */ ChangeStatusState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
