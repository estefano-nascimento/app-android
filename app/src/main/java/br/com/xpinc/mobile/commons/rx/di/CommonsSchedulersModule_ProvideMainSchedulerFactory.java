package br.com.xpinc.mobile.commons.rx.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsSchedulersModule_ProvideMainSchedulerFactory implements Factory<Scheduler> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsSchedulersModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private CommonsSchedulersModule_ProvideMainSchedulerFactory(CommonsSchedulersModule commonsSchedulersModule) {
        this.ColorUtils = commonsSchedulersModule;
    }

    private Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerIsEnabledMessage = IsEnabledMessage(this.ColorUtils);
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return schedulerIsEnabledMessage;
    }

    public static CommonsSchedulersModule_ProvideMainSchedulerFactory ColorUtils(CommonsSchedulersModule commonsSchedulersModule) {
        int i = 2 % 2;
        CommonsSchedulersModule_ProvideMainSchedulerFactory commonsSchedulersModule_ProvideMainSchedulerFactory = new CommonsSchedulersModule_ProvideMainSchedulerFactory(commonsSchedulersModule);
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
        return commonsSchedulersModule_ProvideMainSchedulerFactory;
    }

    private static Scheduler IsEnabledMessage(CommonsSchedulersModule commonsSchedulersModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Scheduler scheduler = (Scheduler) Preconditions.IsEnabledMessage(commonsSchedulersModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return scheduler;
        }
        throw null;
    }
}
