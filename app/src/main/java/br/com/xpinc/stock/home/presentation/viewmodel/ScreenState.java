package br.com.xpinc.stock.home.presentation.viewmodel;

import br.com.xpinc.stock.home.data.model.Home;
import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "", "<init>", "()V", "Loading", "Success", "ShowTutorial", "SuccessSimpleBanner", "ErrorSimpleBanner", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$ErrorSimpleBanner;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$ShowTutorial;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$SuccessSimpleBanner;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 51;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private ScreenState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/data/model/Home;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/data/model/Home;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/data/model/Home;", "()Lbr/com/xpinc/stock/home/data/model/Home;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Home FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Home home) {
            super(null);
            Intrinsics.checkNotNullParameter(home, "");
            this.FlutterError = home;
        }

        public final String toString() {
            int i = 2 % 2;
            Home home = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(home);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            int i3 = ColorUtils + 7;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final Home IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Home home = this.FlutterError;
            int i5 = i2 + 121;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return home;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 55;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = ColorUtils + 3;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError)) {
                int i6 = ColorUtils + 43;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            int i8 = ColorUtilsCompanion + 51;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$ShowTutorial;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "IsEnabledMessageCompanion", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTutorial extends ScreenState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean IsEnabledMessageCompanion;

        public ShowTutorial(boolean z) {
            super(null);
            this.IsEnabledMessageCompanion = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ShowTutorial(IsEnabledMessageCompanion=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 67;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
            if (i3 != 0) {
                int i4 = 20 / 0;
            }
            return iM;
        }

        public final boolean IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.IsEnabledMessageCompanion;
            int i5 = i2 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 15 / 0;
            }
            return z;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 5;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (p0 instanceof ShowTutorial) {
                return this.IsEnabledMessageCompanion == ((ShowTutorial) p0).IsEnabledMessageCompanion;
            }
            int i7 = i2 + 13;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 101;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$SuccessSimpleBanner;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "()Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuccessSimpleBanner extends ScreenState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SimpleBanner IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessSimpleBanner(SimpleBanner simpleBanner) {
            super(null);
            Intrinsics.checkNotNullParameter(simpleBanner, "");
            this.IsEnabledMessageCompanion = simpleBanner;
        }

        public final String toString() {
            int i = 2 % 2;
            SimpleBanner simpleBanner = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("SuccessSimpleBanner(IsEnabledMessageCompanion=");
            sb.append(simpleBanner);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 70 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 61;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final SimpleBanner IsEnabledMessage() {
            SimpleBanner simpleBanner;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                simpleBanner = this.IsEnabledMessageCompanion;
                int i4 = 55 / 0;
            } else {
                simpleBanner = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return simpleBanner;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 111;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof SuccessSimpleBanner)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((SuccessSimpleBanner) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 63 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState$ErrorSimpleBanner;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorSimpleBanner extends ScreenState {
        private static int FlutterError = 1;
        public static final ErrorSimpleBanner INSTANCE = new ErrorSimpleBanner();
        private static int IsEnabledMessage;

        private ErrorSimpleBanner() {
            super(null);
        }

        static {
            int i = FlutterError + 13;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
