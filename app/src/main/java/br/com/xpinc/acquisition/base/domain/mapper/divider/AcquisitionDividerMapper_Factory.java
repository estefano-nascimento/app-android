package br.com.xpinc.acquisition.base.domain.mapper.divider;

import br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDividerMapper_Factory implements Factory<AcquisitionDividerMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtilsCompanion;
    private final Provider<AcquisitionBoundsMapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDividerMapper acquisitionDividerMapperFlutterError = FlutterError();
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return acquisitionDividerMapperFlutterError;
    }

    private AcquisitionDividerMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionDividerMapper acquisitionDividerMapper = new AcquisitionDividerMapper(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDividerMapper;
    }
}
