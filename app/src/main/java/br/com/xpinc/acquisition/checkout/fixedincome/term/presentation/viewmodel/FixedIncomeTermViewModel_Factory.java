package br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel;

import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.term.domain.IFixedIncomeTermInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeTermViewModel_Factory implements Factory<FixedIncomeTermViewModel> {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<IFixedIncomeTermInteractor> ColorUtilsCompanion;
    private final Provider<FixedIncomeErrorMapper> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermViewModel fixedIncomeTermViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeTermViewModelColorUtils;
        }
        throw null;
    }

    private FixedIncomeTermViewModel ColorUtils() {
        int i = 2 % 2;
        FixedIncomeTermViewModel fixedIncomeTermViewModel = new FixedIncomeTermViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeTermViewModel;
    }
}
