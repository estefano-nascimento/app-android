package br.com.xpinc.stock.management.position.faq.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalytics;
import br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalyticsImpl;
import br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/management/position/faq/di/StockPositionFaqModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalyticsImpl;)Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionFaqModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StockPositionFaqViewModel p0);

    @Binds
    public abstract StockPositionFaqAnalytics IsEnabledMessageCompanion(StockPositionFaqAnalyticsImpl p0);
}
