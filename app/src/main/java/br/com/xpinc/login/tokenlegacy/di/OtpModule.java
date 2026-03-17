package br.com.xpinc.login.tokenlegacy.di;

import android.content.Context;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.DefaultSchedulerProvider;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.di.TokenStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/di/OtpModule;", "", "<init>", "()V", "Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;", "p0", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "ColorUtilsCompanion", "(Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;)Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "FlutterError", "(Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;)Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "(Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;)Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "Landroid/content/Context;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "IsEnabledMessage", "(Landroid/content/Context;)Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class OtpModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    public final OtpGenerator ColorUtilsCompanion(OtpInjector p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OtpGenerator otpGeneratorFlutterError = p0.FlutterError();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return otpGeneratorFlutterError;
    }

    @Provides
    public final LocalStorageInjector FlutterError(ProvideSharedPreferences p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LocalStorageInjector localStorageInjector = new LocalStorageInjector(p0.ColorUtils());
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return localStorageInjector;
    }

    @Provides
    public final XpTokenStorageInteractor FlutterError(LocalStorageInjector p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpTokenStorageInteractor xpTokenStorageInteractorFlutterError = new TokenStorageInjector(p0).FlutterError();
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return xpTokenStorageInteractorFlutterError;
        }
        throw null;
    }

    @Provides
    public final ProvideSharedPreferences IsEnabledMessageCompanion(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ProvideSharedPreferences provideSharedPreferences = new ProvideSharedPreferences(p0);
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return provideSharedPreferences;
        }
        throw null;
    }

    @Provides
    public final OtpInjector IsEnabledMessage(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        Scheduler schedulerColorUtilsCompanion2 = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion2, "");
        OtpInjector otpInjector = new OtpInjector(compositeDisposable, new DefaultSchedulerProvider(schedulerColorUtilsCompanion, schedulerColorUtilsCompanion2), new ProvideSharedPreferences(p0).ColorUtils());
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return otpInjector;
    }
}
