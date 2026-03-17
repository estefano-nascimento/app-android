package br.com.xpinc.stock.trading.tradinginformation.presentation.viewmodel;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingnformationViewModel_Factory implements Factory<StockTradingnformationViewModel> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<Double> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingnformationViewModel stockTradingnformationViewModelColorUtils = ColorUtils();
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingnformationViewModelColorUtils;
    }

    private StockTradingnformationViewModel_Factory(Provider<Double> provider, Provider<String> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private StockTradingnformationViewModel ColorUtils() {
        int i = 2 % 2;
        StockTradingnformationViewModel stockTradingnformationViewModel = new StockTradingnformationViewModel(this.IsEnabledMessageCompanion.get().doubleValue(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingnformationViewModel;
    }

    public static StockTradingnformationViewModel_Factory IsEnabledMessage(Provider<Double> provider, Provider<String> provider2) {
        int i = 2 % 2;
        StockTradingnformationViewModel_Factory stockTradingnformationViewModel_Factory = new StockTradingnformationViewModel_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return stockTradingnformationViewModel_Factory;
    }
}
