package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class BankContactsContactsModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final BankContactsContactsModuleBuilder_ProvidesIntentResolverFactory FlutterError = new BankContactsContactsModuleBuilder_ProvidesIntentResolverFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessage + 45;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessage;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (IntentResolver) Preconditions.IsEnabledMessage(BankContactsContactsModuleBuilder.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BankContactsContactsModuleBuilder_ProvidesIntentResolverFactory FlutterError() {
        BankContactsContactsModuleBuilder_ProvidesIntentResolverFactory bankContactsContactsModuleBuilder_ProvidesIntentResolverFactory;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            bankContactsContactsModuleBuilder_ProvidesIntentResolverFactory = FlutterError;
            int i4 = 31 / 0;
        } else {
            bankContactsContactsModuleBuilder_ProvidesIntentResolverFactory = FlutterError;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return bankContactsContactsModuleBuilder_ProvidesIntentResolverFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
