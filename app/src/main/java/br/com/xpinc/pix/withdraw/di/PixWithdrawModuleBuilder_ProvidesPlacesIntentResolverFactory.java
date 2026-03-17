package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final PixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory IsEnabledMessageCompanion = new PixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    static {
        int i = FlutterError + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessage;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (IntentResolver) Preconditions.IsEnabledMessage(PixWithdrawModuleBuilder.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i3 = 73 / 0;
        return (IntentResolver) Preconditions.IsEnabledMessage(PixWithdrawModuleBuilder.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static PixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory pixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory = IsEnabledMessageCompanion;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawModuleBuilder_ProvidesPlacesIntentResolverFactory;
    }
}
