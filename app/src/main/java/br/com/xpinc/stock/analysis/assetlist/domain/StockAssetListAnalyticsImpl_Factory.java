package br.com.xpinc.stock.analysis.assetlist.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAssetListAnalyticsImpl_Factory implements Factory<StockAssetListAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Analytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockAssetListAnalyticsImpl stockAssetListAnalyticsImplFlutterError = FlutterError();
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockAssetListAnalyticsImplFlutterError;
        }
        throw null;
    }

    private StockAssetListAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockAssetListAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        StockAssetListAnalyticsImpl stockAssetListAnalyticsImpl = new StockAssetListAnalyticsImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockAssetListAnalyticsImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockAssetListAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider) {
        int i = 2 % 2;
        StockAssetListAnalyticsImpl_Factory stockAssetListAnalyticsImpl_Factory = new StockAssetListAnalyticsImpl_Factory(provider);
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetListAnalyticsImpl_Factory;
    }
}
