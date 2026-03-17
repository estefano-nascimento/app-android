package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingOrderModule_Companion_ProvidesViewPagerOrderFactory implements Factory<PublishSubject<Boolean>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingOrderModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return publishSubjectColorUtilsCompanion;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion(StockTradingOrderModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = FlutterError + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }
}
