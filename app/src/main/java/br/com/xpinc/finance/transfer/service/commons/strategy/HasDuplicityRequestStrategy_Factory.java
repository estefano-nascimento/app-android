package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.From;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class HasDuplicityRequestStrategy_Factory implements Factory<HasDuplicityRequestStrategy> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> FlutterError;
    private final Provider<From> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HasDuplicityRequestStrategy hasDuplicityRequestStrategyIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return hasDuplicityRequestStrategyIsEnabledMessage;
    }

    private HasDuplicityRequestStrategy IsEnabledMessage() {
        int i = 2 % 2;
        HasDuplicityRequestStrategy hasDuplicityRequestStrategy = new HasDuplicityRequestStrategy(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return hasDuplicityRequestStrategy;
    }
}
