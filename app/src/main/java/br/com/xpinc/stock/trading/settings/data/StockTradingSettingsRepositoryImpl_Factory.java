package br.com.xpinc.stock.trading.settings.data;

import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSettingsRepositoryImpl_Factory implements Factory<StockTradingSettingsRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AccountPreferencesStorage> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImplColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingSettingsRepositoryImplColorUtils = ColorUtils();
            int i3 = 78 / 0;
        } else {
            stockTradingSettingsRepositoryImplColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSettingsRepositoryImplColorUtils;
    }

    private StockTradingSettingsRepositoryImpl_Factory(Provider<AccountPreferencesStorage> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingSettingsRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImpl = new StockTradingSettingsRepositoryImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return stockTradingSettingsRepositoryImpl;
    }

    public static StockTradingSettingsRepositoryImpl_Factory ColorUtils(Provider<AccountPreferencesStorage> provider) {
        int i = 2 % 2;
        StockTradingSettingsRepositoryImpl_Factory stockTradingSettingsRepositoryImpl_Factory = new StockTradingSettingsRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSettingsRepositoryImpl_Factory;
    }
}
