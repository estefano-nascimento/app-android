package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PixChargeFlowModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final PixChargeFlowModuleBuilder_ProvidesIntentResolverFactory IsEnabledMessage = new PixChargeFlowModuleBuilder_ProvidesIntentResolverFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 125;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return intentResolverColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (IntentResolver) Preconditions.IsEnabledMessage(PixChargeFlowModuleBuilder.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i3 = 97 / 0;
        return (IntentResolver) Preconditions.IsEnabledMessage(PixChargeFlowModuleBuilder.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static PixChargeFlowModuleBuilder_ProvidesIntentResolverFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixChargeFlowModuleBuilder_ProvidesIntentResolverFactory pixChargeFlowModuleBuilder_ProvidesIntentResolverFactory = IsEnabledMessage;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixChargeFlowModuleBuilder_ProvidesIntentResolverFactory;
    }
}
