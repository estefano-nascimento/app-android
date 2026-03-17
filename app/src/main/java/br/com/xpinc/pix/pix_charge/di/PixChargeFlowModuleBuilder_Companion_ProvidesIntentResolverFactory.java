package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pix.pix_charge.di.PixChargeFlowModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PixChargeFlowModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final PixChargeFlowModuleBuilder.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return intentResolverIsEnabledMessage;
    }

    private IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion(PixChargeFlowModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (IntentResolver) objIsEnabledMessage;
        }
        throw null;
    }
}
