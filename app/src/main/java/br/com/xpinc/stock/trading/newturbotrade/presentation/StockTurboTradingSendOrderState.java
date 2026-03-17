package br.com.xpinc.stock.trading.newturbotrade.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Error;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Loading;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTurboTradingSendOrderState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Loading;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTurboTradingSendOrderState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 67;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 11 / 0;
            }
        }
    }

    private StockTurboTradingSendOrderState() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Error;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends StockTurboTradingSendOrderState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.FlutterError = str;
            this.ColorUtilsCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 != 0) {
                return (str.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
            }
            str.hashCode();
            return 0 - this.ColorUtilsCompanion.hashCode();
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 81 / 0;
            }
            return str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 25;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof Error)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.FlutterError, ((Error) p0).FlutterError)) {
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, r6.ColorUtilsCompanion))) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState$Success;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockTurboTradingSendOrderState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.ColorUtilsCompanion = str;
            this.FlutterError = str2;
            this.ColorUtils = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.FlutterError;
            String str3 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(", ColorUtils=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtils = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (((this.ColorUtilsCompanion.hashCode() % 56) * this.FlutterError.hashCode()) - 41) / this.ColorUtils.hashCode() : (((this.ColorUtilsCompanion.hashCode() * 31) + this.FlutterError.hashCode()) * 31) + this.ColorUtils.hashCode();
            int i3 = ColorUtils + 57;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i3 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 != 0) {
                int i4 = 28 / 0;
            }
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success) == false) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r6 = (br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion) != false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            r6 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.ColorUtils + 101;
            r1 = r6 % 128;
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.IsEnabledMessageCompanion = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
        
            if ((r6 % 2) != 0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            r1 = r1 + 95;
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.ColorUtils = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            if ((r1 % 2) == 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            r6 = 47 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) == true) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, r6.ColorUtils) != false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.ColorUtils
                int r1 = r1 + 7
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L16
                r1 = 73
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success
                if (r1 == 0) goto L5a
                br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState$Success r6 = (br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success) r6
                java.lang.String r1 = r5.ColorUtilsCompanion
                java.lang.String r4 = r6.ColorUtilsCompanion
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L43
                int r6 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.ColorUtils
                int r6 = r6 + 101
                int r1 = r6 % 128
                br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L35
                goto L36
            L35:
                r2 = r3
            L36:
                int r1 = r1 + 95
                int r6 = r1 % 128
                br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.ColorUtils = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L42
                r6 = 47
                int r6 = r6 / r3
            L42:
                return r2
            L43:
                java.lang.String r0 = r5.FlutterError
                java.lang.String r1 = r6.FlutterError
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == r2) goto L4e
                return r3
            L4e:
                java.lang.String r0 = r5.ColorUtils
                java.lang.String r6 = r6.ColorUtils
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L59
                return r3
            L59:
                return r2
            L5a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState.Success.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ StockTurboTradingSendOrderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
