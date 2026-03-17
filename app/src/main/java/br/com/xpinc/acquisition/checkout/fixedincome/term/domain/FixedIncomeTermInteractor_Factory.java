package br.com.xpinc.acquisition.checkout.fixedincome.term.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.term.data.IFixedIncomeTermRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeTermInteractor_Factory implements Factory<FixedIncomeTermInteractor> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<IFixedIncomeTermRepository> IsEnabledMessage;
    private final Provider<AcquisitionScreenMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeTermInteractor fixedIncomeTermInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeTermInteractorIsEnabledMessageCompanion;
    }

    private FixedIncomeTermInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FixedIncomeTermInteractor fixedIncomeTermInteractor = new FixedIncomeTermInteractor(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return fixedIncomeTermInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
