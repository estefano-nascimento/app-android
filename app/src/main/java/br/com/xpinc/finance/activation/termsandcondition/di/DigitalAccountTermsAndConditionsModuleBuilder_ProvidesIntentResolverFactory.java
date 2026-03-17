package br.com.xpinc.finance.activation.termsandcondition.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class DigitalAccountTermsAndConditionsModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final DigitalAccountTermsAndConditionsModuleBuilder_ProvidesIntentResolverFactory IsEnabledMessageCompanion = new DigitalAccountTermsAndConditionsModuleBuilder_ProvidesIntentResolverFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 103;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        IntentResolver<?> intentResolverIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            intentResolverIsEnabledMessage = IsEnabledMessage();
            int i3 = 36 / 0;
        } else {
            intentResolverIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtils + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return intentResolverIsEnabledMessage;
        }
        throw null;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(DigitalAccountTermsAndConditionsModuleBuilder.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return intentResolver;
    }

    public static DigitalAccountTermsAndConditionsModuleBuilder_ProvidesIntentResolverFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
