package br.com.xpinc.treasury.scheduler.di;

import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasurySchedulerDependenciesModule_ProvideServiceFactory implements Factory<ITreasurySchedulerService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasurySchedulerServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ITreasurySchedulerService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessage.get());
        }
        int i3 = 13 / 0;
        return FlutterError(this.IsEnabledMessage.get());
    }

    private static ITreasurySchedulerService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerService = (ITreasurySchedulerService) Preconditions.IsEnabledMessage(WLTreasurySchedulerDependenciesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return iTreasurySchedulerService;
    }
}
