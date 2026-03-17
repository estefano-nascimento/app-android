package br.com.xpinc.stock.analysis.watchlist.add.presentation;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolButtonState;", "", "<init>", "()V", "Loading", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolButtonState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AddSymbolButtonState {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolButtonState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolButtonState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends AddSymbolButtonState {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean ColorUtilsCompanion;

        public Loading(boolean z) {
            super(null);
            this.ColorUtilsCompanion = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Loading(ColorUtilsCompanion=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final boolean ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 9 / 0;
            }
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            if ((r7 instanceof br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading) != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
        
            r1 = r1 + 1;
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessageCompanion = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        
            if (r6.ColorUtilsCompanion == ((br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading) r7).ColorUtilsCompanion) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            r3 = r3 + 101;
            br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessage = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessage
                int r2 = r1 + 83
                int r3 = r2 % 128
                br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessageCompanion = r3
                int r2 = r2 % r0
                r4 = 1
                r5 = 0
                if (r2 != 0) goto L15
                r2 = 2
                int r2 = r2 / r5
                if (r6 != r7) goto L1f
                goto L17
            L15:
                if (r6 != r7) goto L1f
            L17:
                int r3 = r3 + 101
                int r7 = r3 % 128
                br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessage = r7
                int r3 = r3 % r0
                return r4
            L1f:
                boolean r2 = r7 instanceof br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading
                if (r2 != 0) goto L2a
                int r1 = r1 + r4
                int r7 = r1 % 128
                br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.IsEnabledMessageCompanion = r7
                int r1 = r1 % r0
                return r5
            L2a:
                br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState$Loading r7 = (br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading) r7
                boolean r0 = r6.ColorUtilsCompanion
                boolean r7 = r7.ColorUtilsCompanion
                if (r0 == r7) goto L33
                return r5
            L33:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState.Loading.equals(java.lang.Object):boolean");
        }
    }

    private AddSymbolButtonState() {
    }

    public /* synthetic */ AddSymbolButtonState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
