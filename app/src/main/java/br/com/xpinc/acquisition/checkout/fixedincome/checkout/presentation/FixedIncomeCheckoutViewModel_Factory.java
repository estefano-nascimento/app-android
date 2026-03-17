package br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.IFixedIncomeCheckoutInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeCheckoutViewModel_Factory implements Factory<FixedIncomeCheckoutViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<AcquisitionSaveStateHandle> ColorUtils;
    private final Provider<IFixedIncomeCheckoutInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<FixedIncomeErrorMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
        return fixedIncomeCheckoutViewModelIsEnabledMessage;
    }

    private FixedIncomeCheckoutViewModel IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel = new FixedIncomeCheckoutViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeCheckoutViewModel;
    }
}
