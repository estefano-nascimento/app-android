package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteInteractorImpl;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SymbolSearchAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SymbolSearchAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/di/SymbolTradelistModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteActivityInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteInteractorImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteActivityInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalytics;", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SymbolTradelistModule {
    @Binds
    public abstract SearchQuoteActivityInteractor ColorUtils(SearchQuoteInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(SymbolSearchViewModel p0);

    @Binds
    public abstract SymbolSearchAnalytics IsEnabledMessageCompanion(SymbolSearchAnalyticsImpl p0);
}
