package br.com.xpinc.stock.analysis.watchlist.create.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteInteractorImpl;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/di/StockAnalysisSymbolSearchModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteActivityInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteInteractorImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteActivityInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockAnalysisSymbolSearchModule {
    @Binds
    public abstract StockAnalysisSymbolSearchAnalytics ColorUtils(StockAnalysisSymbolSearchAnalyticsImpl p0);

    @Binds
    public abstract SearchQuoteActivityInteractor IsEnabledMessage(SearchQuoteInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(StockAnalysisWatchlistSymbolSearchViewModel p0);
}
