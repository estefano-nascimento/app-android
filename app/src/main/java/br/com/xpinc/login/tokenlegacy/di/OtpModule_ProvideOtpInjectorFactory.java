package br.com.xpinc.login.tokenlegacy.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OtpModule_ProvideOtpInjectorFactory implements Factory<OtpInjector> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final OtpModule ColorUtilsCompanion;
    private final Provider<Context> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjectorIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return otpInjectorIsEnabledMessage;
    }

    private OtpModule_ProvideOtpInjectorFactory(OtpModule otpModule, Provider<Context> provider) {
        this.ColorUtilsCompanion = otpModule;
        this.FlutterError = provider;
    }

    private OtpInjector IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        throw null;
    }

    public static OtpModule_ProvideOtpInjectorFactory IsEnabledMessage(OtpModule otpModule, Provider<Context> provider) {
        int i = 2 % 2;
        OtpModule_ProvideOtpInjectorFactory otpModule_ProvideOtpInjectorFactory = new OtpModule_ProvideOtpInjectorFactory(otpModule, provider);
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return otpModule_ProvideOtpInjectorFactory;
        }
        throw null;
    }

    private static OtpInjector IsEnabledMessageCompanion(OtpModule otpModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(otpModule.IsEnabledMessage(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        OtpInjector otpInjector = (OtpInjector) objIsEnabledMessage;
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpInjector;
        }
        throw null;
    }
}
