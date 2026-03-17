package br.com.xpinc.stock.home.myadvisory.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.myadvisory.presentation.view.MyAdvisoryFragment;
import br.com.xpinc.stock.home.myadvisory.presentation.viewmodel.MyAdvisoryViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/myadvisory/di/MyAdvisoryModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/home/myadvisory/presentation/viewmodel/MyAdvisoryViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/home/myadvisory/presentation/view/MyAdvisoryFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class MyAdvisoryModule {
    @ContributesAndroidInjector
    public abstract MyAdvisoryFragment ColorUtils();

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(MyAdvisoryViewModel p0);
}
