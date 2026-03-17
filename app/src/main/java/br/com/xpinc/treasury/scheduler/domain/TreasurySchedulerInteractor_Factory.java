package br.com.xpinc.treasury.scheduler.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySchedulerInteractor_Factory implements Factory<TreasurySchedulerInteractor> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ITreasurySchedulerRepository> ColorUtils;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionScreenVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasurySchedulerInteractor treasurySchedulerInteractorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasurySchedulerInteractorColorUtilsCompanion;
    }

    private TreasurySchedulerInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        TreasurySchedulerInteractor treasurySchedulerInteractor = new TreasurySchedulerInteractor(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return treasurySchedulerInteractor;
    }
}
