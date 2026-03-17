package br.com.xpinc.finance.activation.termsandcondition.di;

import br.com.xpinc.finance.activation.termsandcondition.di.DigitalAccountTermsAndConditionsModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountTermsAndConditionsModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DigitalAccountTermsAndConditionsModuleBuilder.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return intentResolverColorUtils;
        }
        throw null;
    }

    private IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtils;
    }

    private static IntentResolver<?> ColorUtils(DigitalAccountTermsAndConditionsModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }
}
