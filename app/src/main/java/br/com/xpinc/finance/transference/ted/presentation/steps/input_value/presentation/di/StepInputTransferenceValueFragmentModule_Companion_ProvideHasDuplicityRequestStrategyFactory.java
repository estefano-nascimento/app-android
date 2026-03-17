package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di.StepInputTransferenceValueFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class StepInputTransferenceValueFragmentModule_Companion_ProvideHasDuplicityRequestStrategyFactory implements Factory<IHasDuplicityRequestStrategy> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> FlutterError;
    private final StepInputTransferenceValueFragmentModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return iHasDuplicityRequestStrategyColorUtils;
    }

    private IHasDuplicityRequestStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHasDuplicityRequestStrategyColorUtils;
    }

    private static IHasDuplicityRequestStrategy ColorUtils(StepInputTransferenceValueFragmentModule.Companion companion, ITransferenceRequestHandler iTransferenceRequestHandler) {
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategy;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(iTransferenceRequestHandler), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            iHasDuplicityRequestStrategy = (IHasDuplicityRequestStrategy) objIsEnabledMessage;
            int i4 = 50 / 0;
        } else {
            iHasDuplicityRequestStrategy = (IHasDuplicityRequestStrategy) objIsEnabledMessage;
        }
        int i5 = ColorUtils + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iHasDuplicityRequestStrategy;
    }
}
