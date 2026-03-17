package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueUIModel_Factory implements Factory<StepInputTransferenceValueUIModel> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Resources> FlutterError;
    private final Provider<IGetDuplicityWarningBottomSheetCommand> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueUIModelIsEnabledMessageCompanion;
    }

    private StepInputTransferenceValueUIModel_Factory(Provider<Resources> provider, Provider<IGetDuplicityWarningBottomSheetCommand> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StepInputTransferenceValueUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModel = new StepInputTransferenceValueUIModel(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceValueUIModel;
    }

    public static StepInputTransferenceValueUIModel_Factory ColorUtilsCompanion(Provider<Resources> provider, Provider<IGetDuplicityWarningBottomSheetCommand> provider2) {
        int i = 2 % 2;
        StepInputTransferenceValueUIModel_Factory stepInputTransferenceValueUIModel_Factory = new StepInputTransferenceValueUIModel_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceValueUIModel_Factory;
    }
}
