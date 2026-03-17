package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class BankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static final BankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory ColorUtilsCompanion = new BankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return intentResolverIsEnabledMessage;
    }

    static {
        int i = FlutterError + 19;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtilsCompanion;
    }

    private static IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(BankContactsContactsModuleBuilder.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }

    public static BankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        BankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory bankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory = ColorUtilsCompanion;
        int i4 = i3 + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactsContactsModuleBuilder_ProvidesBankContactDetailActivityFactory;
        }
        obj.hashCode();
        throw null;
    }
}
