package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideIsRiskGeniusEnabledUseCaseFactory implements Factory<IsRiskGeniusEnabledUseCase> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final AcquisitionFlowModule.Companion ColorUtils;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return isRiskGeniusEnabledUseCaseIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IsRiskGeniusEnabledUseCase IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtils, this.IsEnabledMessage.get());
            obj.hashCode();
            throw null;
        }
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessage.get());
        int i3 = FlutterError + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return isRiskGeniusEnabledUseCaseFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static IsRiskGeniusEnabledUseCase FlutterError(AcquisitionFlowModule.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = BinarySearchSeeker.ColorUtils();
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase = (IsRiskGeniusEnabledUseCase) Preconditions.IsEnabledMessage((IsRiskGeniusEnabledUseCase) AcquisitionFlowModule.Companion.ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 355071817, new Object[]{companion, xpRiskGeniusSdk}, iColorUtils, -355071816, BinarySearchSeeker.ColorUtils()), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return isRiskGeniusEnabledUseCase;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
