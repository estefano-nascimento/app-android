package br.com.xpinc.finance.activation.advertisement.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class DigitalAccountAdvertisementModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static final DigitalAccountAdvertisementModuleBuilder_ProvidesIntentResolverFactory ColorUtilsCompanion = new DigitalAccountAdvertisementModuleBuilder_ProvidesIntentResolverFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return intentResolverIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 93;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 33 / 0;
        }
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(DigitalAccountAdvertisementModuleBuilder.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return intentResolver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountAdvertisementModuleBuilder_ProvidesIntentResolverFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
