package br.com.xpinc.finance.activation.advertisement.di;

import br.com.xpinc.finance.activation.advertisement.di.DigitalAccountAdvertisementModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountAdvertisementModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DigitalAccountAdvertisementModuleBuilder.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        IntentResolver<?> intentResolverColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            intentResolverColorUtils = ColorUtils();
            int i3 = 47 / 0;
        } else {
            intentResolverColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtils;
    }

    private IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtilsCompanion;
    }

    private static IntentResolver<?> ColorUtilsCompanion(DigitalAccountAdvertisementModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }
}
