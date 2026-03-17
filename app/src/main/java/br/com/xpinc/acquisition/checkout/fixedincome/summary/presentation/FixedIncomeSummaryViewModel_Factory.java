package br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation;

import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.IFixedIncomeSummaryInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryViewModel_Factory implements Factory<FixedIncomeSummaryViewModel> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final Provider<IFixedIncomeSummaryInteractor> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<FixedIncomeErrorMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private FixedIncomeSummaryViewModel ColorUtils() {
        int i = 2 % 2;
        FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel = new FixedIncomeSummaryViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeSummaryViewModel;
    }
}
