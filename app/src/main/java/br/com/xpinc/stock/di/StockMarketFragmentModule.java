package br.com.xpinc.stock.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.domain.StockMarketInteractor;
import br.com.xpinc.stock.domain.StockMarketInteractorImpl;
import br.com.xpinc.stock.presentation.StockMarketViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/di/StockMarketFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/presentation/StockMarketViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/presentation/StockMarketViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/domain/StockMarketInteractorImpl;", "Lbr/com/xpinc/stock/domain/StockMarketInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/domain/StockMarketInteractorImpl;)Lbr/com/xpinc/stock/domain/StockMarketInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockMarketFragmentModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StockMarketViewModel p0);

    @Binds
    public abstract StockMarketInteractor IsEnabledMessageCompanion(StockMarketInteractorImpl p0);
}
