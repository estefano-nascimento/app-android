package br.com.xpinc.mobile.commons.rx.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsSchedulersModule_ProvideIOSchedulerFactory implements Factory<Scheduler> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsSchedulersModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsSchedulersModule_ProvideIOSchedulerFactory(CommonsSchedulersModule commonsSchedulersModule) {
        this.ColorUtilsCompanion = commonsSchedulersModule;
    }

    private Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.ColorUtilsCompanion);
        }
        int i3 = 31 / 0;
        return ColorUtils(this.ColorUtilsCompanion);
    }

    public static CommonsSchedulersModule_ProvideIOSchedulerFactory IsEnabledMessageCompanion(CommonsSchedulersModule commonsSchedulersModule) {
        int i = 2 % 2;
        CommonsSchedulersModule_ProvideIOSchedulerFactory commonsSchedulersModule_ProvideIOSchedulerFactory = new CommonsSchedulersModule_ProvideIOSchedulerFactory(commonsSchedulersModule);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsSchedulersModule_ProvideIOSchedulerFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Scheduler ColorUtils(CommonsSchedulersModule commonsSchedulersModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(commonsSchedulersModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        Scheduler scheduler = (Scheduler) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return scheduler;
        }
        obj.hashCode();
        throw null;
    }
}
