package br.com.xpinc.stock.analysis.watchlist.add.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolAnalyticsImpl_Factory implements Factory<AddSymbolAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtils;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolAnalyticsImpl addSymbolAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return addSymbolAnalyticsImplColorUtils;
        }
        throw null;
    }

    private AddSymbolAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private AddSymbolAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        AddSymbolAnalyticsImpl addSymbolAnalyticsImpl = new AddSymbolAnalyticsImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return addSymbolAnalyticsImpl;
    }

    public static AddSymbolAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        AddSymbolAnalyticsImpl_Factory addSymbolAnalyticsImpl_Factory = new AddSymbolAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return addSymbolAnalyticsImpl_Factory;
    }
}
