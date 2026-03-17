package br.com.xpinc.stock.management.position.graph.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractor;
import br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractorImpl;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/di/StockPositionGraphFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractorImpl;", "Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;", "(Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractorImpl;)Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionGraphFragmentModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(StockPositionGraphFragmentViewModel p0);

    @Binds
    public abstract StockPositionGraphInteractor ColorUtilsCompanion(StockPositionGraphInteractorImpl p0);
}
