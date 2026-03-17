package br.com.xpinc.treasury.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryConfirmationInteractor_Factory implements Factory<TreasuryConfirmationInteractor> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO>> ColorUtils;
    private final Provider<AcquisitionScreenMapper> ColorUtilsCompanion;
    private final Provider<ITreasuryConfirmationRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryConfirmationInteractor treasuryConfirmationInteractorIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return treasuryConfirmationInteractorIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryConfirmationInteractor IsEnabledMessage() {
        int i = 2 % 2;
        TreasuryConfirmationInteractor treasuryConfirmationInteractor = new TreasuryConfirmationInteractor(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return treasuryConfirmationInteractor;
    }
}
