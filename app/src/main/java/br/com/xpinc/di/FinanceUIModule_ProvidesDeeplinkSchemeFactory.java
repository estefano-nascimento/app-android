package br.com.xpinc.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FinanceUIModule_ProvidesDeeplinkSchemeFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceUIModule_ProvidesDeeplinkSchemeFactory(Provider<Context> provider) {
        this.ColorUtils = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    public static FinanceUIModule_ProvidesDeeplinkSchemeFactory ColorUtils(Provider<Context> provider) {
        int i = 2 % 2;
        FinanceUIModule_ProvidesDeeplinkSchemeFactory financeUIModule_ProvidesDeeplinkSchemeFactory = new FinanceUIModule_ProvidesDeeplinkSchemeFactory(provider);
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return financeUIModule_ProvidesDeeplinkSchemeFactory;
    }

    public static String IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(FinanceUIModule.ColorUtilsCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        int i5 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return str;
    }
}
