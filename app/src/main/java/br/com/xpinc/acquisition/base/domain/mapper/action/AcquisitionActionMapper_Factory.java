package br.com.xpinc.acquisition.base.domain.mapper.action;

import br.com.xpinc.acquisition.base.domain.mapper.requestbody.AcquisitionRequestBodyMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionActionMapper_Factory implements Factory<AcquisitionActionMapper> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<AcquisitionRequestBodyMapper> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionMapper acquisitionActionMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return acquisitionActionMapperIsEnabledMessageCompanion;
    }

    private AcquisitionActionMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionActionMapper acquisitionActionMapper = new AcquisitionActionMapper(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionActionMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
