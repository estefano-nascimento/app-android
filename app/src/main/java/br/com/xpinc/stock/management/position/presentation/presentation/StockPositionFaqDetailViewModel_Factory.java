package br.com.xpinc.stock.management.position.presentation.presentation;

import br.com.xpinc.stock.management.position.presentation.domain.StockPositionFaqDetailAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionFaqDetailViewModel_Factory implements Factory<StockPositionFaqDetailViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockPositionFaqDetailAnalytics> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFaqDetailViewModel stockPositionFaqDetailViewModelFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionFaqDetailViewModelFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionFaqDetailViewModel FlutterError() {
        int i = 2 % 2;
        StockPositionFaqDetailViewModel stockPositionFaqDetailViewModel = new StockPositionFaqDetailViewModel(this.ColorUtils.get());
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionFaqDetailViewModel;
    }
}
