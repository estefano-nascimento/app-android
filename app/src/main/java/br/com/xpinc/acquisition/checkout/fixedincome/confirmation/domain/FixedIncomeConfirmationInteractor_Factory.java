package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.IFixedIncomeConfirmationRepository;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeConfirmationInteractor_Factory implements Factory<FixedIncomeConfirmationInteractor> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IFixedIncomeConfirmationRepository> ColorUtils;
    private final Provider<IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO>> ColorUtilsCompanion;
    private final Provider<AcquisitionScreenMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractorIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeConfirmationInteractorIsEnabledMessage;
    }

    private FixedIncomeConfirmationInteractor IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor = new FixedIncomeConfirmationInteractor(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return fixedIncomeConfirmationInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
