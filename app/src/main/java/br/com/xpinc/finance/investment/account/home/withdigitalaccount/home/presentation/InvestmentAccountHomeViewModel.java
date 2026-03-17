package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.finance.investment.account.home.R;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeDeeplink;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeNavigationToDigitalAccount;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import br.com.xpinc.finance.navigations.model.settings.ToInvestmentAccountSettingsNavDirection;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.AssistanceAction;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import com.qualtrics.digital.ViewCounter;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SinglesKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J'\u0010 \u001a\u001a\u0012\b\u0012\u0006*\u00020\u000f0\u000f*\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u001f0\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\"H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0011J\u0019\u0010)\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0%H\u0002¢\u0006\u0004\b)\u0010'J\u0019\u0010*\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0%H\u0002¢\u0006\u0004\b*\u0010'J\u0019\u0010+\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0%H\u0002¢\u0006\u0004\b+\u0010'J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b\u001c\u0010.J\u000f\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u000200H\u0002¢\u0006\u0004\b\u001c\u00101J\u000f\u00102\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u000203H\u0002¢\u0006\u0004\b\u0016\u00104J\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010?R!\u0010F\u001a\b\u0012\u0004\u0012\u00020A0@8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER!\u0010H\u001a\b\u0012\u0004\u0012\u00020G0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010C\u001a\u0004\b=\u0010ER!\u0010J\u001a\b\u0012\u0004\u0012\u0002000@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b:\u0010C\u001a\u0004\bI\u0010ER!\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000f0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bK\u0010ER!\u00106\u001a\b\u0012\u0004\u0012\u00020M0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER!\u0010R\u001a\b\u0012\u0004\u0012\u00020P0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bQ\u0010ER!\u0010T\u001a\b\u0012\u0004\u0012\u00020S0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bT\u0010C\u001a\u0004\bU\u0010ER!\u0010=\u001a\b\u0012\u0004\u0012\u00020V0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bW\u0010ER!\u00108\u001a\b\u0012\u0004\u0012\u00020X0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bN\u0010ER!\u0010;\u001a\b\u0012\u0004\u0012\u00020Y0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bR\u0010C\u001a\u0004\bZ\u0010ER!\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000f0@8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\b[\u0010ER!\u0010B\u001a\b\u0012\u0004\u0012\u0002000\\8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bB\u0010]"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Landroid/content/res/Resources;", "p3", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "p4", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/content/res/Resources;Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;)V", "", "onCreate", "()V", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;)V", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V", "ICustomTabsServiceStub", "Lio/reactivex/Observable;", "IEngagementSignalsCallbackDefault", "()Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "ITrustedWebActivityServiceStub", "()Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "IPostMessageService_Parcel", "()Lio/reactivex/Single;", "INotificationSideChannel", "ITrustedWebActivityCallback", "IPostMessageServiceStubProxy", "IPostMessageServiceStub", "ITrustedWebActivityCallback_Parcel", "", "(Z)V", "IEngagementSignalsCallback", "", "(Ljava/lang/String;)V", "ITrustedWebActivityService", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)V", "ITrustedWebActivityCallbackStubProxy", "WakelockPlusApi", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "IsEnabledMessage", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ArtificialStackFrames", "Landroid/content/res/Resources;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "ICustomTabsCallbackDefault", "Lkotlin/Lazy;", "ICustomTabsService_Parcel", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessage", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "WakelockPlusApiCompanion", "_BOUNDARY", "ToggleMessageCompanion", "CoroutineDebuggingKt", "Messages_gKt", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "ICustomTabsCallback", "ICustomTabsCallbackStubProxy", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "ICustomTabsCallback_Parcel", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallbackStub", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;", "_CREATION", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;", "ICustomTabsServiceDefault", "ICustomTabsService", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeViewModel extends BaseViewModel implements IActionClickListener {
    private static int CoroutineDebuggingKt = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IInvestmentHomeAccountAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy _CREATION;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IInvestmentAccountHomeInteractor ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackDefault;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IReporter FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i7 | i4)) | (~(i8 | i4));
        int i10 = ~(i5 | i7);
        int i11 = i4 | i10 | (~(i8 | i2));
        int i12 = i4 + i2 + i6 + ((-393945980) * i) + (1728320405 * i3);
        int i13 = i12 * i12;
        int i14 = ((-1552544754) * i4) + 1566572544 + ((-1100352524) * i2) + (i9 * (-226096115)) + ((-226096115) * i10) + (226096115 * i11) + ((-1326448640) * i6) + (2076180480 * i) + ((-877658112) * i3) + (214302720 * i13);
        int i15 = ((i4 * (-252835662)) - 192251156) + (i2 * (-252834676)) + (i9 * (-493)) + (i10 * (-493)) + (i11 * 493) + (i6 * (-252835169)) + (i * 1574575612) + (i3 * 147979147) + (i13 * (-1426456576));
        switch (i14 + (i15 * i15 * 2075787264)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i16 = 2 % 2;
                int i17 = CoroutineDebuggingKt + 1;
                _BOUNDARY = i17 % 128;
                int i18 = i17 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                Unit unit = (Unit) function1.invoke(obj);
                int i19 = CoroutineDebuggingKt + 103;
                _BOUNDARY = i19 % 128;
                int i20 = i19 % 2;
                return unit;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 12:
                final InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
                int i21 = 2 % 2;
                Single<Boolean> singleObserveOn = investmentAccountHomeViewModel.ColorUtils.IsEnabledMessage().observeOn(investmentAccountHomeViewModel.IsEnabledMessage.IsEnabledMessage());
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda25
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i22 = 2 % 2;
                        int i23 = FlutterError + 23;
                        ColorUtilsCompanion = i23 % 128;
                        if (i23 % 2 == 0) {
                            InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Boolean) obj2);
                            throw null;
                        }
                        Unit unitIsEnabledMessageCompanion = InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Boolean) obj2);
                        int i24 = ColorUtilsCompanion + 113;
                        FlutterError = i24 % 128;
                        int i25 = i24 % 2;
                        return unitIsEnabledMessageCompanion;
                    }
                };
                Single<R> map = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda26
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj2) {
                        int i22 = 2 % 2;
                        int i23 = IsEnabledMessageCompanion + 113;
                        FlutterError = i23 % 128;
                        int i24 = i23 % 2;
                        Unit unitWakelockPlusApiCodec = InvestmentAccountHomeViewModel.WakelockPlusApiCodec(function12, obj2);
                        int i25 = FlutterError + 123;
                        IsEnabledMessageCompanion = i25 % 128;
                        if (i25 % 2 != 0) {
                            int i26 = 87 / 0;
                        }
                        return unitWakelockPlusApiCodec;
                    }
                });
                final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda27
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i22 = 2 % 2;
                        int i23 = ColorUtils + 39;
                        IsEnabledMessage = i23 % 128;
                        int i24 = i23 % 2;
                        Unit unit2 = (Unit) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -957172480, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this.ColorUtilsCompanion}, 957172481, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                        int i25 = ColorUtils + 19;
                        IsEnabledMessage = i25 % 128;
                        int i26 = i25 % 2;
                        return unit2;
                    }
                };
                Single singleDoOnError = map.doOnError(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda28
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        int i22 = 2 % 2;
                        int i23 = ColorUtilsCompanion + 33;
                        IsEnabledMessageCompanion = i23 % 128;
                        if (i23 % 2 == 0) {
                            InvestmentAccountHomeViewModel.WakelockPlusApiCompanion(function13, obj2);
                            throw null;
                        }
                        InvestmentAccountHomeViewModel.WakelockPlusApiCompanion(function13, obj2);
                        int i24 = ColorUtilsCompanion + 45;
                        IsEnabledMessageCompanion = i24 % 128;
                        int i25 = i24 % 2;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
                int i22 = CoroutineDebuggingKt + 117;
                _BOUNDARY = i22 % 128;
                int i23 = i22 % 2;
                return singleDoOnError;
            case 13:
                Function1 function14 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i24 = 2 % 2;
                int i25 = CoroutineDebuggingKt + 9;
                _BOUNDARY = i25 % 128;
                int i26 = i25 % 2;
                InvestmentAccountHomeState.UI.ToggleEye toggleEyeICustomTabsServiceDefault = ICustomTabsServiceDefault(function14, obj2);
                int i27 = CoroutineDebuggingKt + 21;
                _BOUNDARY = i27 % 128;
                int i28 = i27 % 2;
                return toggleEyeICustomTabsServiceDefault;
            case 14:
                return ArtificialStackFrames(objArr);
            case 15:
                InvestmentAccountHomeViewModel investmentAccountHomeViewModel2 = (InvestmentAccountHomeViewModel) objArr[0];
                int i29 = 2 % 2;
                int i30 = _BOUNDARY + 23;
                CoroutineDebuggingKt = i30 % 128;
                int i31 = i30 % 2;
                Unit unit2 = (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1589599169, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel2}, 1589599169, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i32 = _BOUNDARY + 113;
                CoroutineDebuggingKt = i32 % 128;
                int i33 = i32 % 2;
                return unit2;
            case 16:
                return WakelockPlusApiCodec(objArr);
            case 17:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 18:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 19:
                return CoroutineDebuggingKt(objArr);
            case 20:
                return _BOUNDARY(objArr);
            case 21:
                return ICustomTabsCallbackDefault(objArr);
            case 22:
                int i34 = 2 % 2;
                SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
                int i35 = _BOUNDARY + 125;
                CoroutineDebuggingKt = i35 % 128;
                int i36 = i35 % 2;
                return singleLiveEvent;
            case 23:
                return ICustomTabsCallback(objArr);
            case 24:
                InvestmentAccountHomeViewModel investmentAccountHomeViewModel3 = (InvestmentAccountHomeViewModel) objArr[0];
                int i37 = 2 % 2;
                int i38 = _BOUNDARY + 35;
                CoroutineDebuggingKt = i38 % 128;
                int i39 = i38 % 2;
                SingleLiveEvent singleLiveEvent2 = (SingleLiveEvent) investmentAccountHomeViewModel3.Messages_gKt.getValue();
                int i40 = _BOUNDARY + 91;
                CoroutineDebuggingKt = i40 % 128;
                int i41 = i40 % 2;
                return singleLiveEvent2;
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public InvestmentAccountHomeViewModel(IInvestmentAccountHomeInteractor iInvestmentAccountHomeInteractor, SchedulerFacade schedulerFacade, IReporter iReporter, Resources resources, IInvestmentHomeAccountAnalytics iInvestmentHomeAccountAnalytics) {
        Intrinsics.checkNotNullParameter(iInvestmentAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iInvestmentHomeAccountAnalytics, "");
        this.ColorUtils = iInvestmentAccountHomeInteractor;
        this.IsEnabledMessage = schedulerFacade;
        this.FlutterError = iReporter;
        this.IsEnabledMessageCompanion = resources;
        this.ColorUtilsCompanion = iInvestmentHomeAccountAnalytics;
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 119;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    InvestmentAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = InvestmentAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
                int i3 = IsEnabledMessage + 37;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 31;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return InvestmentAccountHomeViewModel.FlutterError();
                }
                InvestmentAccountHomeViewModel.FlutterError();
                throw null;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda16
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 85;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return InvestmentAccountHomeViewModel.Messages_gKt();
                }
                InvestmentAccountHomeViewModel.Messages_gKt();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 77;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -575734574, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 575734582, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
                int i4 = IsEnabledMessageCompanion + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda18
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanioncodec2 = InvestmentAccountHomeViewModel.WakelockPlusApiCompanioncodec2();
                int i4 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventWakelockPlusApiCompanioncodec2;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda19
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1321476591, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -1321476580, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
                int i4 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEvent;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda20
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtils = InvestmentAccountHomeViewModel.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 65;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanion = InvestmentAccountHomeViewModel.WakelockPlusApiCompanion();
                int i4 = ColorUtilsCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventWakelockPlusApiCompanion;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    InvestmentAccountHomeViewModel.WakelockPlusApi();
                    throw null;
                }
                SingleLiveEvent singleLiveEventWakelockPlusApi = InvestmentAccountHomeViewModel.WakelockPlusApi();
                int i3 = ColorUtils + 25;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return singleLiveEventWakelockPlusApi;
                }
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 21;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return InvestmentAccountHomeViewModel.ColorUtilsCompanion();
                }
                InvestmentAccountHomeViewModel.ColorUtilsCompanion();
                throw null;
            }
        });
        this._CREATION = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 59;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventToggleMessageCompanion = InvestmentAccountHomeViewModel.ToggleMessageCompanion();
                int i4 = FlutterError + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventToggleMessageCompanion;
            }
        });
        this.ICustomTabsCallbackDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                    int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
                    return (MutableLiveData) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -2022078223, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 2022078228, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
                }
                int iIsEnabledMessageCompanion3 = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion4 = ViewCounter.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 73;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 43;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) investmentAccountHomeViewModel.ToggleMessage.getValue();
        int i3 = CoroutineDebuggingKt + 11;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 25;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 11;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        int i4 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent IPostMessageService() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 19;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 7 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> _BOUNDARY() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 9;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 5;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) investmentAccountHomeViewModel.WakelockPlusApi.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent read() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 13;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.FutureWithdrawalWidget> ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InvestmentAccountHomeState.UI.FutureWithdrawalWidget> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        int i4 = _BOUNDARY + 37;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent INotificationSideChannelDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 69;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.Section> ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InvestmentAccountHomeState.UI.Section> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = _BOUNDARY + 91;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 57;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.ToggleEye> _CREATION() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.ArtificialStackFrames.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 31;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.Disclaimer> ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 79;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<InvestmentAccountHomeState.UI.Disclaimer> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        int i3 = CoroutineDebuggingKt + 53;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEvent;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) investmentAccountHomeViewModel.WakelockPlusApiCompanioncodec2.getValue();
        int i4 = CoroutineDebuggingKt + 1;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ITrustedWebActivityService_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ITrustedWebActivityServiceStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 85;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<Unit> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this._CREATION.getValue();
        }
        int i3 = 37 / 0;
        return (SingleLiveEvent) this._CREATION.getValue();
    }

    private static final MutableLiveData IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<String> ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 23;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<String> mutableLiveData = (MutableLiveData) this.ICustomTabsCallbackDefault.getValue();
        int i4 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
        return mutableLiveData;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        ICustomTabsServiceStub();
        ITrustedWebActivityCallbackStubProxy();
        int i4 = CoroutineDebuggingKt + 1;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        IHomeAction iHomeAction = (IHomeAction) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iHomeAction, "");
        Object obj = null;
        if (iHomeAction instanceof InvestmentAccountHomeAction.BuildUI) {
            int i2 = CoroutineDebuggingKt + 79;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 != 0) {
                investmentAccountHomeViewModel.ICustomTabsServiceStub();
                return null;
            }
            investmentAccountHomeViewModel.ICustomTabsServiceStub();
            int i3 = 62 / 0;
            return null;
        }
        if (iHomeAction instanceof InvestmentAccountHomeAction.OnSeeMoreClicked) {
            int i4 = CoroutineDebuggingKt + 55;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 != 0) {
                investmentAccountHomeViewModel.ITrustedWebActivityCallback_Parcel();
                return null;
            }
            investmentAccountHomeViewModel.ITrustedWebActivityCallback_Parcel();
            throw null;
        }
        if (iHomeAction instanceof InvestmentAccountHomeAction.OnEyeToggleClicked) {
            investmentAccountHomeViewModel.ColorUtilsCompanion.FlutterError();
            ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -123756403, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel, Boolean.valueOf(((InvestmentAccountHomeAction.OnEyeToggleClicked) iHomeAction).isChecked())}, 123756419, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
            return null;
        }
        if (iHomeAction instanceof InvestmentAccountHomeAction.OnDisclaimer) {
            int i5 = _BOUNDARY + 53;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
            InvestmentAccountHomeAction.OnDisclaimer onDisclaimer = (InvestmentAccountHomeAction.OnDisclaimer) iHomeAction;
            investmentAccountHomeViewModel.ColorUtilsCompanion.FlutterError(onDisclaimer);
            ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 303227341, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel, onDisclaimer}, -303227322, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
            return null;
        }
        if (iHomeAction instanceof InvestmentAccountHomeAction.OnSettingsClicked) {
            investmentAccountHomeViewModel.ColorUtilsCompanion.FlutterError((InvestmentAccountHomeAction.OnSettingsClicked) iHomeAction);
            ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(new InvestmentAccountHomeState.UI.NavigateBy.Navigator(ToInvestmentAccountSettingsNavDirection.INSTANCE));
            return null;
        }
        if (!(iHomeAction instanceof InvestmentAccountHomeAction.OnFutureStatement)) {
            if (iHomeAction instanceof InvestmentAccountHomeAction.OnPullToRefresh) {
                investmentAccountHomeViewModel.ColorUtilsCompanion.ColorUtilsCompanion();
                investmentAccountHomeViewModel.ITrustedWebActivityService();
                return null;
            }
            if (iHomeAction instanceof OnBankCardAction) {
                OnBankCardAction onBankCardAction = (OnBankCardAction) iHomeAction;
                investmentAccountHomeViewModel.ColorUtilsCompanion.ColorUtils(onBankCardAction);
                investmentAccountHomeViewModel.IsEnabledMessageCompanion(onBankCardAction);
                return null;
            }
            if (iHomeAction instanceof TransactionItemAction.OnStatementMenuClicked) {
                investmentAccountHomeViewModel.ColorUtilsCompanion.IsEnabledMessage((TransactionItemAction) iHomeAction);
                investmentAccountHomeViewModel.ICustomTabsCallbackDefault().setValue("/finance/statement_investments");
                return null;
            }
            if (iHomeAction instanceof InvestmentAccountHomeAction.OnShortCut) {
                InvestmentAccountHomeAction.OnShortCut onShortCut = (InvestmentAccountHomeAction.OnShortCut) iHomeAction;
                investmentAccountHomeViewModel.ColorUtilsCompanion.FlutterError(onShortCut);
                investmentAccountHomeViewModel.ColorUtils(onShortCut.getDeeplink());
                return null;
            }
            if (iHomeAction instanceof AssistanceAction.OnNeedHelpClicked) {
                int i7 = CoroutineDebuggingKt + 81;
                _BOUNDARY = i7 % 128;
                if (i7 % 2 != 0) {
                    investmentAccountHomeViewModel.ColorUtilsCompanion.ColorUtils();
                    investmentAccountHomeViewModel.IsEnabledMessageCompanion(InvestmentAccountHomeDeeplink.NEED_HELP);
                    return null;
                }
                investmentAccountHomeViewModel.ColorUtilsCompanion.ColorUtils();
                investmentAccountHomeViewModel.IsEnabledMessageCompanion(InvestmentAccountHomeDeeplink.NEED_HELP);
                obj.hashCode();
                throw null;
            }
            if (iHomeAction instanceof InvestmentAccountHomeAction.OnDigitalAccountWidgetClicked) {
                investmentAccountHomeViewModel.ColorUtilsCompanion.IsEnabledMessage();
                investmentAccountHomeViewModel.INotificationSideChannel();
                return null;
            }
            if (iHomeAction instanceof TransactionItemAction) {
                TransactionItemAction transactionItemAction = (TransactionItemAction) iHomeAction;
                investmentAccountHomeViewModel.ColorUtilsCompanion.IsEnabledMessage(transactionItemAction);
                investmentAccountHomeViewModel.ColorUtils(transactionItemAction);
            }
        }
        int i8 = CoroutineDebuggingKt + 35;
        _BOUNDARY = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    private final void IsEnabledMessageCompanion(OnBankCardAction p0) {
        String string;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        if (p0 instanceof OnBankCardAction.CopyAccountClicked) {
            string = this.IsEnabledMessageCompanion.getString(R.string.ColorUtils);
        } else {
            if (!(p0 instanceof OnBankCardAction.CopyBranchClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.IsEnabledMessageCompanion.getString(R.string.FlutterError);
        }
        Intrinsics.checkNotNull(string);
        singleLiveEvent.setValue(new InvestmentAccountHomeState.UI.Toast(string));
        int i4 = CoroutineDebuggingKt + 37;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        InvestmentAccountHomeAction.OnDisclaimer onDisclaimer = (InvestmentAccountHomeAction.OnDisclaimer) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 125;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (!Intrinsics.areEqual(onDisclaimer, InvestmentAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE)) {
                if (Intrinsics.areEqual(onDisclaimer, InvestmentAccountHomeAction.OnDisclaimer.KnowMoreClicked.INSTANCE)) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            investmentAccountHomeViewModel.IEngagementSignalsCallback();
            int i3 = _BOUNDARY + 11;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        Intrinsics.areEqual(onDisclaimer, InvestmentAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE);
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(TransactionItemAction p0) {
        int i = 2 % 2;
        if (p0 instanceof TransactionItemAction.OnSchedulingMenuClicked) {
            IsEnabledMessageCompanion(InvestmentAccountHomeDeeplink.SCHEDULINGS);
            return;
        }
        if (p0 instanceof TransactionItemAction.OnReceiptsMenuClicked) {
            IsEnabledMessageCompanion(InvestmentAccountHomeDeeplink.RECEIPTS);
            return;
        }
        if (!Intrinsics.areEqual(p0, TransactionItemAction.OnFetchLastTransactions.INSTANCE) && !Intrinsics.areEqual(p0, TransactionItemAction.OnStatementItemClicked.INSTANCE)) {
            int i2 = _BOUNDARY + 51;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 == 0) {
                if (!(p0 instanceof TransactionItemAction.OnStatementMenuClicked)) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                boolean z = p0 instanceof TransactionItemAction.OnStatementMenuClicked;
                throw null;
            }
        }
        int i3 = CoroutineDebuggingKt + 39;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 / 0;
        }
    }

    private static final Unit ColorUtils(Unit unit, Unit unit2, Unit unit3, Unit unit4, Unit unit5, Unit unit6) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(unit, "");
            Intrinsics.checkNotNullParameter(unit2, "");
            Intrinsics.checkNotNullParameter(unit3, "");
            Intrinsics.checkNotNullParameter(unit4, "");
            Intrinsics.checkNotNullParameter(unit5, "");
            Intrinsics.checkNotNullParameter(unit6, "");
            Unit unit7 = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(unit, "");
        Intrinsics.checkNotNullParameter(unit2, "");
        Intrinsics.checkNotNullParameter(unit3, "");
        Intrinsics.checkNotNullParameter(unit4, "");
        Intrinsics.checkNotNullParameter(unit5, "");
        Intrinsics.checkNotNullParameter(unit6, "");
        Unit unit8 = Unit.INSTANCE;
        int i3 = _BOUNDARY + 29;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit8;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(Function6 function6, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function6, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Intrinsics.checkNotNullParameter(obj3, "");
        Intrinsics.checkNotNullParameter(obj4, "");
        Intrinsics.checkNotNullParameter(obj5, "");
        Intrinsics.checkNotNullParameter(obj6, "");
        Unit unit = (Unit) function6.invoke(obj, obj2, obj3, obj4, obj5, obj6);
        int i4 = CoroutineDebuggingKt + 89;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return unit;
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 115;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.Loading.INSTANCE);
        int i3 = 19 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit Messages_gKt(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.HideLoading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.HideLoading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        investmentAccountHomeViewModel.FlutterError.FlutterError(th);
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(new InvestmentAccountHomeState.Error(InvestmentAccountHomeAction.BuildUI.INSTANCE));
        Unit unit = Unit.INSTANCE;
        int i2 = _BOUNDARY + 91;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        Flowable flowable = ((Single) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 423077205, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, -423077199, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).subscribeOn(this.IsEnabledMessage.ColorUtils()).toFlowable();
        Flowable flowable2 = ((Single) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -975137437, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 975137449, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).subscribeOn(this.IsEnabledMessage.ColorUtils()).toFlowable();
        Flowable<Unit> flowable3 = IPostMessageServiceStubProxy().subscribeOn(this.IsEnabledMessage.ColorUtils()).toFlowable();
        Flowable<Unit> flowable4 = IPostMessageServiceStub().subscribeOn(this.IsEnabledMessage.ColorUtils()).toFlowable();
        Flowable<Unit> flowable5 = IEngagementSignalsCallbackDefault().subscribeOn(this.IsEnabledMessage.ColorUtils()).toFlowable(BackpressureStrategy.LATEST);
        Flowable<Unit> flowableSubscribeOn = ITrustedWebActivityServiceStub().subscribeOn(this.IsEnabledMessage.ColorUtils());
        final Function6 function6 = new Function6() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda44
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage((Unit) obj, (Unit) obj2, (Unit) obj3, (Unit) obj4, (Unit) obj5, (Unit) obj6);
                int i5 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Flowable flowableCombineLatest = Flowable.combineLatest(flowable, flowable2, flowable3, flowable4, flowable5, flowableSubscribeOn, new io.reactivex.functions.Function6() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda45
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function6
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = InvestmentAccountHomeViewModel.FlutterError(function6, obj, obj2, obj3, obj4, obj5, obj6);
                int i5 = ColorUtils + 49;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj7 = null;
                obj7.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableCombineLatest, "");
        Flowable flowableColorUtilsCompanion = RXExtKt.ColorUtilsCompanion(flowableCombineLatest, this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda46
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel investmentAccountHomeViewModel = this.IsEnabledMessage;
                if (i4 != 0) {
                    return InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel);
                }
                InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel);
                throw null;
            }
        };
        Flowable flowableDoOnSubscribe = flowableColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda47
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.Messages_gKt(function1, obj);
                int i5 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableDoOnSubscribe, "");
        getCompositeDisposable().ColorUtilsCompanion(SubscribersKt.subscribeBy$default(flowableDoOnSubscribe, new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = InvestmentAccountHomeViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                    int i4 = 92 / 0;
                } else {
                    unitFlutterError = InvestmentAccountHomeViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                }
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, (Function0) null, new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                    throw null;
                }
                Unit unitColorUtils = InvestmentAccountHomeViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                int i4 = IsEnabledMessage + 35;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        }, 2, (Object) null));
        int i2 = CoroutineDebuggingKt + 47;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 49;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Unit unit = (Unit) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 43;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final Observable<Unit> IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        Observable<AccountBalanceResult> observableObserveOn = this.ColorUtils.ToggleMessageCompanion().observeOn(this.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (AccountBalanceResult) obj);
                if (i4 != 0) {
                    int i5 = 5 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Observable map = observableObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Unit unitToggleMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitToggleMessage = InvestmentAccountHomeViewModel.ToggleMessage(function1, obj);
                    int i4 = 59 / 0;
                } else {
                    unitToggleMessage = InvestmentAccountHomeViewModel.ToggleMessage(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 0;
                }
                return unitToggleMessage;
            }
        });
        int i2 = CoroutineDebuggingKt + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return map;
    }

    private static final Unit ColorUtils(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, AccountBalanceResult accountBalanceResult) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            Intrinsics.checkNotNullParameter(accountBalanceResult, "");
            boolean z = accountBalanceResult instanceof AccountBalanceResult.Success;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(accountBalanceResult, "");
        if (accountBalanceResult instanceof AccountBalanceResult.Success) {
            AccountBalanceResult.Success success = (AccountBalanceResult.Success) accountBalanceResult;
            investmentAccountHomeViewModel.ArtificialStackFrames().setValue(new InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Update(success.getData().getPrefix(), success.getData().getAmount()));
        } else {
            if (!(accountBalanceResult instanceof AccountBalanceResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            investmentAccountHomeViewModel.FlutterError.FlutterError(((AccountBalanceResult.Failure) accountBalanceResult).getThrowable());
        }
        Unit unit = Unit.INSTANCE;
        int i3 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return unit;
    }

    private final Flowable<Unit> ITrustedWebActivityServiceStub() {
        int i = 2 % 2;
        Flowable<InvestmentAccountPortfolio> flowableObserveOn = this.ColorUtils.ArtificialStackFrames().observeOn(this.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda34
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = InvestmentAccountHomeViewModel.ColorUtilsCompanion(this.FlutterError, (InvestmentAccountPortfolio) obj);
                    int i4 = 76 / 0;
                } else {
                    unitColorUtilsCompanion = InvestmentAccountHomeViewModel.ColorUtilsCompanion(this.FlutterError, (InvestmentAccountPortfolio) obj);
                }
                int i5 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        Flowable map = flowableObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda35
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeViewModel.WakelockPlusApi(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitWakelockPlusApi = InvestmentAccountHomeViewModel.WakelockPlusApi(function1, obj);
                int i4 = IsEnabledMessage + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApi;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = _BOUNDARY + 51;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
        }
        return map;
    }

    private static final Unit ColorUtils(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, InvestmentAccountPortfolio investmentAccountPortfolio) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(investmentAccountPortfolio, "");
        InvestmentAccountHomeState.UI.Portfolio portfolio = new InvestmentAccountHomeState.UI.Portfolio(investmentAccountPortfolio);
        if (!Intrinsics.areEqual(portfolio, ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1456853087, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -1456853066, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).getValue()) && ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1456853087, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -1456853066, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).getValue() != 0) {
            int i2 = _BOUNDARY + 113;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            investmentAccountHomeViewModel.ICustomTabsService().setValue(Unit.INSTANCE);
            int i4 = _BOUNDARY + 101;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        }
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1456853087, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -1456853066, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(portfolio);
        Unit unit = Unit.INSTANCE;
        int i6 = CoroutineDebuggingKt + 121;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 5 / 0;
        }
        return unit;
    }

    private static final Unit ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 49;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Unit unit = (Unit) function1.invoke(obj);
        int i4 = _BOUNDARY + 23;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        final InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        Single<List<IHomeSection>> singleObserveOn = investmentAccountHomeViewModel.ColorUtils.ColorUtilsCompanion().observeOn(investmentAccountHomeViewModel.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda42
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel investmentAccountHomeViewModel2 = this.ColorUtils;
                List list = (List) obj;
                if (i4 == 0) {
                    return InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel2, list);
                }
                InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel2, list);
                throw null;
            }
        };
        SingleSource map = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda43
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = InvestmentAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
                int i5 = ColorUtils + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = _BOUNDARY + 67;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Unit IsEnabledMessage(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        investmentAccountHomeViewModel.ICustomTabsCallbackStub().setValue(new InvestmentAccountHomeState.UI.Section(list));
        Unit unit = Unit.INSTANCE;
        int i2 = CoroutineDebuggingKt + 49;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void INotificationSideChannel() {
        int i = 2 % 2;
        InvestmentAccountHomeNavigationToDigitalAccount investmentAccountHomeNavigationToDigitalAccountMessages_gKt = this.ColorUtils.Messages_gKt();
        if (!(!Intrinsics.areEqual(investmentAccountHomeNavigationToDigitalAccountMessages_gKt, InvestmentAccountHomeNavigationToDigitalAccount.Finish.INSTANCE))) {
            int i2 = CoroutineDebuggingKt + 75;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 != 0) {
                ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1096263101, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 1096263125, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(Unit.INSTANCE);
                return;
            } else {
                ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1096263101, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 1096263125, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(Unit.INSTANCE);
                throw null;
            }
        }
        if (!(investmentAccountHomeNavigationToDigitalAccountMessages_gKt instanceof InvestmentAccountHomeNavigationToDigitalAccount.NavigateToBottomBarDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        _BOUNDARY().setValue(((InvestmentAccountHomeNavigationToDigitalAccount.NavigateToBottomBarDeeplink) investmentAccountHomeNavigationToDigitalAccountMessages_gKt).getDeeplink());
        int i3 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
    }

    private static final Unit CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Unit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Unit ColorUtils(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Boolean bool) {
        InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Hide hide;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 63;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            Intrinsics.checkNotNullParameter(bool, "");
            investmentAccountHomeViewModel.ArtificialStackFrames();
            bool.booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(bool, "");
        SingleLiveEvent<InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget> singleLiveEventArtificialStackFrames = investmentAccountHomeViewModel.ArtificialStackFrames();
        if (bool.booleanValue()) {
            hide = InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Show.INSTANCE;
        } else {
            hide = InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Hide.INSTANCE;
            int i3 = _BOUNDARY + 59;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
        }
        singleLiveEventArtificialStackFrames.setValue(hide);
        return Unit.INSTANCE;
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 13 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Unit unit;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            investmentAccountHomeViewModel.ArtificialStackFrames().setValue(InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Hide.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 21 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
            investmentAccountHomeViewModel.ArtificialStackFrames().setValue(InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Hide.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = CoroutineDebuggingKt + 115;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final Single<Unit> IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        Single<Boolean> singleObserveOn = this.ColorUtils.WakelockPlusApiCodec().observeOn(this.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage(this.ColorUtils, (Boolean) obj);
                int i5 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single map = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InvestmentAccountHomeViewModel.ColorUtils(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = InvestmentAccountHomeViewModel.ColorUtils(function1, obj);
                int i4 = ColorUtils + 25;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 48 / 0;
                }
                return unitColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = _BOUNDARY + 119;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Unit _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 105;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Unit unit = (Unit) function1.invoke(obj);
        int i4 = _BOUNDARY + 63;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Boolean bool) {
        InvestmentAccountHomeState.UI.Disclaimer.Hide hide;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(bool, "");
        SingleLiveEvent<InvestmentAccountHomeState.UI.Disclaimer> singleLiveEventICustomTabsCallback = investmentAccountHomeViewModel.ICustomTabsCallback();
        Object obj = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            int i2 = CoroutineDebuggingKt + 7;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                InvestmentAccountHomeState.UI.Disclaimer.Show show = InvestmentAccountHomeState.UI.Disclaimer.Show.INSTANCE;
                throw null;
            }
            hide = InvestmentAccountHomeState.UI.Disclaimer.Show.INSTANCE;
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = _BOUNDARY + 75;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 != 0) {
                InvestmentAccountHomeState.UI.Disclaimer.Hide hide2 = InvestmentAccountHomeState.UI.Disclaimer.Hide.INSTANCE;
                obj.hashCode();
                throw null;
            }
            hide = InvestmentAccountHomeState.UI.Disclaimer.Hide.INSTANCE;
        }
        singleLiveEventICustomTabsCallback.setValue(hide);
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 1;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            unit = (Unit) function1.invoke(obj);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            unit = (Unit) function1.invoke(obj);
        }
        int i4 = _BOUNDARY + 85;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final Single<Unit> IPostMessageServiceStub() {
        int i = 2 % 2;
        Single<FutureWithdrawalVO> singleObserveOn = this.ColorUtils.ColorUtils().observeOn(this.IsEnabledMessage.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel investmentAccountHomeViewModel = this.FlutterError;
                FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) obj;
                if (i4 != 0) {
                    return InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel, futureWithdrawalVO);
                }
                InvestmentAccountHomeViewModel.IsEnabledMessageCompanion(investmentAccountHomeViewModel, futureWithdrawalVO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeViewModel.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage(function1, obj);
                int i4 = IsEnabledMessage + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = _BOUNDARY + 85;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a A[PHI: r4
      0x003a: PHI (r4v2 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>) = 
      (r4v1 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>)
      (r4v7 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>)
     binds: [B:24:0x0038, B:21:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048 A[PHI: r1 r4
      0x0048: PHI (r1v9 boolean) = (r1v5 boolean), (r1v11 boolean) binds: [B:24:0x0038, B:21:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r4v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>) = 
      (r4v1 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>)
      (r4v7 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget>)
     binds: [B:24:0x0038, B:21:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel r4, br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel._BOUNDARY
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel.CoroutineDebuggingKt = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r4 = r4.ICustomTabsCallback_Parcel()
            java.util.List r1 = r5.getTransactions()
            boolean r1 = r1.isEmpty()
            if (r1 != r2) goto L48
            goto L3a
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r4 = r4.ICustomTabsCallback_Parcel()
            java.util.List r1 = r5.getTransactions()
            boolean r1 = r1.isEmpty()
            if (r1 != r2) goto L48
        L3a:
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Hide r5 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Hide.INSTANCE
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget r5 = (br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.FutureWithdrawalWidget) r5
            int r1 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel.CoroutineDebuggingKt
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel._BOUNDARY = r2
            int r1 = r1 % r0
            goto L52
        L48:
            if (r1 != 0) goto L58
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Show r0 = new br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget$Show
            r0.<init>(r5)
            r5 = r0
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState$UI$FutureWithdrawalWidget r5 = (br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState.UI.FutureWithdrawalWidget) r5
        L52:
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L58:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel.ColorUtils(br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel, br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO):kotlin.Unit");
    }

    private static final InvestmentAccountHomeState.UI.See IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountHomeState.UI.See see = (InvestmentAccountHomeState.UI.See) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 123;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return see;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final InvestmentAccountHomeState.UI.See ColorUtils(Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        if (!(!Intrinsics.areEqual(bool, Boolean.TRUE))) {
            int i2 = _BOUNDARY + 93;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 == 0) {
                return InvestmentAccountHomeState.UI.See.More.INSTANCE;
            }
            InvestmentAccountHomeState.UI.See.More more = InvestmentAccountHomeState.UI.See.More.INSTANCE;
            throw null;
        }
        if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = _BOUNDARY + 61;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountHomeState.UI.See.Less less = InvestmentAccountHomeState.UI.See.Less.INSTANCE;
        int i5 = _BOUNDARY + 75;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return less;
    }

    private final void ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtils.WakelockPlusApi(), this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.See seeFlutterError = InvestmentAccountHomeViewModel.FlutterError((Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return seeFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return InvestmentAccountHomeViewModel.ColorUtilsCompanion(function12, obj);
                }
                InvestmentAccountHomeViewModel.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new InvestmentAccountHomeViewModel$onSeeMoreClicked$2(this.FlutterError), new InvestmentAccountHomeViewModel$onSeeMoreClicked$3((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1619824332, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 1619824350, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion()))), getCompositeDisposable());
        int i2 = _BOUNDARY + 109;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ITrustedWebActivityCallbackStub() {
        Unit unit;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 115;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            unit = Unit.INSTANCE;
            int i3 = 55 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = CoroutineDebuggingKt + 37;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(investmentAccountHomeViewModel.ColorUtils.IsEnabledMessageCompanion(((Boolean) objArr[1]).booleanValue()), new InvestmentAccountHomeViewModel$onToggleEyeClicked$1(investmentAccountHomeViewModel.FlutterError), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage();
                    int i4 = 87 / 0;
                } else {
                    unitIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage();
                }
                int i5 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }), investmentAccountHomeViewModel.getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit ToggleMessage(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 23;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        investmentAccountHomeViewModel.ICustomTabsCallback().setValue(InvestmentAccountHomeState.UI.Disclaimer.Hide.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 57;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        Object[] objArr = {this.ColorUtils.ToggleMessage(), this.IsEnabledMessage};
        DisposableKt.addTo(SubscribersKt.subscribeBy((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), new InvestmentAccountHomeViewModel$closeDisclaimer$1(this.FlutterError), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApi = InvestmentAccountHomeViewModel.WakelockPlusApi(this.FlutterError);
                int i5 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitWakelockPlusApi;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
    }

    private static final InvestmentAccountHomeState.UI.NavigateBy.Deeplink ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplink = (InvestmentAccountHomeState.UI.NavigateBy.Deeplink) function1.invoke(obj);
        int i3 = CoroutineDebuggingKt + 53;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return deeplink;
    }

    private static final InvestmentAccountHomeState.UI.NavigateBy.Deeplink ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplink = new InvestmentAccountHomeState.UI.NavigateBy.Deeplink(str);
        int i2 = CoroutineDebuggingKt + 49;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return deeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        Single singleJust = Single.just(p0);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        Single singleFlutterError = RXExtKt.FlutterError(singleJust, this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda40
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkFlutterError = InvestmentAccountHomeViewModel.FlutterError((String) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return deeplinkFlutterError;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda41
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkWakelockPlusApiCompanionExternalSyntheticLambda0 = InvestmentAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i5 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 4 / 0;
                }
                return deeplinkWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new InvestmentAccountHomeViewModel$navigateBy$2(this.FlutterError), new InvestmentAccountHomeViewModel$navigateBy$3((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion()))), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 65;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _BOUNDARY + 1;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 89;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeViewModel, "");
        ((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).setValue(InvestmentAccountHomeState.HideLoading.INSTANCE);
        int i4 = _BOUNDARY + 125;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 63;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return unit;
    }

    private final void ITrustedWebActivityService() {
        int i = 2 % 2;
        Single singleDefault = this.ColorUtils.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage.ColorUtils()).mergeWith(this.ColorUtils.FlutterError().subscribeOn(this.IsEnabledMessage.ColorUtils())).toSingleDefault(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleDefault, "");
        Single<Unit> singleSubscribeOn = IPostMessageServiceStub().subscribeOn(this.IsEnabledMessage.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        Single singleFlutterError = RXExtKt.FlutterError(SinglesKt.zipWith(singleDefault, singleSubscribeOn), this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1214448151, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils}, -1214448136, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i4 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 62 / 0;
                }
                return unit;
            }
        };
        Single singleDoAfterTerminate = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -373397874, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 373397884, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 59;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -931737790, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, 931737797, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                    int i4 = 41 / 0;
                } else {
                    InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -931737790, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, 931737797, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                }
                int i5 = ColorUtils + 121;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, new InvestmentAccountHomeViewModel$onPullToRefresh$3(this.FlutterError), new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda33
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = new Object[0];
                int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = ViewCounter.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion4 = ViewCounter.IsEnabledMessageCompanion();
                if (i4 != 0) {
                    unit = (Unit) InvestmentAccountHomeViewModel.ColorUtils(iIsEnabledMessageCompanion3, -1271346645, iIsEnabledMessageCompanion4, objArr, 1271346665, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
                    int i5 = 13 / 0;
                } else {
                    unit = (Unit) InvestmentAccountHomeViewModel.ColorUtils(iIsEnabledMessageCompanion3, -1271346645, iIsEnabledMessageCompanion4, objArr, 1271346665, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
                }
                int i6 = ColorUtils + 9;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 73;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InvestmentAccountHomeState.UI.NavigateBy.Deeplink ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 35;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InvestmentAccountHomeState.UI.NavigateBy.Deeplink) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final InvestmentAccountHomeState.UI.NavigateBy.Deeplink IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplink = new InvestmentAccountHomeState.UI.NavigateBy.Deeplink(str);
        int i2 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return deeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(HomeDeeplink p0) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtils.ColorUtilsCompanion(p0), this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda29
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkIsEnabledMessage = InvestmentAccountHomeViewModel.IsEnabledMessage((String) obj);
                int i5 = FlutterError + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return deeplinkIsEnabledMessage;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda30
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplink = (InvestmentAccountHomeState.UI.NavigateBy.Deeplink) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1244545019, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1244545042, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessage + 43;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return deeplink;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new InvestmentAccountHomeViewModel$navigateBy$5(this.FlutterError), new InvestmentAccountHomeViewModel$navigateBy$6((SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion()))), getCompositeDisposable());
        int i2 = _BOUNDARY + 67;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final InvestmentAccountHomeState.UI.ToggleEye ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentAccountHomeState.UI.ToggleEye toggleEye = (InvestmentAccountHomeState.UI.ToggleEye) function1.invoke(obj);
        int i4 = _BOUNDARY + 75;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return toggleEye;
    }

    private static final InvestmentAccountHomeState.UI.ToggleEye ColorUtilsCompanion(Boolean bool) {
        InvestmentAccountHomeState.UI.ToggleEye.Closed closed;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        Object obj = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            int i2 = _BOUNDARY + 103;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 != 0) {
                InvestmentAccountHomeState.UI.ToggleEye.Opened opened = InvestmentAccountHomeState.UI.ToggleEye.Opened.INSTANCE;
                obj.hashCode();
                throw null;
            }
            closed = InvestmentAccountHomeState.UI.ToggleEye.Opened.INSTANCE;
            int i3 = _BOUNDARY + 7;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            closed = InvestmentAccountHomeState.UI.ToggleEye.Closed.INSTANCE;
        }
        int i5 = _BOUNDARY + 17;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return closed;
        }
        throw null;
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 81;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 89;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 35;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 9;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ITrustedWebActivityCallbackStubProxy() {
        int i = 2 % 2;
        Observable<Boolean> observableWakelockPlusApiCompanion = this.ColorUtils.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda36
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.ToggleEye toggleEyeIsEnabledMessageCompanion = InvestmentAccountHomeViewModel.IsEnabledMessageCompanion((Boolean) obj);
                int i5 = ColorUtilsCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 7 / 0;
                }
                return toggleEyeIsEnabledMessageCompanion;
            }
        };
        Observable<R> map = observableWakelockPlusApiCompanion.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda37
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeState.UI.ToggleEye toggleEye = (InvestmentAccountHomeState.UI.ToggleEye) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -880500640, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 880500653, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 58 / 0;
                }
                return toggleEye;
            }
        });
        final InvestmentAccountHomeViewModel$observeEyeToggleChanges$2 investmentAccountHomeViewModel$observeEyeToggleChanges$2 = new InvestmentAccountHomeViewModel$observeEyeToggleChanges$2(_CREATION());
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda38
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.FlutterError(investmentAccountHomeViewModel$observeEyeToggleChanges$2, obj);
                int i5 = IsEnabledMessage + 47;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final InvestmentAccountHomeViewModel$observeEyeToggleChanges$3 investmentAccountHomeViewModel$observeEyeToggleChanges$3 = new InvestmentAccountHomeViewModel$observeEyeToggleChanges$3(this.FlutterError);
        Disposable disposableSubscribe = map.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel$$ExternalSyntheticLambda39
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.ArtificialStackFrames(investmentAccountHomeViewModel$observeEyeToggleChanges$3, obj);
                int i5 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = _BOUNDARY + 33;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 53;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallback_Parcel(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i3 = _BOUNDARY + 15;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return deeplinkICustomTabsCallback_Parcel;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
            return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -27022975, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 27022984, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
        }
        int iIsEnabledMessageCompanion3 = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = ViewCounter.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault();
        int i4 = _BOUNDARY + 3;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventITrustedWebActivityCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 45;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        int i4 = _BOUNDARY + 49;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 73;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr2 = new Object[0];
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = ViewCounter.IsEnabledMessageCompanion();
        if (i3 != 0) {
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) ColorUtils(iIsEnabledMessageCompanion3, 105676821, iIsEnabledMessageCompanion4, objArr2, -105676799, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
        int i4 = CoroutineDebuggingKt + 107;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(investmentAccountHomeViewModel);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy();
        int i4 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataIEngagementSignalsCallbackStubProxy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 65;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 151509639, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -151509637, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        int i3 = _BOUNDARY + 23;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final SingleLiveEvent<InvestmentAccountHomeState> ICustomTabsService_Parcel() {
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.See> ICustomTabsCallbackStubProxy() {
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1619824332, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 1619824350, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public final SingleLiveEvent<InvestmentAccountHomeState.UI.Portfolio> ICustomTabsServiceDefault() {
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1456853087, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, -1456853066, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public final SingleLiveEvent<Unit> CoroutineDebuggingKt() {
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1096263101, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 1096263125, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IActionClickListener
    public final void ColorUtilsCompanion(IHomeAction p0) {
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private static final SingleLiveEvent INotificationSideChannelStubProxy() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 670544476, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -670544473, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    private static final Unit ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1107435002, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1107435006, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private final void ColorUtils(boolean p0) {
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -123756403, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, Boolean.valueOf(p0)}, 123756419, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private static final Unit ITrustedWebActivityServiceDefault() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -27022975, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 27022984, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    private static final Unit WakelockPlusApiCompanioncodec2(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1589599169, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 1589599169, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private final void FlutterError(InvestmentAccountHomeAction.OnDisclaimer p0) {
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 303227341, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0}, -303227322, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private final Single<Unit> IPostMessageService_Parcel() {
        return (Single) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 423077205, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, -423077199, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private static final Unit ToggleMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 151509639, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -151509637, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private final Single<Unit> ITrustedWebActivityCallback() {
        return (Single) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -975137437, ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, 975137449, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    private static final SingleLiveEvent IPostMessageServiceDefault() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 105676821, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -105676799, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 103;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i4 = CoroutineDebuggingKt + 17;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        int i4 = _BOUNDARY + 105;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return unitICustomTabsCallbackStub;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.ToggleEye WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        return (InvestmentAccountHomeState.UI.ToggleEye) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -880500640, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 880500653, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
            return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 670544476, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -670544473, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
        }
        int iIsEnabledMessageCompanion3 = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = ViewCounter.IsEnabledMessageCompanion();
        int i3 = 15 / 0;
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 670544476, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -670544473, iIsEnabledMessageCompanion3, iIsEnabledMessageCompanion4);
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeViewModel, bool);
        int i4 = CoroutineDebuggingKt + 35;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.NavigateBy.Deeplink WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 15;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsService(function1, obj);
            throw null;
        }
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkICustomTabsService = ICustomTabsService(function1, obj);
        int i3 = _BOUNDARY + 121;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return deeplinkICustomTabsService;
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1271346645, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 1271346665, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.See FlutterError(Boolean bool) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 11;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(bool);
        }
        ColorUtils(bool);
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(investmentAccountHomeViewModel);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 29;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(investmentAccountHomeViewModel, futureWithdrawalVO);
        }
        ColorUtils(investmentAccountHomeViewModel, futureWithdrawalVO);
        throw null;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.NavigateBy.Deeplink FlutterError(String str) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkColorUtilsCompanion = ColorUtilsCompanion(str);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = _BOUNDARY + 19;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return deeplinkColorUtilsCompanion;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 63;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 117;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 103;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1107435002, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1107435006, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        int i4 = _BOUNDARY + 63;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 39;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i4 = CoroutineDebuggingKt + 11;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitICustomTabsCallbackDefault;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Unit unit, Unit unit2, Unit unit3, Unit unit4, Unit unit5, Unit unit6) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(unit, unit2, unit3, unit4, unit5, unit6);
        int i4 = _BOUNDARY + 19;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1214448151, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, -1214448136, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 39;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = read();
        int i4 = CoroutineDebuggingKt + 73;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback(function1, obj);
        int i4 = _BOUNDARY + 45;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1321476591, ViewCounter.IsEnabledMessageCompanion(), new Object[0], -1321476580, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, List list) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(investmentAccountHomeViewModel, list);
        int i4 = CoroutineDebuggingKt + 113;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.ToggleEye IsEnabledMessageCompanion(Boolean bool) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeState.UI.ToggleEye toggleEyeColorUtilsCompanion = ColorUtilsCompanion(bool);
        int i4 = _BOUNDARY + 77;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return toggleEyeColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 77;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventIEngagementSignalsCallbackStub = IEngagementSignalsCallbackStub();
        int i4 = CoroutineDebuggingKt + 103;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventIEngagementSignalsCallbackStub;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 75;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel();
        int i4 = _BOUNDARY + 57;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventIEngagementSignalsCallback_Parcel;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 121;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 57;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ITrustedWebActivityServiceStubProxy();
        }
        ITrustedWebActivityServiceStubProxy();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 35;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(investmentAccountHomeViewModel);
        int i4 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.NavigateBy.Deeplink IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 109;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(str);
            throw null;
        }
        InvestmentAccountHomeState.UI.NavigateBy.Deeplink deeplinkIsEnabledMessageCompanion = IsEnabledMessageCompanion(str);
        int i3 = CoroutineDebuggingKt + 63;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return deeplinkIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(investmentAccountHomeViewModel, bool);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(investmentAccountHomeViewModel, bool);
        int i3 = _BOUNDARY + 75;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        CoroutineDebuggingKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IPostMessageService();
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventIPostMessageService = IPostMessageService();
        int i3 = CoroutineDebuggingKt + 105;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEventIPostMessageService;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessage() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (SingleLiveEvent) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -575734574, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 575734582, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 73;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventINotificationSideChannelDefault = INotificationSideChannelDefault();
        int i4 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return singleLiveEventINotificationSideChannelDefault;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.NavigateBy.Deeplink ToggleMessageCompanion(Function1 function1, Object obj) {
        return (InvestmentAccountHomeState.UI.NavigateBy.Deeplink) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1244545019, ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1244545042, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventITrustedWebActivityService_Parcel = ITrustedWebActivityService_Parcel();
        int i4 = _BOUNDARY + 23;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventITrustedWebActivityService_Parcel;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 111;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ITrustedWebActivityCallbackStub();
        }
        ITrustedWebActivityCallbackStub();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, AccountBalanceResult accountBalanceResult) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 43;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(investmentAccountHomeViewModel, accountBalanceResult);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        int i5 = _BOUNDARY + 35;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 15;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(function1, obj);
        int i4 = _BOUNDARY + 117;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return unit_BOUNDARY;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
        return (MutableLiveData) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -2022078223, ViewCounter.IsEnabledMessageCompanion(), new Object[0], 2022078228, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackStubProxy(function1, obj);
            throw null;
        }
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        int i3 = _BOUNDARY + 13;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return unitICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(investmentAccountHomeViewModel, th);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeViewModel, th);
        int i3 = _BOUNDARY + 51;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -957172480, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModel}, 957172481, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy();
        int i4 = _BOUNDARY + 89;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventICustomTabsServiceStubProxy;
        }
        throw null;
    }

    public static /* synthetic */ InvestmentAccountHomeState.UI.See ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IEngagementSignalsCallback(function1, obj);
        }
        IEngagementSignalsCallback(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel, InvestmentAccountPortfolio investmentAccountPortfolio) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(investmentAccountHomeViewModel, investmentAccountPortfolio);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(investmentAccountHomeViewModel, investmentAccountPortfolio);
        int i3 = _BOUNDARY + 13;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 23;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(Function6 function6, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function6, obj, obj2, obj3, obj4, obj5, obj6);
        int i4 = CoroutineDebuggingKt + 81;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InvestmentAccountHomeViewModel investmentAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(investmentAccountHomeViewModel);
        int i4 = CoroutineDebuggingKt + 111;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }
}
