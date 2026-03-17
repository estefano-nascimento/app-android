package br.com.xpinc.mobile.commons.network.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkModule_ProvideIOSchedulerFactory implements Factory<Scheduler> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsNetworkModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private CommonsNetworkModule_ProvideIOSchedulerFactory(CommonsNetworkModule commonsNetworkModule) {
        this.FlutterError = commonsNetworkModule;
    }

    private Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerIsEnabledMessage = IsEnabledMessage(this.FlutterError);
        int i4 = ColorUtils + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return schedulerIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CommonsNetworkModule_ProvideIOSchedulerFactory ColorUtils(CommonsNetworkModule commonsNetworkModule) {
        int i = 2 % 2;
        CommonsNetworkModule_ProvideIOSchedulerFactory commonsNetworkModule_ProvideIOSchedulerFactory = new CommonsNetworkModule_ProvideIOSchedulerFactory(commonsNetworkModule);
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsNetworkModule_ProvideIOSchedulerFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Scheduler IsEnabledMessage(CommonsNetworkModule commonsNetworkModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Scheduler scheduler = (Scheduler) Preconditions.IsEnabledMessage(commonsNetworkModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return scheduler;
    }
}
