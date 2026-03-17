package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
public final class AntifraudModule_ProvidesFlutterAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> apikeyProvider;
    private final Provider<BearerProviderSession> bearerProviderSessionProvider;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<OtpGenerator> otpGeneratorProvider;
    private final Provider<Interceptor> plataformInterceptorProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;
    private final Provider<SelectedFlavor> selectedFlavorProvider;
    private final Provider<String> sseBaseURLProvider;
    private final Provider<UserSessionManager> userSessionManagerProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            get();
            obj.hashCode();
            throw null;
        }
        AntifraudSDK antifraudSDK = get();
        int i3 = FlutterError + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return antifraudSDK;
        }
        throw null;
    }

    public AntifraudModule_ProvidesFlutterAntiFraudSDKFactory(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpGenerator> provider3, Provider<CustomerCache> provider4, Provider<String> provider5, Provider<UserSessionManager> provider6, Provider<String> provider7, Provider<Interceptor> provider8, Provider<RemoteConfig> provider9, Provider<SelectedFlavor> provider10) {
        this.selectedEnvironmentProvider = provider;
        this.bearerProviderSessionProvider = provider2;
        this.otpGeneratorProvider = provider3;
        this.customerCacheProvider = provider4;
        this.sseBaseURLProvider = provider5;
        this.userSessionManagerProvider = provider6;
        this.apikeyProvider = provider7;
        this.plataformInterceptorProvider = provider8;
        this.remoteConfigProvider = provider9;
        this.selectedFlavorProvider = provider10;
    }

    @Override // javax.inject.Provider
    public final AntifraudSDK get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKProvidesFlutterAntiFraudSDK = providesFlutterAntiFraudSDK(this.selectedEnvironmentProvider.get(), this.bearerProviderSessionProvider.get(), this.otpGeneratorProvider.get(), this.customerCacheProvider.get(), this.sseBaseURLProvider.get(), this.userSessionManagerProvider.get(), this.apikeyProvider.get(), this.plataformInterceptorProvider.get(), this.remoteConfigProvider.get(), this.selectedFlavorProvider.get());
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKProvidesFlutterAntiFraudSDK;
    }

    public static AntifraudModule_ProvidesFlutterAntiFraudSDKFactory create(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpGenerator> provider3, Provider<CustomerCache> provider4, Provider<String> provider5, Provider<UserSessionManager> provider6, Provider<String> provider7, Provider<Interceptor> provider8, Provider<RemoteConfig> provider9, Provider<SelectedFlavor> provider10) {
        int i = 2 % 2;
        AntifraudModule_ProvidesFlutterAntiFraudSDKFactory antifraudModule_ProvidesFlutterAntiFraudSDKFactory = new AntifraudModule_ProvidesFlutterAntiFraudSDKFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_ProvidesFlutterAntiFraudSDKFactory;
    }

    public static AntifraudSDK providesFlutterAntiFraudSDK(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, RemoteConfig remoteConfig, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(AntifraudModule.providesFlutterAntiFraudSDK(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, remoteConfig, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDK;
    }
}
