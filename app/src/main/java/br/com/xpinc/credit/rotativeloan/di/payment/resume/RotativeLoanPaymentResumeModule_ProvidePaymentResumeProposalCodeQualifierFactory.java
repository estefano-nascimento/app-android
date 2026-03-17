package br.com.xpinc.credit.rotativeloan.di.payment.resume;

import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanPaymentResumeActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return strIsEnabledMessage;
    }

    private RotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory(Provider<RotativeLoanPaymentResumeActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    public static RotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory IsEnabledMessageCompanion(Provider<RotativeLoanPaymentResumeActivity> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory rotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory = new RotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory(provider);
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeModule_ProvidePaymentResumeProposalCodeQualifierFactory;
        }
        throw null;
    }

    private static String ColorUtilsCompanion(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(RotativeLoanPaymentResumeModule.ColorUtils(rotativeLoanPaymentResumeActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return str;
    }
}
