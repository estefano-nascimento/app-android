package br.com.xpinc.treasury.scheduler.presentation;

import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import br.com.xpinc.treasury.scheduler.domain.ITreasurySchedulerInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySchedulerViewModel_Factory implements Factory<TreasurySchedulerViewModel> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<ITreasurySchedulerInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<TreasuryErrorMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasurySchedulerViewModel treasurySchedulerViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasurySchedulerViewModelColorUtilsCompanion;
    }

    private TreasurySchedulerViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        TreasurySchedulerViewModel treasurySchedulerViewModel = new TreasurySchedulerViewModel(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasurySchedulerViewModel;
    }
}
