package br.com.xpinc.treasury.summary.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.summary.data.ITreasurySummaryRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryInteractor_Factory implements Factory<TreasurySummaryInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionScreenVO>> ColorUtilsCompanion;
    private final Provider<ITreasurySummaryRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasurySummaryInteractor treasurySummaryInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return treasurySummaryInteractorIsEnabledMessageCompanion;
    }

    private TreasurySummaryInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TreasurySummaryInteractor treasurySummaryInteractor = new TreasurySummaryInteractor(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return treasurySummaryInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
