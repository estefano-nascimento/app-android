package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideAuthorizeUseCaseFactory implements Factory<AuthorizeUseCase> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<XpRiskGeniusSdk> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeUseCase authorizeUseCaseIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return authorizeUseCaseIsEnabledMessage;
    }

    private AcquisitionFlowModule_ProvideAuthorizeUseCaseFactory(Provider<XpRiskGeniusSdk> provider) {
        this.ColorUtils = provider;
    }

    private AuthorizeUseCase IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtils.get());
        }
        ColorUtils(this.ColorUtils.get());
        throw null;
    }

    public static AcquisitionFlowModule_ProvideAuthorizeUseCaseFactory IsEnabledMessage(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvideAuthorizeUseCaseFactory acquisitionFlowModule_ProvideAuthorizeUseCaseFactory = new AcquisitionFlowModule_ProvideAuthorizeUseCaseFactory(provider);
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowModule_ProvideAuthorizeUseCaseFactory;
    }

    private static AuthorizeUseCase ColorUtils(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeUseCase authorizeUseCase = (AuthorizeUseCase) Preconditions.IsEnabledMessage(AcquisitionFlowModule.ColorUtils(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authorizeUseCase;
    }
}
