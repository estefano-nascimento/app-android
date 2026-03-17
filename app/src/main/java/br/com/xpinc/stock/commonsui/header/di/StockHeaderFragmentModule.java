package br.com.xpinc.stock.commonsui.header.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment;
import br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/di/StockHeaderFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockHeaderFragmentModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(StockHeaderViewModel p0);

    @ContributesAndroidInjector
    public abstract StockHeaderFragment IsEnabledMessage();
}
