package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final PixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory FlutterError = new PixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(PixWithdrawModuleBuilder.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }

    public static PixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory pixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory = FlutterError;
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawModuleBuilder_ProvidesSearchIntentResolverFactory;
    }
}
