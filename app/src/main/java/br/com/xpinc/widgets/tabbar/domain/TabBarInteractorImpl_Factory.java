package br.com.xpinc.widgets.tabbar.domain;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepository;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarInteractorImpl_Factory implements Factory<TabBarInteractorImpl> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<TabBarList> ColorUtils;
    private final Provider<TabBarDecorator> ColorUtilsCompanion;
    private final Provider<RemoteConfig> FlutterError;
    private final Provider<List<TabBarNavigation>> IsEnabledMessage;
    private final Provider<PersonalDataRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        TabBarInteractorImpl tabBarInteractorImplFlutterError = FlutterError();
        int i3 = ToggleMessageCompanion + 23;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 30 / 0;
        }
        return tabBarInteractorImplFlutterError;
    }

    private TabBarInteractorImpl_Factory(Provider<TabBarDecorator> provider, Provider<List<TabBarNavigation>> provider2, Provider<TabBarList> provider3, Provider<PersonalDataRepository> provider4, Provider<RemoteConfig> provider5) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.FlutterError = provider5;
    }

    private TabBarInteractorImpl FlutterError() {
        int i = 2 % 2;
        TabBarInteractorImpl tabBarInteractorImpl = new TabBarInteractorImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return tabBarInteractorImpl;
    }

    public static TabBarInteractorImpl_Factory ColorUtilsCompanion(Provider<TabBarDecorator> provider, Provider<List<TabBarNavigation>> provider2, Provider<TabBarList> provider3, Provider<PersonalDataRepository> provider4, Provider<RemoteConfig> provider5) {
        int i = 2 % 2;
        TabBarInteractorImpl_Factory tabBarInteractorImpl_Factory = new TabBarInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return tabBarInteractorImpl_Factory;
        }
        throw null;
    }
}
