package br.com.xpinc.credit.rotativeloan.di.payment.resume;

import br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanPaymentResumeModule_Companion_ProvidePaymentResumePaymentValueQualifierFactory implements Factory<String> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final RotativeLoanPaymentResumeModule.Companion ColorUtils;
    private final Provider<RotativeLoanPaymentResumeActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String FlutterError() {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.FlutterError.get());
            int i3 = 25 / 0;
        } else {
            strColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private static String ColorUtilsCompanion(RotativeLoanPaymentResumeModule.Companion companion, RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            companion.IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity);
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity);
        int i3 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }
}
