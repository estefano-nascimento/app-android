package br.com.xp.carteira.splash.presentation.unauthenticated;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class UnauthenticatedSessionActivity_MembersInjector implements MembersInjector<UnauthenticatedSessionActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAdobe> adobeProvider;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<SecurityScreenCachingConfig> securityScreenCachingConfigProvider;
    private final Provider<DaggerViewModelFactory> vmFactoryProvider;

    public final /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((UnauthenticatedSessionActivity) obj);
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
    }

    public UnauthenticatedSessionActivity_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        this.androidInjectorProvider = provider;
        this.vmFactoryProvider = provider2;
        this.securityScreenCachingConfigProvider = provider3;
        this.adobeProvider = provider4;
    }

    public static MembersInjector<UnauthenticatedSessionActivity> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<DaggerViewModelFactory> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IAdobe> provider4) {
        int i = 2 % 2;
        UnauthenticatedSessionActivity_MembersInjector unauthenticatedSessionActivity_MembersInjector = new UnauthenticatedSessionActivity_MembersInjector(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return unauthenticatedSessionActivity_MembersInjector;
    }

    public final void injectMembers(UnauthenticatedSessionActivity unauthenticatedSessionActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(unauthenticatedSessionActivity, this.androidInjectorProvider.get());
        BaseMvvmActivity_MembersInjector.FlutterError(unauthenticatedSessionActivity, this.vmFactoryProvider.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(unauthenticatedSessionActivity, this.securityScreenCachingConfigProvider.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(unauthenticatedSessionActivity, this.adobeProvider.get());
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
