package br.com.xp.base;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseMvvmFragmentDeprecated_Factory implements Factory<BaseMvvmFragmentDeprecated> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<DaggerViewModelFactory> factoryProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated = get();
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return baseMvvmFragmentDeprecated;
    }

    public BaseMvvmFragmentDeprecated_Factory(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2) {
        this.androidInjectorProvider = provider;
        this.factoryProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final BaseMvvmFragmentDeprecated get() {
        int i = 2 % 2;
        BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated = new BaseMvvmFragmentDeprecated();
        DaggerFragment_MembersInjector.FlutterError(baseMvvmFragmentDeprecated, this.androidInjectorProvider.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(baseMvvmFragmentDeprecated, this.factoryProvider.get());
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return baseMvvmFragmentDeprecated;
    }

    public static BaseMvvmFragmentDeprecated_Factory create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2) {
        int i = 2 % 2;
        BaseMvvmFragmentDeprecated_Factory baseMvvmFragmentDeprecated_Factory = new BaseMvvmFragmentDeprecated_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return baseMvvmFragmentDeprecated_Factory;
    }

    public static BaseMvvmFragmentDeprecated newInstance() {
        int i = 2 % 2;
        BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated = new BaseMvvmFragmentDeprecated();
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return baseMvvmFragmentDeprecated;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
