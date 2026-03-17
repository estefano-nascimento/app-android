package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchQuoteInteractorImpl_Factory implements Factory<SearchQuoteInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ExchangeQuoteDataSource> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchQuoteInteractorImpl searchQuoteInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return searchQuoteInteractorImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private SearchQuoteInteractorImpl_Factory(Provider<ExchangeQuoteDataSource> provider) {
        this.ColorUtils = provider;
    }

    private SearchQuoteInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SearchQuoteInteractorImpl searchQuoteInteractorImpl = new SearchQuoteInteractorImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 12 / 0;
        }
        return searchQuoteInteractorImpl;
    }

    public static SearchQuoteInteractorImpl_Factory IsEnabledMessageCompanion(Provider<ExchangeQuoteDataSource> provider) {
        int i = 2 % 2;
        SearchQuoteInteractorImpl_Factory searchQuoteInteractorImpl_Factory = new SearchQuoteInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
        return searchQuoteInteractorImpl_Factory;
    }
}
