package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideAuthorizeUseCaseFactory implements Factory<AuthorizeUseCase> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final AcquisitionFlowModule.Companion IsEnabledMessage;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private AuthorizeUseCase IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static AuthorizeUseCase FlutterError(AcquisitionFlowModule.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeUseCase authorizeUseCase = (AuthorizeUseCase) Preconditions.IsEnabledMessage(companion.ColorUtils(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return authorizeUseCase;
    }
}
