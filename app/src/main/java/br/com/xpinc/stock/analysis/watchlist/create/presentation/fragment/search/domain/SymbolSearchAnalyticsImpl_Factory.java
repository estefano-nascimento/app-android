package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SymbolSearchAnalyticsImpl_Factory implements Factory<SymbolSearchAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<XpIncBrandsRepository> ColorUtils;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SymbolSearchAnalyticsImpl symbolSearchAnalyticsImplFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return symbolSearchAnalyticsImplFlutterError;
        }
        throw null;
    }

    private SymbolSearchAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private SymbolSearchAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        SymbolSearchAnalyticsImpl symbolSearchAnalyticsImpl = new SymbolSearchAnalyticsImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return symbolSearchAnalyticsImpl;
    }

    public static SymbolSearchAnalyticsImpl_Factory FlutterError(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        SymbolSearchAnalyticsImpl_Factory symbolSearchAnalyticsImpl_Factory = new SymbolSearchAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return symbolSearchAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
