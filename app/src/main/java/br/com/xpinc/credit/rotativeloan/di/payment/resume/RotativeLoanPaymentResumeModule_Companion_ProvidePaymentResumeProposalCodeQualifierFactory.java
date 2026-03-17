package br.com.xpinc.credit.rotativeloan.di.payment.resume;

import br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanPaymentResumeModule_Companion_ProvidePaymentResumeProposalCodeQualifierFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RotativeLoanPaymentResumeActivity> ColorUtils;
    private final RotativeLoanPaymentResumeModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtils = ColorUtils();
            int i3 = 82 / 0;
        } else {
            strColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(RotativeLoanPaymentResumeModule.Companion companion, RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(rotativeLoanPaymentResumeActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
