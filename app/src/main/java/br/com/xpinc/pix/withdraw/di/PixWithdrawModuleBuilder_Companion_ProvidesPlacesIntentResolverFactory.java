package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pix.withdraw.di.PixWithdrawModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PixWithdrawModuleBuilder_Companion_ProvidesPlacesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final PixWithdrawModuleBuilder.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    private IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion);
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtilsCompanion;
    }

    private static IntentResolver<?> ColorUtilsCompanion(PixWithdrawModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return intentResolver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
