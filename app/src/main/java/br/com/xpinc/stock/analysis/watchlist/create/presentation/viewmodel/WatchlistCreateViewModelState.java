package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "", "<init>", "()V", "CreateName", "ChooseSymbols", "Error", "Success", "SymbolsListLimitReached", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$ChooseSymbols;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$CreateName;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$Error;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$Success;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$SymbolsListLimitReached;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistCreateViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$CreateName;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreateName extends WatchlistCreateViewModelState {
        private static int ColorUtils = 1;
        public static final CreateName INSTANCE = new CreateName();
        private static int IsEnabledMessageCompanion;

        private CreateName() {
            super(null);
        }

        static {
            int i = ColorUtils + 7;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private WatchlistCreateViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$ChooseSymbols;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseSymbols extends WatchlistCreateViewModelState {
        private static int FlutterError = 1;
        public static final ChooseSymbols INSTANCE = new ChooseSymbols();
        private static int IsEnabledMessage;

        private ChooseSymbols() {
            super(null);
        }

        static {
            int i = FlutterError + 121;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$Error;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends WatchlistCreateViewModelState {
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$Success;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "()Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends WatchlistCreateViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Watchlist FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Watchlist watchlist) {
            super(null);
            Intrinsics.checkNotNullParameter(watchlist, "");
            this.FlutterError = watchlist;
        }

        public final String toString() {
            int i = 2 % 2;
            Watchlist watchlist = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(watchlist);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 24 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Watchlist ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Watchlist watchlist = this.FlutterError;
            int i4 = i3 + 123;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 31 / 0;
            }
            return watchlist;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 117;
                ColorUtilsCompanion = i6 % 128;
                return i6 % 2 != 0;
            }
            if (!(!(p0 instanceof Success))) {
                if (Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError)) {
                    return true;
                }
                int i7 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            int i9 = i4 + 93;
            IsEnabledMessageCompanion = i9 % 128;
            boolean z = i9 % 2 != 0;
            int i10 = i4 + 41;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return z;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState$SymbolsListLimitReached;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SymbolsListLimitReached extends WatchlistCreateViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SymbolsListLimitReached(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("SymbolsListLimitReached(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i3 + 79;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r2 = r2 + 7;
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.ColorUtilsCompanion = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r2 % 2) != 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, ((br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached) r6).IsEnabledMessage)) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        
            r6 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.IsEnabledMessageCompanion + 109;
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            return true;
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
                int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.ColorUtilsCompanion
                int r1 = r1 + 9
                int r2 = r1 % 128
                br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L16
                r1 = 15
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r4
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached
                if (r1 != 0) goto L28
                int r2 = r2 + 7
                int r6 = r2 % 128
                br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.ColorUtilsCompanion = r6
                int r2 = r2 % r0
                if (r2 != 0) goto L27
                return r4
            L27:
                return r3
            L28:
                br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$SymbolsListLimitReached r6 = (br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached) r6
                java.lang.String r1 = r5.IsEnabledMessage
                java.lang.String r6 = r6.IsEnabledMessage
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                r6 = r6 ^ r4
                if (r6 == 0) goto L3f
                int r6 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.IsEnabledMessageCompanion
                int r6 = r6 + 109
                int r1 = r6 % 128
                br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r3
            L3f:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ WatchlistCreateViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
