package br.com.xpinc.stock.analysis.watchlist.create.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "", "<init>", "()V", "CreateName", "ChooseSymbols", "PopBackStack", "CreationFailed", "ButtonLoading", "ButtonNotLoading", "SymbolsListLimitReached", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ButtonLoading;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ButtonNotLoading;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ChooseSymbols;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$CreateName;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$CreationFailed;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$PopBackStack;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$SymbolsListLimitReached;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CreateTradeListViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$CreateName;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreateName extends CreateTradeListViewModelState {
        private static int ColorUtils = 1;
        public static final CreateName INSTANCE = new CreateName();
        private static int IsEnabledMessageCompanion;

        private CreateName() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 27;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 8 / 0;
            }
        }
    }

    private CreateTradeListViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ChooseSymbols;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseSymbols extends CreateTradeListViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ChooseSymbols INSTANCE = new ChooseSymbols();

        private ChooseSymbols() {
            super(null);
        }

        static {
            int i = FlutterError + 15;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$PopBackStack;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PopBackStack extends CreateTradeListViewModelState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final PopBackStack INSTANCE = new PopBackStack();

        private PopBackStack() {
            super(null);
        }

        static {
            int i = ColorUtils + 99;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$CreationFailed;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreationFailed extends CreateTradeListViewModelState {
        private static int ColorUtils = 1;
        public static final CreationFailed INSTANCE = new CreationFailed();
        private static int IsEnabledMessageCompanion;

        private CreationFailed() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 119;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ButtonLoading;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ButtonLoading extends CreateTradeListViewModelState {
        private static int FlutterError = 0;
        public static final ButtonLoading INSTANCE = new ButtonLoading();
        private static int IsEnabledMessage = 1;

        private ButtonLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 43;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$ButtonNotLoading;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ButtonNotLoading extends CreateTradeListViewModelState {
        private static int ColorUtils = 1;
        public static final ButtonNotLoading INSTANCE = new ButtonNotLoading();
        private static int IsEnabledMessageCompanion;

        private ButtonNotLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 61;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState$SymbolsListLimitReached;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SymbolsListLimitReached extends CreateTradeListViewModelState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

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
            int i2 = IsEnabledMessageCompanion + 105;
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
            int i2 = FlutterError + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (i3 != 0) {
                return str.hashCode();
            }
            str.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i3 + 55;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof SymbolsListLimitReached) {
                if (Intrinsics.areEqual(this.IsEnabledMessage, ((SymbolsListLimitReached) p0).IsEnabledMessage)) {
                    return true;
                }
                int i2 = FlutterError + 119;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = IsEnabledMessageCompanion + 49;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 63;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    public /* synthetic */ CreateTradeListViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
