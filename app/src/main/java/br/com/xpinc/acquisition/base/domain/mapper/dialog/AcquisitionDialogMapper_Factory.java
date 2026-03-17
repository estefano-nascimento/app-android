package br.com.xpinc.acquisition.base.domain.mapper.dialog;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDialogMapper_Factory implements Factory<AcquisitionDialogMapper> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionDialogMapper acquisitionDialogMapperIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionDialogMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 79 / 0;
        } else {
            acquisitionDialogMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDialogMapperIsEnabledMessageCompanion;
    }

    private AcquisitionDialogMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionDialogMapper acquisitionDialogMapper = new AcquisitionDialogMapper(this.ColorUtils.get());
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 9 / 0;
        }
        return acquisitionDialogMapper;
    }
}
