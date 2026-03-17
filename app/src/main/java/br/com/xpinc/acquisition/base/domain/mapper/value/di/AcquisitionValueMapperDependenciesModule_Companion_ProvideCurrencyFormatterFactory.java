package br.com.xpinc.acquisition.base.domain.mapper.value.di;

import br.com.xpinc.acquisition.base.domain.mapper.value.di.AcquisitionValueMapperDependenciesModule;
import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionValueMapperDependenciesModule_Companion_ProvideCurrencyFormatterFactory implements Factory<CommonsNumberFormatter> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AcquisitionValueMapperDependenciesModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return commonsNumberFormatterIsEnabledMessage;
    }

    private CommonsNumberFormatter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterColorUtils = ColorUtils(this.IsEnabledMessageCompanion);
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return commonsNumberFormatterColorUtils;
        }
        throw null;
    }

    private static CommonsNumberFormatter ColorUtils(AcquisitionValueMapperDependenciesModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (CommonsNumberFormatter) objIsEnabledMessage;
        }
        int i4 = 56 / 0;
        return (CommonsNumberFormatter) objIsEnabledMessage;
    }
}
