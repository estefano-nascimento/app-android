package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AntiFraudOtpChannelModule_ProvideOtpGeneratorFactory implements Factory<OtpGenerator> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final AntiFraudOtpChannelModule module;
    private final Provider<OtpInjector> otpInjectorProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        OtpGenerator otpGenerator;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            otpGenerator = get();
            int i3 = 26 / 0;
        } else {
            otpGenerator = get();
        }
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpGenerator;
    }

    public AntiFraudOtpChannelModule_ProvideOtpGeneratorFactory(AntiFraudOtpChannelModule antiFraudOtpChannelModule, Provider<OtpInjector> provider) {
        this.module = antiFraudOtpChannelModule;
        this.otpInjectorProvider = provider;
    }

    @Override // javax.inject.Provider
    public final OtpGenerator get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            provideOtpGenerator(this.module, this.otpInjectorProvider.get());
            obj.hashCode();
            throw null;
        }
        OtpGenerator otpGeneratorProvideOtpGenerator = provideOtpGenerator(this.module, this.otpInjectorProvider.get());
        int i3 = ColorUtils + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return otpGeneratorProvideOtpGenerator;
        }
        throw null;
    }

    public static AntiFraudOtpChannelModule_ProvideOtpGeneratorFactory create(AntiFraudOtpChannelModule antiFraudOtpChannelModule, Provider<OtpInjector> provider) {
        int i = 2 % 2;
        AntiFraudOtpChannelModule_ProvideOtpGeneratorFactory antiFraudOtpChannelModule_ProvideOtpGeneratorFactory = new AntiFraudOtpChannelModule_ProvideOtpGeneratorFactory(antiFraudOtpChannelModule, provider);
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return antiFraudOtpChannelModule_ProvideOtpGeneratorFactory;
    }

    public static OtpGenerator provideOtpGenerator(AntiFraudOtpChannelModule antiFraudOtpChannelModule, OtpInjector otpInjector) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGenerator = (OtpGenerator) Preconditions.IsEnabledMessage(antiFraudOtpChannelModule.provideOtpGenerator(otpInjector), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return otpGenerator;
    }
}
