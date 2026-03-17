package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseMvvmActivityDeprecated_MembersInjector implements MembersInjector<BaseMvvmActivityDeprecated> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IAdobe> adobeProvider;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<SecurityScreenCachingConfig> securityScreenCachingConfigProvider;
    private final Provider<DaggerViewModelFactory> vmFactoryProvider;

    public final /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((BaseMvvmActivityDeprecated) obj);
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public BaseMvvmActivityDeprecated_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        this.androidInjectorProvider = provider;
        this.vmFactoryProvider = provider2;
        this.securityScreenCachingConfigProvider = provider3;
        this.adobeProvider = provider4;
    }

    public static MembersInjector<BaseMvvmActivityDeprecated> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        int i = 2 % 2;
        BaseMvvmActivityDeprecated_MembersInjector baseMvvmActivityDeprecated_MembersInjector = new BaseMvvmActivityDeprecated_MembersInjector(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return baseMvvmActivityDeprecated_MembersInjector;
    }

    public final void injectMembers(BaseMvvmActivityDeprecated baseMvvmActivityDeprecated) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(baseMvvmActivityDeprecated, this.androidInjectorProvider.get());
        BaseMvvmActivity_MembersInjector.FlutterError(baseMvvmActivityDeprecated, this.vmFactoryProvider.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(baseMvvmActivityDeprecated, this.securityScreenCachingConfigProvider.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(baseMvvmActivityDeprecated, this.adobeProvider.get());
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
