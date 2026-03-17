package br.com.xpinc.treasury.summary.presentation;

import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import br.com.xpinc.treasury.summary.domain.ITreasurySummaryInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryViewModel_Factory implements Factory<TreasurySummaryViewModel> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<TreasuryErrorMapper> ColorUtilsCompanion;
    private final Provider<ITreasurySummaryInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TreasurySummaryViewModel treasurySummaryViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return treasurySummaryViewModelIsEnabledMessage;
    }

    private TreasurySummaryViewModel IsEnabledMessage() {
        int i = 2 % 2;
        TreasurySummaryViewModel treasurySummaryViewModel = new TreasurySummaryViewModel(this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return treasurySummaryViewModel;
        }
        throw null;
    }
}
