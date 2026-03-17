package br.com.xpinc.stock.tabbar.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/stock/tabbar/model/StockTabBarPages;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Companion", "WATCHLIST", "HOME", "ORDER_HISTORY", "POSITIONS", "MENU"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTabBarPages {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTabBarPages[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String id;
    public static final StockTabBarPages WATCHLIST = new StockTabBarPages("WATCHLIST", 0, "stocks_watchlist");
    public static final StockTabBarPages HOME = new StockTabBarPages("HOME", 1, "stocks_home");
    public static final StockTabBarPages ORDER_HISTORY = new StockTabBarPages("ORDER_HISTORY", 2, "stocks_order_history");
    public static final StockTabBarPages POSITIONS = new StockTabBarPages("POSITIONS", 3, "stocks_positions");
    public static final StockTabBarPages MENU = new StockTabBarPages("MENU", 4, "menu");

    private StockTabBarPages(String str, int i, String str2) {
        this.id = str2;
    }

    static {
        StockTabBarPages[] stockTabBarPagesArr$values = $values();
        $VALUES = stockTabBarPagesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTabBarPagesArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 89;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/tabbar/model/StockTabBarPages$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/tabbar/model/StockTabBarPages;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/stock/tabbar/model/StockTabBarPages;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static StockTabBarPages IsEnabledMessage(String p0) {
            Iterator<StockTabBarPages> it;
            StockTabBarPages stockTabBarPages;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                it = StockTabBarPages.getEntries().iterator();
                int i3 = 80 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                it = StockTabBarPages.getEntries().iterator();
            }
            while (true) {
                if (!it.hasNext()) {
                    stockTabBarPages = null;
                    break;
                }
                int i4 = IsEnabledMessageCompanion + 91;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                StockTabBarPages next = it.next();
                if (Intrinsics.areEqual(next.getId(), p0)) {
                    int i6 = IsEnabledMessageCompanion + 93;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    stockTabBarPages = next;
                    break;
                }
            }
            StockTabBarPages stockTabBarPages2 = stockTabBarPages;
            if (stockTabBarPages2 != null) {
                return stockTabBarPages2;
            }
            int i8 = ColorUtils + 77;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return StockTabBarPages.HOME;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static StockTabBarPages valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        StockTabBarPages stockTabBarPages = (StockTabBarPages) Enum.valueOf(StockTabBarPages.class, str);
        int i3 = FlutterError + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTabBarPages;
        }
        obj.hashCode();
        throw null;
    }

    public static StockTabBarPages[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockTabBarPages[]) $VALUES.clone();
        }
        int i3 = 25 / 0;
        return (StockTabBarPages[]) $VALUES.clone();
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static EnumEntries<StockTabBarPages> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EnumEntries<StockTabBarPages> enumEntries = $ENTRIES;
        int i4 = i2 + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ StockTabBarPages[] $values() {
        StockTabBarPages[] stockTabBarPagesArr;
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            stockTabBarPagesArr = new StockTabBarPages[2];
            stockTabBarPagesArr[0] = WATCHLIST;
            stockTabBarPagesArr[1] = HOME;
            stockTabBarPagesArr[4] = ORDER_HISTORY;
            stockTabBarPagesArr[3] = POSITIONS;
            stockTabBarPagesArr[2] = MENU;
        } else {
            stockTabBarPagesArr = new StockTabBarPages[]{WATCHLIST, HOME, ORDER_HISTORY, POSITIONS, MENU};
        }
        int i4 = i3 + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return stockTabBarPagesArr;
    }
}
