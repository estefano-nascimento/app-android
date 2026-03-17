package br.com.xpinc.treasury.scheduler.di;

import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySchedulerDependenciesModule_ProvideServiceFactory implements Factory<ITreasurySchedulerService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ITreasurySchedulerService iTreasurySchedulerServiceColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iTreasurySchedulerServiceColorUtils;
    }

    private ITreasurySchedulerService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError.get());
        }
        ColorUtils(this.FlutterError.get());
        throw null;
    }

    private static ITreasurySchedulerService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerService = (ITreasurySchedulerService) Preconditions.IsEnabledMessage(TreasurySchedulerDependenciesModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySchedulerService;
    }
}
