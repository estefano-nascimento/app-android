package br.com.xpinc.pix.pix_receipts.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pix.pix_receipts.di.PixReceiptModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PixReceiptModuleBuilder_Companion_ProvidesReceiptIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final PixReceiptModuleBuilder.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return intentResolverIsEnabledMessage;
    }

    private IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils(this.IsEnabledMessageCompanion);
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return intentResolverColorUtils;
        }
        throw null;
    }

    private static IntentResolver<?> ColorUtils(PixReceiptModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (IntentResolver) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
