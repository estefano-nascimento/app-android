package br.com.xpinc.acquisition.base.domain.mapper.value.di;

import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionValueMapperDependenciesModule_ProvideCurrencyFormatterFactory implements Factory<CommonsNumberFormatter> {
    private static final AcquisitionValueMapperDependenciesModule_ProvideCurrencyFormatterFactory ColorUtils = new AcquisitionValueMapperDependenciesModule_ProvideCurrencyFormatterFactory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return commonsNumberFormatterIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 29;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static CommonsNumberFormatter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return commonsNumberFormatterColorUtils;
    }

    private static CommonsNumberFormatter ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        CommonsNumberFormatter commonsNumberFormatter = (CommonsNumberFormatter) Preconditions.IsEnabledMessage(AcquisitionValueMapperDependenciesModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return commonsNumberFormatter;
    }
}
