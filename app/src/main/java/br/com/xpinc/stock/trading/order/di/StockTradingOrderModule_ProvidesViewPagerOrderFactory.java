package br.com.xpinc.stock.trading.order.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderModule_ProvidesViewPagerOrderFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final StockTradingOrderModule_ProvidesViewPagerOrderFactory IsEnabledMessageCompanion = new StockTradingOrderModule_ProvidesViewPagerOrderFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError();
        int i3 = ColorUtils + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return publishSubjectFlutterError;
        }
        throw null;
    }

    static {
        int i = FlutterError + 55;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 97 / 0;
        }
    }

    private static PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(StockTradingOrderModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtils + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return publishSubject;
    }

    public static StockTradingOrderModule_ProvidesViewPagerOrderFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        throw null;
    }
}
