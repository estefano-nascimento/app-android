package br.com.xpinc.widgets.tabbar.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@JsonIgnoreType(true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "HOME", "INVESTMENTS", "ACCOUNT", "CARD", "EXCHANGE", "PROFILE", "PROFILE_PROGRESSIVE", "PRODUCTS", "MENU", "STOCKS_HOME", "STOCKS_WATCHLIST", "STOCKS_POSITION", "STOCKS_ORDER_HISTORY", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBar {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabBar[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int id;
    public static final TabBar HOME = new TabBar("HOME", 0, 0);
    public static final TabBar INVESTMENTS = new TabBar("INVESTMENTS", 1, 1);
    public static final TabBar ACCOUNT = new TabBar("ACCOUNT", 2, 2);
    public static final TabBar CARD = new TabBar("CARD", 3, 3);
    public static final TabBar EXCHANGE = new TabBar("EXCHANGE", 4, 4);
    public static final TabBar PROFILE = new TabBar("PROFILE", 5, 5);
    public static final TabBar PROFILE_PROGRESSIVE = new TabBar("PROFILE_PROGRESSIVE", 6, 6);
    public static final TabBar PRODUCTS = new TabBar("PRODUCTS", 7, 7);
    public static final TabBar MENU = new TabBar("MENU", 8, 8);
    public static final TabBar STOCKS_HOME = new TabBar("STOCKS_HOME", 9, 9);
    public static final TabBar STOCKS_WATCHLIST = new TabBar("STOCKS_WATCHLIST", 10, 10);
    public static final TabBar STOCKS_POSITION = new TabBar("STOCKS_POSITION", 11, 11);
    public static final TabBar STOCKS_ORDER_HISTORY = new TabBar("STOCKS_ORDER_HISTORY", 12, 12);
    public static final TabBar UNKNOWN = new TabBar("UNKNOWN", 13, -1);

    private TabBar(String str, int i, int i2) {
        this.id = i2;
    }

    static {
        TabBar[] tabBarArr$values = $values();
        $VALUES = tabBarArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabBarArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 29;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static TabBar ColorUtilsCompanion(int p0) {
            TabBar[] tabBarArrValues;
            int length;
            TabBar tabBar;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                tabBarArrValues = TabBar.values();
                length = tabBarArrValues.length;
            } else {
                tabBarArrValues = TabBar.values();
                length = tabBarArrValues.length;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    tabBar = null;
                    break;
                }
                tabBar = tabBarArrValues[i3];
                if (tabBar.getId() == p0) {
                    break;
                }
                int i4 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i4 % 128;
                i3 = i4 % 2 == 0 ? i3 + 115 : i3 + 1;
            }
            if (tabBar == null) {
                tabBar = TabBar.UNKNOWN;
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 % 3;
                }
            }
            return tabBar;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TabBar valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        TabBar tabBar = (TabBar) Enum.valueOf(TabBar.class, str);
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return tabBar;
    }

    public static TabBar[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBar[] tabBarArr = (TabBar[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 == 0) {
            int i5 = 75 / 0;
        }
        return i4;
    }

    public static EnumEntries<TabBar> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<TabBar> enumEntries = $ENTRIES;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TabBar[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        TabBar[] tabBarArr = {HOME, INVESTMENTS, ACCOUNT, CARD, EXCHANGE, PROFILE, PROFILE_PROGRESSIVE, PRODUCTS, MENU, STOCKS_HOME, STOCKS_WATCHLIST, STOCKS_POSITION, STOCKS_ORDER_HISTORY, UNKNOWN};
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tabBarArr;
    }
}
