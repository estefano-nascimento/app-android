package br.com.xpinc.stock.commonsui.onboarding.di;

import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockOnboardingModule_ProvideBookingQuoteNameFactory implements Factory<StockOnboardingItems> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<StockOnboardingActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingItems stockOnboardingItemsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return stockOnboardingItemsColorUtilsCompanion;
    }

    private StockOnboardingModule_ProvideBookingQuoteNameFactory(Provider<StockOnboardingActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockOnboardingItems ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingItems stockOnboardingItemsIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage.get());
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockOnboardingItemsIsEnabledMessageCompanion;
    }

    public static StockOnboardingModule_ProvideBookingQuoteNameFactory ColorUtilsCompanion(Provider<StockOnboardingActivity> provider) {
        int i = 2 % 2;
        StockOnboardingModule_ProvideBookingQuoteNameFactory stockOnboardingModule_ProvideBookingQuoteNameFactory = new StockOnboardingModule_ProvideBookingQuoteNameFactory(provider);
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockOnboardingModule_ProvideBookingQuoteNameFactory;
    }

    private static StockOnboardingItems IsEnabledMessageCompanion(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingItems stockOnboardingItems = (StockOnboardingItems) Preconditions.IsEnabledMessage(StockOnboardingModule.IsEnabledMessageCompanion(stockOnboardingActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockOnboardingItems;
    }
}
