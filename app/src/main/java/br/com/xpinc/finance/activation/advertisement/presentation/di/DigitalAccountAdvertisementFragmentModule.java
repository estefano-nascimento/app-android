package br.com.xpinc.finance.activation.advertisement.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.activation.advertisement.data.mapper.DigitalAccountBannerMapper;
import br.com.xpinc.finance.activation.advertisement.data.mapper.DigitalAccountWaitListFeedbackDTOMapper;
import br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountBannerRepository;
import br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountWaitListRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountBannerRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountWaitListRepository;
import br.com.xpinc.finance.activation.advertisement.domain.interactor.DigitalAccountAdvertisementInteractor;
import br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementUIModel;
import br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementViewModel;
import br.com.xpinc.finance.activation.advertisement.presentation.advertisement.IDigitalAccountAdvertisementUIModel;
import br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics;
import br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics;
import br.com.xpinc.finance.activation.advertisement.presentation.pattern.DigitalAccountAdvertisementFeedbackBuilder;
import br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.finance.appconfig.firebase.activation.advertisement.DigitalAccountAdvertisementFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.activation.advertisement.IDigitalAccountAdvertisementFeatureToggle;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u0007\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001dH'¢\u0006\u0004\b\u001f\u0010 J#\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010\u0005\u001a\u00020!H'¢\u0006\u0004\b\u001f\u0010$J\u0017\u0010\u000b\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020%H'¢\u0006\u0004\b\u000b\u0010'J\u0017\u0010\u001f\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020(H'¢\u0006\u0004\b\u001f\u0010*J\u0017\u0010\u000b\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020+H'¢\u0006\u0004\b\u000b\u0010-"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/di/DigitalAccountAdvertisementFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/DigitalAccountAdvertisementAnalytics;", "p0", "Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;", "FlutterError", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/DigitalAccountAdvertisementAnalytics;)Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;", "Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/DigitalAccountAdvertisementInteractor;", "Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/DigitalAccountAdvertisementInteractor;)Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;", "Lbr/com/xpinc/finance/activation/advertisement/data/mapper/DigitalAccountBannerMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/advertisement/data/mapper/DigitalAccountBannerMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/DigitalAccountAdvertisementFeedbackBuilder;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/DigitalAccountAdvertisementFeedbackBuilder;)Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/DigitalAccountAdvertisementFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/IDigitalAccountAdvertisementFeatureToggle;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/DigitalAccountAdvertisementFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/activation/advertisement/IDigitalAccountAdvertisementFeatureToggle;", "Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountWaitListRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;", "(Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountWaitListRepository;)Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;", "Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountBannerRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountBannerRepository;)Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;", "Lbr/com/xpinc/finance/activation/advertisement/data/mapper/DigitalAccountWaitListFeedbackDTOMapper;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "(Lbr/com/xpinc/finance/activation/advertisement/data/mapper/DigitalAccountWaitListFeedbackDTOMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementUIModel;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementUIModel;)Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "(Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository;)Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/DigitalAccountAdvertisementViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountAdvertisementFragmentModule {
    @Binds
    public abstract IDigitalAccountAdvertisementFeedbackBuilder ColorUtils(DigitalAccountAdvertisementFeedbackBuilder p0);

    @Binds
    public abstract IMapper<BannerResponse, DigitalAccountBanner> ColorUtils(DigitalAccountBannerMapper p0);

    @Binds
    public abstract IDigitalAccountActivationAntiFraudRepository ColorUtilsCompanion(DigitalAccountActivationAntiFraudRepository p0);

    @Binds
    public abstract IDigitalAccountBannerRepository ColorUtilsCompanion(DigitalAccountBannerRepository p0);

    @Binds
    public abstract IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> ColorUtilsCompanion(DigitalAccountWaitListFeedbackDTOMapper p0);

    @Binds
    public abstract IDigitalAccountWaitListRepository FlutterError(DigitalAccountWaitListRepository p0);

    @Binds
    public abstract IDigitalAccountAdvertisementAnalytics FlutterError(DigitalAccountAdvertisementAnalytics p0);

    @Binds
    public abstract IDigitalAccountAdvertisementFeatureToggle IsEnabledMessage(DigitalAccountAdvertisementFeatureToggle p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(DigitalAccountAdvertisementViewModel p0);

    @Binds
    public abstract IDigitalAccountAdvertisementInteractor IsEnabledMessageCompanion(DigitalAccountAdvertisementInteractor p0);

    @Binds
    public abstract IDigitalAccountAdvertisementUIModel IsEnabledMessageCompanion(DigitalAccountAdvertisementUIModel p0);
}
