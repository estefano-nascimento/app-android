package br.com.xpinc.stock.commonsui.onboarding.di;

import br.com.xpinc.stock.commonsui.onboarding.di.StockOnboardingModule;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockOnboardingModule_Companion_ProvideBookingQuoteNameFactory implements Factory<StockOnboardingItems> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final StockOnboardingModule.Companion ColorUtils;
    private final Provider<StockOnboardingActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockOnboardingItems ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
            throw null;
        }
        StockOnboardingItems stockOnboardingItemsIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i3 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockOnboardingItemsIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static StockOnboardingItems IsEnabledMessageCompanion(StockOnboardingModule.Companion companion, StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(stockOnboardingActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (StockOnboardingItems) objIsEnabledMessage;
        }
        throw null;
    }
}
