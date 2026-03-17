package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountWithdrawalContextRequestStrategy_Factory implements Factory<DigitalAccountWithdrawalContextRequestStrategy> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWithdrawalContextRequestStrategy digitalAccountWithdrawalContextRequestStrategyFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWithdrawalContextRequestStrategyFlutterError;
    }

    private DigitalAccountWithdrawalContextRequestStrategy_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.IsEnabledMessage = provider;
    }

    private DigitalAccountWithdrawalContextRequestStrategy FlutterError() {
        int i = 2 % 2;
        DigitalAccountWithdrawalContextRequestStrategy digitalAccountWithdrawalContextRequestStrategy = new DigitalAccountWithdrawalContextRequestStrategy(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountWithdrawalContextRequestStrategy;
        }
        throw null;
    }

    public static DigitalAccountWithdrawalContextRequestStrategy_Factory IsEnabledMessage(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        DigitalAccountWithdrawalContextRequestStrategy_Factory digitalAccountWithdrawalContextRequestStrategy_Factory = new DigitalAccountWithdrawalContextRequestStrategy_Factory(provider);
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWithdrawalContextRequestStrategy_Factory;
    }
}
