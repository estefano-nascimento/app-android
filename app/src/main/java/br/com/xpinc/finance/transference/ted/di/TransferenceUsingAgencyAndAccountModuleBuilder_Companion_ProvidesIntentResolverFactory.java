package br.com.xpinc.finance.transference.ted.di;

import br.com.xpinc.finance.transference.ted.di.TransferenceUsingAgencyAndAccountModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final TransferenceUsingAgencyAndAccountModuleBuilder.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessage;
    }

    private IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils(this.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return intentResolverColorUtils;
        }
        throw null;
    }

    private static IntentResolver<?> ColorUtils(TransferenceUsingAgencyAndAccountModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }
}
