package br.com.xpinc.stock.management.position.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.management.position.presentation.domain.StockPositionFaqDetailAnalytics;
import br.com.xpinc.stock.management.position.presentation.domain.StockPositionFaqDetailAnalyticsImpl;
import br.com.xpinc.stock.management.position.presentation.presentation.StockPositionFaqDetailViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/presentation/di/StockPositionFaqDetailModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/presentation/presentation/StockPositionFaqDetailViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/management/position/presentation/presentation/StockPositionFaqDetailViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalytics;", "(Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalyticsImpl;)Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionFaqDetailModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(StockPositionFaqDetailViewModel p0);

    @Binds
    public abstract StockPositionFaqDetailAnalytics IsEnabledMessageCompanion(StockPositionFaqDetailAnalyticsImpl p0);
}
