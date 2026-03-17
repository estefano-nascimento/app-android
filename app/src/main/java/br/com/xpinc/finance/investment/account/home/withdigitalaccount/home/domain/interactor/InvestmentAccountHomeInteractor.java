package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.IInvestmentAccountHomeRepository;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory;
import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase;
import br.com.xpinc.finance.investmentaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.investmentaccount.service.model.FutureWithdrawal;
import br.com.xpinc.finance.remoteconfig.account.investment.IInvestmentAccountFeatureToggle;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.crypto.tink.util.SecretBytes;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0005\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\"H\u0016¢\u0006\u0004\b+\u0010*J\u0019\u0010-\u001a\f\u0012\b\u0012\u0006*\u00020\u000e0\u000e0,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u001b\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020\"H\u0016¢\u0006\u0004\b$\u0010*J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0016¢\u0006\u0004\b4\u0010*J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020/H\u0016¢\u0006\u0004\b9\u00101J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001b05H\u0096\u0001¢\u0006\u0004\b:\u00108J\u0010\u0010;\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b;\u00101J\u0018\u00109\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u001bH\u0096\u0001¢\u0006\u0004\b9\u0010<J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0096\u0001¢\u0006\u0004\b=\u0010*R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010?R\u0014\u00109\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u00100\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010BR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010DR\u0014\u0010:\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010;\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010GR\u0014\u00107\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010HR\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010IR\u0014\u0010E\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010JR\u0016\u0010C\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010JR\u0018\u0010-\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010K"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/InvestmentAccountHomeInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "p0", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;", "p1", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "p2", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "p3", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "p4", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "p5", "Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;", "p6", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;", "p7", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p8", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p9", "", "p10", "p11", "p12", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;ZLbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;)V", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "Messages_gKt", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeNavigationToDigitalAccount;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ColorUtils", "Lio/reactivex/Flowable;", "ArtificialStackFrames", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "WakelockPlusApi", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "ToggleMessageCompanion", "()Lio/reactivex/Observable;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "ToggleMessage", "(Z)Lio/reactivex/Completable;", "WakelockPlusApiCodec", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Z", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeInteractor implements IInvestmentAccountHomeInteractor, IEyeToggleCommand, IShowDisclaimerStrategy {
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final SelectedFlavor ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache Messages_gKt;
    private final /* synthetic */ IEyeToggleCommand ColorUtilsCompanion;
    private final /* synthetic */ IShowDisclaimerStrategy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IBalanceProvider FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FutureWithdrawalVO ArtificialStackFrames;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IDeeplinkFactory IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IInvestmentAccountHomeSectionFactory ColorUtils;
    private final IMapper<FutureWithdrawal, FutureWithdrawalVO> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IInvestmentAccountHomeRepository ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final FinancePortfolioProviderUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final IInvestmentAccountFeatureToggle WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IMapper<UserPortfolio, InvestmentAccountPortfolio> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | i4;
        int i10 = i8 | i4;
        int i11 = (~((~i4) | i2)) | (~i10);
        int i12 = (~(i5 | i7 | i4)) | (~(i10 | i2));
        int i13 = i4 + i2 + i3 + (528639218 * i6) + ((-532493036) * i);
        int i14 = i13 * i13;
        int i15 = ((i4 * 873666089) - 1460666368) + (873666089 * i2) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i3) + (1819279360 * i6) + ((-1621098496) * i) + (586088448 * i14);
        int i16 = (i4 * (-1573143961)) + 2078511484 + (i2 * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i3 * (-1573143025)) + (i6 * 123045422) + (i * (-1548035028)) + (i14 * 1845559296);
        switch (i15 + (i16 * i16 * 1848705024)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                InvestmentAccountHomeInteractor investmentAccountHomeInteractor = (InvestmentAccountHomeInteractor) objArr[0];
                DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) objArr[1];
                int i17 = 2 % 2;
                int i18 = ICustomTabsCallback + 47;
                ICustomTabsCallbackDefault = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
                Intrinsics.checkNotNullParameter(digitalAccountDataResponse, "");
                IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory = investmentAccountHomeInteractor.ColorUtils;
                digitalAccountDataResponse.getHasDigitalAccount();
                List<IHomeSection> listIsEnabledMessage = iInvestmentAccountHomeSectionFactory.IsEnabledMessage("shortcut");
                IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory2 = investmentAccountHomeInteractor.ColorUtils;
                digitalAccountDataResponse.getHasDigitalAccount();
                List listPlus = CollectionsKt.plus((Collection) listIsEnabledMessage, (Iterable) iInvestmentAccountHomeSectionFactory2.IsEnabledMessage("transaction_title"));
                IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory3 = investmentAccountHomeInteractor.ColorUtils;
                digitalAccountDataResponse.getHasDigitalAccount();
                List listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listPlus, (Iterable) iInvestmentAccountHomeSectionFactory3.IsEnabledMessage("transaction")), (Iterable) investmentAccountHomeInteractor.ColorUtils.IsEnabledMessage(digitalAccountDataResponse.getBranch(), digitalAccountDataResponse.getBankAccount()));
                if (investmentAccountHomeInteractor.ToggleMessageCompanion.IsEnabledMessage() != Flavor.WakelockPlusApiCompanioncodec2) {
                    return listPlus2;
                }
                int i20 = ICustomTabsCallbackDefault + 97;
                ICustomTabsCallback = i20 % 128;
                int i21 = i20 % 2;
                IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory4 = investmentAccountHomeInteractor.ColorUtils;
                digitalAccountDataResponse.getHasDigitalAccount();
                List listPlus3 = CollectionsKt.plus((Collection) listPlus2, (Iterable) iInvestmentAccountHomeSectionFactory4.IsEnabledMessage("help_title"));
                IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory5 = investmentAccountHomeInteractor.ColorUtils;
                digitalAccountDataResponse.getHasDigitalAccount();
                return CollectionsKt.plus((Collection) listPlus3, (Iterable) iInvestmentAccountHomeSectionFactory5.IsEnabledMessage("help"));
            case 4:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i22 = 2 % 2;
                int i23 = ICustomTabsCallback + 87;
                ICustomTabsCallbackDefault = i23 % 128;
                int i24 = i23 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) function1.invoke(obj);
                int i25 = ICustomTabsCallbackDefault + 11;
                ICustomTabsCallback = i25 % 128;
                int i26 = i25 % 2;
                return futureWithdrawalVO;
            case 5:
                InvestmentAccountHomeInteractor investmentAccountHomeInteractor2 = (InvestmentAccountHomeInteractor) objArr[0];
                DigitalAccountDataResponse digitalAccountDataResponse2 = (DigitalAccountDataResponse) objArr[1];
                int i27 = 2 % 2;
                int i28 = ICustomTabsCallback + 9;
                ICustomTabsCallbackDefault = i28 % 128;
                int i29 = i28 % 2;
                Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor2, "");
                Intrinsics.checkNotNullParameter(digitalAccountDataResponse2, "");
                FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion = investmentAccountHomeInteractor2.WakelockPlusApi.IsEnabledMessageCompanion(digitalAccountDataResponse2.getFutureWithdrawal());
                int i30 = ICustomTabsCallbackDefault + 39;
                ICustomTabsCallback = i30 % 128;
                int i31 = i30 % 2;
                return futureWithdrawalVOIsEnabledMessageCompanion;
            case 6:
                return FlutterError(objArr);
            case 7:
                return IsEnabledMessageCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public InvestmentAccountHomeInteractor(IDeeplinkFactory iDeeplinkFactory, IInvestmentAccountHomeSectionFactory iInvestmentAccountHomeSectionFactory, FinancePortfolioProviderUseCase financePortfolioProviderUseCase, IBalanceProvider iBalanceProvider, IMapper<UserPortfolio, InvestmentAccountPortfolio> iMapper, IMapper<FutureWithdrawal, FutureWithdrawalVO> iMapper2, IInvestmentAccountFeatureToggle iInvestmentAccountFeatureToggle, IInvestmentAccountHomeRepository iInvestmentAccountHomeRepository, SelectedFlavor selectedFlavor, CustomerCache customerCache, boolean z, IShowDisclaimerStrategy iShowDisclaimerStrategy, IEyeToggleCommand iEyeToggleCommand) {
        Intrinsics.checkNotNullParameter(iDeeplinkFactory, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeSectionFactory, "");
        Intrinsics.checkNotNullParameter(financePortfolioProviderUseCase, "");
        Intrinsics.checkNotNullParameter(iBalanceProvider, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeRepository, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(iShowDisclaimerStrategy, "");
        Intrinsics.checkNotNullParameter(iEyeToggleCommand, "");
        this.ColorUtilsCompanion = iEyeToggleCommand;
        this.FlutterError = iShowDisclaimerStrategy;
        this.IsEnabledMessage = iDeeplinkFactory;
        this.ColorUtils = iInvestmentAccountHomeSectionFactory;
        this.IsEnabledMessageCompanion = financePortfolioProviderUseCase;
        this.FlutterError = iBalanceProvider;
        this.ColorUtilsCompanion = iMapper;
        this.WakelockPlusApi = iMapper2;
        this.WakelockPlusApiCompanion = iInvestmentAccountFeatureToggle;
        this.ToggleMessage = iInvestmentAccountHomeRepository;
        this.ToggleMessageCompanion = selectedFlavor;
        this.Messages_gKt = customerCache;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Single<String> ColorUtilsCompanion(final HomeDeeplink p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<String> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    strFlutterError = InvestmentAccountHomeInteractor.FlutterError(this.ColorUtils, p0);
                    int i4 = 46 / 0;
                } else {
                    strFlutterError = InvestmentAccountHomeInteractor.FlutterError(this.ColorUtils, p0);
                }
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return strFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ICustomTabsCallback + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String ColorUtils(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, HomeDeeplink homeDeeplink) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(homeDeeplink, "");
        String strColorUtils = investmentAccountHomeInteractor.IsEnabledMessage.ColorUtils(homeDeeplink);
        int i4 = ICustomTabsCallback + 83;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount Messages_gKt() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            boolean r1 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1
            r2 = 41
            int r2 = r2 / 0
            if (r1 == 0) goto L1d
            goto L2f
        L17:
            boolean r1 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1 = r1 ^ 1
            if (r1 == 0) goto L2f
        L1d:
            br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory r1 = r4.IsEnabledMessage
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeDeeplink r2 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeDeeplink.DIGITAL_ACCOUNT_BALANCE_WIDGET
            br.com.xpinc.financecomponenents.patterns.HomeDeeplink r2 = (br.com.xpinc.financecomponenents.patterns.HomeDeeplink) r2
            java.lang.String r1 = r1.ColorUtils(r2)
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount$NavigateToBottomBarDeeplink r2 = new br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount$NavigateToBottomBarDeeplink
            r2.<init>(r1)
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount r2 = (br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount) r2
            goto L3d
        L2f:
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount$Finish r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount.Finish.INSTANCE
            r2 = r1
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount r2 = (br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount) r2
            int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault
            int r1 = r1 + 81
            int r3 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback = r3
            int r1 = r1 % r0
        L3d:
            int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.Messages_gKt():br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount");
    }

    private static final Boolean IsEnabledMessageCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
            Boolean.valueOf(investmentAccountHomeInteractor.WakelockPlusApiCompanion.ColorUtilsCompanion());
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
        Boolean boolValueOf = Boolean.valueOf(investmentAccountHomeInteractor.WakelockPlusApiCompanion.ColorUtilsCompanion());
        int i3 = ICustomTabsCallback + 111;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return boolValueOf;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Boolean IsEnabledMessageCompanion(br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor r3, java.lang.Boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            boolean r4 = r4.booleanValue()
            r1 = 0
            if (r4 == 0) goto L43
            int r4 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback
            int r4 = r4 + 29
            int r2 = r4 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault = r2
            int r4 = r4 % r0
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r3 = r3.Messages_gKt
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r3 = r3.ColorUtils()
            if (r4 != 0) goto L29
            r4 = 90
            int r4 = r4 / r1
            if (r3 == 0) goto L43
            goto L2b
        L29:
            if (r3 == 0) goto L43
        L2b:
            boolean r3 = r3.isCoOwner()
            if (r3 != 0) goto L43
            int r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault = r4
            int r3 = r3 % r0
            int r4 = r4 + 47
            int r3 = r4 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback = r3
            int r4 = r4 % r0
            r1 = 1
            goto L50
        L43:
            int r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallback
            int r3 = r3 + 17
            int r4 = r3 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.ICustomTabsCallbackDefault = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L50
            r3 = 3
            int r3 = r3 % r3
        L50:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor.IsEnabledMessageCompanion(br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor, java.lang.Boolean):java.lang.Boolean");
    }

    private static final Boolean ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 17;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return bool;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Single<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Boolean) InvestmentAccountHomeInteractor.ColorUtils(new Object[]{this.ColorUtils}, SecretBytes.ColorUtils(), -1595556991, SecretBytes.ColorUtils(), 1595556993, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool = (Boolean) InvestmentAccountHomeInteractor.ColorUtils(new Object[]{this.IsEnabledMessage, (Boolean) obj}, SecretBytes.ColorUtils(), 133383521, SecretBytes.ColorUtils(), -133383515, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
                int i5 = ColorUtils + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 48 / 0;
                }
                return bool;
            }
        };
        Single<Boolean> map = singleFromCallable.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = InvestmentAccountHomeInteractor.IsEnabledMessage(function1, obj);
                if (i4 != 0) {
                    int i5 = 15 / 0;
                }
                return boolIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallbackDefault + 45;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Single<FutureWithdrawalVO> ColorUtils() {
        int i = 2 % 2;
        Single<DigitalAccountDataResponse> singleColorUtils = this.ToggleMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FutureWithdrawalVO futureWithdrawalVOColorUtils = InvestmentAccountHomeInteractor.ColorUtils(this.IsEnabledMessageCompanion, (DigitalAccountDataResponse) obj);
                int i5 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 32 / 0;
                }
                return futureWithdrawalVOColorUtils;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) InvestmentAccountHomeInteractor.ColorUtils(new Object[]{function1, obj}, SecretBytes.ColorUtils(), -1690025306, SecretBytes.ColorUtils(), 1690025307, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
                int i5 = ColorUtilsCompanion + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return futureWithdrawalVO;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallbackDefault + 21;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return map;
    }

    private static final InvestmentAccountPortfolio IsEnabledMessageCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(userPortfolio, "");
        InvestmentAccountPortfolio investmentAccountPortfolioIsEnabledMessageCompanion = investmentAccountHomeInteractor.ColorUtilsCompanion.IsEnabledMessageCompanion(userPortfolio);
        int i4 = ICustomTabsCallback + 73;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolioIsEnabledMessageCompanion;
    }

    private static final InvestmentAccountPortfolio WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 1;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountPortfolio investmentAccountPortfolio = (InvestmentAccountPortfolio) function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 81;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolio;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Flowable<InvestmentAccountPortfolio> ArtificialStackFrames() {
        int i = 2 % 2;
        Flowable<UserPortfolio> flowableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeInteractor.ColorUtilsCompanion(this.ColorUtilsCompanion, (UserPortfolio) obj);
                    throw null;
                }
                InvestmentAccountPortfolio investmentAccountPortfolioColorUtilsCompanion = InvestmentAccountHomeInteractor.ColorUtilsCompanion(this.ColorUtilsCompanion, (UserPortfolio) obj);
                int i4 = ColorUtils + 79;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return investmentAccountPortfolioColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable map = flowableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountPortfolio investmentAccountPortfolioColorUtilsCompanion = InvestmentAccountHomeInteractor.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return investmentAccountPortfolioColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 53;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Completable FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 51;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i4 = ICustomTabsCallback + 15;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return completableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Single single) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 57;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(single, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(single, "");
        SingleSource singleSource = (SingleSource) function1.invoke(single);
        int i3 = ICustomTabsCallback + 11;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final InvestmentAccountHomeInteractor investmentAccountHomeInteractor = (InvestmentAccountHomeInteractor) objArr[0];
        Single single = (Single) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeInteractor.IsEnabledMessage(this.ColorUtilsCompanion, (DigitalAccountDataResponse) obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = InvestmentAccountHomeInteractor.IsEnabledMessage(this.ColorUtilsCompanion, (DigitalAccountDataResponse) obj);
                int i4 = IsEnabledMessageCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single singleFlatMap = single.flatMap(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = InvestmentAccountHomeInteractor.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 31;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        Single singleJust;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 71;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
            Intrinsics.checkNotNullParameter(digitalAccountDataResponse, "");
            investmentAccountHomeInteractor.ArtificialStackFrames = investmentAccountHomeInteractor.WakelockPlusApi.IsEnabledMessageCompanion(digitalAccountDataResponse.getFutureWithdrawal());
            singleJust = Single.just(digitalAccountDataResponse);
            int i3 = 73 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
            Intrinsics.checkNotNullParameter(digitalAccountDataResponse, "");
            investmentAccountHomeInteractor.ArtificialStackFrames = investmentAccountHomeInteractor.WakelockPlusApi.IsEnabledMessageCompanion(digitalAccountDataResponse.getFutureWithdrawal());
            singleJust = Single.just(digitalAccountDataResponse);
        }
        int i4 = ICustomTabsCallback + 75;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return singleJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ICustomTabsCallback + 87;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Single<List<IHomeSection>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<DigitalAccountDataResponse> singleColorUtils = this.ToggleMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) InvestmentAccountHomeInteractor.ColorUtils(new Object[]{this.ColorUtils, (Single) obj}, SecretBytes.ColorUtils(), -1928385510, SecretBytes.ColorUtils(), 1928385517, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
                int i5 = FlutterError + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        };
        Single<R> singleCompose = singleColorUtils.compose(new SingleTransformer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = InvestmentAccountHomeInteractor.IsEnabledMessageCompanion(function1, single);
                int i5 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List listFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listFlutterError = InvestmentAccountHomeInteractor.FlutterError(this.ColorUtilsCompanion, (DigitalAccountDataResponse) obj);
                    int i4 = 10 / 0;
                } else {
                    listFlutterError = InvestmentAccountHomeInteractor.FlutterError(this.ColorUtilsCompanion, (DigitalAccountDataResponse) obj);
                }
                int i5 = IsEnabledMessageCompanion + 21;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        };
        Single<List<IHomeSection>> map = singleCompose.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = InvestmentAccountHomeInteractor.ColorUtils(function12, obj);
                int i5 = FlutterError + 47;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return listColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 7;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Single<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        Single<Boolean> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean boolColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    boolColorUtils = InvestmentAccountHomeInteractor.ColorUtils(this.ColorUtilsCompanion);
                    int i4 = 96 / 0;
                } else {
                    boolColorUtils = InvestmentAccountHomeInteractor.ColorUtils(this.ColorUtilsCompanion);
                }
                int i5 = FlutterError + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return boolColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ICustomTabsCallback + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFromCallable;
        }
        throw null;
    }

    private static final Boolean FlutterError(InvestmentAccountHomeInteractor investmentAccountHomeInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeInteractor, "");
        boolean z = !investmentAccountHomeInteractor.WakelockPlusApiCompanioncodec2;
        investmentAccountHomeInteractor.WakelockPlusApiCompanioncodec2 = z;
        Boolean boolValueOf = Boolean.valueOf(z);
        int i4 = ICustomTabsCallback + 91;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Observable<AccountBalanceResult> ToggleMessageCompanion() {
        Observable<AccountBalanceResult> observableColorUtils;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 111;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            observableColorUtils = this.FlutterError.ColorUtils();
            int i3 = 65 / 0;
        } else {
            observableColorUtils = this.FlutterError.ColorUtils();
        }
        int i4 = ICustomTabsCallbackDefault + 15;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return observableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Completable completableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        int i3 = ICustomTabsCallbackDefault + 79;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 97 / 0;
        }
        return completableIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeInteractor investmentAccountHomeInteractor = (InvestmentAccountHomeInteractor) objArr[0];
        Single single = (Single) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 23;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) ColorUtils(new Object[]{investmentAccountHomeInteractor, single}, SecretBytes.ColorUtils(), 530707276, SecretBytes.ColorUtils(), -530707276, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
        }
        Object[] objArr2 = {investmentAccountHomeInteractor, single};
        int i3 = 72 / 0;
        return (SingleSource) ColorUtils(objArr2, SecretBytes.ColorUtils(), 530707276, SecretBytes.ColorUtils(), -530707276, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeInteractor investmentAccountHomeInteractor = (InvestmentAccountHomeInteractor) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 125;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeInteractor, bool);
        int i4 = ICustomTabsCallbackDefault + 105;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return boolIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeInteractor investmentAccountHomeInteractor = (InvestmentAccountHomeInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 55;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(investmentAccountHomeInteractor);
        }
        IsEnabledMessageCompanion(investmentAccountHomeInteractor);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 21;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (FutureWithdrawalVO) ColorUtils(new Object[]{function1, obj}, SecretBytes.ColorUtils(), -279965711, SecretBytes.ColorUtils(), 279965715, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
        }
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Single<Boolean> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 63;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IShowDisclaimerStrategy iShowDisclaimerStrategy = this.FlutterError;
        if (i3 != 0) {
            return iShowDisclaimerStrategy.WakelockPlusApiCodec();
        }
        iShowDisclaimerStrategy.WakelockPlusApiCodec();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Completable IsEnabledMessageCompanion(boolean p0) {
        Completable completableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 67;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            completableIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
            int i3 = 39 / 0;
        } else {
            completableIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        }
        int i4 = ICustomTabsCallbackDefault + 7;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return completableIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Completable ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 95;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Completable completableToggleMessage = this.FlutterError.ToggleMessage();
        int i4 = ICustomTabsCallback + 63;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return completableToggleMessage;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Observable<Boolean> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 109;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Observable<Boolean> observableWakelockPlusApiCompanion = this.ColorUtilsCompanion.WakelockPlusApiCompanion();
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return observableWakelockPlusApiCompanion;
    }

    private static final FutureWithdrawalVO ToggleMessageCompanion(Function1 function1, Object obj) {
        return (FutureWithdrawalVO) ColorUtils(new Object[]{function1, obj}, SecretBytes.ColorUtils(), -279965711, SecretBytes.ColorUtils(), 279965715, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    private static final FutureWithdrawalVO WakelockPlusApi(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        return (FutureWithdrawalVO) ColorUtils(new Object[]{investmentAccountHomeInteractor, digitalAccountDataResponse}, SecretBytes.ColorUtils(), 1055155662, SecretBytes.ColorUtils(), -1055155657, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    private static final List ColorUtilsCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        return (List) ColorUtils(new Object[]{investmentAccountHomeInteractor, digitalAccountDataResponse}, SecretBytes.ColorUtils(), -1038238906, SecretBytes.ColorUtils(), 1038238909, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    private static final SingleSource IsEnabledMessageCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, Single single) {
        return (SingleSource) ColorUtils(new Object[]{investmentAccountHomeInteractor, single}, SecretBytes.ColorUtils(), 530707276, SecretBytes.ColorUtils(), -530707276, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 67;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolToggleMessage = ToggleMessage(function1, obj);
        int i4 = ICustomTabsCallback + 37;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return boolToggleMessage;
    }

    public static /* synthetic */ Boolean FlutterError(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, Boolean bool) {
        return (Boolean) ColorUtils(new Object[]{investmentAccountHomeInteractor, bool}, SecretBytes.ColorUtils(), 133383521, SecretBytes.ColorUtils(), -133383515, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 21;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ICustomTabsCallback + 95;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, Single single) {
        return (SingleSource) ColorUtils(new Object[]{investmentAccountHomeInteractor, single}, SecretBytes.ColorUtils(), -1928385510, SecretBytes.ColorUtils(), 1928385517, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ Boolean ColorUtils(InvestmentAccountHomeInteractor investmentAccountHomeInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 83;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(investmentAccountHomeInteractor);
            throw null;
        }
        Boolean boolFlutterError = FlutterError(investmentAccountHomeInteractor);
        int i3 = ICustomTabsCallbackDefault + 3;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 21 / 0;
        }
        return boolFlutterError;
    }

    public static /* synthetic */ InvestmentAccountPortfolio ColorUtilsCompanion(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolioIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeInteractor, userPortfolio);
        int i4 = ICustomTabsCallbackDefault + 71;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return investmentAccountPortfolioIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(function1, obj);
        }
        Messages_gKt(function1, obj);
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Single single) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 91;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, single);
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, single);
        int i3 = ICustomTabsCallbackDefault + 41;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 83 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ FutureWithdrawalVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (FutureWithdrawalVO) ColorUtils(new Object[]{function1, obj}, SecretBytes.ColorUtils(), -1690025306, SecretBytes.ColorUtils(), 1690025307, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ String FlutterError(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, HomeDeeplink homeDeeplink) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 113;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(investmentAccountHomeInteractor, homeDeeplink);
        int i4 = ICustomTabsCallback + 43;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeInteractor, digitalAccountDataResponse);
        int i4 = ICustomTabsCallback + 75;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ FutureWithdrawalVO ColorUtils(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (FutureWithdrawalVO) ColorUtils(new Object[]{investmentAccountHomeInteractor, digitalAccountDataResponse}, SecretBytes.ColorUtils(), 1055155662, SecretBytes.ColorUtils(), -1055155657, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentAccountPortfolio ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolioWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = ICustomTabsCallback + 125;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return investmentAccountPortfolioWakelockPlusApiCompanion;
    }

    public static /* synthetic */ List FlutterError(InvestmentAccountHomeInteractor investmentAccountHomeInteractor, DigitalAccountDataResponse digitalAccountDataResponse) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return (List) ColorUtils(new Object[]{investmentAccountHomeInteractor, digitalAccountDataResponse}, SecretBytes.ColorUtils(), -1038238906, SecretBytes.ColorUtils(), 1038238909, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
        }
        Object[] objArr = {investmentAccountHomeInteractor, digitalAccountDataResponse};
        int i3 = 82 / 0;
        return (List) ColorUtils(objArr, SecretBytes.ColorUtils(), -1038238906, SecretBytes.ColorUtils(), 1038238909, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ Boolean IsEnabledMessage(InvestmentAccountHomeInteractor investmentAccountHomeInteractor) {
        return (Boolean) ColorUtils(new Object[]{investmentAccountHomeInteractor}, SecretBytes.ColorUtils(), -1595556991, SecretBytes.ColorUtils(), 1595556993, SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }
}
