package br.com.xpinc.mobile.commons.network.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkModule_ProvideMainSchedulerFactory implements Factory<Scheduler> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsNetworkModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return schedulerIsEnabledMessageCompanion;
    }

    private CommonsNetworkModule_ProvideMainSchedulerFactory(CommonsNetworkModule commonsNetworkModule) {
        this.ColorUtils = commonsNetworkModule;
    }

    private Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return schedulerIsEnabledMessageCompanion;
    }

    public static CommonsNetworkModule_ProvideMainSchedulerFactory ColorUtilsCompanion(CommonsNetworkModule commonsNetworkModule) {
        int i = 2 % 2;
        CommonsNetworkModule_ProvideMainSchedulerFactory commonsNetworkModule_ProvideMainSchedulerFactory = new CommonsNetworkModule_ProvideMainSchedulerFactory(commonsNetworkModule);
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return commonsNetworkModule_ProvideMainSchedulerFactory;
    }

    public static Scheduler IsEnabledMessageCompanion(CommonsNetworkModule commonsNetworkModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Scheduler scheduler = (Scheduler) Preconditions.IsEnabledMessage(commonsNetworkModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return scheduler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
