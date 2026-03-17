package br.com.xpinc.finance.transference.ted.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class TransferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final TransferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory FlutterError = new TransferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        IntentResolver<?> intentResolverFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            intentResolverFlutterError = FlutterError();
            int i3 = 87 / 0;
        } else {
            intentResolverFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return intentResolverFlutterError;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return intentResolverColorUtils;
    }

    private static IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(TransferenceUsingAgencyAndAccountModuleBuilder.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }

    public static TransferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory transferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory = FlutterError;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return transferenceUsingAgencyAndAccountModuleBuilder_ProvidesIntentResolverFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
