package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetOverdraftWarningBottomSheetCommand;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueUIModel_Factory implements Factory<StepInputTransferenceValueUIModel> {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IGetLimitsWarningBottomSheetCommand> ColorUtils;
    private final Provider<IGetDuplicityWarningBottomSheetCommand> ColorUtilsCompanion;
    private final Provider<IGetOverdraftWarningBottomSheetCommand> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModelFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stepInputTransferenceValueUIModelFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StepInputTransferenceValueUIModel_Factory(Provider<Resources> provider, Provider<IGetDuplicityWarningBottomSheetCommand> provider2, Provider<IGetLimitsWarningBottomSheetCommand> provider3, Provider<IGetOverdraftWarningBottomSheetCommand> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private StepInputTransferenceValueUIModel FlutterError() {
        int i = 2 % 2;
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModel = new StepInputTransferenceValueUIModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stepInputTransferenceValueUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StepInputTransferenceValueUIModel_Factory FlutterError(Provider<Resources> provider, Provider<IGetDuplicityWarningBottomSheetCommand> provider2, Provider<IGetLimitsWarningBottomSheetCommand> provider3, Provider<IGetOverdraftWarningBottomSheetCommand> provider4) {
        int i = 2 % 2;
        StepInputTransferenceValueUIModel_Factory stepInputTransferenceValueUIModel_Factory = new StepInputTransferenceValueUIModel_Factory(provider, provider2, provider3, provider4);
        int i2 = FlutterError + 53;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 57 / 0;
        }
        return stepInputTransferenceValueUIModel_Factory;
    }
}
