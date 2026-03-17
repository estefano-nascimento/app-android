package br.com.xpinc.stock.services.cancellation.presentation.viewmodel;

import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasons;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \n2\u00020\u0001:\u0004\u000b\f\r\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000e\u000f\u0010"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState;", "", "", "p0", "<init>", "(I)V", "IsEnabledMessageCompanion", "I", "()I", "IsEnabledMessage", "Companion", "Loading", "Success", "Error", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScreenState {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Loading;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends ScreenState {
        private static int FlutterError = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(0, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 5;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 12 / 0;
            }
        }
    }

    private ScreenState(int i) {
        this.IsEnabledMessage = i;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Success;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends ScreenState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final CancellationReasons IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(CancellationReasons cancellationReasons) {
            super(1, null);
            Intrinsics.checkNotNullParameter(cancellationReasons, "");
            this.IsEnabledMessage = cancellationReasons;
        }

        public final String toString() {
            int i = 2 % 2;
            CancellationReasons cancellationReasons = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(cancellationReasons);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.IsEnabledMessage.hashCode();
                int i3 = 48 / 0;
            } else {
                iHashCode = this.IsEnabledMessage.hashCode();
            }
            int i4 = ColorUtils + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 16 / 0;
            }
            return iHashCode;
        }

        public final CancellationReasons IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            CancellationReasons cancellationReasons = this.IsEnabledMessage;
            int i5 = i2 + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return cancellationReasons;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 65;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(p0 instanceof Success) || !Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage)) {
                return false;
            }
            int i6 = ColorUtils + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends ScreenState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2) {
            super(2, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.ColorUtils = str;
            this.ColorUtilsCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.ColorUtils.hashCode() >> 81) % this.ColorUtilsCompanion.hashCode() : (this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
            int i3 = ColorUtils + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 77;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 73 / 0;
            }
            return str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i3 + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 35;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i4 = ColorUtils + 47;
                IsEnabledMessageCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            Error error = (Error) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, error.ColorUtils) || !Intrinsics.areEqual(this.ColorUtilsCompanion, error.ColorUtilsCompanion)) {
                return false;
            }
            int i5 = ColorUtils + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int IsEnabledMessageCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 77;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.IsEnabledMessage;
            int i5 = 38 / 0;
        } else {
            i = this.IsEnabledMessage;
        }
        int i6 = i4 + 47;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public /* synthetic */ ScreenState(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    static {
        int i = ColorUtilsCompanion + 123;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 57 / 0;
        }
    }
}
