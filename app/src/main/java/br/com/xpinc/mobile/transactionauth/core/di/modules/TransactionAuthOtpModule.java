package br.com.xpinc.mobile.transactionauth.core.di.modules;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.DefaultSchedulerProvider;
import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.di.TokenStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.TransactionAuthAppSchedulersQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.otp.TransactionAuthLocalStorageInjectorQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.otp.TransactionAuthOtpGeneratorQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.otp.TransactionAuthOtpInjectorQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.otp.TransactionAuthProvideSharedPreferencesQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.otp.TransactionAuthTokenStorageInjectorQualifier;
import br.com.xpinc.mobile.transactionauth.core.schedulers.AppSchedulers;
import dagger.Module;
import dagger.Provides;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u000b\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/core/di/modules/TransactionAuthOtpModule;", "", "<init>", "()V", "Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;", "p0", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;)Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;)Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "(Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;)Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "Landroid/content/Context;", "FlutterError", "(Landroid/content/Context;)Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "Lbr/com/xpinc/mobile/transactionauth/core/schedulers/AppSchedulers;", "p1", "(Landroid/content/Context;Lbr/com/xpinc/mobile/transactionauth/core/schedulers/AppSchedulers;)Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class TransactionAuthOtpModule {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Provides
    @TransactionAuthOtpGeneratorQualifier
    public final OtpGenerator IsEnabledMessageCompanion(@TransactionAuthOtpInjectorQualifier OtpInjector p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OtpGenerator otpGeneratorFlutterError = p0.FlutterError();
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return otpGeneratorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @TransactionAuthTokenStorageInjectorQualifier
    public final XpTokenStorageInteractor ColorUtilsCompanion(@TransactionAuthLocalStorageInjectorQualifier LocalStorageInjector p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpTokenStorageInteractor xpTokenStorageInteractorFlutterError = new TokenStorageInjector(p0).FlutterError();
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
        return xpTokenStorageInteractorFlutterError;
    }

    @Provides
    @TransactionAuthLocalStorageInjectorQualifier
    public final LocalStorageInjector ColorUtilsCompanion(@TransactionAuthProvideSharedPreferencesQualifier ProvideSharedPreferences p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LocalStorageInjector localStorageInjector = new LocalStorageInjector(p0.ColorUtils());
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return localStorageInjector;
    }

    @Provides
    @TransactionAuthProvideSharedPreferencesQualifier
    public final ProvideSharedPreferences FlutterError(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ProvideSharedPreferences provideSharedPreferences = new ProvideSharedPreferences(p0);
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return provideSharedPreferences;
    }

    @Provides
    @TransactionAuthOtpInjectorQualifier
    public final OtpInjector ColorUtilsCompanion(Context p0, @TransactionAuthAppSchedulersQualifier AppSchedulers p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        OtpInjector otpInjector = new OtpInjector(new CompositeDisposable(), new DefaultSchedulerProvider(p1.IsEnabledMessageCompanion(), p1.FlutterError()), new ProvideSharedPreferences(p0).ColorUtils());
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return otpInjector;
    }
}
