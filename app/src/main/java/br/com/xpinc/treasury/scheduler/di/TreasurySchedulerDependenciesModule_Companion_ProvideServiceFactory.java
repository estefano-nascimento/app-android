package br.com.xpinc.treasury.scheduler.di;

import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerService;
import br.com.xpinc.treasury.scheduler.di.TreasurySchedulerDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySchedulerDependenciesModule_Companion_ProvideServiceFactory implements Factory<ITreasurySchedulerService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final TreasurySchedulerDependenciesModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ITreasurySchedulerService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerServiceFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasurySchedulerServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITreasurySchedulerService FlutterError(TreasurySchedulerDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerService = (ITreasurySchedulerService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySchedulerService;
    }
}
