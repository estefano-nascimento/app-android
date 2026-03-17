package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import br.com.xpinc.finance.financecomponents.allowlist.investmentaccount.CanReactivateDigitalAccountFeatureFlag;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper.IInvestmentAccountHomeVOMapper;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountAdvertisementType;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountHomeBanner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeAction;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeVO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementBottomSheetRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeAdvertisementTypeRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeBannerRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeCanReactivateRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeDataRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomePortfolioRepository;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository.IInvestmentAccountHomeWaitListFeedbackRepository;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioException;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010!\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\u0006\u0010\u0003\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'J;\u0010*\u001a\u001e\u0012\n\b\u0001\u0012\u0006*\u00020 0 *\u000e\u0012\n\b\u0001\u0012\u0006*\u00020 0 0\u001e0\u001e2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J5\u0010,\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b,\u0010\"J5\u0010-\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b-\u0010\"J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010\u0003\u001a\u00020(H\u0002¢\u0006\u0004\b.\u0010/J5\u00100\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b0\u0010\"J5\u00101\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b1\u0010\"J5\u00102\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b2\u0010\"J'\u0010!\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001eH\u0002¢\u0006\u0004\b!\u00103J5\u00104\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b4\u0010\"J5\u0010&\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b&\u0010\"J5\u0010.\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b.\u0010\"J5\u00105\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b5\u0010\"J5\u0010$\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b$\u0010\"J5\u0010*\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b*\u0010\"J5\u00106\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b6\u0010\"J5\u00107\u001a\u001a\u0012\b\u0012\u0006*\u00020 0 *\f\u0012\b\u0012\u0006*\u00020 0 0\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b7\u0010\"J5\u00109\u001a\u001a\u0012\b\u0012\u0006*\u00020808*\f\u0012\b\u0012\u0006*\u000208080\u001e0\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b9\u0010\"J!\u0010$\u001a\f\u0012\b\u0012\u0006*\u00020 0 0\u001e2\u0006\u0010\u0003\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010'J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\b*\u0010<JE\u00104\u001a8\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0>\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0>\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0>\u0012\u0004\u0012\u00020;0=H\u0002¢\u0006\u0004\b4\u0010CJ\u0019\u00100\u001a\f\u0012\b\u0012\u0006*\u00020@0@0:H\u0002¢\u0006\u0004\b0\u0010<J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001eH\u0002¢\u0006\u0004\b&\u00103J\u001f\u0010*\u001a\u00020F2\u0006\u0010\u0003\u001a\u00020D2\u0006\u0010\u0005\u001a\u00020EH\u0002¢\u0006\u0004\b*\u0010GR\u0014\u00100\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010HR\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010IR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010JR\u0014\u0010.\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010KR\u0014\u0010*\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010LR\u0014\u00105\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010MR\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010NR\u0014\u00101\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010OR\u0014\u0010,\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010PR\u0014\u0010!\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010QR\u0014\u00102\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010RR\u0014\u00109\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010SR\u0014\u00106\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010TR&\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0U8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010V\u001a\u0004\b.\u0010W"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/InvestmentAccountHomeWithoutActivationInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;", "p0", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;", "p1", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;", "p2", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "p3", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;", "p4", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;", "p5", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p6", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;", "p7", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "p8", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "p9", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p10", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;", "p11", "Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;", "p12", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;)V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "ToggleMessageCompanion", "(Lio/reactivex/Observable;)Lio/reactivex/Observable;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;)Lio/reactivex/Observable;", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentHomeData;", "ColorUtilsCompanion", "(ZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$InvestmentHomeData;)Lio/reactivex/Observable;", "WakelockPlusApi", "ArtificialStackFrames", "IsEnabledMessageCompanion", "(Z)Lio/reactivex/Observable;", "ColorUtils", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/Observable;", "WakelockPlusApiCompanion", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult$ToggleBalanceDetails;", "WakelockPlusApiCodec", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "()Lio/reactivex/Single;", "Lkotlin/Function4;", "Lio/reactivex/Notification;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "()Lkotlin/jvm/functions/Function4;", "", "", "", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeWaitListFeedbackRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementTypeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeBannerRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeAdvertisementBottomSheetRepository;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeDataRepository;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/analytics/IInvestmentAccountHomeWithoutActivationAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomeCanReactivateRepository;", "Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;", "Lio/reactivex/ObservableTransformer;", "Lio/reactivex/ObservableTransformer;", "()Lio/reactivex/ObservableTransformer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeWithoutActivationInteractor implements IInvestmentAccountHomeWithoutActivationInteractor {
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final IInvestmentAccountHomeWaitListFeedbackRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IInvestmentAccountHomeAdvertisementBottomSheetRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IInvestmentAccountHomeAdvertisementTypeRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ObservableTransformer<InvestmentHomeAction, InvestmentHomeResult> ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IInvestmentAccountHomeWithoutActivationAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IInvestmentAccountHomeDataRepository ToggleMessage;
    private final EyeControlPrefs Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IInvestmentAccountHomePortfolioRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CanReactivateDigitalAccountFeatureFlag WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IInvestmentAccountHomeCanReactivateRepository WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IInvestmentAccountHomeBannerRepository IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final IInvestmentAccountHomeVOMapper WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final SchedulerFacade WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~((~i5) | i7 | i3);
        int i9 = (~i3) | i7;
        int i10 = i8 | (~(i9 | i5)) | (~(i6 | i5 | i3));
        int i11 = ~i9;
        int i12 = (~(i3 | i6)) | i5 | i11;
        int i13 = (~(i7 | i5)) | i11;
        int i14 = i6 + i5 + i2 + (933655473 * i) + ((-1037598838) * i4);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i6) - 925892608) + (470833381 * i5) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i2) + ((-1691877376) * i) + ((-393216000) * i4) + ((-1633878016) * i15);
        int i17 = ((i6 * (-727610197)) - 1081761860) + (i5 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i2 * (-727609241)) + (i * 1532828727) + (i4 * (-747900794)) + (i15 * 556466176);
        switch (i16 + (i17 * i17 * (-1911357440))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
                int i18 = 2 % 2;
                int i19 = WakelockPlusApiCompanioncodec2 + 67;
                _CREATION = i19 % 128;
                int i20 = i19 % 2;
                Unit unit = (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 465165020, -465164987, new Object[]{investmentAccountHomeWithoutActivationInteractor});
                int i21 = WakelockPlusApiCompanioncodec2 + 55;
                _CREATION = i21 % 128;
                int i22 = i21 % 2;
                return unit;
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return WakelockPlusApi(objArr);
            case 11:
                return ArtificialStackFrames(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                return CoroutineDebuggingKt(objArr);
            case 17:
                return _CREATION(objArr);
            case 18:
                return ICustomTabsCallback(objArr);
            case 19:
                return _BOUNDARY(objArr);
            case 20:
                return ICustomTabsCallbackDefault(objArr);
            case 21:
                return ICustomTabsCallbackStub(objArr);
            case 22:
                return ICustomTabsServiceDefault(objArr);
            case 23:
                return ICustomTabsCallbackStubProxy(objArr);
            case 24:
                return ICustomTabsService(objArr);
            case 25:
                return ICustomTabsCallback_Parcel(objArr);
            case 26:
                return ICustomTabsService_Parcel(objArr);
            case 27:
                return IEngagementSignalsCallback(objArr);
            case 28:
                return ICustomTabsServiceStub(objArr);
            case 29:
                return ICustomTabsServiceStubProxy(objArr);
            case 30:
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor2 = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
                InvestmentHomeAction.NavigateToFaqAction navigateToFaqAction = (InvestmentHomeAction.NavigateToFaqAction) objArr[1];
                int i23 = 2 % 2;
                Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor2, "");
                Intrinsics.checkNotNullParameter(navigateToFaqAction, "");
                Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.Navigate(navigateToFaqAction.getDeeplink(), null, false, 6, null));
                int i24 = WakelockPlusApiCompanioncodec2 + 23;
                _CREATION = i24 % 128;
                int i25 = i24 % 2;
                return observableIsEnabledMessage;
            case 31:
                return IEngagementSignalsCallbackDefault(objArr);
            case 32:
                return IEngagementSignalsCallbackStub(objArr);
            case 33:
                return IEngagementSignalsCallback_Parcel(objArr);
            case 34:
                return IPostMessageServiceDefault(objArr);
            case 35:
                return IEngagementSignalsCallbackStubProxy(objArr);
            case 36:
                return IPostMessageService(objArr);
            case 37:
                return IPostMessageService_Parcel(objArr);
            case 38:
                return IPostMessageServiceStubProxy(objArr);
            case 39:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i26 = 2 % 2;
                int i27 = _CREATION + 35;
                WakelockPlusApiCompanioncodec2 = i27 % 128;
                int i28 = i27 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
                int i29 = WakelockPlusApiCompanioncodec2 + 75;
                _CREATION = i29 % 128;
                int i30 = i29 % 2;
                return investmentHomeResult;
            case 40:
                return IPostMessageServiceStub(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public static final /* synthetic */ Observable IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, Boolean.valueOf(z)};
        Observable observable = (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1679956257, -1679956253, objArr);
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observable;
        }
        throw null;
    }

    public static final /* synthetic */ Observable IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeResult investmentHomeResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Observable<InvestmentHomeResult> observableFlutterError = investmentAccountHomeWithoutActivationInteractor.FlutterError(investmentHomeResult);
        int i4 = _CREATION + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableFlutterError;
    }

    @Inject
    public InvestmentAccountHomeWithoutActivationInteractor(IInvestmentAccountHomeWaitListFeedbackRepository iInvestmentAccountHomeWaitListFeedbackRepository, IInvestmentAccountHomeAdvertisementTypeRepository iInvestmentAccountHomeAdvertisementTypeRepository, IInvestmentAccountHomeBannerRepository iInvestmentAccountHomeBannerRepository, IInvestmentAccountHomePortfolioRepository iInvestmentAccountHomePortfolioRepository, IInvestmentAccountHomeAdvertisementBottomSheetRepository iInvestmentAccountHomeAdvertisementBottomSheetRepository, IInvestmentAccountHomeDataRepository iInvestmentAccountHomeDataRepository, SchedulerFacade schedulerFacade, EyeControlPrefs eyeControlPrefs, IInvestmentAccountHomeVOMapper iInvestmentAccountHomeVOMapper, IInvestmentAccountHomeWithoutActivationAnalytics iInvestmentAccountHomeWithoutActivationAnalytics, IReporter iReporter, IInvestmentAccountHomeCanReactivateRepository iInvestmentAccountHomeCanReactivateRepository, CanReactivateDigitalAccountFeatureFlag canReactivateDigitalAccountFeatureFlag) {
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWaitListFeedbackRepository, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeAdvertisementTypeRepository, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeBannerRepository, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomePortfolioRepository, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeAdvertisementBottomSheetRepository, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeDataRepository, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(eyeControlPrefs, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeVOMapper, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeCanReactivateRepository, "");
        Intrinsics.checkNotNullParameter(canReactivateDigitalAccountFeatureFlag, "");
        this.ColorUtils = iInvestmentAccountHomeWaitListFeedbackRepository;
        this.FlutterError = iInvestmentAccountHomeAdvertisementTypeRepository;
        this.IsEnabledMessage = iInvestmentAccountHomeBannerRepository;
        this.IsEnabledMessageCompanion = iInvestmentAccountHomePortfolioRepository;
        this.ColorUtilsCompanion = iInvestmentAccountHomeAdvertisementBottomSheetRepository;
        this.ToggleMessage = iInvestmentAccountHomeDataRepository;
        this.WakelockPlusApiCompanion = schedulerFacade;
        this.Messages_gKt = eyeControlPrefs;
        this.WakelockPlusApi = iInvestmentAccountHomeVOMapper;
        this.ToggleMessageCompanion = iInvestmentAccountHomeWithoutActivationAnalytics;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iReporter;
        this.WakelockPlusApiCodec = iInvestmentAccountHomeCanReactivateRepository;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = canReactivateDigitalAccountFeatureFlag;
        this.ArtificialStackFrames = new ObservableTransformer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda37
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.ObservableTransformer
            public final ObservableSource apply(Observable observable) {
                ObservableSource observableSourceColorUtilsCompanion;
                int i = 2 % 2;
                int i2 = FlutterError + 47;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    observableSourceColorUtilsCompanion = InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.ColorUtils, observable);
                    int i3 = 74 / 0;
                } else {
                    observableSourceColorUtilsCompanion = InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.ColorUtils, observable);
                }
                int i4 = IsEnabledMessage + 51;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceColorUtilsCompanion;
            }
        };
    }

    private static final ObservableSource FlutterError(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Observable observable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(observable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda43
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ObservableSource observableSourceColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    observableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.ColorUtils, (Observable) obj);
                    int i4 = 2 / 0;
                } else {
                    observableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.ColorUtils, (Observable) obj);
                }
                int i5 = FlutterError + 51;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return observableSourceColorUtils;
                }
                throw null;
            }
        };
        Observable observablePublish = observable.publish(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda45
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIEngagementSignalsCallbackStub = InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallbackStub(function1, obj);
                int i5 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceIEngagementSignalsCallbackStub;
            }
        });
        int i2 = _CREATION + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observablePublish;
    }

    private static final ObservableSource ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = _CREATION + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Observable observable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(observable, "");
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion5 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion6 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion7 = RxAppBarLayout.ColorUtilsCompanion();
        Observable observableMergeWith = Observable.merge(investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion((Observable<InvestmentHomeAction>) observable), investmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanion((Observable<InvestmentHomeAction>) observable), investmentAccountHomeWithoutActivationInteractor.FlutterError((Observable<InvestmentHomeAction>) observable), investmentAccountHomeWithoutActivationInteractor.ColorUtils((Observable<InvestmentHomeAction>) observable)).mergeWith(investmentAccountHomeWithoutActivationInteractor.WakelockPlusApi((Observable<InvestmentHomeAction>) observable)).mergeWith(investmentAccountHomeWithoutActivationInteractor.ArtificialStackFrames((Observable<InvestmentHomeAction>) observable)).mergeWith((Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 591008392, -591008361, new Object[]{investmentAccountHomeWithoutActivationInteractor, observable})).mergeWith(investmentAccountHomeWithoutActivationInteractor.Messages_gKt((Observable<InvestmentHomeAction>) observable)).mergeWith(investmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion((Observable<InvestmentHomeAction>) observable)).mergeWith((Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion4, iColorUtilsCompanion3, RxAppBarLayout.ColorUtilsCompanion(), 302777882, -302777856, new Object[]{investmentAccountHomeWithoutActivationInteractor, observable})).mergeWith(investmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((Observable<InvestmentHomeAction>) observable)).mergeWith(investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion((Observable<InvestmentHomeAction>) observable)).mergeWith(investmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0((Observable<InvestmentHomeAction>) observable)).mergeWith((Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion6, iColorUtilsCompanion5, RxAppBarLayout.ColorUtilsCompanion(), -761894722, 761894740, new Object[]{investmentAccountHomeWithoutActivationInteractor, observable})).mergeWith((Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion7, RxAppBarLayout.ColorUtilsCompanion(), 1172041524, -1172041504, new Object[]{observable}));
        int i4 = _CREATION + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableMergeWith;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = _CREATION + 61;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    private final Observable<InvestmentHomeResult> ToggleMessageCompanion(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.LoadInitialDataAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda75
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.FlutterError(this.ColorUtils, (InvestmentHomeAction.LoadInitialDataAction) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSourceFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(this.ColorUtils, (InvestmentHomeAction.LoadInitialDataAction) obj);
                int i4 = IsEnabledMessageCompanion + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceFlutterError;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda76
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallback_Parcel(function12, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallback_Parcel(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return observableFlatMap;
    }

    private static final ObservableSource ColorUtils(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.LoadInitialDataAction loadInitialDataAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(loadInitialDataAction, "");
        Completable completableIsEnabledMessage = investmentAccountHomeWithoutActivationInteractor.IsEnabledMessage();
        Observable<InvestmentHomeVO> observable = investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion().toObservable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda38
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                FlutterError = i3 % 128;
                InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = investmentHomeVO;
                    int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
                    return (InvestmentHomeResult) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 1552282665, -1552282633, objArr);
                }
                objArr[0] = investmentHomeVO;
                int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
                int i4 = 24 / 0;
                return (InvestmentHomeResult) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, RxAppBarLayout.ColorUtilsCompanion(), 1552282665, -1552282633, objArr);
            }
        };
        Observable<R> map = observable.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda39
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                InvestmentHomeResult investmentHomeResultICustomTabsCallback;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    investmentHomeResultICustomTabsCallback = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallback(function1, obj);
                    int i4 = 65 / 0;
                } else {
                    investmentHomeResultICustomTabsCallback = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallback(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 47;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return investmentHomeResultICustomTabsCallback;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda40
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor2 = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.FlutterError(investmentAccountHomeWithoutActivationInteractor2, th);
                }
                InvestmentAccountHomeWithoutActivationInteractor.FlutterError(investmentAccountHomeWithoutActivationInteractor2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableStartWith = map.onErrorReturn(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult investmentHomeResultIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 7 / 0;
                }
                return investmentHomeResultIsEnabledMessageCompanion;
            }
        }).startWith(InvestmentHomeResult.InProgress.INSTANCE);
        final InvestmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3 investmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3 = new InvestmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3(investmentAccountHomeWithoutActivationInteractor);
        Observable observableAndThen = completableIsEnabledMessage.andThen(observableStartWith.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda42
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = investmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(function13, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(function13, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return observableAndThen;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InvestmentHomeResult ColorUtilsCompanion(InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentHomeVO, "");
        InvestmentHomeResult.InvestmentHomeData investmentHomeData = new InvestmentHomeResult.InvestmentHomeData(investmentHomeVO);
        int i2 = _CREATION + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return investmentHomeData;
    }

    private static final InvestmentHomeResult MediaBrowserCompat(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
        int i4 = _CREATION + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return investmentHomeResult;
    }

    private static final InvestmentHomeResult WakelockPlusApiCodec(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(th);
        InvestmentHomeResult.LoadDataError loadDataError = new InvestmentHomeResult.LoadDataError(th);
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return loadDataError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource MediaBrowserCompatCallbackHandler(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 43;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
        return completableSource;
    }

    private final Completable IsEnabledMessage() {
        int i = 2 % 2;
        Single<Boolean> singleColorUtilsCompanion = this.WakelockPlusApiCodec.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda58
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.FlutterError, (Boolean) obj);
                    throw null;
                }
                CompletableSource completableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.FlutterError, (Boolean) obj);
                int i4 = IsEnabledMessage + 125;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return completableSourceColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtilsCompanion.flatMapCompletable(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda59
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSource_BOUNDARY = InvestmentAccountHomeWithoutActivationInteractor._BOUNDARY(function1, obj);
                if (i4 != 0) {
                    int i5 = 86 / 0;
                }
                return completableSource_BOUNDARY;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFlatMapCompletable;
        }
        throw null;
    }

    private static final CompletableSource ColorUtilsCompanion(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, final Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda31
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(this.ColorUtilsCompanion, bool);
                int i5 = ColorUtils + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = _CREATION + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return completableFromAction;
    }

    private static final void FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = _CREATION + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        investmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(bool.booleanValue());
        int i4 = WakelockPlusApiCompanioncodec2 + 13;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    private static final ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeResult investmentHomeResult, Boolean bool) {
        int i = 2 % 2;
        int i2 = _CREATION + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(investmentHomeResult, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Observable<? extends InvestmentHomeResult> observableColorUtilsCompanion = ColorUtilsCompanion(bool.booleanValue(), (InvestmentHomeResult.InvestmentHomeData) investmentHomeResult);
        int i4 = _CREATION + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableColorUtilsCompanion;
    }

    private final Observable<InvestmentHomeResult> FlutterError(final InvestmentHomeResult p0) {
        Observable<InvestmentHomeResult> observableJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z = p0 instanceof InvestmentHomeResult.InvestmentHomeData;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof InvestmentHomeResult.InvestmentHomeData) {
            Observable<Boolean> observable = this.ColorUtilsCompanion.ColorUtils().toObservable();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda7
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 117;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    ObservableSource observableSourceFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(this.FlutterError, p0, (Boolean) obj2);
                    int i6 = IsEnabledMessageCompanion + 111;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return observableSourceFlutterError;
                }
            };
            observableJust = observable.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda8
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 57;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    ObservableSource observableSourceITrustedWebActivityCallback_Parcel = InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityCallback_Parcel(function1, obj2);
                    int i6 = FlutterError + 33;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    return observableSourceITrustedWebActivityCallback_Parcel;
                }
            });
        } else {
            observableJust = Observable.just(p0);
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 17;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return observableJust;
    }

    private static Observable<? extends InvestmentHomeResult> ColorUtilsCompanion(boolean p0, InvestmentHomeResult.InvestmentHomeData p1) {
        Observable<? extends InvestmentHomeResult> observableJust;
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 && p1.getData().getShowDigitalAccountOffer()) {
            Observable observableJust2 = Observable.just(p1);
            Intrinsics.checkNotNullExpressionValue(observableJust2, "");
            Observable observableCast = observableJust2.cast(InvestmentHomeResult.class);
            Intrinsics.checkExpressionValueIsNotNull(observableCast, "");
            observableJust = observableCast.concatWith(IsEnabledMessage(new InvestmentHomeResult.ShowActivationBottomSheet(p1.getData().isEligibleForDebitCard())));
        } else {
            observableJust = Observable.just(p1);
        }
        int i3 = _CREATION + 45;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return observableJust;
        }
        throw null;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi21(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private final Observable<InvestmentHomeResult> WakelockPlusApi(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.RefreshAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda69
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessage, (InvestmentHomeAction.RefreshAction) obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessage, (InvestmentHomeAction.RefreshAction) obj};
                ObservableSource observableSource = (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -75929212, 75929212, objArr2);
                int i4 = FlutterError + 7;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return observableSource;
            }
        };
        Observable<InvestmentHomeResult> observableSwitchMap = observableOfType.switchMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda70
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function1, obj};
                    return (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1035339587, -1035339552, objArr);
                }
                Object[] objArr2 = {function1, obj};
                throw null;
            }
        });
        int i2 = _CREATION + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableSwitchMap;
    }

    private static final InvestmentHomeResult IsEnabledMessageCompanion(InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentHomeVO, "");
        InvestmentHomeResult.InvestmentHomeData investmentHomeData = new InvestmentHomeResult.InvestmentHomeData(investmentHomeVO);
        int i2 = _CREATION + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return investmentHomeData;
    }

    private static final InvestmentHomeResult MediaBrowserCompatItemCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentHomeResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ObservableSource MediaBrowserCompatItemCallbackItemCallbackApi23(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.ObservableSource ArtificialStackFrames(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor._CREATION = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.ColorUtilsCompanion(r4)
            boolean r3 = r4 instanceof br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioException
            r1 = 50
            int r1 = r1 / 0
            if (r3 == 0) goto L40
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.ColorUtilsCompanion(r4)
            boolean r3 = r4 instanceof br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioException
            if (r3 == 0) goto L40
        L2f:
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult$Idle r3 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult.Idle.INSTANCE
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r3)
            io.reactivex.ObservableSource r3 = (io.reactivex.ObservableSource) r3
            int r4 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor._CREATION
            int r4 = r4 + 55
            int r1 = r4 % 128
            goto L53
        L3e:
            int r4 = r4 % r0
            goto L56
        L40:
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult$Failure r3 = new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult$Failure
            r3.<init>(r4)
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult r3 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult) r3
            io.reactivex.Observable r3 = IsEnabledMessage(r3)
            io.reactivex.ObservableSource r3 = (io.reactivex.ObservableSource) r3
            int r4 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor._CREATION
            int r4 = r4 + 33
            int r1 = r4 % 128
        L53:
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanioncodec2 = r1
            goto L3e
        L56:
            int r4 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 11
            int r1 = r4 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor._CREATION = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor.ArtificialStackFrames(br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor, java.lang.Throwable):io.reactivex.ObservableSource");
    }

    private static final ObservableSource FlutterError(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.RefreshAction refreshAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(refreshAction, "");
        Observable<R> map = investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion().toObservable().concatWith(investmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion.IsEnabledMessageCompanion().onErrorComplete()).map(new InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47(new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda46
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult investmentHomeResultFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError((InvestmentHomeVO) obj);
                int i5 = ColorUtilsCompanion + 5;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return investmentHomeResultFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda48
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 27;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceColorUtils;
            }
        };
        Observable observableStartWith = map.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda49
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityService(function1, obj);
                    throw null;
                }
                ObservableSource observableSourceITrustedWebActivityService = InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityService(function1, obj);
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceITrustedWebActivityService;
            }
        }).startWith(InvestmentHomeResult.RefreshInProgress.INSTANCE);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda50
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor2 = this.ColorUtils;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableDoOnSubscribe = observableStartWith.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda51
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1088825123, 1088825134, objArr);
                int i5 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 71 / 0;
                }
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return observableDoOnSubscribe;
        }
        throw null;
    }

    private static final void MediaBrowserCompatItemReceiver(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCodec(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = _CREATION + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ToggleMessageCompanion();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ToggleMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final Observable<InvestmentHomeResult> ArtificialStackFrames(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.WaitListAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda83
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.FlutterError, (InvestmentHomeAction.WaitListAction) obj};
                ObservableSource observableSource = (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1679561787, -1679561762, objArr);
                int i5 = ColorUtils + 53;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return observableSource;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda84
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IPostMessageServiceDefault(function12, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.IPostMessageServiceDefault(function12, obj);
                throw null;
            }
        });
        int i2 = _CREATION + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 86 / 0;
        }
        return observableFlatMap;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi23(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return observableSource;
    }

    private static /* synthetic */ Object IPostMessageServiceStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessage(InvestmentAccountHomeBanner investmentAccountHomeBanner) {
        int i = 2 % 2;
        int i2 = _CREATION + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeBanner, "");
        boolean z = false;
        if (investmentAccountHomeBanner == InvestmentAccountHomeBanner.AlreadyInAwaitingList) {
            int i4 = _CREATION + 47;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplBase1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi217(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = _CREATION + 63;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    private static final ObservableSource _CREATION(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.Failure(th));
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return observableIsEnabledMessage;
    }

    private static final ObservableSource FlutterError(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.WaitListAction waitListAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(waitListAction, "");
        Observable<InvestmentAccountHomeBanner> observable = investmentAccountHomeWithoutActivationInteractor.IsEnabledMessage.ColorUtilsCompanion().toObservable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils((InvestmentAccountHomeBanner) obj);
                int i5 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolColorUtils;
                }
                throw null;
            }
        };
        Observable<R> map = observable.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanion(function12, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanion(function12, obj);
                throw null;
            }
        });
        final InvestmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2 investmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2 = new InvestmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2(investmentAccountHomeWithoutActivationInteractor);
        Observable observableFlatMap = map.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIPostMessageServiceStub = InvestmentAccountHomeWithoutActivationInteractor.IPostMessageServiceStub(investmentAccountHomeWithoutActivationInteractor$waitListProcessor$1$2, obj);
                int i5 = ColorUtilsCompanion + 3;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceIPostMessageServiceStub;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda33
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceWakelockPlusApi = InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApi(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceWakelockPlusApi;
            }
        };
        Observable observableStartWith = observableFlatMap.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda44
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceStub(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSourceICustomTabsServiceStub = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceStub(function12, obj);
                int i4 = FlutterError + 47;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 35 / 0;
                }
                return observableSourceICustomTabsServiceStub;
            }
        }).startWith(InvestmentHomeResult.InProgress.INSTANCE);
        int i2 = _CREATION + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableStartWith;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        if (!zBooleanValue) {
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.WakelockPlusApi();
            Observable observableFromArray = Observable.fromArray(new InvestmentHomeResult.NavigateToDigitalAccountAdvertisement(true), InvestmentHomeResult.Clear.INSTANCE);
            Intrinsics.checkNotNull(observableFromArray);
            return observableFromArray;
        }
        int i5 = i3 + 29;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ToggleMessage();
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -369225480, 369225518, new Object[]{investmentAccountHomeWithoutActivationInteractor});
    }

    private final Observable<InvestmentHomeResult> ColorUtils(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.ChangeBalanceVisibilityAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda29
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceColorUtilsCompanion = InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.ColorUtils, (InvestmentHomeAction.ChangeBalanceVisibilityAction) obj);
                int i5 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceColorUtilsCompanion;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda30
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceCoroutineDebuggingKt = InvestmentAccountHomeWithoutActivationInteractor.CoroutineDebuggingKt(function1, obj);
                int i5 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceCoroutineDebuggingKt;
            }
        });
        int i2 = _CREATION + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableFlatMap;
    }

    private static final ObservableSource INotificationSideChannel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = _CREATION + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSource;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ChangeBalanceVisibilityAction changeBalanceVisibilityAction, ObservableEmitter observableEmitter) {
        int i = 2 % 2;
        int i2 = _CREATION + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(changeBalanceVisibilityAction, "");
        Intrinsics.checkNotNullParameter(observableEmitter, "");
        investmentAccountHomeWithoutActivationInteractor.Messages_gKt.ColorUtilsCompanion(changeBalanceVisibilityAction.getHideBalance());
        observableEmitter.onComplete();
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
    }

    private static /* synthetic */ Object IPostMessageService(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        final InvestmentHomeAction.ChangeBalanceVisibilityAction changeBalanceVisibilityAction = (InvestmentHomeAction.ChangeBalanceVisibilityAction) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(changeBalanceVisibilityAction, "");
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda55
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor2 = this.ColorUtils;
                if (i4 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2, changeBalanceVisibilityAction, observableEmitter);
                } else {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2, changeBalanceVisibilityAction, observableEmitter);
                    int i5 = 1 / 0;
                }
            }
        }).subscribeOn(investmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanion.ColorUtils());
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return observableSubscribeOn;
    }

    private static final boolean IsEnabledMessage(InvestmentHomeAction.ResumeAction resumeAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(resumeAction, "");
            return resumeAction.isToReload();
        }
        Intrinsics.checkNotNullParameter(resumeAction, "");
        resumeAction.isToReload();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean MediaBrowserCompatMediaBrowserImplApi212(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi214(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return observableSource;
        }
        throw null;
    }

    private final Observable<InvestmentHomeResult> Messages_gKt(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.ResumeAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        Observable observableSkip = observableOfType.skip(1L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda64
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(InvestmentAccountHomeWithoutActivationInteractor.ColorUtils((InvestmentHomeAction.ResumeAction) obj));
                int i5 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Observable observableFilter = observableSkip.filter(new Predicate() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda65
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zIPostMessageService = InvestmentAccountHomeWithoutActivationInteractor.IPostMessageService(function1, obj);
                int i5 = ColorUtils + 91;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return zIPostMessageService;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda67
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.IsEnabledMessage, (InvestmentHomeAction.ResumeAction) obj);
                int i5 = ColorUtilsCompanion + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return observableSourceColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableFilter.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda68
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IPostMessageService_Parcel(function13, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.IPostMessageService_Parcel(function13, obj);
                throw null;
            }
        });
        int i2 = _CREATION + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableFlatMap;
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ResumeAction resumeAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(resumeAction, "");
        Observable<InvestmentHomeResult> observableToggleMessageCompanion = investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion();
        int i4 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackDefault(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Observable observableOfType = ((Observable) objArr[1]).ofType(InvestmentHomeAction.RetryAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(this.IsEnabledMessage, (InvestmentHomeAction.RetryAction) obj);
                int i5 = ColorUtils + 49;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return observableSourceFlutterError;
                }
                throw null;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIEngagementSignalsCallbackDefault = InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallbackDefault(function1, obj);
                int i5 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return observableSourceIEngagementSignalsCallbackDefault;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = _CREATION + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return observableFlatMap;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi213(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.RetryAction retryAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(retryAction, "");
        Observable<InvestmentHomeResult> observableToggleMessageCompanion = investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion();
        int i4 = _CREATION + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableToggleMessageCompanion;
    }

    private static final InvestmentHomeResult MediaBrowserCompatMediaBrowserImpl(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentHomeResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final InvestmentHomeResult WakelockPlusApi(InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentHomeVO, "");
        InvestmentHomeResult.InvestmentHomeData investmentHomeData = new InvestmentHomeResult.InvestmentHomeData(investmentHomeVO);
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return investmentHomeData;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi211(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object ICustomTabsServiceStubProxy(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
            investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
            boolean z = th instanceof FinancePortfolioException;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        if (!(th instanceof FinancePortfolioException)) {
            return IsEnabledMessage(new InvestmentHomeResult.Failure(th));
        }
        Observable observableJust = Observable.just(InvestmentHomeResult.Idle.INSTANCE);
        int i3 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return observableJust;
    }

    private final Observable<InvestmentHomeResult> ToggleMessageCompanion() {
        int i = 2 % 2;
        Observable observableConcat = Observable.concat(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().onErrorComplete().toObservable(), ColorUtilsCompanion().toObservable());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i3 % 128;
                InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) obj;
                if (i3 % 2 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentHomeVO);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentHomeVO);
                throw null;
            }
        };
        Observable map = observableConcat.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda24
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function1, obj};
                    return (InvestmentHomeResult) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1264144560, -1264144537, objArr);
                }
                Object[] objArr2 = {function1, obj};
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda25
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion(investmentAccountHomeWithoutActivationInteractor, th);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion(investmentAccountHomeWithoutActivationInteractor, th);
                throw null;
            }
        };
        Observable<InvestmentHomeResult> observableStartWith = map.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda26
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallbackDefault(function13, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallbackDefault(function13, obj);
                throw null;
            }
        }).startWith(InvestmentHomeResult.InProgress.INSTANCE);
        int i2 = _CREATION + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableStartWith;
        }
        throw null;
    }

    private static final ObservableSource MediaBrowserCompatConnectionCallbackConnectionCallbackApi21(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return observableSource;
    }

    private final Observable<InvestmentHomeResult> WakelockPlusApiCompanion(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.ListenPortfolioAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        Observable observableSkip = observableOfType.skip(1L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda27
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.FlutterError, (InvestmentHomeAction.ListenPortfolioAction) obj);
                    throw null;
                }
                ObservableSource observableSourceColorUtilsCompanion = InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.FlutterError, (InvestmentHomeAction.ListenPortfolioAction) obj);
                int i4 = IsEnabledMessage + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceColorUtilsCompanion;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableSkip.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda28
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsService(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSourceICustomTabsService = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsService(function1, obj);
                int i4 = ColorUtilsCompanion + 9;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 75 / 0;
                }
                return observableSourceICustomTabsService;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return observableFlatMap;
    }

    private static /* synthetic */ Object ICustomTabsServiceStub(Object[] objArr) {
        InvestmentHomeResult investmentHomeResult;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentHomeResult;
        }
        throw null;
    }

    private static final InvestmentHomeResult ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentAccountPortfolio investmentAccountPortfolio) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(investmentAccountPortfolio, "");
        InvestmentHomeResult.InvestmentAccountPortfolioData investmentAccountPortfolioData = new InvestmentHomeResult.InvestmentAccountPortfolioData(investmentAccountPortfolio, investmentAccountHomeWithoutActivationInteractor.Messages_gKt.ColorUtilsCompanion());
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountPortfolioData;
    }

    private static final ObservableSource MediaBrowserCompatCustomActionResultReceiver(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static final ObservableSource WakelockPlusApiCompanionExternalSyntheticLambda1(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.LoadDataError(th));
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return observableIsEnabledMessage;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.ListenPortfolioAction listenPortfolioAction = (InvestmentHomeAction.ListenPortfolioAction) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(listenPortfolioAction, "");
        Observable<InvestmentAccountPortfolio> observableIsEnabledMessage = investmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult investmentHomeResultColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(this.FlutterError, (InvestmentAccountPortfolio) obj);
                int i5 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 15 / 0;
                }
                return investmentHomeResultColorUtils;
            }
        };
        Observable<R> map = observableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                InvestmentHomeResult investmentHomeResultArtificialStackFrames;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    investmentHomeResultArtificialStackFrames = InvestmentAccountHomeWithoutActivationInteractor.ArtificialStackFrames(function1, obj);
                    int i4 = 50 / 0;
                } else {
                    investmentHomeResultArtificialStackFrames = InvestmentAccountHomeWithoutActivationInteractor.ArtificialStackFrames(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 99;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return investmentHomeResultArtificialStackFrames;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 15;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 86 / 0;
                }
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        Observable observableStartWith = map.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceICustomTabsCallback_Parcel = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallback_Parcel(function12, obj);
                if (i4 != 0) {
                    int i5 = 40 / 0;
                }
                return observableSourceICustomTabsCallback_Parcel;
            }
        }).startWith(InvestmentHomeResult.InProgress.INSTANCE);
        int i2 = _CREATION + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return observableStartWith;
    }

    private final Observable<InvestmentHomeResult> FlutterError(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.ListenBalanceHideAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda18
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ObservableSource observableSourceIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(this.ColorUtils, (InvestmentHomeAction.ListenBalanceHideAction) obj);
                    int i4 = 44 / 0;
                } else {
                    observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(this.ColorUtils, (InvestmentHomeAction.ListenBalanceHideAction) obj);
                }
                int i5 = FlutterError + 81;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        Observable<InvestmentHomeResult> observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIEngagementSignalsCallback = InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallback(function1, obj);
                int i5 = ColorUtilsCompanion + 77;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return observableSourceIEngagementSignalsCallback;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = _CREATION + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = _CREATION + 81;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentHomeResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) function1.invoke(obj);
        int i3 = 19 / 0;
        return investmentHomeResult;
    }

    private static final InvestmentHomeResult FlutterError(Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        InvestmentHomeResult.BalanceHide balanceHide = new InvestmentHomeResult.BalanceHide(bool.booleanValue());
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return balanceHide;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource ColorUtils(final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ListenBalanceHideAction listenBalanceHideAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(listenBalanceHideAction, "");
        Observable<Boolean> observableStartWith = investmentAccountHomeWithoutActivationInteractor.Messages_gKt.ColorUtils().startWith(Boolean.valueOf(investmentAccountHomeWithoutActivationInteractor.Messages_gKt.ColorUtilsCompanion()));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda52
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult investmentHomeResultIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((Boolean) obj);
                int i5 = ColorUtils + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return investmentHomeResultIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<R> map = observableStartWith.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda53
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion(function12, obj);
                }
                InvestmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion(function12, obj);
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda54
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceColorUtilsCompanion = InvestmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtils + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceColorUtilsCompanion;
            }
        };
        Observable observableOnErrorResumeNext = map.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda56
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(function12, obj);
                int i5 = FlutterError + 57;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return observableSourceIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return observableOnErrorResumeNext;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        ObservableSource observableSource;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            observableSource = (ObservableSource) function1.invoke(obj);
            int i3 = 77 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            observableSource = (ObservableSource) function1.invoke(obj);
        }
        int i4 = _CREATION + 103;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ObservableSource ToggleMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        Observable observableEmpty = Observable.empty();
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableEmpty;
    }

    private static final ObservableSource RemoteActionCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 1;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private final Observable<InvestmentHomeResult> IsEnabledMessageCompanion(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.NavigateToFaqAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda60
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = this.ColorUtilsCompanion;
                InvestmentHomeAction.NavigateToFaqAction navigateToFaqAction = (InvestmentHomeAction.NavigateToFaqAction) obj;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToFaqAction);
                }
                InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToFaqAction);
                throw null;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda61
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityCallbackDefault(function1, obj);
                    throw null;
                }
                ObservableSource observableSourceITrustedWebActivityCallbackDefault = InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityCallbackDefault(function1, obj);
                int i4 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceITrustedWebActivityCallbackDefault;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda62
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.ColorUtilsCompanion};
                Unit unit = (Unit) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2053065992, 2053066014, objArr2);
                int i4 = IsEnabledMessage + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 93 / 0;
                }
                return unit;
            }
        };
        Observable<InvestmentHomeResult> observableDoOnNext = observableFlatMap.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda63
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0(function12, obj);
                int i5 = FlutterError + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = _CREATION + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableDoOnNext;
    }

    private static final void read(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _CREATION + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsService_Parcel(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Observable observableOfType = ((Observable) objArr[1]).ofType(InvestmentHomeAction.NavigateAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(this.FlutterError, (InvestmentHomeAction.NavigateAction) obj);
                int i5 = ColorUtils + 61;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 43 / 0;
                }
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceITrustedWebActivityCallback = InvestmentAccountHomeWithoutActivationInteractor.ITrustedWebActivityCallback(function1, obj);
                int i5 = IsEnabledMessageCompanion + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceITrustedWebActivityCallback;
            }
        });
        int i2 = _CREATION + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableFlatMap;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSource;
        }
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.NavigateAction navigateAction = (InvestmentHomeAction.NavigateAction) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            Intrinsics.checkNotNullParameter(navigateAction, "");
            navigateAction.getAnalyticsCallback();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(navigateAction, "");
        Function0<Unit> analyticsCallback = navigateAction.getAnalyticsCallback();
        if (analyticsCallback != null) {
            int i3 = _CREATION + 63;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 != 0) {
                analyticsCallback.invoke();
                throw null;
            }
            analyticsCallback.invoke();
        }
        return IsEnabledMessage(new InvestmentHomeResult.Navigate(navigateAction.getDeeplink(), navigateAction.getNavDirection(), navigateAction.getReloadOnResume()));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 71;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object IPostMessageServiceDefault(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.NavigateToFeedbackByUserAction navigateToFeedbackByUserAction = (InvestmentHomeAction.NavigateToFeedbackByUserAction) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(navigateToFeedbackByUserAction, "");
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(InvestmentHomeResult.NavigateToUserFeedback.INSTANCE);
        int i4 = _CREATION + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableIsEnabledMessage;
        }
        throw null;
    }

    private static final void INotificationSideChannel_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _CREATION + 49;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private final Observable<InvestmentHomeResult> IsEnabledMessage(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.NavigateToFeedbackByUserAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda71
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = this.ColorUtils;
                InvestmentHomeAction.NavigateToFeedbackByUserAction navigateToFeedbackByUserAction = (InvestmentHomeAction.NavigateToFeedbackByUserAction) obj;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToFeedbackByUserAction);
                }
                ObservableSource observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToFeedbackByUserAction);
                int i5 = 27 / 0;
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda72
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSourceColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(function1, obj);
                int i4 = ColorUtils + 9;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return observableSourceColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda73
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.FlutterError};
                Unit unit = (Unit) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -497416557, 497416570, objArr);
                int i5 = ColorUtils + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Observable<InvestmentHomeResult> observableDoOnNext = observableFlatMap.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda74
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ToggleMessage(function12, obj);
                    throw null;
                }
                InvestmentAccountHomeWithoutActivationInteractor.ToggleMessage(function12, obj);
                int i4 = ColorUtils + 39;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return observableDoOnNext;
        }
        throw null;
    }

    private static final Unit ToggleMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.FlutterError();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource ITrustedWebActivityService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction = (InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(navigateToDigitalAccountAdvertisementAction, "");
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.NavigateToDigitalAccountAdvertisement(navigateToDigitalAccountAdvertisementAction.isSignUpWaitList()));
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
        return observableIsEnabledMessage;
    }

    private final Observable<InvestmentHomeResult> ColorUtilsCompanion(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = this.ColorUtilsCompanion;
                InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction = (InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction) obj;
                if (i4 == 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToDigitalAccountAdvertisementAction);
                }
                ObservableSource observableSourceIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationInteractor, navigateToDigitalAccountAdvertisementAction);
                int i5 = 13 / 0;
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource observableSourceFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    observableSourceFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(function1, obj);
                    int i4 = 84 / 0;
                } else {
                    observableSourceFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceFlutterError;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage};
                Unit unit = (Unit) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 916297635, -916297629, objArr);
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Observable<InvestmentHomeResult> observableDoOnNext = observableFlatMap.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallbackStubProxy(function12, obj);
                int i5 = IsEnabledMessage + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return observableDoOnNext;
    }

    private static final void INotificationSideChannelStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = _CREATION + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback_Parcel(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.IsEnabledMessage();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.IsEnabledMessage();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 59;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IPostMessageService_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return observableSource;
    }

    private static final ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToWithdrawListAction navigateToWithdrawListAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(navigateToWithdrawListAction, "");
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.NavigateToWithdrawList(navigateToWithdrawListAction.getFutureWithdrawalVO()));
        int i2 = _CREATION + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableIsEnabledMessage;
    }

    private static final void MediaBrowserCompatMediaBrowserImplBase5(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Observable<InvestmentHomeResult> WakelockPlusApiCompanionExternalSyntheticLambda0(Observable<InvestmentHomeAction> p0) {
        int i = 2 % 2;
        Observable<U> observableOfType = p0.ofType(InvestmentHomeAction.NavigateToWithdrawListAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda66
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.FlutterError, (InvestmentHomeAction.NavigateToWithdrawListAction) obj};
                ObservableSource observableSource = (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -281979369, 281979376, objArr);
                int i5 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return observableSource;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda77
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {function1, obj};
                    return (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1944429089, 1944429098, objArr);
                }
                Object[] objArr2 = {function1, obj};
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda87
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(this.FlutterError);
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Observable<InvestmentHomeResult> observableDoOnNext = observableFlatMap.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda88
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.Messages_gKt(function12, obj);
                int i5 = FlutterError + 37;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 53 / 0;
                }
            }
        });
        int i2 = _CREATION + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return observableDoOnNext;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.Messages_gKt();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.Messages_gKt();
        int i3 = 4 / 0;
        return Unit.INSTANCE;
    }

    private static final ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ToastAction toastAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(toastAction, "");
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(new InvestmentHomeResult.ShowToast(toastAction.getMessage()));
        int i2 = _CREATION + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Observable observableOfType = ((Observable) objArr[1]).ofType(InvestmentHomeAction.ToastAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda85
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(this.FlutterError, (InvestmentHomeAction.ToastAction) obj);
                int i5 = ColorUtilsCompanion + 99;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 81 / 0;
                }
                return observableSourceIsEnabledMessage;
            }
        };
        Observable observableFlatMap = observableOfType.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda86
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceWakelockPlusApi = InvestmentAccountHomeWithoutActivationInteractor.WakelockPlusApi(function1, obj);
                int i5 = IsEnabledMessage + 85;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceWakelockPlusApi;
            }
        });
        int i2 = _CREATION + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return observableFlatMap;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi216(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = 31 / 0;
        return observableSource;
    }

    private static final InvestmentHomeResult.ToggleBalanceDetails FlutterError(InvestmentHomeAction.ShowHideBalanceDetailsAction showHideBalanceDetailsAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(showHideBalanceDetailsAction, "");
        InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetails = new InvestmentHomeResult.ToggleBalanceDetails(showHideBalanceDetailsAction.getShow());
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return toggleBalanceDetails;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        int i = 2 % 2;
        Observable observableOfType = ((Observable) objArr[0]).ofType(InvestmentHomeAction.ShowHideBalanceDetailsAction.class);
        Intrinsics.checkExpressionValueIsNotNull(observableOfType, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetailsIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((InvestmentHomeAction.ShowHideBalanceDetailsAction) obj);
                int i5 = FlutterError + 121;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 24 / 0;
                }
                return toggleBalanceDetailsIsEnabledMessage;
            }
        };
        Observable map = observableOfType.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetails_CREATION = InvestmentAccountHomeWithoutActivationInteractor._CREATION(function1, obj);
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return toggleBalanceDetails_CREATION;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final InvestmentHomeResult.ToggleBalanceDetails MediaBrowserCompatMediaBrowserImplApi215(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetails = (InvestmentHomeResult.ToggleBalanceDetails) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return toggleBalanceDetails;
    }

    private static Observable<InvestmentHomeResult> IsEnabledMessage(InvestmentHomeResult p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Observable<InvestmentHomeResult> observableFromArray = Observable.fromArray(p0, InvestmentHomeResult.Clear.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(observableFromArray, "");
        int i4 = WakelockPlusApiCompanioncodec2 + 117;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableFromArray;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InvestmentHomeVO IsEnabledMessageCompanion(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function4, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Intrinsics.checkNotNullParameter(obj3, "");
        Intrinsics.checkNotNullParameter(obj4, "");
        InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) function4.invoke(obj, obj2, obj3, obj4);
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeVO;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit Messages_gKt(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
            unit = Unit.INSTANCE;
            int i3 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return unit;
    }

    private final Single<InvestmentHomeVO> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<Notification<InvestmentAccountData>> singleMaterialize = this.ToggleMessage.ColorUtils().materialize();
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        Single singleMaterialize2 = ((Single) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -390141713, 390141734, new Object[]{this})).materialize();
        Single<Notification<InvestmentAccountHomeBanner>> singleMaterialize3 = this.IsEnabledMessage.ColorUtilsCompanion().materialize();
        Single<Notification<DigitalAccountAdvertisementType>> singleMaterialize4 = this.FlutterError.ColorUtils().materialize();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        final Function4 function4 = (Function4) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, RxAppBarLayout.ColorUtilsCompanion(), 1021612365, -1021612348, new Object[]{this});
        Single singleZip = Single.zip(singleMaterialize, singleMaterialize2, singleMaterialize3, singleMaterialize4, new io.reactivex.functions.Function4() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda78
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(function4, obj, obj2, obj3, obj4);
                    throw null;
                }
                InvestmentHomeVO investmentHomeVOColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(function4, obj, obj2, obj3, obj4);
                int i4 = FlutterError + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return investmentHomeVOColorUtils;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda79
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = InvestmentAccountHomeWithoutActivationInteractor.FlutterError(this.IsEnabledMessageCompanion);
                int i5 = ColorUtilsCompanion + 117;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        Single singleDoOnSubscribe = singleZip.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda80
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.IEngagementSignalsCallbackStubProxy(function1, obj);
                int i5 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda81
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(this.FlutterError, (InvestmentHomeVO) obj);
                int i5 = ColorUtils + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Single<InvestmentHomeVO> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda82
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceStubProxy(function12, obj);
                    throw null;
                }
                InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceStubProxy(function12, obj);
                int i4 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "");
        int i2 = _CREATION + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return singleDoOnSuccess;
    }

    private static final void write(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _CREATION + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            investmentHomeVO.getBanner().getShowActivationBanner();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        if (investmentHomeVO.getBanner().getShowActivationBanner()) {
            investmentAccountHomeWithoutActivationInteractor.ToggleMessageCompanion.ColorUtils();
            int i3 = WakelockPlusApiCompanioncodec2 + 13;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = _CREATION + 29;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 37 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Function4 function4 = new Function4() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda57
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor2 = this.FlutterError;
                Notification notification = (Notification) obj;
                if (i4 != 0) {
                    return InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2, notification, (Notification) obj2, (Notification) obj3, (Notification) obj4);
                }
                InvestmentHomeVO investmentHomeVOColorUtils = InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(investmentAccountHomeWithoutActivationInteractor2, notification, (Notification) obj2, (Notification) obj3, (Notification) obj4);
                int i5 = 67 / 0;
                return investmentHomeVOColorUtils;
            }
        };
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return function4;
    }

    private static final InvestmentHomeVO IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Notification notification, Notification notification2, Notification notification3, Notification notification4) throws Throwable {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(notification, "");
        Intrinsics.checkNotNullParameter(notification2, "");
        Intrinsics.checkNotNullParameter(notification3, "");
        Intrinsics.checkNotNullParameter(notification4, "");
        if (notification.isOnNext()) {
            int i2 = WakelockPlusApiCompanioncodec2 + 123;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            if (notification3.isOnNext() && notification4.isOnNext() && !(!notification2.isOnNext())) {
                int i4 = _CREATION + 27;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                IInvestmentAccountHomeVOMapper iInvestmentAccountHomeVOMapper = investmentAccountHomeWithoutActivationInteractor.WakelockPlusApi;
                Object value = notification.getValue();
                Intrinsics.checkNotNull(value);
                Object value2 = notification2.getValue();
                Intrinsics.checkNotNull(value2);
                Object value3 = notification3.getValue();
                Intrinsics.checkNotNull(value3);
                Object value4 = notification4.getValue();
                Intrinsics.checkNotNull(value4);
                InvestmentHomeVO investmentHomeVOIsEnabledMessageCompanion = iInvestmentAccountHomeVOMapper.IsEnabledMessageCompanion((InvestmentAccountData) value, (InvestmentAccountPortfolio) value2, (InvestmentAccountHomeBanner) value3, (DigitalAccountAdvertisementType) value4);
                int i6 = _CREATION + 45;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                int i7 = i6 % 2;
                return investmentHomeVOIsEnabledMessageCompanion;
            }
        }
        Throwable error = notification.getError();
        if (error != null) {
            throw error;
        }
        Throwable error2 = notification2.getError();
        if (error2 != null) {
            throw error2;
        }
        Throwable error3 = notification3.getError();
        if (error3 != null) {
            throw error3;
        }
        Throwable error4 = notification4.getError();
        Intrinsics.checkNotNull(error4);
        throw error4;
    }

    private static final void AudioAttributesImplApi26Parcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Single<InvestmentAccountPortfolio> singleFirstOrError = investmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion.IsEnabledMessage().firstOrError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = ColorUtils + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<InvestmentAccountPortfolio> singleDoOnError = singleFirstOrError.doOnError(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda21
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsCallbackStub(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        int i2 = _CREATION + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleDoOnError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
            investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = _CREATION + 83;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final ObservableSource AudioAttributesCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 65;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return observableSource;
        }
        throw null;
    }

    private static final ObservableSource IsEnabledMessageCompanion(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedback, "");
        Observable observableFromArray = Observable.fromArray(new InvestmentHomeResult.WaitListFeedback(digitalAccountWaitListFeedback), InvestmentHomeResult.Clear.INSTANCE);
        int i2 = _CREATION + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return observableFromArray;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        ObservableSource observableSource;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            observableSource = (ObservableSource) function1.invoke(obj);
            int i3 = 83 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            observableSource = (ObservableSource) function1.invoke(obj);
        }
        int i4 = _CREATION + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object IPostMessageServiceStubProxy(Object[] objArr) {
        final InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        Observable<DigitalAccountWaitListFeedback> observable = investmentAccountHomeWithoutActivationInteractor.ColorUtils.FlutterError().toObservable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda32
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessage = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessage((DigitalAccountWaitListFeedback) obj);
                if (i4 == 0) {
                    int i5 = 22 / 0;
                }
                return observableSourceIsEnabledMessage;
            }
        };
        Observable observableStartWith = observable.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda34
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {function1, obj};
                ObservableSource observableSource = (ObservableSource) InvestmentAccountHomeWithoutActivationInteractor.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2002465235, 2002465249, objArr2);
                int i5 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return observableSource;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).startWith(InvestmentHomeResult.InProgress.INSTANCE);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeWithoutActivationInteractor.Messages_gKt(this.FlutterError, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSourceMessages_gKt = InvestmentAccountHomeWithoutActivationInteractor.Messages_gKt(this.FlutterError, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return observableSourceMessages_gKt;
                }
                throw null;
            }
        };
        Observable observableOnErrorResumeNext = observableStartWith.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda36
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource observableSourceICustomTabsServiceDefault;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    observableSourceICustomTabsServiceDefault = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceDefault(function12, obj);
                    int i4 = 33 / 0;
                } else {
                    observableSourceICustomTabsServiceDefault = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsServiceDefault(function12, obj);
                }
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return observableSourceICustomTabsServiceDefault;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return observableOnErrorResumeNext;
    }

    private static final ObservableSource WakelockPlusApiCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationInteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeWithoutActivationInteractor.ColorUtilsCompanion(th);
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(InvestmentHomeResult.WaitListFeedbackError.INSTANCE);
        int i4 = WakelockPlusApiCompanioncodec2 + 9;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableIsEnabledMessage;
    }

    private final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(th);
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(th);
            int i3 = 28 / 0;
        }
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            MediaBrowserCompatMediaBrowserImplApi21(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi21 = MediaBrowserCompatMediaBrowserImplApi21(function1, obj);
        int i3 = _CREATION + 21;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return observableSourceMediaBrowserCompatMediaBrowserImplApi21;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStub(Object[] objArr) {
        InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult investmentHomeResultColorUtilsCompanion = ColorUtilsCompanion(investmentHomeVO);
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 67;
        _CREATION = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentHomeResultColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.WaitListAction waitListAction = (InvestmentHomeAction.WaitListAction) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(investmentAccountHomeWithoutActivationInteractor, waitListAction);
        }
        FlutterError(investmentAccountHomeWithoutActivationInteractor, waitListAction);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult investmentHomeResultMediaBrowserCompatMediaBrowserImpl = MediaBrowserCompatMediaBrowserImpl(function1, obj);
        int i4 = _CREATION + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentHomeResultMediaBrowserCompatMediaBrowserImpl;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(investmentAccountHomeWithoutActivationInteractor);
        int i4 = _CREATION + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceAudioAttributesCompatParcelizer = AudioAttributesCompatParcelizer(function1, obj);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return observableSourceAudioAttributesCompatParcelizer;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(investmentAccountHomeWithoutActivationInteractor);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        int i5 = _CREATION + 119;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return unitToggleMessage;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatItemReceiver(function1, obj);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 1718199589, -1718199552, new Object[]{function1, obj});
        int i4 = _CREATION + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.NavigateToWithdrawListAction navigateToWithdrawListAction = (InvestmentHomeAction.NavigateToWithdrawListAction) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtils = ColorUtils(investmentAccountHomeWithoutActivationInteractor, navigateToWithdrawListAction);
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSourceColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor = (InvestmentAccountHomeWithoutActivationInteractor) objArr[0];
        InvestmentHomeAction.RefreshAction refreshAction = (InvestmentHomeAction.RefreshAction) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(investmentAccountHomeWithoutActivationInteractor, refreshAction);
            throw null;
        }
        ObservableSource observableSourceFlutterError = FlutterError(investmentAccountHomeWithoutActivationInteractor, refreshAction);
        int i3 = _CREATION + 53;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return observableSourceFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.IInvestmentAccountHomeWithoutActivationInteractor
    public final ObservableTransformer<InvestmentHomeAction, InvestmentHomeResult> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        ObservableTransformer<InvestmentHomeAction, InvestmentHomeResult> observableTransformer = this.ArtificialStackFrames;
        int i5 = i2 + 71;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return observableTransformer;
    }

    private static final ObservableSource MediaBrowserCompatMediaBrowserImplApi26(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1718199589, -1718199552, objArr);
    }

    private static final Boolean MediaBrowserCompatMediaBrowserImplBase(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Boolean) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1689143650, -1689143610, objArr);
    }

    private static Observable<InvestmentHomeResult.ToggleBalanceDetails> WakelockPlusApiCodec(Observable<InvestmentHomeAction> p0) {
        Object[] objArr = {p0};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1172041524, -1172041504, objArr);
    }

    private final Observable<InvestmentHomeResult> WakelockPlusApiCompanioncodec2(Observable<InvestmentHomeAction> p0) {
        Object[] objArr = {this, p0};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -761894722, 761894740, objArr);
    }

    private final Observable<InvestmentHomeResult> WakelockPlusApiCompanionExternalSyntheticLambda1(Observable<InvestmentHomeAction> p0) {
        Object[] objArr = {this, p0};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 591008392, -591008361, objArr);
    }

    private static final ObservableSource WakelockPlusApiCompanioncodec2(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, th};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1170543075, 1170543104, objArr);
    }

    private static final InvestmentHomeResult MediaBrowserCompatCustomActionCallback(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2023151471, 2023151499, objArr);
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ListenPortfolioAction listenPortfolioAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, listenPortfolioAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1778078838, -1778078811, objArr);
    }

    private final Function4<Notification<InvestmentAccountData>, Notification<InvestmentAccountPortfolio>, Notification<InvestmentAccountHomeBanner>, Notification<DigitalAccountAdvertisementType>, InvestmentHomeVO> WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return (Function4) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1021612365, -1021612348, objArr);
    }

    private static final ObservableSource MediaBrowserCompatConnectionCallbackConnectionCallbackInternal(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1294071158, 1294071173, objArr);
    }

    private static final ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateAction navigateAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -920140414, 920140433, objArr);
    }

    private final Observable<InvestmentHomeResult> ToggleMessage(Observable<InvestmentHomeAction> p0) {
        Object[] objArr = {this, p0};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 302777882, -302777856, objArr);
    }

    private final Observable<InvestmentHomeResult> IsEnabledMessageCompanion(boolean p0) {
        Object[] objArr = {this, Boolean.valueOf(p0)};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1679956257, -1679956253, objArr);
    }

    private static final CompletableSource MediaBrowserCompatApi21Impl(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (CompletableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1867481979, -1867481978, objArr);
    }

    private static final ObservableSource MediaBrowserCompatConnectionCallback(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 133539520, -133539512, objArr);
    }

    private static final InvestmentHomeResult AudioAttributesImplBaseParcelizer(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1983618350, 1983618389, objArr);
    }

    private static final Unit FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeVO investmentHomeVO) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, investmentHomeVO};
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -465560889, 465560901, objArr);
    }

    private static final void AudioAttributesImplApi21Parcelizer(Function1 function1, Object obj) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 2067996526, -2067996510, new Object[]{function1, obj});
    }

    private final Single<InvestmentAccountPortfolio> ColorUtils() {
        Object[] objArr = {this};
        return (Single) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -390141713, 390141734, objArr);
    }

    private static final ObservableSource IconCompatParcelizer(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1733658975, 1733658999, objArr);
    }

    private final Observable<InvestmentHomeResult> FlutterError() {
        Object[] objArr = {this};
        return (Observable) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -369225480, 369225518, objArr);
    }

    private static final ObservableSource INotificationSideChannelStub(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1100487149, -1100487147, objArr);
    }

    private static final ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToFeedbackByUserAction navigateToFeedbackByUserAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToFeedbackByUserAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 97086797, -97086763, objArr);
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToFaqAction navigateToFaqAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToFaqAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 318814114, -318814084, objArr);
    }

    private static final Unit WakelockPlusApiCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor};
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 465165020, -465164987, objArr);
    }

    private static final ObservableSource FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToDigitalAccountAdvertisementAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1521468329, 1521468332, objArr);
    }

    private static final ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ChangeBalanceVisibilityAction changeBalanceVisibilityAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, changeBalanceVisibilityAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 506975242, -506975206, objArr);
    }

    private static final InvestmentHomeResult INotificationSideChannelDefault(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -219002432, 219002437, objArr);
    }

    private static final ObservableSource ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2059485587, 2059485597, objArr);
    }

    public static /* synthetic */ CompletableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, bool);
        }
        ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource Messages_gKt(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(investmentAccountHomeWithoutActivationInteractor, th);
        }
        WakelockPlusApiCompanion(investmentAccountHomeWithoutActivationInteractor, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource ITrustedWebActivityService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatItemCallbackItemCallbackApi23 = MediaBrowserCompatItemCallbackItemCallbackApi23(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceMediaBrowserCompatItemCallbackItemCallbackApi23;
    }

    public static /* synthetic */ ObservableSource ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -2059485587, 2059485597, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToDigitalAccountAdvertisementAction navigateToDigitalAccountAdvertisementAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToDigitalAccountAdvertisementAction};
            return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1521468329, 1521468332, objArr);
        }
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        throw null;
    }

    public static /* synthetic */ ObservableSource ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1944429089, 1944429098, objArr);
    }

    public static /* synthetic */ ObservableSource ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1294071158, 1294071173, new Object[]{function1, obj});
        int i4 = _CREATION + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1088825123, 1088825134, new Object[]{function1, obj});
    }

    public static /* synthetic */ ObservableSource IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi214 = MediaBrowserCompatMediaBrowserImplApi214(function1, obj);
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return observableSourceMediaBrowserCompatMediaBrowserImplApi214;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor};
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2053065992, 2053066014, objArr);
    }

    public static /* synthetic */ ObservableSource WakelockPlusApi(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSource_CREATION = _CREATION(investmentAccountHomeWithoutActivationInteractor, th);
        int i4 = _CREATION + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSource_CREATION;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.WaitListAction waitListAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, waitListAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1679561787, -1679561762, objArr);
    }

    public static /* synthetic */ ObservableSource IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplBase1 = MediaBrowserCompatMediaBrowserImplBase1(function1, obj);
        int i4 = _CREATION + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return observableSourceMediaBrowserCompatMediaBrowserImplBase1;
    }

    public static /* synthetic */ ObservableSource FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.LoadInitialDataAction loadInitialDataAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtils = ColorUtils(investmentAccountHomeWithoutActivationInteractor, loadInitialDataAction);
        int i4 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return observableSourceColorUtils;
    }

    public static /* synthetic */ ObservableSource ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceRemoteActionCompatParcelizer = RemoteActionCompatParcelizer(function1, obj);
        int i4 = _CREATION + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceRemoteActionCompatParcelizer;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.RefreshAction refreshAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, refreshAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -75929212, 75929212, objArr);
    }

    public static /* synthetic */ InvestmentHomeResult.ToggleBalanceDetails IsEnabledMessage(InvestmentHomeAction.ShowHideBalanceDetailsAction showHideBalanceDetailsAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetailsFlutterError = FlutterError(showHideBalanceDetailsAction);
        int i4 = WakelockPlusApiCompanioncodec2 + 55;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return toggleBalanceDetailsFlutterError;
    }

    public static /* synthetic */ ObservableSource IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi23 = MediaBrowserCompatMediaBrowserImplApi23(function1, obj);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return observableSourceMediaBrowserCompatMediaBrowserImplApi23;
    }

    public static /* synthetic */ ObservableSource IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {function1, obj};
            return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 133539520, -133539512, objArr);
        }
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        throw null;
    }

    public static /* synthetic */ void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 2067996526, -2067996510, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 91;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    public static /* synthetic */ ObservableSource IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            ITrustedWebActivityCallbackStub(function1, obj);
            throw null;
        }
        ObservableSource observableSourceITrustedWebActivityCallbackStub = ITrustedWebActivityCallbackStub(function1, obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 7;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return observableSourceITrustedWebActivityCallbackStub;
    }

    public static /* synthetic */ boolean ColorUtils(InvestmentHomeAction.ResumeAction resumeAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(resumeAction);
        int i4 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    public static /* synthetic */ boolean IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        boolean zMediaBrowserCompatMediaBrowserImplApi212 = MediaBrowserCompatMediaBrowserImplApi212(function1, obj);
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 41;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return zMediaBrowserCompatMediaBrowserImplApi212;
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = _CREATION + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(investmentAccountHomeWithoutActivationInteractor);
        int i4 = _CREATION + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentHomeResult ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentAccountPortfolio investmentAccountPortfolio) {
        int i = 2 % 2;
        int i2 = _CREATION + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, investmentAccountPortfolio);
        }
        ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, investmentAccountPortfolio);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource ToggleMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1170543075, 1170543104, new Object[]{investmentAccountHomeWithoutActivationInteractor, th});
        int i4 = WakelockPlusApiCompanioncodec2 + 119;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return observableSource;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateAction navigateAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -920140414, 920140433, new Object[]{investmentAccountHomeWithoutActivationInteractor, navigateAction});
        int i4 = _CREATION + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSource;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Observable observable) {
        int i = 2 % 2;
        int i2 = _CREATION + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(investmentAccountHomeWithoutActivationInteractor, observable);
            obj.hashCode();
            throw null;
        }
        ObservableSource observableSourceFlutterError = FlutterError(investmentAccountHomeWithoutActivationInteractor, observable);
        int i3 = _CREATION + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return observableSourceFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentHomeVO ColorUtils(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj5 = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(function4, obj, obj2, obj3, obj4);
            obj5.hashCode();
            throw null;
        }
        InvestmentHomeVO investmentHomeVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(function4, obj, obj2, obj3, obj4);
        int i3 = WakelockPlusApiCompanioncodec2 + 117;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return investmentHomeVOIsEnabledMessageCompanion;
        }
        obj5.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToFeedbackByUserAction navigateToFeedbackByUserAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 97086797, -97086763, new Object[]{investmentAccountHomeWithoutActivationInteractor, navigateToFeedbackByUserAction});
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    public static /* synthetic */ InvestmentHomeResult ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return MediaBrowserCompatItemCallback(function1, obj);
        }
        MediaBrowserCompatItemCallback(function1, obj);
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtils(InvestmentAccountHomeBanner investmentAccountHomeBanner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(investmentAccountHomeBanner);
            throw null;
        }
        Boolean boolIsEnabledMessage = IsEnabledMessage(investmentAccountHomeBanner);
        int i3 = WakelockPlusApiCompanioncodec2 + 123;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return boolIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeWithoutActivationInteractor);
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 75;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ InvestmentHomeResult IsEnabledMessage(InvestmentHomeVO investmentHomeVO) {
        Object[] objArr = {investmentHomeVO};
        return (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1552282665, -1552282633, objArr);
    }

    public static /* synthetic */ InvestmentHomeVO ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Notification notification, Notification notification2, Notification notification3, Notification notification4) throws Throwable {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeVO investmentHomeVOIsEnabledMessage = IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, notification, notification2, notification3, notification4);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 79;
        _CREATION = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentHomeVOIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Observable observable) {
        int i = 2 % 2;
        int i2 = _CREATION + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIsEnabledMessage = IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, observable);
        int i4 = _CREATION + 109;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceIsEnabledMessage;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ListenBalanceHideAction listenBalanceHideAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtils = ColorUtils(investmentAccountHomeWithoutActivationInteractor, listenBalanceHideAction);
        int i4 = _CREATION + 111;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return observableSourceColorUtils;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ChangeBalanceVisibilityAction changeBalanceVisibilityAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 506975242, -506975206, new Object[]{investmentAccountHomeWithoutActivationInteractor, changeBalanceVisibilityAction});
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSource;
    }

    public static /* synthetic */ ObservableSource ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi217 = MediaBrowserCompatMediaBrowserImplApi217(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSourceMediaBrowserCompatMediaBrowserImplApi217;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ToastAction toastAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, toastAction);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSourceColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceITrustedWebActivityServiceStub = ITrustedWebActivityServiceStub(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceITrustedWebActivityServiceStub;
    }

    public static /* synthetic */ void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        write(function1, obj);
        int i4 = _CREATION + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    public static /* synthetic */ ObservableSource IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi213 = MediaBrowserCompatMediaBrowserImplApi213(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 1;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceMediaBrowserCompatMediaBrowserImplApi213;
    }

    public static /* synthetic */ void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelStubProxy(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToFaqAction navigateToFaqAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToFaqAction};
            return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 318814114, -318814084, objArr);
        }
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeResult investmentHomeResult, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(investmentAccountHomeWithoutActivationInteractor, investmentHomeResult, bool);
        }
        ColorUtils(investmentAccountHomeWithoutActivationInteractor, investmentHomeResult, bool);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(investmentAccountHomeWithoutActivationInteractor, th);
        int i4 = _CREATION + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeWithoutActivationInteractor, th);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 115;
        _CREATION = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return observableSourceWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ void ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ChangeBalanceVisibilityAction changeBalanceVisibilityAction, ObservableEmitter observableEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(investmentAccountHomeWithoutActivationInteractor, changeBalanceVisibilityAction, observableEmitter);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = _CREATION + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ InvestmentHomeResult IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(bool);
        }
        FlutterError(bool);
        throw null;
    }

    public static /* synthetic */ ObservableSource ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1733658975, 1733658999, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        AudioAttributesImplApi26Parcelizer(function1, obj);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        int i5 = _CREATION + 19;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ ObservableSource ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return MediaBrowserCompatCustomActionResultReceiver(function1, obj);
        }
        MediaBrowserCompatCustomActionResultReceiver(function1, obj);
        throw null;
    }

    public static /* synthetic */ ObservableSource ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return MediaBrowserCompatConnectionCallbackConnectionCallbackApi21(function1, obj);
        }
        MediaBrowserCompatConnectionCallbackConnectionCallbackApi21(function1, obj);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, investmentHomeVO};
            return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -465560889, 465560901, objArr);
        }
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        throw null;
    }

    public static /* synthetic */ ObservableSource FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.RetryAction retryAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, retryAction);
        }
        IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, retryAction);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        CompletableSource completableSource = (CompletableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 1867481979, -1867481978, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 43;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSource;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentHomeResult.ToggleBalanceDetails _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult.ToggleBalanceDetails toggleBalanceDetailsMediaBrowserCompatMediaBrowserImplApi215 = MediaBrowserCompatMediaBrowserImplApi215(function1, obj);
        int i4 = _CREATION + 3;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return toggleBalanceDetailsMediaBrowserCompatMediaBrowserImplApi215;
    }

    public static /* synthetic */ ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ResumeAction resumeAction) {
        int i = 2 % 2;
        int i2 = _CREATION + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, resumeAction);
        }
        IsEnabledMessage(investmentAccountHomeWithoutActivationInteractor, resumeAction);
        throw null;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.ListenPortfolioAction listenPortfolioAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, RxAppBarLayout.ColorUtilsCompanion(), 1778078838, -1778078811, new Object[]{investmentAccountHomeWithoutActivationInteractor, listenPortfolioAction});
        int i3 = WakelockPlusApiCompanioncodec2 + 35;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return observableSource;
    }

    public static /* synthetic */ InvestmentHomeResult FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult investmentHomeResultWakelockPlusApiCodec = WakelockPlusApiCodec(investmentAccountHomeWithoutActivationInteractor, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeResultWakelockPlusApiCodec;
    }

    public static /* synthetic */ ObservableSource ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return MediaBrowserCompatMediaBrowserImplApi211(function1, obj);
        }
        MediaBrowserCompatMediaBrowserImplApi211(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return INotificationSideChannel(function1, obj);
        }
        INotificationSideChannel(function1, obj);
        throw null;
    }

    public static /* synthetic */ InvestmentHomeResult ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return MediaBrowserCompat(function1, obj);
        }
        MediaBrowserCompat(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentHomeResult ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -2023151471, 2023151499, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeResult;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        read(function1, obj);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        int i5 = _CREATION + 89;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(digitalAccountWaitListFeedback);
        }
        IsEnabledMessageCompanion(digitalAccountWaitListFeedback);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = _CREATION + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(investmentAccountHomeWithoutActivationInteractor, bool);
        int i4 = WakelockPlusApiCompanioncodec2 + 111;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ InvestmentHomeResult WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1264144560, -1264144537, objArr);
    }

    public static /* synthetic */ InvestmentHomeResult ColorUtils(InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(investmentHomeVO);
        }
        WakelockPlusApi(investmentHomeVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1035339587, -1035339552, objArr);
    }

    public static /* synthetic */ ObservableSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -2002465235, 2002465249, objArr);
    }

    public static /* synthetic */ ObservableSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatMediaBrowserImplApi216 = MediaBrowserCompatMediaBrowserImplApi216(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 3;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return observableSourceMediaBrowserCompatMediaBrowserImplApi216;
    }

    public static /* synthetic */ InvestmentHomeResult ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, RxAppBarLayout.ColorUtilsCompanion(), -219002432, 219002437, objArr);
        int i3 = WakelockPlusApiCompanioncodec2 + 45;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return investmentHomeResult;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        MediaBrowserCompatMediaBrowserImplBase5(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannel_Parcel(function1, obj);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
    }

    public static /* synthetic */ Boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        Boolean bool = (Boolean) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), 1689143650, -1689143610, new Object[]{function1, obj});
        int i4 = _CREATION + 47;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceITrustedWebActivityServiceStubProxy = ITrustedWebActivityServiceStubProxy(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceITrustedWebActivityServiceStubProxy;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor};
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -497416557, 497416570, objArr);
    }

    public static /* synthetic */ InvestmentHomeResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        InvestmentHomeResult investmentHomeResult = (InvestmentHomeResult) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1983618350, 1983618389, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanioncodec2 + 109;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeResult;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        int i = 2 % 2;
        int i2 = _CREATION + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(investmentAccountHomeWithoutActivationInteractor);
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ ObservableSource ColorUtils(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceArtificialStackFrames = ArtificialStackFrames(investmentAccountHomeWithoutActivationInteractor, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceArtificialStackFrames;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, InvestmentHomeAction.NavigateToWithdrawListAction navigateToWithdrawListAction) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor, navigateToWithdrawListAction};
        return (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -281979369, 281979376, objArr);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor) {
        Object[] objArr = {investmentAccountHomeWithoutActivationInteractor};
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 916297635, -916297629, objArr);
    }

    public static /* synthetic */ ObservableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceITrustedWebActivityService_Parcel = ITrustedWebActivityService_Parcel(function1, obj);
        int i4 = _CREATION + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSourceITrustedWebActivityService_Parcel;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationInteractor investmentAccountHomeWithoutActivationInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceToggleMessage = ToggleMessage(investmentAccountHomeWithoutActivationInteractor, th);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        int i5 = _CREATION + 119;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return observableSourceToggleMessage;
    }

    public static /* synthetic */ ObservableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceMediaBrowserCompatCallbackHandler = MediaBrowserCompatCallbackHandler(function1, obj);
        int i4 = _CREATION + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceMediaBrowserCompatCallbackHandler;
    }

    public static /* synthetic */ ObservableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        ObservableSource observableSource = (ObservableSource) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, RxAppBarLayout.ColorUtilsCompanion(), 1100487149, -1100487147, objArr);
        int i3 = WakelockPlusApiCompanioncodec2 + 11;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return observableSource;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentHomeResult FlutterError(InvestmentHomeVO investmentHomeVO) {
        int i = 2 % 2;
        int i2 = _CREATION + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeResult investmentHomeResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentHomeVO);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return investmentHomeResultIsEnabledMessageCompanion;
    }
}
