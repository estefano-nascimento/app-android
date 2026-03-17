package br.com.xpinc.treasury.scheduler.di;

import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerService;
import br.com.xpinc.treasury.scheduler.di.WLTreasurySchedulerDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasurySchedulerDependenciesModule_Companion_ProvideServiceFactory implements Factory<ITreasurySchedulerService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final WLTreasurySchedulerDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasurySchedulerServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ITreasurySchedulerService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerServiceFlutterError = FlutterError(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySchedulerServiceFlutterError;
    }

    private static ITreasurySchedulerService FlutterError(WLTreasurySchedulerDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerService = (ITreasurySchedulerService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return iTreasurySchedulerService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
