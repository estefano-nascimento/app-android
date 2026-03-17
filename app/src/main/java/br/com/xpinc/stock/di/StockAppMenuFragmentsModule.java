package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.StockTabBarHostFragment;
import br.com.xpinc.stock.tabbar.tabs.StockTabBarConsolidatedPositionFlutterFragment;
import br.com.xpinc.stock.tabbar.tabs.StockTabBarHomeFlutterFragment;
import br.com.xpinc.stock.tabbar.tabs.StockTabBarMenuFlutterFragment;
import br.com.xpinc.stock.tabbar.tabs.StockTabBarOrderHistoryFlutterFragment;
import br.com.xpinc.stock.tabbar.tabs.StockTabBarWatchlistFlutterFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/di/StockAppMenuFragmentsModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragment;", "Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarConsolidatedPositionFlutterFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarConsolidatedPositionFlutterFragment;", "Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarHomeFlutterFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarHomeFlutterFragment;", "Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarMenuFlutterFragment;", "FlutterError", "()Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarMenuFlutterFragment;", "Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarOrderHistoryFlutterFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarOrderHistoryFlutterFragment;", "Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarWatchlistFlutterFragment;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarWatchlistFlutterFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockAppMenuFragmentsModule {
    @ContributesAndroidInjector
    public abstract StockTabBarOrderHistoryFlutterFragment ColorUtils();

    @ContributesAndroidInjector
    public abstract StockTabBarHostFragment ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract StockTabBarMenuFlutterFragment FlutterError();

    @ContributesAndroidInjector
    public abstract StockTabBarHomeFlutterFragment IsEnabledMessage();

    @ContributesAndroidInjector
    public abstract StockTabBarConsolidatedPositionFlutterFragment IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    public abstract StockTabBarWatchlistFlutterFragment WakelockPlusApiCompanion();
}
