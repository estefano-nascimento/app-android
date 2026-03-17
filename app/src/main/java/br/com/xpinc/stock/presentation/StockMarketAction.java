package br.com.xpinc.stock.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketAction;", "", "<init>", "()V", "NavigateDeeplink", "Lbr/com/xpinc/stock/presentation/StockMarketAction$NavigateDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockMarketAction {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketAction$NavigateDeeplink;", "Lbr/com/xpinc/stock/presentation/StockMarketAction;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateDeeplink extends StockMarketAction {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessageCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("NavigateDeeplink(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 17;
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
            int i2 = ColorUtils + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = ColorUtils + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 76 / 0;
            }
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                str = this.IsEnabledMessageCompanion;
                int i4 = 70 / 0;
            } else {
                str = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r5 instanceof br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4.IsEnabledMessageCompanion, ((br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink) r5).IsEnabledMessageCompanion) == true) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r5 = br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.FlutterError;
            r1 = r5 + 75;
            br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.ColorUtils = r1 % 128;
            r1 = r1 % 2;
            r5 = r5 + 71;
            br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.ColorUtils = r5 % 128;
            r5 = r5 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.FlutterError
                int r1 = r1 + 105
                int r2 = r1 % 128
                br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L16
                r1 = 77
                int r1 = r1 / r3
                if (r4 != r5) goto L19
                goto L18
            L16:
                if (r4 != r5) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r5 instanceof br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.stock.presentation.StockMarketAction$NavigateDeeplink r5 = (br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink) r5
                java.lang.String r1 = r4.IsEnabledMessageCompanion
                java.lang.String r5 = r5.IsEnabledMessageCompanion
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 == r2) goto L3b
                int r5 = br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.FlutterError
                int r1 = r5 + 75
                int r2 = r1 % 128
                br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.ColorUtils = r2
                int r1 = r1 % r0
                int r5 = r5 + 71
                int r1 = r5 % 128
                br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.ColorUtils = r1
                int r5 = r5 % r0
                return r3
            L3b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.presentation.StockMarketAction.NavigateDeeplink.equals(java.lang.Object):boolean");
        }
    }

    private StockMarketAction() {
    }

    public /* synthetic */ StockMarketAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
