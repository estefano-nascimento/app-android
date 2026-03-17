package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeConfirmationViewModel_Factory implements Factory<FixedIncomeConfirmationViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<IFixedIncomeBuyConfirmationInteractor> ColorUtilsCompanion;
    private final Provider<FixedIncomeErrorMapper> FlutterError;
    private final Provider<FixedIncomeOrderErrorMapper> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModelColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            fixedIncomeConfirmationViewModelColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 19 / 0;
        } else {
            fixedIncomeConfirmationViewModelColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeConfirmationViewModelColorUtilsCompanion;
        }
        throw null;
    }

    private FixedIncomeConfirmationViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = new FixedIncomeConfirmationViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return fixedIncomeConfirmationViewModel;
        }
        throw null;
    }
}
