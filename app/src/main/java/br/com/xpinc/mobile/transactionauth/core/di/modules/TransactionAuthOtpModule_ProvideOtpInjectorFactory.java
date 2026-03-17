package br.com.xpinc.mobile.transactionauth.core.di.modules;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import br.com.xpinc.mobile.transactionauth.core.schedulers.AppSchedulers;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthOtpModule_ProvideOtpInjectorFactory implements Factory<OtpInjector> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Context> FlutterError;
    private final TransactionAuthOtpModule IsEnabledMessage;
    private final Provider<AppSchedulers> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjectorFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return otpInjectorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private OtpInjector FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
            throw null;
        }
        OtpInjector otpInjectorColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtils + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return otpInjectorColorUtils;
    }

    private static OtpInjector ColorUtils(TransactionAuthOtpModule transactionAuthOtpModule, Context context, AppSchedulers appSchedulers) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpInjector otpInjector = (OtpInjector) Preconditions.IsEnabledMessage(transactionAuthOtpModule.ColorUtilsCompanion(context, appSchedulers), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpInjector;
    }
}
