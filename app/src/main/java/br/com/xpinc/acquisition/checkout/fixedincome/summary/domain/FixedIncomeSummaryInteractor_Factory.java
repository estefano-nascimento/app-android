package br.com.xpinc.acquisition.checkout.fixedincome.summary.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryInteractor_Factory implements Factory<FixedIncomeSummaryInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<AcquisitionScreenMapper> FlutterError;
    private final Provider<FixedIncomeSummaryRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private FixedIncomeSummaryInteractor IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeSummaryInteractor fixedIncomeSummaryInteractor = new FixedIncomeSummaryInteractor(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeSummaryInteractor;
    }
}
