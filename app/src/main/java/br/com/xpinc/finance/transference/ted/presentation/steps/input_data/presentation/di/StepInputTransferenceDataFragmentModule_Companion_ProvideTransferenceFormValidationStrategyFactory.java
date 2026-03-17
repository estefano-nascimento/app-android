package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.IDocumentValidationCommand;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.di.StepInputTransferenceDataFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class StepInputTransferenceDataFragmentModule_Companion_ProvideTransferenceFormValidationStrategyFactory implements Factory<ITransferenceFormValidationStrategy> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IDocumentValidationCommand> ColorUtils;
    private final StepInputTransferenceDataFragmentModule.Companion ColorUtilsCompanion;
    private final Provider<Boolean> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceFormValidationStrategy iTransferenceFormValidationStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return iTransferenceFormValidationStrategyIsEnabledMessageCompanion;
    }

    private ITransferenceFormValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError.get().booleanValue(), this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError.get().booleanValue(), this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITransferenceFormValidationStrategy ColorUtilsCompanion(StepInputTransferenceDataFragmentModule.Companion companion, boolean z, IDocumentValidationCommand iDocumentValidationCommand) {
        ITransferenceFormValidationStrategy iTransferenceFormValidationStrategy;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(z, iDocumentValidationCommand), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            iTransferenceFormValidationStrategy = (ITransferenceFormValidationStrategy) objIsEnabledMessage;
            int i4 = 51 / 0;
        } else {
            iTransferenceFormValidationStrategy = (ITransferenceFormValidationStrategy) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iTransferenceFormValidationStrategy;
    }
}
