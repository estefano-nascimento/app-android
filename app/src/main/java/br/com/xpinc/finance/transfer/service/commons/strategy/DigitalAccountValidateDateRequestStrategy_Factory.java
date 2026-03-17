package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountValidateDateRequestStrategy_Factory implements Factory<DigitalAccountValidateDateRequestStrategy> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        DigitalAccountValidateDateRequestStrategy digitalAccountValidateDateRequestStrategyColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountValidateDateRequestStrategyColorUtils;
    }

    private DigitalAccountValidateDateRequestStrategy_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private DigitalAccountValidateDateRequestStrategy ColorUtils() {
        int i = 2 % 2;
        DigitalAccountValidateDateRequestStrategy digitalAccountValidateDateRequestStrategy = new DigitalAccountValidateDateRequestStrategy(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountValidateDateRequestStrategy;
    }

    public static DigitalAccountValidateDateRequestStrategy_Factory ColorUtilsCompanion(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        DigitalAccountValidateDateRequestStrategy_Factory digitalAccountValidateDateRequestStrategy_Factory = new DigitalAccountValidateDateRequestStrategy_Factory(provider);
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountValidateDateRequestStrategy_Factory;
    }
}
