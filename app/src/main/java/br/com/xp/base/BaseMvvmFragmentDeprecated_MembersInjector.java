package br.com.xp.base;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseMvvmFragmentDeprecated_MembersInjector implements MembersInjector<BaseMvvmFragmentDeprecated> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<DaggerViewModelFactory> factoryProvider;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((BaseMvvmFragmentDeprecated) obj);
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public BaseMvvmFragmentDeprecated_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2) {
        this.androidInjectorProvider = provider;
        this.factoryProvider = provider2;
    }

    public static MembersInjector<BaseMvvmFragmentDeprecated> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2) {
        int i = 2 % 2;
        BaseMvvmFragmentDeprecated_MembersInjector baseMvvmFragmentDeprecated_MembersInjector = new BaseMvvmFragmentDeprecated_MembersInjector(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return baseMvvmFragmentDeprecated_MembersInjector;
    }

    public final void injectMembers(BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerFragment_MembersInjector.FlutterError(baseMvvmFragmentDeprecated, this.androidInjectorProvider.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(baseMvvmFragmentDeprecated, this.factoryProvider.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DaggerFragment_MembersInjector.FlutterError(baseMvvmFragmentDeprecated, this.androidInjectorProvider.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(baseMvvmFragmentDeprecated, this.factoryProvider.get());
        int i3 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
    }
}
