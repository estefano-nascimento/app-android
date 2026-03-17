package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper.DigitalAccountWaitListFeedbackDTOMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper.InvestmentAccountDataMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper.InvestmentAccountHomeFutureWithdrawalMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper.InvestmentAccountPortfolioMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementBottomSheetRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeAdvertisementTypeRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeBannerRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeCanReactivateRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeDataRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomePortfolioRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository.InvestmentAccountHomeWaitListFeedbackRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.IInvestmentAccountHomeWithoutActivationInteractor;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper.IInvestmentAccountHomeVOMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper.InvestmentAccountHomeVOMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureWithdrawal;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.AssistanceFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IAssistanceFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IShortcutFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementBottomSheetRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementTypeRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeBannerRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeCanReactivateRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeDataRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeWaitListFeedbackRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.analytics.InvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.IInvestmentAccountHomeWithoutActivationUIModel;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationUIModel;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.InvestmentAccountHomeWithoutActivationViewModel;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\r\u0010\u0011J#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u0005\u001a\u00020\u0012H'¢\u0006\u0004\b\r\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\u0007\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\"H'¢\u0006\u0004\b\u0007\u0010$J\u0017\u0010\u0007\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020%H'¢\u0006\u0004\b\u0007\u0010'J\u0017\u0010\u0007\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020(H'¢\u0006\u0004\b\u0007\u0010*J\u0017\u0010\r\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020+H'¢\u0006\u0004\b\r\u0010-J\u0017\u0010\u0018\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020.H'¢\u0006\u0004\b\u0018\u00100J\u0017\u0010\u0018\u001a\u0002022\u0006\u0010\u0005\u001a\u000201H'¢\u0006\u0004\b\u0018\u00103J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002060\n2\u0006\u0010\u0005\u001a\u000204H'¢\u0006\u0004\b\u0018\u00107J\u0017\u0010 \u001a\u0002092\u0006\u0010\u0005\u001a\u000208H'¢\u0006\u0004\b \u0010:J\u0017\u0010\u0018\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020;H'¢\u0006\u0004\b\u0018\u0010=J\u0017\u0010 \u001a\u00020?2\u0006\u0010\u0005\u001a\u00020>H'¢\u0006\u0004\b \u0010@J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C0\n2\u0006\u0010\u0005\u001a\u00020AH'¢\u0006\u0004\b\u0007\u0010D"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/di/InvestmentAccountHomeWithoutActivationModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountHomeFutureWithdrawalMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountHomeFutureWithdrawalMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/InvestmentAccountHomeVOMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/InvestmentAccountHomeVOMapper;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountPortfolioMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountPortfolioMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationUIModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/InvestmentAccountHomeWithoutActivationUIModel;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/InvestmentAccountHomeWithoutActivationInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "ColorUtils", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/InvestmentAccountHomeWithoutActivationInteractor;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeWaitListFeedbackRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeWaitListFeedbackRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementBottomSheetRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementBottomSheetRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeBannerRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeBannerRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeDataRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeDataRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomePortfolioRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomePortfolioRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementTypeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeAdvertisementTypeRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeCanReactivateRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/repository/InvestmentAccountHomeCanReactivateRepository;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/DigitalAccountWaitListFeedbackDTOMapper;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/DigitalAccountWaitListFeedbackDTOMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/analytics/InvestmentAccountHomeWithoutActivationAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/analytics/InvestmentAccountHomeWithoutActivationAnalytics;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/AssistanceFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/AssistanceFactory;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/ShortcutFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/ShortcutFactory;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountDataMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountDataMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InvestmentAccountHomeWithoutActivationModule {
    @Binds
    public abstract IInvestmentAccountHomeWithoutActivationInteractor ColorUtils(InvestmentAccountHomeWithoutActivationInteractor p0);

    @Binds
    public abstract IInvestmentAccountHomeVOMapper ColorUtilsCompanion(InvestmentAccountHomeVOMapper p0);

    @Binds
    public abstract IInvestmentAccountHomePortfolioRepository ColorUtilsCompanion(InvestmentAccountHomePortfolioRepository p0);

    @Binds
    public abstract IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO> ColorUtilsCompanion(InvestmentAccountHomeFutureWithdrawalMapper p0);

    @Binds
    public abstract IMapper<UserPortfolio, InvestmentAccountPortfolio> ColorUtilsCompanion(InvestmentAccountPortfolioMapper p0);

    @Binds
    public abstract IInvestmentAccountHomeWithoutActivationAnalytics FlutterError(InvestmentAccountHomeWithoutActivationAnalytics p0);

    @Binds
    public abstract IShortcutFactory FlutterError(ShortcutFactory p0);

    @Binds
    public abstract IInvestmentAccountHomeWaitListFeedbackRepository FlutterError(InvestmentAccountHomeWaitListFeedbackRepository p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(InvestmentAccountHomeWithoutActivationViewModel p0);

    @Binds
    public abstract IInvestmentAccountHomeAdvertisementBottomSheetRepository IsEnabledMessage(InvestmentAccountHomeAdvertisementBottomSheetRepository p0);

    @Binds
    public abstract IInvestmentAccountHomeBannerRepository IsEnabledMessage(InvestmentAccountHomeBannerRepository p0);

    @Binds
    public abstract IInvestmentAccountHomeDataRepository IsEnabledMessage(InvestmentAccountHomeDataRepository p0);

    @Binds
    public abstract IMapper<DigitalAccountDataResponse, InvestmentAccountData> IsEnabledMessage(InvestmentAccountDataMapper p0);

    @Binds
    public abstract IAssistanceFactory IsEnabledMessageCompanion(AssistanceFactory p0);

    @Binds
    public abstract IInvestmentAccountHomeAdvertisementTypeRepository IsEnabledMessageCompanion(InvestmentAccountHomeAdvertisementTypeRepository p0);

    @Binds
    public abstract IInvestmentAccountHomeCanReactivateRepository IsEnabledMessageCompanion(InvestmentAccountHomeCanReactivateRepository p0);

    @Binds
    public abstract IInvestmentAccountHomeWithoutActivationUIModel IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationUIModel p0);

    @Binds
    public abstract IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> IsEnabledMessageCompanion(DigitalAccountWaitListFeedbackDTOMapper p0);
}
