package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AntiFraudOtpChannelModule_ProvideOtpInjectorFactory implements Factory<OtpInjector> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> contextProvider;
    private final AntiFraudOtpChannelModule module;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjector = get();
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return otpInjector;
    }

    public AntiFraudOtpChannelModule_ProvideOtpInjectorFactory(AntiFraudOtpChannelModule antiFraudOtpChannelModule, Provider<Context> provider) {
        this.module = antiFraudOtpChannelModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public final OtpInjector get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjectorProvideOtpInjector = provideOtpInjector(this.module, this.contextProvider.get());
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpInjectorProvideOtpInjector;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntiFraudOtpChannelModule_ProvideOtpInjectorFactory create(AntiFraudOtpChannelModule antiFraudOtpChannelModule, Provider<Context> provider) {
        int i = 2 % 2;
        AntiFraudOtpChannelModule_ProvideOtpInjectorFactory antiFraudOtpChannelModule_ProvideOtpInjectorFactory = new AntiFraudOtpChannelModule_ProvideOtpInjectorFactory(antiFraudOtpChannelModule, provider);
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudOtpChannelModule_ProvideOtpInjectorFactory;
    }

    public static OtpInjector provideOtpInjector(AntiFraudOtpChannelModule antiFraudOtpChannelModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjector = (OtpInjector) Preconditions.IsEnabledMessage(antiFraudOtpChannelModule.provideOtpInjector(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return otpInjector;
    }
}
