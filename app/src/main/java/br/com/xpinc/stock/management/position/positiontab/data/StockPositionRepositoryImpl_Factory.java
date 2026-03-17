package br.com.xpinc.stock.management.position.positiontab.data;

import android.content.SharedPreferences;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionRepositoryImpl_Factory implements Factory<StockPositionRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockPositionRepositoryImpl stockPositionRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockPositionRepositoryImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockPositionRepositoryImpl_Factory(Provider<ExchangeQuoteDataSource> provider, Provider<SharedPreferences> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private StockPositionRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockPositionRepositoryImpl stockPositionRepositoryImpl = new StockPositionRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return stockPositionRepositoryImpl;
    }

    public static StockPositionRepositoryImpl_Factory ColorUtils(Provider<ExchangeQuoteDataSource> provider, Provider<SharedPreferences> provider2) {
        int i = 2 % 2;
        StockPositionRepositoryImpl_Factory stockPositionRepositoryImpl_Factory = new StockPositionRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockPositionRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
