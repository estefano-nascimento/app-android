package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseMvvmActivityDeprecated_Factory implements Factory<BaseMvvmActivityDeprecated> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAdobe> adobeProvider;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<SecurityScreenCachingConfig> securityScreenCachingConfigProvider;
    private final Provider<DaggerViewModelFactory> vmFactoryProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseMvvmActivityDeprecated baseMvvmActivityDeprecated = get();
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return baseMvvmActivityDeprecated;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public BaseMvvmActivityDeprecated_Factory(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        this.androidInjectorProvider = provider;
        this.vmFactoryProvider = provider2;
        this.securityScreenCachingConfigProvider = provider3;
        this.adobeProvider = provider4;
    }

    @Override // javax.inject.Provider
    public final BaseMvvmActivityDeprecated get() {
        int i = 2 % 2;
        BaseMvvmActivityDeprecated baseMvvmActivityDeprecated = new BaseMvvmActivityDeprecated();
        DaggerAppCompatActivity_MembersInjector.FlutterError(baseMvvmActivityDeprecated, this.androidInjectorProvider.get());
        BaseMvvmActivity_MembersInjector.FlutterError(baseMvvmActivityDeprecated, this.vmFactoryProvider.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(baseMvvmActivityDeprecated, this.securityScreenCachingConfigProvider.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(baseMvvmActivityDeprecated, this.adobeProvider.get());
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return baseMvvmActivityDeprecated;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BaseMvvmActivityDeprecated_Factory create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        int i = 2 % 2;
        BaseMvvmActivityDeprecated_Factory baseMvvmActivityDeprecated_Factory = new BaseMvvmActivityDeprecated_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseMvvmActivityDeprecated_Factory;
    }

    public static BaseMvvmActivityDeprecated newInstance() {
        int i = 2 % 2;
        BaseMvvmActivityDeprecated baseMvvmActivityDeprecated = new BaseMvvmActivityDeprecated();
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseMvvmActivityDeprecated;
    }
}
