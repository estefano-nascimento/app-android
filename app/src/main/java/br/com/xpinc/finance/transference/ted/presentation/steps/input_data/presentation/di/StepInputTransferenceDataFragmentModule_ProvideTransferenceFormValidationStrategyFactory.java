package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.IDocumentValidationCommand;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory implements Factory<ITransferenceFormValidationStrategy> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IDocumentValidationCommand> ColorUtils;
    private final Provider<Boolean> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceFormValidationStrategy iTransferenceFormValidationStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iTransferenceFormValidationStrategyIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory(Provider<Boolean> provider, Provider<IDocumentValidationCommand> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private ITransferenceFormValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError.get().booleanValue(), this.ColorUtils.get());
        }
        FlutterError(this.FlutterError.get().booleanValue(), this.ColorUtils.get());
        throw null;
    }

    public static StepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory IsEnabledMessage(Provider<Boolean> provider, Provider<IDocumentValidationCommand> provider2) {
        int i = 2 % 2;
        StepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory stepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory = new StepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory(provider, provider2);
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceDataFragmentModule_ProvideTransferenceFormValidationStrategyFactory;
    }

    private static ITransferenceFormValidationStrategy FlutterError(boolean z, IDocumentValidationCommand iDocumentValidationCommand) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceFormValidationStrategy iTransferenceFormValidationStrategy = (ITransferenceFormValidationStrategy) Preconditions.IsEnabledMessage(StepInputTransferenceDataFragmentModule.FlutterError(z, iDocumentValidationCommand), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iTransferenceFormValidationStrategy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
