package br.com.xpinc.finance.loading.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository;
import br.com.xpinc.finance.loading.data.repository.LoadingHomeRepository;
import br.com.xpinc.finance.loading.domain.interactor.ILoadingHomeInteractor;
import br.com.xpinc.finance.loading.domain.interactor.LoadingHomeInteractor;
import br.com.xpinc.finance.loading.domain.usecase.INavigationUseCase;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase;
import br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/di/LoadingHomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/loading/domain/interactor/LoadingHomeInteractor;", "Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/loading/domain/interactor/LoadingHomeInteractor;)Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;", "Lbr/com/xpinc/finance/loading/domain/usecase/NavigationUseCase;", "Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;", "(Lbr/com/xpinc/finance/loading/domain/usecase/NavigationUseCase;)Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;", "Lbr/com/xpinc/finance/loading/data/repository/LoadingHomeRepository;", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/loading/data/repository/LoadingHomeRepository;)Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class LoadingHomeModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(LoadingHomeViewModel p0);

    @Binds
    public abstract INavigationUseCase ColorUtilsCompanion(NavigationUseCase p0);

    @Binds
    public abstract ILoadingHomeRepository IsEnabledMessage(LoadingHomeRepository p0);

    @Binds
    public abstract ILoadingHomeInteractor IsEnabledMessageCompanion(LoadingHomeInteractor p0);
}
