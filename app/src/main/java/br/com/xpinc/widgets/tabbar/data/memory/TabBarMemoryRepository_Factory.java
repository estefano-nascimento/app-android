package br.com.xpinc.widgets.tabbar.data.memory;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarMemoryRepository_Factory implements Factory<TabBarMemoryRepository> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<TabBarList> IsEnabledMessage;
    private final Provider<TabBarRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TabBarMemoryRepository tabBarMemoryRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return tabBarMemoryRepositoryIsEnabledMessageCompanion;
    }

    private TabBarMemoryRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TabBarMemoryRepository tabBarMemoryRepository = new TabBarMemoryRepository(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return tabBarMemoryRepository;
    }
}
