package br.com.xpinc.acquisition.checkout.fixedincome.main.presentation;

import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeMainViewModel_Factory implements Factory<FixedIncomeMainViewModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<FixedIncomeInteractor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FixedIncomeMainViewModel fixedIncomeMainViewModelColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            fixedIncomeMainViewModelColorUtils = ColorUtils();
            int i3 = 98 / 0;
        } else {
            fixedIncomeMainViewModelColorUtils = ColorUtils();
        }
        int i4 = FlutterError + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeMainViewModelColorUtils;
        }
        throw null;
    }

    private FixedIncomeMainViewModel ColorUtils() {
        int i = 2 % 2;
        FixedIncomeMainViewModel fixedIncomeMainViewModel = new FixedIncomeMainViewModel(this.IsEnabledMessage.get());
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return fixedIncomeMainViewModel;
    }
}
