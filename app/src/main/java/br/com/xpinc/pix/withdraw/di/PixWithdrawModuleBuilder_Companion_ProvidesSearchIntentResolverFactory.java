package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pix.withdraw.di.PixWithdrawModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PixWithdrawModuleBuilder_Companion_ProvidesSearchIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PixWithdrawModuleBuilder.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtilsCompanion;
    }

    private IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtils);
        }
        IsEnabledMessageCompanion(this.ColorUtils);
        throw null;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion(PixWithdrawModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }
}
