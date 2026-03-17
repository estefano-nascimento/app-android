package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchQuoteInteractorImpl_Factory implements Factory<SearchQuoteInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ExchangeQuoteDataSource> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        SearchQuoteInteractorImpl searchQuoteInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return searchQuoteInteractorImplIsEnabledMessage;
    }

    private SearchQuoteInteractorImpl_Factory(Provider<ExchangeQuoteDataSource> provider) {
        this.ColorUtils = provider;
    }

    private SearchQuoteInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        SearchQuoteInteractorImpl searchQuoteInteractorImpl = new SearchQuoteInteractorImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return searchQuoteInteractorImpl;
        }
        throw null;
    }

    public static SearchQuoteInteractorImpl_Factory FlutterError(Provider<ExchangeQuoteDataSource> provider) {
        int i = 2 % 2;
        SearchQuoteInteractorImpl_Factory searchQuoteInteractorImpl_Factory = new SearchQuoteInteractorImpl_Factory(provider);
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return searchQuoteInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
