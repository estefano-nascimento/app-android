package br.com.xpinc.login.tokenlegacy.di;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OtpModule_ProvideOtpGeneratorFactory implements Factory<OtpGenerator> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final OtpModule ColorUtilsCompanion;
    private final Provider<OtpInjector> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGeneratorColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpGeneratorColorUtils;
    }

    private OtpModule_ProvideOtpGeneratorFactory(OtpModule otpModule, Provider<OtpInjector> provider) {
        this.ColorUtilsCompanion = otpModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private OtpGenerator ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGeneratorColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return otpGeneratorColorUtils;
    }

    public static OtpModule_ProvideOtpGeneratorFactory IsEnabledMessage(OtpModule otpModule, Provider<OtpInjector> provider) {
        int i = 2 % 2;
        OtpModule_ProvideOtpGeneratorFactory otpModule_ProvideOtpGeneratorFactory = new OtpModule_ProvideOtpGeneratorFactory(otpModule, provider);
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return otpModule_ProvideOtpGeneratorFactory;
    }

    private static OtpGenerator ColorUtils(OtpModule otpModule, OtpInjector otpInjector) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGenerator = (OtpGenerator) Preconditions.IsEnabledMessage(otpModule.ColorUtilsCompanion(otpInjector), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return otpGenerator;
        }
        throw null;
    }
}
