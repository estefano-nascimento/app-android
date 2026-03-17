package br.com.xpinc.acquisition.base.domain.mapper.value.di;

import br.com.xpinc.acquisition.base.domain.mapper.value.di.AcquisitionValueMapperDependenciesModule;
import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionValueMapperDependenciesModule_Companion_ProvidePercentageFormatterFactory implements Factory<CommonsNumberFormatter> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AcquisitionValueMapperDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        CommonsNumberFormatter commonsNumberFormatterColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return commonsNumberFormatterColorUtilsCompanion;
    }

    private CommonsNumberFormatter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage);
        }
        ColorUtilsCompanion(this.IsEnabledMessage);
        throw null;
    }

    private static CommonsNumberFormatter ColorUtilsCompanion(AcquisitionValueMapperDependenciesModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatter = (CommonsNumberFormatter) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return commonsNumberFormatter;
    }
}
