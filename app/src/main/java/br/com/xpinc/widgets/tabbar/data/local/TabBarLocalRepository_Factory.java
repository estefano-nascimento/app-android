package br.com.xpinc.widgets.tabbar.data.local;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapper;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarLocalRepository_Factory implements Factory<TabBarLocalRepository> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<TabBarMapper> ColorUtilsCompanion;
    private final Provider<TabBarRepository> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TabBarLocalRepository tabBarLocalRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarLocalRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TabBarLocalRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TabBarLocalRepository tabBarLocalRepository = new TabBarLocalRepository(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return tabBarLocalRepository;
    }
}
