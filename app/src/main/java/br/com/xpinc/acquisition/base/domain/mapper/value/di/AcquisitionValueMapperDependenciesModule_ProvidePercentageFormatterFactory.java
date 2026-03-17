package br.com.xpinc.acquisition.base.domain.mapper.value.di;

import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionValueMapperDependenciesModule_ProvidePercentageFormatterFactory implements Factory<CommonsNumberFormatter> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final AcquisitionValueMapperDependenciesModule_ProvidePercentageFormatterFactory FlutterError = new AcquisitionValueMapperDependenciesModule_ProvidePercentageFormatterFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return commonsNumberFormatterColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 123;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 99 / 0;
        }
    }

    private static CommonsNumberFormatter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return commonsNumberFormatterColorUtils;
    }

    private static CommonsNumberFormatter ColorUtils() {
        CommonsNumberFormatter commonsNumberFormatter;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            commonsNumberFormatter = (CommonsNumberFormatter) Preconditions.IsEnabledMessage(AcquisitionValueMapperDependenciesModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
            int i3 = 98 / 0;
        } else {
            commonsNumberFormatter = (CommonsNumberFormatter) Preconditions.IsEnabledMessage(AcquisitionValueMapperDependenciesModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return commonsNumberFormatter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
