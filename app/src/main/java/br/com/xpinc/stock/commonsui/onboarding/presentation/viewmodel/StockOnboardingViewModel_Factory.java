package br.com.xpinc.stock.commonsui.onboarding.presentation.viewmodel;

import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockOnboardingViewModel_Factory implements Factory<StockOnboardingViewModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<StockOnboardingItems> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockOnboardingViewModel stockOnboardingViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockOnboardingViewModelIsEnabledMessageCompanion;
    }

    private StockOnboardingViewModel_Factory(Provider<StockOnboardingItems> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockOnboardingViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockOnboardingViewModel stockOnboardingViewModel = new StockOnboardingViewModel(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
        return stockOnboardingViewModel;
    }

    public static StockOnboardingViewModel_Factory FlutterError(Provider<StockOnboardingItems> provider) {
        int i = 2 % 2;
        StockOnboardingViewModel_Factory stockOnboardingViewModel_Factory = new StockOnboardingViewModel_Factory(provider);
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 70 / 0;
        }
        return stockOnboardingViewModel_Factory;
    }
}
