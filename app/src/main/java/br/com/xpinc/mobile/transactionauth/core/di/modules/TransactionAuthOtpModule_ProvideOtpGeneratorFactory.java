package br.com.xpinc.mobile.transactionauth.core.di.modules;

import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthOtpModule_ProvideOtpGeneratorFactory implements Factory<OtpGenerator> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final TransactionAuthOtpModule IsEnabledMessage;
    private final Provider<OtpInjector> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        OtpGenerator otpGeneratorIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            otpGeneratorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 40 / 0;
        } else {
            otpGeneratorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return otpGeneratorIsEnabledMessageCompanion;
    }

    private OtpGenerator IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static OtpGenerator IsEnabledMessage(TransactionAuthOtpModule transactionAuthOtpModule, OtpInjector otpInjector) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGenerator = (OtpGenerator) Preconditions.IsEnabledMessage(transactionAuthOtpModule.IsEnabledMessageCompanion(otpInjector), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return otpGenerator;
    }
}
