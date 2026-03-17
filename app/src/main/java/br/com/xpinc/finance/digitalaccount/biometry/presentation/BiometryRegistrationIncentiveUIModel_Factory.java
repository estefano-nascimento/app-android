package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import android.content.res.Resources;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveUIModel_Factory implements Factory<BiometryRegistrationIncentiveUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveUIModel biometryRegistrationIncentiveUIModelColorUtils = ColorUtils();
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return biometryRegistrationIncentiveUIModelColorUtils;
    }

    private BiometryRegistrationIncentiveUIModel_Factory(Provider<String> provider, Provider<Resources> provider2, Provider<XpIncBrandsRepository> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private BiometryRegistrationIncentiveUIModel ColorUtils() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveUIModel biometryRegistrationIncentiveUIModel = new BiometryRegistrationIncentiveUIModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveUIModel;
    }

    public static BiometryRegistrationIncentiveUIModel_Factory ColorUtilsCompanion(Provider<String> provider, Provider<Resources> provider2, Provider<XpIncBrandsRepository> provider3) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveUIModel_Factory biometryRegistrationIncentiveUIModel_Factory = new BiometryRegistrationIncentiveUIModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryRegistrationIncentiveUIModel_Factory;
        }
        throw null;
    }
}
