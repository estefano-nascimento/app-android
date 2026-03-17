package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceToOtherOwnershipFormValidationStrategy_Factory implements Factory<TransferenceToOtherOwnershipFormValidationStrategy> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IDocumentValidationCommand> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransferenceToOtherOwnershipFormValidationStrategy transferenceToOtherOwnershipFormValidationStrategyIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return transferenceToOtherOwnershipFormValidationStrategyIsEnabledMessage;
    }

    private TransferenceToOtherOwnershipFormValidationStrategy IsEnabledMessage() {
        int i = 2 % 2;
        TransferenceToOtherOwnershipFormValidationStrategy transferenceToOtherOwnershipFormValidationStrategy = new TransferenceToOtherOwnershipFormValidationStrategy(this.IsEnabledMessage.get());
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceToOtherOwnershipFormValidationStrategy;
    }
}
