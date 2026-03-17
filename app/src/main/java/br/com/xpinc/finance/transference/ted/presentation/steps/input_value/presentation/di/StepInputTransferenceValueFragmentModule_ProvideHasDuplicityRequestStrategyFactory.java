package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory implements Factory<IHasDuplicityRequestStrategy> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory(Provider<ITransferenceRequestHandler> provider) {
        this.IsEnabledMessage = provider;
    }

    private IHasDuplicityRequestStrategy FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory FlutterError(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory stepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory = new StepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory(provider);
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 6 / 0;
        }
        return stepInputTransferenceValueFragmentModule_ProvideHasDuplicityRequestStrategyFactory;
    }

    private static IHasDuplicityRequestStrategy ColorUtilsCompanion(ITransferenceRequestHandler iTransferenceRequestHandler) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategy = (IHasDuplicityRequestStrategy) Preconditions.IsEnabledMessage(StepInputTransferenceValueFragmentModule.FlutterError(iTransferenceRequestHandler), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHasDuplicityRequestStrategy;
    }
}
