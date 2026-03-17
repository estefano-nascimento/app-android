package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di.StepInputTransferenceValueFragmentModule;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class StepInputTransferenceValueFragmentModule_Companion_ProvideHasDuplicityRequestStrategyFactory implements Factory<IHasDuplicityRequestStrategy> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ITransferenceRequestHandler> ColorUtils;
    private final StepInputTransferenceValueFragmentModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private IHasDuplicityRequestStrategy ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyColorUtils = ColorUtils(this.FlutterError, this.ColorUtils.get());
        int i4 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return iHasDuplicityRequestStrategyColorUtils;
    }

    private static IHasDuplicityRequestStrategy ColorUtils(StepInputTransferenceValueFragmentModule.Companion companion, ITransferenceRequestHandler iTransferenceRequestHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(iTransferenceRequestHandler), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (IHasDuplicityRequestStrategy) objIsEnabledMessage;
        }
        int i4 = 25 / 0;
        return (IHasDuplicityRequestStrategy) objIsEnabledMessage;
    }
}
