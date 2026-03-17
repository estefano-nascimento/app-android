package br.com.xp.carteira.di;

import android.content.res.Resources;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.domain.model.TabBar;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/carteira/di/XpTabBarModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class XpTabBarModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0005\u0010\fJ\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0005\u0010\u0010"}, d2 = {"Lbr/com/xp/carteira/di/XpTabBarModule$Companion;", "", "<init>", "()V", "", "ColorUtilsCompanion", "()I", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "(Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @Singleton
        @JvmStatic
        public final TabBarList ColorUtilsCompanion(Resources p0, SelectedFlavor p1) {
            List listListOf;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p1.IsEnabledMessage();
                Flavor flavor = Flavor.ColorUtilsCompanion;
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p1.IsEnabledMessage() == Flavor.ColorUtilsCompanion) {
                TabBar tabBar = TabBar.STOCKS_WATCHLIST;
                String string = p0.getString(R.string.tab_bar_label_stocks_watchlist);
                Intrinsics.checkNotNullExpressionValue(string, "");
                TabBarItem tabBarItem = new TabBarItem(tabBar, string, "ic_md_bookmark", true);
                TabBar tabBar2 = TabBar.STOCKS_POSITION;
                String string2 = p0.getString(R.string.tab_bar_label_stocks_position);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                TabBarItem tabBarItem2 = new TabBarItem(tabBar2, string2, "ic_md_pie_chart", true);
                TabBar tabBar3 = TabBar.STOCKS_HOME;
                String string3 = p0.getString(R.string.tab_bar_label_stocks_home);
                Intrinsics.checkNotNullExpressionValue(string3, "");
                TabBarItem tabBarItem3 = new TabBarItem(tabBar3, string3, "ic_md_bar_chart", true);
                TabBar tabBar4 = TabBar.STOCKS_ORDER_HISTORY;
                String string4 = p0.getString(R.string.tab_bar_label_stocks_order_history);
                Intrinsics.checkNotNullExpressionValue(string4, "");
                TabBarItem tabBarItem4 = new TabBarItem(tabBar4, string4, "ic_md_file_text", true);
                TabBar tabBar5 = TabBar.MENU;
                String string5 = p0.getString(R.string.tab_bar_label_menu);
                Intrinsics.checkNotNullExpressionValue(string5, "");
                listListOf = CollectionsKt.listOf((Object[]) new TabBarItem[]{tabBarItem, tabBarItem2, tabBarItem3, tabBarItem4, new TabBarItem(tabBar5, string5, "ic_md_menu", true)});
            } else {
                TabBar tabBar6 = TabBar.HOME;
                String string6 = p0.getString(R.string.dashboard_label_home);
                Intrinsics.checkNotNullExpressionValue(string6, "");
                String resourceEntryName = p0.getResourceEntryName(R.drawable.ic_md_home);
                Intrinsics.checkNotNullExpressionValue(resourceEntryName, "");
                TabBarItem tabBarItem5 = new TabBarItem(tabBar6, string6, resourceEntryName, true);
                TabBar tabBar7 = TabBar.INVESTMENTS;
                String string7 = p0.getString(R.string.dashboard_label_investment);
                Intrinsics.checkNotNullExpressionValue(string7, "");
                String resourceEntryName2 = p0.getResourceEntryName(R.drawable.ic_md_investments);
                Intrinsics.checkNotNullExpressionValue(resourceEntryName2, "");
                TabBarItem tabBarItem6 = new TabBarItem(tabBar7, string7, resourceEntryName2, true);
                TabBar tabBar8 = TabBar.ACCOUNT;
                String string8 = p0.getString(R.string.dashboard_label_account);
                Intrinsics.checkNotNullExpressionValue(string8, "");
                String resourceEntryName3 = p0.getResourceEntryName(R.drawable.ic_md_dollar_sign);
                Intrinsics.checkNotNullExpressionValue(resourceEntryName3, "");
                TabBarItem tabBarItem7 = new TabBarItem(tabBar8, string8, resourceEntryName3, true);
                TabBar tabBar9 = TabBar.EXCHANGE;
                String string9 = p0.getString(R.string.dashboard_label_exchange);
                Intrinsics.checkNotNullExpressionValue(string9, "");
                String resourceEntryName4 = p0.getResourceEntryName(R.drawable.ic_md_adjust);
                Intrinsics.checkNotNullExpressionValue(resourceEntryName4, "");
                TabBarItem tabBarItem8 = new TabBarItem(tabBar9, string9, resourceEntryName4, true);
                TabBar tabBar10 = TabBar.PRODUCTS;
                String string10 = p0.getString(R.string.dashboard_label_products);
                Intrinsics.checkNotNullExpressionValue(string10, "");
                String resourceEntryName5 = p0.getResourceEntryName(R.drawable.ic_md_grid);
                Intrinsics.checkNotNullExpressionValue(resourceEntryName5, "");
                listListOf = CollectionsKt.listOf((Object[]) new TabBarItem[]{tabBarItem5, tabBarItem6, tabBarItem7, tabBarItem8, new TabBarItem(tabBar10, string10, resourceEntryName5, true)});
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            return new TabBarList(listListOf);
        }

        @Provides
        @Singleton
        @JvmStatic
        public final List<TabBarNavigation> ColorUtilsCompanion(RemoteConfig p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            List<TabBarNavigation> listListOf = CollectionsKt.listOf((Object[]) new TabBarNavigation[]{new TabBarNavigation(R.id.to_flutter_fragment_home, TabBar.HOME), new TabBarNavigation(R.id.investments_graph, TabBar.INVESTMENTS), new TabBarNavigation(R.id.digital_account_graph, TabBar.ACCOUNT), new TabBarNavigation(R.id.stock_tabbar_home_graph, TabBar.EXCHANGE), new TabBarNavigation(R.id.to_flutter_fragment_products, TabBar.PRODUCTS), new TabBarNavigation(R.id.stock_tabbar_watchlist_graph, TabBar.STOCKS_WATCHLIST), new TabBarNavigation(R.id.stock_tabbar_position_graph, TabBar.STOCKS_POSITION), new TabBarNavigation(R.id.stock_tabbar_home_graph, TabBar.STOCKS_HOME), new TabBarNavigation(R.id.stock_tabbar_order_history_graph, TabBar.STOCKS_ORDER_HISTORY), new TabBarNavigation(R.id.stock_tabbar_menu_graph, TabBar.MENU)});
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return listListOf;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "NavigationGraphId")
        public final int ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 35 / 0;
            }
            return R.navigation.main_graph;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "NavigationGraphId")
    public static final int FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iColorUtilsCompanion;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final TabBarList ColorUtils(Resources resources, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(resources, selectedFlavor);
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tabBarListColorUtilsCompanion;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final List<TabBarNavigation> IsEnabledMessage(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> listColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(remoteConfig);
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return listColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessage + 65;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 26 / 0;
        }
    }
}
