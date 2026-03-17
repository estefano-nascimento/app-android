package br.com.xpinc.mobile.commons.rx.di;

import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/rx/di/CommonsSchedulersModule;", "", "<init>", "()V", "Lio/reactivex/Scheduler;", "FlutterError", "()Lio/reactivex/Scheduler;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsSchedulersModule {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Provides
    @Singleton
    public final Scheduler FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Schedulers.ColorUtilsCompanion(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        int i3 = IsEnabledMessage + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return schedulerColorUtilsCompanion;
    }

    @Provides
    @Singleton
    public final Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtilsCompanion = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return schedulerColorUtilsCompanion;
    }
}
