package br.com.xpinc.credit.rotativeloan.di.payment.options;

import br.com.xpinc.credit.rotativeloan.di.payment.options.RotativeLoanPaymentOptionsModule;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanPaymentOptionsModule_Companion_ProvidePaymentOptionsQualifierFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RotativeLoanPaymentOptionsActivity> FlutterError;
    private final RotativeLoanPaymentOptionsModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtils + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return strColorUtilsCompanion;
    }

    private static String ColorUtilsCompanion(RotativeLoanPaymentOptionsModule.Companion companion, RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(rotativeLoanPaymentOptionsActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
