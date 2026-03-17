package br.com.xpinc.credit.rotativeloan.di.payment.partial;

import br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanPaymentPartialModule_Companion_ProvidePaymentPartialQualifierFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final RotativeLoanPaymentPartialModule.Companion ColorUtilsCompanion;
    private final Provider<RotativeLoanPaymentPartialActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return strIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private String IsEnabledMessage() {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
            int i3 = 82 / 0;
        } else {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private static String IsEnabledMessageCompanion(RotativeLoanPaymentPartialModule.Companion companion, RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(rotativeLoanPaymentPartialActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
