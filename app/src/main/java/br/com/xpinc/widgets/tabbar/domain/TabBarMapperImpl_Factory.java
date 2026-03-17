package br.com.xpinc.widgets.tabbar.domain;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarMapperImpl_Factory implements Factory<TabBarMapperImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TabBarMapperImpl tabBarMapperImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return tabBarMapperImplColorUtilsCompanion;
    }

    private TabBarMapperImpl_Factory(Provider<CustomerCache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private TabBarMapperImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        TabBarMapperImpl tabBarMapperImpl = new TabBarMapperImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarMapperImpl;
    }

    public static TabBarMapperImpl_Factory ColorUtils(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        TabBarMapperImpl_Factory tabBarMapperImpl_Factory = new TabBarMapperImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return tabBarMapperImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
