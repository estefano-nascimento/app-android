package br.com.xpinc.acquisition.base.domain.mapper.button;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEcommerceMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionButtonMapper_Factory implements Factory<AcquisitionButtonMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<AcquisitionAnalyticsEcommerceMapper> FlutterError;
    private final Provider<AcquisitionComponentStylesMapper> IsEnabledMessage;
    private final Provider<AcquisitionActionMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private AcquisitionButtonMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionButtonMapper acquisitionButtonMapper = new AcquisitionButtonMapper(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return acquisitionButtonMapper;
    }
}
