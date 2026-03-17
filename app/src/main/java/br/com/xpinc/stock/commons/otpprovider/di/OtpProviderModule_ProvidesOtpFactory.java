package br.com.xpinc.stock.commons.otpprovider.di;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OtpProviderModule_ProvidesOtpFactory implements Factory<OtpProviderInteractor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<OtpGenerator> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final OtpProviderModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderInteractor otpProviderInteractorColorUtils = ColorUtils();
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return otpProviderInteractorColorUtils;
        }
        throw null;
    }

    private OtpProviderModule_ProvidesOtpFactory(OtpProviderModule otpProviderModule, Provider<OtpGenerator> provider, Provider<CustomerCache> provider2) {
        this.IsEnabledMessageCompanion = otpProviderModule;
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
    }

    private OtpProviderInteractor ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderInteractor otpProviderInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return otpProviderInteractorIsEnabledMessageCompanion;
    }

    public static OtpProviderModule_ProvidesOtpFactory IsEnabledMessageCompanion(OtpProviderModule otpProviderModule, Provider<OtpGenerator> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        OtpProviderModule_ProvidesOtpFactory otpProviderModule_ProvidesOtpFactory = new OtpProviderModule_ProvidesOtpFactory(otpProviderModule, provider, provider2);
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return otpProviderModule_ProvidesOtpFactory;
    }

    private static OtpProviderInteractor IsEnabledMessageCompanion(OtpProviderModule otpProviderModule, OtpGenerator otpGenerator, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderInteractor otpProviderInteractor = (OtpProviderInteractor) Preconditions.IsEnabledMessage(otpProviderModule.IsEnabledMessageCompanion(otpGenerator, customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return otpProviderInteractor;
    }
}
