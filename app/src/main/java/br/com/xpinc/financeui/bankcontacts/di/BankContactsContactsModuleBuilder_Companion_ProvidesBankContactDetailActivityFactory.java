package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.di.BankContactsContactsModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class BankContactsContactsModuleBuilder_Companion_ProvidesBankContactDetailActivityFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final BankContactsContactsModuleBuilder.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    private IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtils);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverFlutterError = FlutterError(this.ColorUtils);
        int i3 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverFlutterError;
    }

    private static IntentResolver<?> FlutterError(BankContactsContactsModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return intentResolver;
        }
        throw null;
    }
}
