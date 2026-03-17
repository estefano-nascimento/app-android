package br.com.xp.carteira.di;

import br.com.xpinc.credit.commons.CreditConfig;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseAppModule_ProvideCreditConfigFactory implements Factory<CreditConfig> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SelectedFlavor> ColorUtilsCompanion;
    private final BaseAppModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreditConfig creditConfigFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return creditConfigFlutterError;
    }

    private CreditConfig FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreditConfig creditConfigFlutterError = FlutterError(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return creditConfigFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static CreditConfig FlutterError(BaseAppModule baseAppModule, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreditConfig creditConfig = (CreditConfig) Preconditions.IsEnabledMessage(baseAppModule.ColorUtils(selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return creditConfig;
    }
}
