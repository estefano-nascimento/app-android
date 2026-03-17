package br.com.xpinc.mobile.commons.session.network.interceptor;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPlatformInterceptor_Factory implements Factory<CommonsPlatformInterceptor> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<UserSessionManager> ColorUtils;
    private final Provider<SelectedFlavor> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CommonsPlatformInterceptor commonsPlatformInterceptorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return commonsPlatformInterceptorIsEnabledMessageCompanion;
    }

    private CommonsPlatformInterceptor_Factory(Provider<String> provider, Provider<String> provider2, Provider<UserSessionManager> provider3, Provider<SelectedFlavor> provider4, Provider<XpIncBrandsRepository> provider5) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
        this.FlutterError = provider5;
    }

    private CommonsPlatformInterceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CommonsPlatformInterceptor commonsPlatformInterceptor = new CommonsPlatformInterceptor(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 90 / 0;
        }
        return commonsPlatformInterceptor;
    }

    public static CommonsPlatformInterceptor_Factory ColorUtilsCompanion(Provider<String> provider, Provider<String> provider2, Provider<UserSessionManager> provider3, Provider<SelectedFlavor> provider4, Provider<XpIncBrandsRepository> provider5) {
        int i = 2 % 2;
        CommonsPlatformInterceptor_Factory commonsPlatformInterceptor_Factory = new CommonsPlatformInterceptor_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = Messages_gKt + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsPlatformInterceptor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
