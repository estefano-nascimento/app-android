package br.com.xpinc.treasury.scheduler.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySchedulerRepository_Factory implements Factory<TreasurySchedulerRepository> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ITreasurySchedulerService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasurySchedulerRepository treasurySchedulerRepositoryColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return treasurySchedulerRepositoryColorUtils;
    }

    private TreasurySchedulerRepository ColorUtils() {
        int i = 2 % 2;
        TreasurySchedulerRepository treasurySchedulerRepository = new TreasurySchedulerRepository(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasurySchedulerRepository;
    }
}
