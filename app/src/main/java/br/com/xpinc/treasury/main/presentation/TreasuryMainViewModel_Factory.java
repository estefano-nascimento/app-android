package br.com.xpinc.treasury.main.presentation;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.treasury.main.data.TreasuryRemoteConfig;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryMainViewModel_Factory implements Factory<TreasuryMainViewModel> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<TreasuryRemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryMainViewModel treasuryMainViewModelColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return treasuryMainViewModelColorUtilsCompanion;
    }

    private TreasuryMainViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        TreasuryMainViewModel treasuryMainViewModel = new TreasuryMainViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return treasuryMainViewModel;
    }
}
