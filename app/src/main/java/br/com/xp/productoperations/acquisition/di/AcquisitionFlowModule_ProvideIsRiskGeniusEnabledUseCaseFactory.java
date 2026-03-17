package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory implements Factory<IsRiskGeniusEnabledUseCase> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpRiskGeniusSdk> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return isRiskGeniusEnabledUseCaseIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory(Provider<XpRiskGeniusSdk> provider) {
        this.ColorUtils = provider;
    }

    private IsRiskGeniusEnabledUseCase IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseColorUtils = ColorUtils(this.ColorUtils.get());
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return isRiskGeniusEnabledUseCaseColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory ColorUtilsCompanion(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory acquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory = new AcquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory(provider);
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowModule_ProvideIsRiskGeniusEnabledUseCaseFactory;
    }

    private static IsRiskGeniusEnabledUseCase ColorUtils(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {xpRiskGeniusSdk};
            return (IsRiskGeniusEnabledUseCase) Preconditions.IsEnabledMessage((IsRiskGeniusEnabledUseCase) AcquisitionFlowModule.ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1490908447, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), objArr, -1490908447), "Cannot return null from a non-@Nullable @Provides method");
        }
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        throw null;
    }
}
