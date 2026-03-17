package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "", "<init>", "()V", "ShowPickedItems", "HidePickedItems", "NoResult", "SearchResult", "UpdatePickedList", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$HidePickedItems;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$NoResult;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$SearchResult;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$ShowPickedItems;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$UpdatePickedList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SymbolSearchViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$ShowPickedItems;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowPickedItems extends SymbolSearchViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final ShowPickedItems INSTANCE = new ShowPickedItems();
        private static int IsEnabledMessage;

        private ShowPickedItems() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 15;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private SymbolSearchViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$HidePickedItems;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HidePickedItems extends SymbolSearchViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final HidePickedItems INSTANCE = new HidePickedItems();
        private static int IsEnabledMessage;

        private HidePickedItems() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 107;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$NoResult;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoResult extends SymbolSearchViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final NoResult INSTANCE = new NoResult();
        private static int IsEnabledMessageCompanion;

        private NoResult() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$SearchResult;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SearchResult extends SymbolSearchViewModelState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<QuoteSearchItem> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchResult(List<QuoteSearchItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessage = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<QuoteSearchItem> list = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("SearchResult(IsEnabledMessage=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 105;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = ColorUtilsCompanion + 57;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final List<QuoteSearchItem> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<QuoteSearchItem> list = this.IsEnabledMessage;
            int i5 = i2 + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 77;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof SearchResult)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.IsEnabledMessage, ((SearchResult) p0).IsEnabledMessage))) {
                return true;
            }
            int i3 = ColorUtilsCompanion + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState$UpdatePickedList;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "()Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdatePickedList extends SymbolSearchViewModelState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<QuoteSearchItem> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePickedList(List<QuoteSearchItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessage = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<QuoteSearchItem> list = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("UpdatePickedList(IsEnabledMessage=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = IsEnabledMessage + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<QuoteSearchItem> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            List<QuoteSearchItem> list = this.IsEnabledMessage;
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 9;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 31;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(p0 instanceof UpdatePickedList)) {
                int i8 = i4 + 111;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((UpdatePickedList) p0).IsEnabledMessage)) {
                return true;
            }
            int i10 = IsEnabledMessage + 79;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            throw null;
        }
    }

    public /* synthetic */ SymbolSearchViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
