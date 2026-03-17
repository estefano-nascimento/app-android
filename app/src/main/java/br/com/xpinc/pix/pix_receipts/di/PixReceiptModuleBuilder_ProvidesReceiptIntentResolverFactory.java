package br.com.xpinc.pix.pix_receipts.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final PixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory FlutterError = new PixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return intentResolverColorUtilsCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return intentResolverColorUtils;
        }
        throw null;
    }

    private static IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(PixReceiptModuleBuilder.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtils + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return intentResolver;
        }
        obj.hashCode();
        throw null;
    }

    public static PixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        PixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory pixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory = FlutterError;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptModuleBuilder_ProvidesReceiptIntentResolverFactory;
    }
}
