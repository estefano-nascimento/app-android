package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.Banner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeVO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationSingleEvent;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel.IInvestmentAccountHomeWithoutActivationUIModel;
import br.com.xpinc.finance.navigations.model.feedback.ToFeedbackNavDirection;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.commons.navigation.digitalaccount.model.ToDigitalAccountAdvertisementNavDirection;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b%\b\u0086\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u0002\u0080\u0001B\u0089\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0014\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\u0006\u0010C\u001a\u00020\u0000J\u0006\u0010D\u001a\u00020\u0000J\u0016\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IJ\u0006\u0010J\u001a\u00020\u0000J\u0006\u0010K\u001a\u00020\u0000J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u0014J\u000e\u0010N\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u0014J\"\u0010P\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00142\b\u0010Q\u001a\u0004\u0018\u00010\u00052\b\u0010R\u001a\u0004\u0018\u00010SJ\u0010\u0010T\u001a\u00020\u00002\b\u0010U\u001a\u0004\u0018\u00010\rJ\u000e\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u000bJ\u0006\u0010X\u001a\u00020\u0000J\u000e\u0010Y\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u000bJ\u0016\u0010Z\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010[\u001a\u00020\\J\u000e\u0010]\u001a\u00020\u00002\u0006\u0010H\u001a\u00020IJ\u0006\u0010^\u001a\u00020\u0000J\u000e\u0010_\u001a\u00020\u00002\u0006\u0010`\u001a\u00020\u0014J\u000e\u0010a\u001a\u00020\u00002\u0006\u0010b\u001a\u00020\u0014J\u0016\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010j\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010k\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0015\u0010m\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0018\u00010\u000fHÆ\u0003J\u0010\u0010n\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010r\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010s\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010t\u001a\u00020\u0014HÆ\u0003J\t\u0010u\u001a\u00020\u0014HÆ\u0003J\t\u0010v\u001a\u00020\u0014HÆ\u0003J\t\u0010w\u001a\u00020\u0014HÆ\u0003J\t\u0010x\u001a\u00020\u0014HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010!HÆ\u0003J\u0090\u0002\u0010z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!HÆ\u0001¢\u0006\u0002\u0010{J\u0013\u0010|\u001a\u00020\u00142\b\u0010}\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010~\u001a\u00020\u000bHÖ\u0001J\t\u0010\u007f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001d\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00106\u001a\u0004\b9\u00105R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00106\u001a\u0004\b:\u00105R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001b\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010=R\u0011\u0010\u001c\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010=R\u0011\u0010\u001d\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0011\u0010\u001e\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b?\u0010=R\u0011\u0010\u001f\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b@\u0010=R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006\u0081\u0001"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState;", "", "investmentPortfolio", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "brand", "", "bankAccount", "bank", "banner", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "bankAccountMessageRes", "", "futureWithdrawalVO", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "shortcutsList", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "helpOptionList", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "hideBalance", "", "balancePrefix", "futureBalancePrefix", "showActivationBanner", "showWaitListBanner", "waitListBanner", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "isSwipeRefreshing", "isLoading", "showErrorView", "showBalanceDetails", "reloadOnResume", "singleEvent", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;Ljava/lang/Integer;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;ZZZZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;)V", "getInvestmentPortfolio", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "getBrand", "()Ljava/lang/String;", "getBankAccount", "getBank", "getBanner", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "getBankAccountMessageRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFutureWithdrawalVO", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "getShortcutsList", "()Ljava/util/List;", "getHelpOptionList", "getHideBalance", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBalancePrefix", "getFutureBalancePrefix", "getShowActivationBanner", "getShowWaitListBanner", "getWaitListBanner", "()Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "()Z", "getShowErrorView", "getShowBalanceDetails", "getReloadOnResume", "getSingleEvent", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;", "showBlockingFailure", "loading", "homeData", "investmentHomeVO", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "uiModel", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "navigateToUserFeedback", "clearEvent", "navigateToDigitalAccountAdvertisement", "isSignUpWaitList", "showDigitalAccountBottomSheet", "isEligibleForDebitCard", "navigate", "deeplink", "navDirection", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "navigateToWithdrawList", "withdraw", "showErrorMessage", "message", "idle", "showToast", "waitListFeedback", "feedback", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "waitListFeedbackFallback", "refreshing", "toggleBalanceDetails", "show", "toggleBalance", "hide", "updatePortfolio", "portfolio", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;Ljava/lang/Integer;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;ZZZZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationSingleEvent;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState;", "equals", "other", "hashCode", "toString", "Companion", "investmentaccount-withoutdigitalaccount_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountHomeWithoutActivationState {
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceDefault = 1;
    private static int ICustomTabsServiceStubProxy = 1;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private final boolean ArtificialStackFrames;
    private final String ColorUtils;
    private final String ColorUtilsCompanion;
    private final boolean CoroutineDebuggingKt;
    private final Integer FlutterError;
    private final List<ShortcutItem> ICustomTabsCallback;
    private final boolean ICustomTabsCallbackDefault;
    private final SomaBannerImageResVO ICustomTabsCallbackStubProxy;
    private final InvestmentAccountHomeWithoutActivationSingleEvent ICustomTabsService;
    private final String IsEnabledMessage;
    private final String Messages_gKt;
    private final FutureWithdrawalVO ToggleMessage;
    private final String ToggleMessageCompanion;
    private final Banner WakelockPlusApi;
    private final InvestmentAccountPortfolio WakelockPlusApiCodec;
    private final List<ActionCellView.ActionViewVO<?>> WakelockPlusApiCompanion;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Boolean WakelockPlusApiCompanioncodec2;
    private final Boolean _BOUNDARY;
    private final Boolean _CREATION;

    /* JADX WARN: Multi-variable type inference failed */
    private InvestmentAccountHomeWithoutActivationState(InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, Banner banner, Integer num, FutureWithdrawalVO futureWithdrawalVO, List<ShortcutItem> list, List<? extends ActionCellView.ActionViewVO<?>> list2, Boolean bool, String str4, String str5, Boolean bool2, Boolean bool3, SomaBannerImageResVO somaBannerImageResVO, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent) {
        this.WakelockPlusApiCodec = investmentAccountPortfolio;
        this.Messages_gKt = str;
        this.ColorUtils = str2;
        this.ColorUtilsCompanion = str3;
        this.WakelockPlusApi = banner;
        this.FlutterError = num;
        this.ToggleMessage = futureWithdrawalVO;
        this.ICustomTabsCallback = list;
        this.WakelockPlusApiCompanion = list2;
        this.WakelockPlusApiCompanioncodec2 = bool;
        this.IsEnabledMessage = str4;
        this.ToggleMessageCompanion = str5;
        this._CREATION = bool2;
        this._BOUNDARY = bool3;
        this.ICustomTabsCallbackStubProxy = somaBannerImageResVO;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        this.ArtificialStackFrames = z2;
        this.ICustomTabsCallbackDefault = z3;
        this.CoroutineDebuggingKt = z4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z5;
        this.ICustomTabsService = investmentAccountHomeWithoutActivationSingleEvent;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InvestmentAccountHomeWithoutActivationState(InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, Banner banner, Integer num, FutureWithdrawalVO futureWithdrawalVO, List list, List list2, Boolean bool, String str4, String str5, Boolean bool2, Boolean bool3, SomaBannerImageResVO somaBannerImageResVO, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        Banner banner2;
        Integer num2;
        FutureWithdrawalVO futureWithdrawalVO2;
        List list3;
        String str7;
        Boolean bool4;
        Boolean bool5;
        SomaBannerImageResVO somaBannerImageResVO2;
        boolean z6;
        boolean z7;
        boolean z8;
        InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent2;
        Object obj = null;
        InvestmentAccountPortfolio investmentAccountPortfolio2 = (i & 1) != 0 ? null : investmentAccountPortfolio;
        String str8 = (i & 2) != 0 ? null : str;
        String str9 = (i & 4) != 0 ? null : str2;
        if ((i & 8) != 0) {
            int i2 = ICustomTabsCallbackStub + 7;
            int i3 = i2 % 128;
            ICustomTabsServiceStubProxy = i3;
            if (i2 % 2 == 0) {
                int i4 = 46 / 0;
            }
            int i5 = i3 + 21;
            ICustomTabsCallbackStub = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i & 16) != 0) {
            int i7 = ICustomTabsServiceStubProxy + 41;
            ICustomTabsCallbackStub = i7 % 128;
            if (i7 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i8 = 2 % 2;
            banner2 = null;
        } else {
            banner2 = banner;
        }
        if ((i & 32) != 0) {
            int i9 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 64) != 0) {
            int i10 = 2 % 2;
            futureWithdrawalVO2 = null;
        } else {
            futureWithdrawalVO2 = futureWithdrawalVO;
        }
        List list4 = (i & 128) != 0 ? null : list;
        if ((i & 256) != 0) {
            int i11 = ICustomTabsCallbackStub + 9;
            ICustomTabsServiceStubProxy = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            list3 = null;
        } else {
            list3 = list2;
        }
        Boolean bool6 = (i & 512) != 0 ? null : bool;
        if ((i & 1024) != 0) {
            int i12 = ICustomTabsServiceStubProxy + 83;
            ICustomTabsCallbackStub = i12 % 128;
            int i13 = i12 % 2;
            str7 = null;
        } else {
            str7 = str4;
        }
        String str10 = (i & 2048) != 0 ? null : str5;
        if ((i & 4096) != 0) {
            int i14 = ICustomTabsCallbackStub + 57;
            ICustomTabsServiceStubProxy = i14 % 128;
            bool4 = null;
            if (i14 % 2 == 0) {
                throw null;
            }
        } else {
            bool4 = bool2;
        }
        Boolean bool7 = (i & 8192) != 0 ? null : bool3;
        SomaBannerImageResVO somaBannerImageResVO3 = (i & 16384) != 0 ? null : somaBannerImageResVO;
        boolean z9 = (i & 32768) != 0 ? false : z;
        boolean z10 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? false : z2;
        if ((i & 131072) != 0) {
            somaBannerImageResVO2 = somaBannerImageResVO3;
            int i15 = ICustomTabsCallbackStub + 19;
            bool5 = bool7;
            ICustomTabsServiceStubProxy = i15 % 128;
            z6 = i15 % 2 == 0;
        } else {
            bool5 = bool7;
            somaBannerImageResVO2 = somaBannerImageResVO3;
            z6 = z3;
        }
        boolean z11 = (262144 & i) != 0 ? false : z4;
        boolean z12 = (i & 524288) != 0 ? false : z5;
        if ((i & 1048576) != 0) {
            int i16 = ICustomTabsServiceStubProxy;
            z8 = z11;
            int i17 = i16 + 11;
            z7 = z6;
            ICustomTabsCallbackStub = i17 % 128;
            if (i17 % 2 != 0) {
                throw null;
            }
            int i18 = i16 + 121;
            ICustomTabsCallbackStub = i18 % 128;
            int i19 = i18 % 2;
            int i20 = 2 % 2;
            investmentAccountHomeWithoutActivationSingleEvent2 = null;
        } else {
            z7 = z6;
            z8 = z11;
            investmentAccountHomeWithoutActivationSingleEvent2 = investmentAccountHomeWithoutActivationSingleEvent;
        }
        this(investmentAccountPortfolio2, str8, str9, str6, banner2, num2, futureWithdrawalVO2, list4, list3, bool6, str7, str10, bool4, bool5, somaBannerImageResVO2, z9, z10, z7, z8, z12, investmentAccountHomeWithoutActivationSingleEvent2);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion() {
            int i = 2 % 2;
            InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = new InvestmentAccountHomeWithoutActivationState(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 2097151, null);
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return investmentAccountHomeWithoutActivationState;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final InvestmentAccountHomeWithoutActivationState ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 53;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, false, false, null, 1867775}, R.id.ColorUtils(), 869011992, -869011988);
        int i4 = ICustomTabsServiceStubProxy + 103;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 45;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, true, false, false, false, null, 2031615}, R.id.ColorUtils(), 869011992, -869011988);
        int i4 = ICustomTabsCallbackStub + 111;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
        InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) objArr[1];
        IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel = (IInvestmentAccountHomeWithoutActivationUIModel) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 25;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentHomeVO, "");
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationUIModel, "");
        FutureWithdrawalVO futureWithdrawalVO = investmentHomeVO.getFutureWithdrawalVO();
        String brand = investmentHomeVO.getBrand();
        String bankAccount = investmentHomeVO.getBankAccount();
        String bank = investmentHomeVO.getBank();
        Banner banner = investmentHomeVO.getBanner();
        int bankAccountMessageRes = investmentHomeVO.getBankAccountMessageRes();
        List<ShortcutItem> shortcutsList = investmentHomeVO.getShortcutsList();
        List<ActionCellView.ActionViewVO<?>> helpOptionList = investmentHomeVO.getHelpOptionList();
        boolean showActivationBanner = investmentHomeVO.getBanner().getShowActivationBanner();
        boolean showWaitListBanner = investmentHomeVO.getBanner().getShowWaitListBanner();
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState2 = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, investmentHomeVO.getPortfolio(), brand, bankAccount, bank, banner, Integer.valueOf(bankAccountMessageRes), futureWithdrawalVO, shortcutsList, helpOptionList, null, null, null, Boolean.valueOf(showActivationBanner), Boolean.valueOf(showWaitListBanner), iInvestmentAccountHomeWithoutActivationUIModel.FlutterError(investmentHomeVO.getBanner()), false, false, false, false, false, null, 1314304}, R.id.ColorUtils(), 869011992, -869011988);
        int i4 = ICustomTabsServiceStubProxy + 15;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomeWithoutActivationState2;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtils() {
        Object objFlutterError;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 67;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            objFlutterError = FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, false, true, null, 1048575}, R.id.ColorUtils(), 869011992, -869011988);
        } else {
            objFlutterError = FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 1048575}, R.id.ColorUtils(), 869011992, -869011988);
        }
        return (InvestmentAccountHomeWithoutActivationState) objFlutterError;
    }

    public final InvestmentAccountHomeWithoutActivationState IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        Object obj = null;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, true, new InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent(0 == true ? 1 : 0, new ToDigitalAccountAdvertisementNavDirection(z), 1, 0 == true ? 1 : 0), 524287}, R.id.ColorUtils(), 869011992, -869011988);
        int i2 = ICustomTabsCallbackStub + 61;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{(InvestmentAccountHomeWithoutActivationState) objArr[0], null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, new InvestmentAccountHomeWithoutActivationSingleEvent.ShowActivationBottomSheetEvent(((Boolean) objArr[1]).booleanValue()), 1048575}, R.id.ColorUtils(), 869011992, -869011988);
        int i2 = ICustomTabsServiceStubProxy + 79;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState IsEnabledMessageCompanion(boolean z, String str, NavDirection navDirection) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, Boolean.valueOf(z), new InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent(str, navDirection), 524287}, R.id.ColorUtils(), 869011992, -869011988);
        int i2 = ICustomTabsServiceStubProxy + 47;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, true, new InvestmentAccountHomeWithoutActivationSingleEvent.NavigateToWithdrawListEvent(futureWithdrawalVO), 524287}, R.id.ColorUtils(), 869011992, -869011988);
        int i2 = ICustomTabsCallbackStub + 119;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState FlutterError(int i) {
        int i2 = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, new InvestmentAccountHomeWithoutActivationSingleEvent.ToastEvent(i, SomaAlert.Mode.Type.ColorUtilsCompanion), 950271}, R.id.ColorUtils(), 869011992, -869011988);
        int i3 = ICustomTabsServiceStubProxy + 105;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 23;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 1998847}, R.id.ColorUtils(), 869011992, -869011988);
        int i4 = ICustomTabsCallbackStub + 115;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, new InvestmentAccountHomeWithoutActivationSingleEvent.ToastEvent(i, SomaAlert.Mode.Type.IsEnabledMessageCompanion), 1048575}, R.id.ColorUtils(), 869011992, -869011988);
        int i3 = ICustomTabsCallbackStub + 115;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion(IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationUIModel, "");
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, new InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent(null, new ToFeedbackNavDirection(iInvestmentAccountHomeWithoutActivationUIModel.FlutterError()), 1, 0 == true ? 1 : 0), 983039}, R.id.ColorUtils(), 869011992, -869011988);
        int i2 = ICustomTabsCallbackStub + 51;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 95;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, false, false, false, false, null, 2064383}, R.id.ColorUtils(), 869011992, -869011988);
        int i4 = ICustomTabsCallbackStub + 11;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState IsEnabledMessageCompanion(boolean z) {
        Object objFlutterError;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 67;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            objFlutterError = FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, Boolean.valueOf(z), true, null, 1835007}, R.id.ColorUtils(), 869011992, -869011988);
        } else {
            objFlutterError = FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, Boolean.valueOf(z), false, null, 1835007}, R.id.ColorUtils(), 869011992, -869011988);
        }
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objFlutterError;
        int i3 = ICustomTabsServiceStubProxy + 81;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountHomeWithoutActivationState;
    }

    public final InvestmentAccountHomeWithoutActivationState FlutterError(boolean z) {
        String balancePrefix;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 125;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        String totalFutureStatementPrefix = "R$";
        if (z) {
            int i5 = i2 + 87;
            ICustomTabsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            balancePrefix = "R$";
        } else {
            InvestmentAccountPortfolio investmentAccountPortfolio = this.WakelockPlusApiCodec;
            if (investmentAccountPortfolio != null) {
                int i7 = i2 + 11;
                ICustomTabsCallbackStub = i7 % 128;
                int i8 = i7 % 2;
                balancePrefix = investmentAccountPortfolio.getBalancePrefix();
            } else {
                balancePrefix = null;
            }
        }
        if (z) {
            int i9 = ICustomTabsCallbackStub + 101;
            ICustomTabsServiceStubProxy = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
        } else {
            InvestmentAccountPortfolio investmentAccountPortfolio2 = this.WakelockPlusApiCodec;
            totalFutureStatementPrefix = investmentAccountPortfolio2 != null ? investmentAccountPortfolio2.getTotalFutureStatementPrefix() : null;
        }
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, null, null, null, null, null, null, null, null, null, Boolean.valueOf(z), balancePrefix, totalFutureStatementPrefix, null, null, null, false, false, false, false, false, null, 2093567}, R.id.ColorUtils(), 869011992, -869011988);
    }

    public final InvestmentAccountHomeWithoutActivationState IsEnabledMessageCompanion(InvestmentAccountPortfolio investmentAccountPortfolio, boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 123;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountPortfolio, "");
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationStateFlutterError = ((InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, investmentAccountPortfolio, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 2097150}, R.id.ColorUtils(), 869011992, -869011988)).FlutterError(z);
        int i4 = ICustomTabsCallbackStub + 113;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeWithoutActivationStateFlutterError;
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = (~(i7 | i2)) | i6;
        int i9 = (~(i7 | (~i2))) | (~((~i6) | i7)) | (~(i6 | i5 | i2));
        int i10 = ~(i2 | i6);
        int i11 = i6 + i5 + i3 + ((-813770285) * i) + (135932771 * i4);
        int i12 = i11 * i11;
        int i13 = (526900465 * i6) + 74317824 + ((-1745228167) * i5) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i3) + (1331953664 * i) + ((-366739456) * i4) + ((-1308753920) * i12);
        int i14 = (i6 * 1149714451) + 247108311 + (i5 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (1149713731 * i3) + (1918847289 * i) + ((-2006650391) * i4) + (i12 * 460980224);
        int i15 = 1;
        String str = null;
        switch (i13 + (i14 * i14 * (-1418592256))) {
            case 1:
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
                int i16 = 2 % 2;
                int i17 = ICustomTabsCallbackStub + 41;
                ICustomTabsServiceStubProxy = i17 % 128;
                int i18 = i17 % 2;
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState2 = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, InvestmentAccountHomeWithoutActivationSingleEvent.NavigateToFeedbackByUserEvent.INSTANCE, 1048575}, R.id.ColorUtils(), 869011992, -869011988);
                int i19 = ICustomTabsServiceStubProxy + 17;
                ICustomTabsCallbackStub = i19 % 128;
                int i20 = i19 % 2;
                return investmentAccountHomeWithoutActivationState2;
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            default:
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState3 = (InvestmentAccountHomeWithoutActivationState) objArr[0];
                IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel = (IInvestmentAccountHomeWithoutActivationUIModel) objArr[1];
                DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = (DigitalAccountWaitListFeedback) objArr[2];
                int i21 = 2 % 2;
                Intrinsics.checkNotNullParameter(iInvestmentAccountHomeWithoutActivationUIModel, "");
                Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedback, "");
                InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState4 = (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, new InvestmentAccountHomeWithoutActivationSingleEvent.NavigateEvent(str, new ToFeedbackNavDirection(iInvestmentAccountHomeWithoutActivationUIModel.FlutterError(digitalAccountWaitListFeedback)), i15, 0 == true ? 1 : 0), 983039}, R.id.ColorUtils(), 869011992, -869011988);
                int i22 = ICustomTabsCallbackStub + 67;
                ICustomTabsServiceStubProxy = i22 % 128;
                int i23 = i22 % 2;
                return investmentAccountHomeWithoutActivationState4;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 103;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVO = investmentAccountHomeWithoutActivationState.ToggleMessage;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 29;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return futureWithdrawalVO;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaBannerImageResVO somaBannerImageResVO;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
        InvestmentAccountPortfolio investmentAccountPortfolio = (InvestmentAccountPortfolio) objArr[1];
        String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        String str4 = (String) objArr[4];
        Banner banner = (Banner) objArr[5];
        Integer num = (Integer) objArr[6];
        FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) objArr[7];
        List<ShortcutItem> list = (List) objArr[8];
        List<ActionCellView.ActionViewVO<?>> list2 = (List) objArr[9];
        Boolean bool = (Boolean) objArr[10];
        String str5 = (String) objArr[11];
        String str6 = (String) objArr[12];
        Boolean bool2 = (Boolean) objArr[13];
        Boolean bool3 = (Boolean) objArr[14];
        SomaBannerImageResVO somaBannerImageResVO2 = (SomaBannerImageResVO) objArr[15];
        boolean zBooleanValue = ((Boolean) objArr[16]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[17]).booleanValue();
        boolean zBooleanValue3 = ((Boolean) objArr[18]).booleanValue();
        boolean zBooleanValue4 = ((Boolean) objArr[19]).booleanValue();
        boolean zBooleanValue5 = ((Boolean) objArr[20]).booleanValue();
        InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent = (InvestmentAccountHomeWithoutActivationSingleEvent) objArr[21];
        int iIntValue = ((Number) objArr[22]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 117;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolio2 = (iIntValue & 1) != 0 ? investmentAccountHomeWithoutActivationState.WakelockPlusApiCodec : investmentAccountPortfolio;
        if ((iIntValue & 2) != 0) {
            int i5 = i3 + 25;
            ICustomTabsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            str2 = investmentAccountHomeWithoutActivationState.Messages_gKt;
        }
        String str7 = str2;
        if ((iIntValue & 4) != 0) {
            int i7 = i3 + 71;
            ICustomTabsCallbackStub = i7 % 128;
            if (i7 % 2 != 0) {
                String str8 = investmentAccountHomeWithoutActivationState.ColorUtils;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            str3 = investmentAccountHomeWithoutActivationState.ColorUtils;
        }
        String str9 = str3;
        if ((iIntValue & 8) != 0) {
            int i8 = i3 + 11;
            ICustomTabsCallbackStub = i8 % 128;
            if (i8 % 2 != 0) {
                str = investmentAccountHomeWithoutActivationState.ColorUtilsCompanion;
                int i9 = 81 / 0;
            } else {
                str = investmentAccountHomeWithoutActivationState.ColorUtilsCompanion;
            }
            str4 = str;
        }
        String str10 = str4;
        if ((iIntValue & 16) != 0) {
            int i10 = i3 + 19;
            ICustomTabsCallbackStub = i10 % 128;
            int i11 = i10 % 2;
            banner = investmentAccountHomeWithoutActivationState.WakelockPlusApi;
            if (i11 != 0) {
                int i12 = 75 / 0;
            }
        }
        Banner banner2 = banner;
        if ((iIntValue & 32) != 0) {
            num = investmentAccountHomeWithoutActivationState.FlutterError;
        }
        Integer num2 = num;
        if ((iIntValue & 64) != 0) {
            futureWithdrawalVO = investmentAccountHomeWithoutActivationState.ToggleMessage;
        }
        FutureWithdrawalVO futureWithdrawalVO2 = futureWithdrawalVO;
        if ((iIntValue & 128) != 0) {
            list = investmentAccountHomeWithoutActivationState.ICustomTabsCallback;
        }
        List<ShortcutItem> list3 = list;
        if ((iIntValue & 256) != 0) {
            list2 = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanion;
        }
        List<ActionCellView.ActionViewVO<?>> list4 = list2;
        if ((iIntValue & 512) != 0) {
            int i13 = i3 + 25;
            ICustomTabsCallbackStub = i13 % 128;
            int i14 = i13 % 2;
            bool = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanioncodec2;
            if (i14 != 0) {
                int i15 = 28 / 0;
            }
        }
        Boolean bool4 = bool;
        if ((iIntValue & 1024) != 0) {
            str5 = investmentAccountHomeWithoutActivationState.IsEnabledMessage;
        }
        String str11 = str5;
        if ((iIntValue & 2048) != 0) {
            int i16 = ICustomTabsCallbackStub + 89;
            ICustomTabsServiceStubProxy = i16 % 128;
            int i17 = i16 % 2;
            str6 = investmentAccountHomeWithoutActivationState.ToggleMessageCompanion;
            if (i17 == 0) {
                int i18 = 20 / 0;
            }
        }
        String str12 = str6;
        if ((iIntValue & 4096) != 0) {
            bool2 = investmentAccountHomeWithoutActivationState._CREATION;
        }
        Boolean bool5 = bool2;
        Boolean bool6 = (iIntValue & 8192) != 0 ? investmentAccountHomeWithoutActivationState._BOUNDARY : bool3;
        if ((iIntValue & 16384) != 0) {
            int i19 = ICustomTabsServiceStubProxy + 53;
            ICustomTabsCallbackStub = i19 % 128;
            int i20 = i19 % 2;
            somaBannerImageResVO = investmentAccountHomeWithoutActivationState.ICustomTabsCallbackStubProxy;
        } else {
            somaBannerImageResVO = somaBannerImageResVO2;
        }
        if ((32768 & iIntValue) != 0) {
            int i21 = ICustomTabsServiceStubProxy + 103;
            ICustomTabsCallbackStub = i21 % 128;
            if (i21 % 2 != 0) {
                z3 = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda0;
                int i22 = 68 / 0;
            } else {
                z3 = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            z = z3;
        } else {
            z = zBooleanValue;
        }
        boolean z4 = (65536 & iIntValue) != 0 ? investmentAccountHomeWithoutActivationState.ArtificialStackFrames : zBooleanValue2;
        boolean z5 = (131072 & iIntValue) != 0 ? investmentAccountHomeWithoutActivationState.ICustomTabsCallbackDefault : zBooleanValue3;
        boolean z6 = (262144 & iIntValue) != 0 ? investmentAccountHomeWithoutActivationState.CoroutineDebuggingKt : zBooleanValue4;
        if ((524288 & iIntValue) != 0) {
            boolean z7 = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i23 = ICustomTabsServiceStubProxy + 91;
            ICustomTabsCallbackStub = i23 % 128;
            int i24 = i23 % 2;
            z2 = z7;
        } else {
            z2 = zBooleanValue5;
        }
        return FlutterError(investmentAccountPortfolio2, str7, str9, str10, banner2, num2, futureWithdrawalVO2, list3, list4, bool4, str11, str12, bool5, bool6, somaBannerImageResVO, z, z4, z5, z6, z2, (iIntValue & 1048576) != 0 ? investmentAccountHomeWithoutActivationState.ICustomTabsService : investmentAccountHomeWithoutActivationSingleEvent);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 117;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanioncodec2;
        if (i3 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 125;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        String str = investmentAccountHomeWithoutActivationState.ColorUtils;
        int i5 = i3 + 27;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState IsEnabledMessage(IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel, DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, iInvestmentAccountHomeWithoutActivationUIModel, digitalAccountWaitListFeedback}, R.id.ColorUtils(), -80342977, 80342977);
    }

    public final String toString() {
        int i = 2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolio = this.WakelockPlusApiCodec;
        String str = this.Messages_gKt;
        String str2 = this.ColorUtils;
        String str3 = this.ColorUtilsCompanion;
        Banner banner = this.WakelockPlusApi;
        Integer num = this.FlutterError;
        FutureWithdrawalVO futureWithdrawalVO = this.ToggleMessage;
        List<ShortcutItem> list = this.ICustomTabsCallback;
        List<ActionCellView.ActionViewVO<?>> list2 = this.WakelockPlusApiCompanion;
        Boolean bool = this.WakelockPlusApiCompanioncodec2;
        String str4 = this.IsEnabledMessage;
        String str5 = this.ToggleMessageCompanion;
        Boolean bool2 = this._CREATION;
        Boolean bool3 = this._BOUNDARY;
        SomaBannerImageResVO somaBannerImageResVO = this.ICustomTabsCallbackStubProxy;
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean z2 = this.ArtificialStackFrames;
        boolean z3 = this.ICustomTabsCallbackDefault;
        boolean z4 = this.CoroutineDebuggingKt;
        boolean z5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent = this.ICustomTabsService;
        StringBuilder sb = new StringBuilder("InvestmentAccountHomeWithoutActivationState(investmentPortfolio=");
        sb.append(investmentAccountPortfolio);
        sb.append(", brand=");
        sb.append(str);
        sb.append(", bankAccount=");
        sb.append(str2);
        sb.append(", bank=");
        sb.append(str3);
        sb.append(", banner=");
        sb.append(banner);
        sb.append(", bankAccountMessageRes=");
        sb.append(num);
        sb.append(", futureWithdrawalVO=");
        sb.append(futureWithdrawalVO);
        sb.append(", shortcutsList=");
        sb.append(list);
        sb.append(", helpOptionList=");
        sb.append(list2);
        sb.append(", hideBalance=");
        sb.append(bool);
        sb.append(", balancePrefix=");
        sb.append(str4);
        sb.append(", futureBalancePrefix=");
        sb.append(str5);
        sb.append(", showActivationBanner=");
        sb.append(bool2);
        sb.append(", showWaitListBanner=");
        sb.append(bool3);
        sb.append(", waitListBanner=");
        sb.append(somaBannerImageResVO);
        sb.append(", isSwipeRefreshing=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", showErrorView=");
        sb.append(z3);
        sb.append(", showBalanceDetails=");
        sb.append(z4);
        sb.append(", reloadOnResume=");
        sb.append(z5);
        sb.append(", singleEvent=");
        sb.append(investmentAccountHomeWithoutActivationSingleEvent);
        sb.append(")");
        String string = sb.toString();
        int i2 = ICustomTabsCallbackStub + 109;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtils(boolean z) {
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, Boolean.valueOf(z)}, R.id.ColorUtils(), 1858248027, -1858248021);
    }

    public final InvestmentAccountHomeWithoutActivationState ICustomTabsService() {
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this}, R.id.ColorUtils(), 1337384145, -1337384144);
    }

    public final boolean ICustomTabsCallback_Parcel() {
        boolean z;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 47;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i4 = 20 / 0;
        } else {
            z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        int i5 = i2 + 97;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 101;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        boolean z = this.ArtificialStackFrames;
        int i5 = i3 + 39;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationState ColorUtils(InvestmentHomeVO investmentHomeVO, IInvestmentAccountHomeWithoutActivationUIModel iInvestmentAccountHomeWithoutActivationUIModel) {
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this, investmentHomeVO, iInvestmentAccountHomeWithoutActivationUIModel}, R.id.ColorUtils(), -1929647087, 1929647092);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 7;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolio = this.WakelockPlusApiCodec;
        int iHashCode5 = investmentAccountPortfolio == null ? 0 : investmentAccountPortfolio.hashCode();
        String str = this.Messages_gKt;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.ColorUtils;
        int iHashCode7 = 1;
        if (str2 == null) {
            int i5 = ICustomTabsCallbackStub + 17;
            ICustomTabsServiceStubProxy = i5 % 128;
            iHashCode = i5 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.ColorUtilsCompanion;
        int iHashCode8 = str3 == null ? 0 : str3.hashCode();
        Banner banner = this.WakelockPlusApi;
        if (banner == null) {
            int i6 = ICustomTabsCallbackStub + 87;
            ICustomTabsServiceStubProxy = i6 % 128;
            if (i6 % 2 != 0) {
                iHashCode7 = 0;
            }
        } else {
            iHashCode7 = banner.hashCode();
        }
        Integer num = this.FlutterError;
        if (num == null) {
            int i7 = ICustomTabsServiceStubProxy + 81;
            ICustomTabsCallbackStub = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
        }
        FutureWithdrawalVO futureWithdrawalVO = this.ToggleMessage;
        int iHashCode9 = futureWithdrawalVO == null ? 0 : futureWithdrawalVO.hashCode();
        List<ShortcutItem> list = this.ICustomTabsCallback;
        int iHashCode10 = list == null ? 0 : list.hashCode();
        List<ActionCellView.ActionViewVO<?>> list2 = this.WakelockPlusApiCompanion;
        int iHashCode11 = list2 == null ? 0 : list2.hashCode();
        Boolean bool = this.WakelockPlusApiCompanioncodec2;
        int iHashCode12 = bool == null ? 0 : bool.hashCode();
        String str4 = this.IsEnabledMessage;
        if (str4 == null) {
            int i9 = ICustomTabsCallbackStub + 91;
            ICustomTabsServiceStubProxy = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        String str5 = this.ToggleMessageCompanion;
        int iHashCode13 = str5 == null ? 0 : str5.hashCode();
        Boolean bool2 = this._CREATION;
        int iHashCode14 = bool2 == null ? 0 : bool2.hashCode();
        Boolean bool3 = this._BOUNDARY;
        int iHashCode15 = bool3 == null ? 0 : bool3.hashCode();
        SomaBannerImageResVO somaBannerImageResVO = this.ICustomTabsCallbackStubProxy;
        int iHashCode16 = somaBannerImageResVO == null ? 0 : somaBannerImageResVO.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ArtificialStackFrames);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.ICustomTabsCallbackDefault);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.CoroutineDebuggingKt);
        int iM5 = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent = this.ICustomTabsService;
        if (investmentAccountHomeWithoutActivationSingleEvent != null) {
            int i11 = ICustomTabsCallbackStub + 107;
            i = iHashCode15;
            ICustomTabsServiceStubProxy = i11 % 128;
            if (i11 % 2 == 0) {
                investmentAccountHomeWithoutActivationSingleEvent.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = investmentAccountHomeWithoutActivationSingleEvent.hashCode();
        } else {
            i = iHashCode15;
            iHashCode4 = 0;
        }
        return (((((((((((((((((((((((((((((((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode8) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode3) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + i) * 31) + iHashCode16) * 31) + iM) * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iM5) * 31) + iHashCode4;
    }

    public final SomaBannerImageResVO _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 71;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ICustomTabsCallbackStubProxy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InvestmentAccountHomeWithoutActivationSingleEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 57;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent = this.ICustomTabsService;
        int i5 = i3 + 95;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountHomeWithoutActivationSingleEvent;
    }

    public final boolean _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 67;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.ICustomTabsCallbackDefault;
        int i5 = i2 + 67;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 31;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.CoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ShortcutItem> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 61;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        List<ShortcutItem> list = this.ICustomTabsCallback;
        int i5 = i2 + 107;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 7;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i2 + 1;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final InvestmentAccountPortfolio WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 21;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolio = this.WakelockPlusApiCodec;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return investmentAccountPortfolio;
    }

    public final Boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (Boolean) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this}, R.id.ColorUtils(), 1274396796, -1274396793);
    }

    public final List<ActionCellView.ActionViewVO<?>> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 99;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        List<ActionCellView.ActionViewVO<?>> list = this.WakelockPlusApiCompanion;
        int i5 = i2 + 65;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return list;
    }

    public final FutureWithdrawalVO Messages_gKt() {
        return (FutureWithdrawalVO) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this}, R.id.ColorUtils(), 1769795146, -1769795139);
    }

    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 9;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ToggleMessageCompanion;
        int i5 = i2 + 21;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String WakelockPlusApi() {
        String str;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 103;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            str = this.Messages_gKt;
            int i4 = 61 / 0;
        } else {
            str = this.Messages_gKt;
        }
        int i5 = i3 + 53;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Banner ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 103;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        Banner banner = this.WakelockPlusApi;
        int i5 = i3 + 97;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return banner;
    }

    public final Integer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 119;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        Integer num = this.FlutterError;
        int i5 = i3 + 39;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String ColorUtilsCompanion() {
        return (String) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{this}, R.id.ColorUtils(), -1371841129, 1371841131);
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 109;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 11;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 65;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 43;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentAccountHomeWithoutActivationState)) {
            return false;
        }
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = (InvestmentAccountHomeWithoutActivationState) other;
        if (!Intrinsics.areEqual(this.WakelockPlusApiCodec, investmentAccountHomeWithoutActivationState.WakelockPlusApiCodec) || (!Intrinsics.areEqual(this.Messages_gKt, investmentAccountHomeWithoutActivationState.Messages_gKt))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, investmentAccountHomeWithoutActivationState.ColorUtils)) {
            int i4 = ICustomTabsCallbackStub + 27;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, investmentAccountHomeWithoutActivationState.ColorUtilsCompanion) || !Intrinsics.areEqual(this.WakelockPlusApi, investmentAccountHomeWithoutActivationState.WakelockPlusApi) || !Intrinsics.areEqual(this.FlutterError, investmentAccountHomeWithoutActivationState.FlutterError) || !Intrinsics.areEqual(this.ToggleMessage, investmentAccountHomeWithoutActivationState.ToggleMessage) || !Intrinsics.areEqual(this.ICustomTabsCallback, investmentAccountHomeWithoutActivationState.ICustomTabsCallback)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApiCompanion, investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanion)) {
            int i6 = ICustomTabsCallbackStub + 17;
            ICustomTabsServiceStubProxy = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanioncodec2)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessage, investmentAccountHomeWithoutActivationState.IsEnabledMessage)) {
            int i8 = ICustomTabsCallbackStub + 19;
            ICustomTabsServiceStubProxy = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ToggleMessageCompanion, investmentAccountHomeWithoutActivationState.ToggleMessageCompanion)) {
            int i10 = ICustomTabsServiceStubProxy + 37;
            ICustomTabsCallbackStub = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this._CREATION, investmentAccountHomeWithoutActivationState._CREATION)) {
            return false;
        }
        if (!Intrinsics.areEqual(this._BOUNDARY, investmentAccountHomeWithoutActivationState._BOUNDARY)) {
            int i12 = ICustomTabsCallbackStub + 69;
            ICustomTabsServiceStubProxy = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ICustomTabsCallbackStubProxy, investmentAccountHomeWithoutActivationState.ICustomTabsCallbackStubProxy)) {
            int i14 = ICustomTabsCallbackStub;
            int i15 = i14 + 73;
            ICustomTabsServiceStubProxy = i15 % 128;
            int i16 = i15 % 2;
            int i17 = i14 + 41;
            ICustomTabsServiceStubProxy = i17 % 128;
            int i18 = i17 % 2;
            return false;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.ArtificialStackFrames != investmentAccountHomeWithoutActivationState.ArtificialStackFrames || this.ICustomTabsCallbackDefault != investmentAccountHomeWithoutActivationState.ICustomTabsCallbackDefault || this.CoroutineDebuggingKt != investmentAccountHomeWithoutActivationState.CoroutineDebuggingKt) {
            return false;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != investmentAccountHomeWithoutActivationState.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            int i19 = ICustomTabsServiceStubProxy + 55;
            ICustomTabsCallbackStub = i19 % 128;
            int i20 = i19 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.ICustomTabsService, investmentAccountHomeWithoutActivationState.ICustomTabsService)) {
            return true;
        }
        int i21 = ICustomTabsCallbackStub + 27;
        ICustomTabsServiceStubProxy = i21 % 128;
        return i21 % 2 == 0;
    }

    private static InvestmentAccountHomeWithoutActivationState FlutterError(InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, Banner banner, Integer num, FutureWithdrawalVO futureWithdrawalVO, List<ShortcutItem> list, List<? extends ActionCellView.ActionViewVO<?>> list2, Boolean bool, String str4, String str5, Boolean bool2, Boolean bool3, SomaBannerImageResVO somaBannerImageResVO, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState = new InvestmentAccountHomeWithoutActivationState(investmentAccountPortfolio, str, str2, str3, banner, num, futureWithdrawalVO, list, list2, bool, str4, str5, bool2, bool3, somaBannerImageResVO, z, z2, z3, z4, z5, investmentAccountHomeWithoutActivationSingleEvent);
        int i2 = ICustomTabsServiceStubProxy + 77;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ InvestmentAccountHomeWithoutActivationState ColorUtilsCompanion(InvestmentAccountHomeWithoutActivationState investmentAccountHomeWithoutActivationState, InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, Banner banner, Integer num, FutureWithdrawalVO futureWithdrawalVO, List list, List list2, Boolean bool, String str4, String str5, Boolean bool2, Boolean bool3, SomaBannerImageResVO somaBannerImageResVO, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, InvestmentAccountHomeWithoutActivationSingleEvent investmentAccountHomeWithoutActivationSingleEvent, int i) {
        return (InvestmentAccountHomeWithoutActivationState) FlutterError(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{investmentAccountHomeWithoutActivationState, investmentAccountPortfolio, str, str2, str3, banner, num, futureWithdrawalVO, list, list2, bool, str4, str5, bool2, bool3, somaBannerImageResVO, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5), investmentAccountHomeWithoutActivationSingleEvent, Integer.valueOf(i)}, R.id.ColorUtils(), 869011992, -869011988);
    }

    public InvestmentAccountHomeWithoutActivationState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 2097151, null);
    }

    static {
        int i = ICustomTabsCallback_Parcel + 73;
        ICustomTabsServiceDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
