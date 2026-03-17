package br.com.xpinc.stock.analysis.assetlist.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepository;
import br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepositoryImpl;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetListAnalytics;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetListAnalyticsImpl;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/di/StockAssetsListModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractorImp;", "p0", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractorImp;)Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "(Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepositoryImpl;)Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalytics;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockAssetsListModule {
    @Binds
    public abstract StockAssetListAnalytics ColorUtilsCompanion(StockAssetListAnalyticsImpl p0);

    @Binds
    public abstract StockAssetsListRepository IsEnabledMessage(StockAssetsListRepositoryImpl p0);

    @Binds
    public abstract StockAssetsListInteractor IsEnabledMessage(StockAssetsListInteractorImp p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(StockAssetsListViewModel p0);
}
