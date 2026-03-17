package br.com.xpinc.credit.rotativeloan.di.payment.resume;

import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory implements Factory<String> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RotativeLoanPaymentResumeActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return strColorUtilsCompanion;
    }

    private RotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory(Provider<RotativeLoanPaymentResumeActivity> provider) {
        this.ColorUtils = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        throw null;
    }

    public static RotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory ColorUtilsCompanion(Provider<RotativeLoanPaymentResumeActivity> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory rotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory = new RotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory(provider);
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeModule_ProvidePaymentResumePaymentValueQualifierFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String FlutterError(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = RotativeLoanPaymentResumeModule.FlutterError(rotativeLoanPaymentResumeActivity);
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return strFlutterError;
    }
}
