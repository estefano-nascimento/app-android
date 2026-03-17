package br.com.xpinc.credit.rotativeloan.di.payment.partial;

import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RotativeLoanPaymentPartialActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private RotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory(Provider<RotativeLoanPaymentPartialActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static RotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory ColorUtils(Provider<RotativeLoanPaymentPartialActivity> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory rotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory = new RotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory(provider);
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanPaymentPartialModule_ProvidePaymentPartialQualifierFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(RotativeLoanPaymentPartialModule.IsEnabledMessage(rotativeLoanPaymentPartialActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
