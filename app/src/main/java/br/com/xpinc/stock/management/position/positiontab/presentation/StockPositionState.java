package br.com.xpinc.stock.management.position.positiontab.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "", "<init>", "()V", "ShowHelp", "FilterOptionView", "ShowOrderTable", "RedirectToLogin", "Connecting", "Connected", "ConnectionError", "Disconnect", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Connected;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Connecting;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ConnectionError;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Disconnect;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$FilterOptionView;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$RedirectToLogin;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ShowHelp;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ShowOrderTable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockPositionState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ShowHelp;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowHelp extends StockPositionState {
        private static int ColorUtilsCompanion = 0;
        public static final ShowHelp INSTANCE = new ShowHelp();
        private static int IsEnabledMessage = 1;

        private ShowHelp() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 45;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private StockPositionState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$FilterOptionView;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FilterOptionView extends StockPositionState {
        private static int ColorUtils = 0;
        public static final FilterOptionView INSTANCE = new FilterOptionView();
        private static int IsEnabledMessageCompanion = 1;

        private FilterOptionView() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 27;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ShowOrderTable;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowOrderTable extends StockPositionState {
        private static int FlutterError = 1;
        public static final ShowOrderTable INSTANCE = new ShowOrderTable();
        private static int IsEnabledMessageCompanion;

        private ShowOrderTable() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 99;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$RedirectToLogin;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RedirectToLogin extends StockPositionState {
        private static int FlutterError = 0;
        public static final RedirectToLogin INSTANCE = new RedirectToLogin();
        private static int IsEnabledMessage = 1;

        private RedirectToLogin() {
            super(null);
        }

        static {
            int i = FlutterError + 73;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 68 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Connecting;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Connecting extends StockPositionState {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connecting(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Connecting(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 107;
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
            int i2 = IsEnabledMessageCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = FlutterError + 121;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 6 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Connecting)) {
                int i2 = FlutterError + 95;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((Connecting) p0).ColorUtils)) {
                return false;
            }
            int i3 = FlutterError + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Connected;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Connected extends StockPositionState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Connected(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = FlutterError + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 3;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 99;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 93 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Connected)) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Connected) p0).IsEnabledMessage)) {
                int i4 = IsEnabledMessageCompanion + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 13;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$ConnectionError;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConnectionError extends StockPositionState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionError(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 107;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState$Disconnect;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnect extends StockPositionState {
        private static int ColorUtilsCompanion = 0;
        public static final Disconnect INSTANCE = new Disconnect();
        private static int IsEnabledMessage = 1;

        private Disconnect() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 97;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StockPositionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
