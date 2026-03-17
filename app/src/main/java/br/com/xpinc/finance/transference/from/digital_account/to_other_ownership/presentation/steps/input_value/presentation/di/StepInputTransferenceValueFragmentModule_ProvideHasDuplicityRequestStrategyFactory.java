package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory implements Factory<IHasDuplicityRequestStrategy> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return iHasDuplicityRequestStrategyIsEnabledMessage;
    }

    private StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory(Provider<ITransferenceRequestHandler> provider) {
        this.ColorUtils = provider;
    }

    private IHasDuplicityRequestStrategy IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHasDuplicityRequestStrategyIsEnabledMessage;
        }
        throw null;
    }

    public static StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory IsEnabledMessage(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory stepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory = new StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory(provider);
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory;
    }

    private static IHasDuplicityRequestStrategy IsEnabledMessage(ITransferenceRequestHandler iTransferenceRequestHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategy = (IHasDuplicityRequestStrategy) Preconditions.IsEnabledMessage(StepInputTransferenceValueFragmentModule.ColorUtilsCompanion(iTransferenceRequestHandler), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return iHasDuplicityRequestStrategy;
    }
}
