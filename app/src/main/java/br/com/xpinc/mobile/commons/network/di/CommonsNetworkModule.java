package br.com.xpinc.mobile.commons.network.di;

import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Named;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Consider migrate to [CommonsSchedulersModule] from rx module", replaceWith = @ReplaceWith(expression = "CommonsSchedulersModule", imports = {"br.com.xpinc.mobile.commons.rx.CommonsSchedulersModule"}))
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsNetworkModule;", "", "<init>", "()V", "Lio/reactivex/Scheduler;", "ColorUtils", "()Lio/reactivex/Scheduler;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsNetworkModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @Named(IsEnabledMessage = "IOScheduler")
    public final Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return schedulerColorUtilsCompanion;
    }

    @Provides
    @Named(IsEnabledMessage = "MainScheduler")
    public final Scheduler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtilsCompanion = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return schedulerColorUtilsCompanion;
    }
}
