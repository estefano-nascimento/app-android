package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import android.content.Context;
import br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.DefaultSchedulerProvider;
import br.com.xpinc.login.tokenlegacy.di.OtpInjector;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntiFraudOtpChannelModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;", "provideOtpInjector", "(Landroid/content/Context;)Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;", "otpInjector", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "provideOtpGenerator", "(Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;)Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class AntiFraudOtpChannelModule {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Provides
    public final OtpInjector provideOtpInjector(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        ObscuredSharedPreferences obscuredSharedPreferencesColorUtils = new ProvideSharedPreferences(context).ColorUtils();
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        Scheduler schedulerColorUtilsCompanion2 = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion2, "");
        OtpInjector otpInjector = new OtpInjector(compositeDisposable, new DefaultSchedulerProvider(schedulerColorUtilsCompanion, schedulerColorUtilsCompanion2), obscuredSharedPreferencesColorUtils);
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otpInjector;
    }

    @Provides
    public final OtpGenerator provideOtpGenerator(OtpInjector otpInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpInjector, "");
        OtpGenerator otpGeneratorFlutterError = otpInjector.FlutterError();
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return otpGeneratorFlutterError;
    }
}
