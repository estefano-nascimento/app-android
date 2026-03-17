package br.com.xpinc.credit.rotativeloan.di.payment.options;

import br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RotativeLoanPaymentOptionsActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private RotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory(Provider<RotativeLoanPaymentOptionsActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private String ColorUtilsCompanion() {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
            int i3 = 59 / 0;
        } else {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static RotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory ColorUtilsCompanion(Provider<RotativeLoanPaymentOptionsActivity> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory rotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory = new RotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory(provider);
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsModule_ProvidePaymentOptionsQualifierFactory;
    }

    private static String IsEnabledMessageCompanion(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(RotativeLoanPaymentOptionsModule.IsEnabledMessageCompanion(rotativeLoanPaymentOptionsActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
