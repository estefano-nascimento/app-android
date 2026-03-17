package br.com.xpinc.pix.withdraw.search.di;

import androidx.view.ViewModel;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository;
import br.com.xpinc.pix.withdraw.search.data.repository.PixWithdrawSearchRepository;
import br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.mapper.PixWithdrawCityMapper;
import br.com.xpinc.pix.withdraw.search.domain.mapper.PixWithdrawStateMapper;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import br.com.xpinc.pix.withdraw.search.domain.presentation.IPixWithdrawSearchUIModel;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchUIModel;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel;
import br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.IPixWithdrawSearchAnalytics;
import br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.PixWithdrawSearchAnalytics;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0005\u001a\u00020\u0012H'¢\u0006\u0004\b\u0007\u0010\u0015J\u0017\u0010\u0007\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0007\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0019H'¢\u0006\u0004\b\u0010\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH'¢\u0006\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/di/PixWithdrawSearchModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/withdraw/search/data/repository/PixWithdrawSearchRepository;", "p0", "Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;", "ColorUtils", "(Lbr/com/xpinc/pix/withdraw/search/data/repository/PixWithdrawSearchRepository;)Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;", "Lbr/com/xpinc/pix/withdraw/search/domain/interactor/PixWithdrawSearchInteractor;", "Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "(Lbr/com/xpinc/pix/withdraw/search/domain/interactor/PixWithdrawSearchInteractor;)Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawStateMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawStateMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawCityMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "(Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawCityMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchUIModel;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "(Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchUIModel;)Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/PixWithdrawSearchAnalytics;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;", "(Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/PixWithdrawSearchAnalytics;)Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixWithdrawSearchModuleBuilder {
    @Binds
    public abstract IMapper<PixWithdrawCityResponse, PixWithdrawCity> ColorUtils(PixWithdrawCityMapper p0);

    @Binds
    public abstract IPixWithdrawSearchRepository ColorUtils(PixWithdrawSearchRepository p0);

    @Binds
    public abstract IPixWithdrawSearchInteractor ColorUtils(PixWithdrawSearchInteractor p0);

    @Binds
    public abstract IPixWithdrawSearchUIModel ColorUtils(PixWithdrawSearchUIModel p0);

    @Binds
    public abstract IMapper<PixWithdrawStateResponse, PixWithdrawState> IsEnabledMessage(PixWithdrawStateMapper p0);

    @Binds
    public abstract IPixWithdrawSearchAnalytics IsEnabledMessage(PixWithdrawSearchAnalytics p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(PixWithdrawSearchViewModel p0);
}
