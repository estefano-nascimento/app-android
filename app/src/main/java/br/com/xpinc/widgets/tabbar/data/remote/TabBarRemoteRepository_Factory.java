package br.com.xpinc.widgets.tabbar.data.remote;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarRemoteRepository_Factory implements Factory<TabBarRemoteRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;
    private final Provider<TabBarService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TabBarRemoteRepository tabBarRemoteRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarRemoteRepositoryColorUtilsCompanion;
        }
        throw null;
    }

    private TabBarRemoteRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        TabBarRemoteRepository tabBarRemoteRepository = new TabBarRemoteRepository(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarRemoteRepository;
    }
}
