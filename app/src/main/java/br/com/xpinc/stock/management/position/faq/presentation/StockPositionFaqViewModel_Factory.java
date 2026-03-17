package br.com.xpinc.stock.management.position.faq.presentation;

import br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionFaqViewModel_Factory implements Factory<StockPositionFaqViewModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<StockPositionFaqAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionFaqViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockPositionFaqViewModel stockPositionFaqViewModel = new StockPositionFaqViewModel(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionFaqViewModel;
    }
}
