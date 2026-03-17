package br.com.xpinc.finance.digitalaccount.home.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor;
import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountHomeDeepLink;
import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState;
import br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus;
import br.com.xpinc.finance.digitalaccount.home.domain.model.FutureEntriesBalance;
import br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics;
import br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import br.com.xpinc.finance.financecomponents.allowlist.pix.IPixFeatureFlag;
import br.com.xpinc.finance.navigations.model.deposit.ToDepositHubNavDirection;
import br.com.xpinc.finance.navigations.model.portability.PortabilityListNavigation;
import br.com.xpinc.finance.navigations.model.settings.ToDigitalAccountSettingsNavDirection;
import br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.patterns.AssistanceAction;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardAction;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardExpandableAction;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.portability.PortabilitySectionAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.financecomponenents.recycler.home.transactions.LastTransactionsStateObservableWrapper;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0099\u00012\u00020\u00012\u00020\u0002:\u0002\u0099\u0001BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020 H\u0002¢\u0006\u0004\b\u001e\u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020%H\u0002¢\u0006\u0004\b#\u0010&J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020'H\u0002¢\u0006\u0004\b\u001b\u0010(J\u000f\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010\u0015J\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u0015J'\u0010-\u001a\u001a\u0012\b\u0012\u0006*\u00020,0,*\f\u0012\b\u0012\u0006*\u00020,0,0+0+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J'\u00103\u001a\u001a\u0012\b\u0012\u0006*\u00020202*\f\u0012\b\u0012\u0006*\u000202020+0+H\u0002¢\u0006\u0004\b3\u0010.J'\u00104\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00130\u0013*\f\u0012\b\u0012\u0006*\u00020\u00130\u00130+0+H\u0002¢\u0006\u0004\b4\u0010.J'\u00106\u001a\u001a\u0012\b\u0012\u0006*\u00020505*\f\u0012\b\u0012\u0006*\u000205050+0+H\u0002¢\u0006\u0004\b6\u0010.J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u000205H\u0002¢\u0006\u0004\b\u001e\u00107J\u000f\u00108\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u0010\u0015J\u000f\u00109\u001a\u00020\u0013H\u0002¢\u0006\u0004\b9\u0010\u0015J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0002¢\u0006\u0004\b=\u0010\u0015J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020>H\u0002¢\u0006\u0004\b;\u0010?J\u000f\u0010@\u001a\u00020\u0013H\u0002¢\u0006\u0004\b@\u0010\u0015J\u000f\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010\u0015J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020BH\u0002¢\u0006\u0004\b;\u0010CJ\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020DH\u0002¢\u0006\u0004\b\u0018\u0010EJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020'H\u0002¢\u0006\u0004\b\u001e\u0010(J\u000f\u0010F\u001a\u00020\u0013H\u0002¢\u0006\u0004\bF\u0010\u0015J\u000f\u0010G\u001a\u00020\u0013H\u0002¢\u0006\u0004\bG\u0010\u0015J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020BH\u0002¢\u0006\u0004\b\u001e\u0010CJ\u000f\u0010H\u001a\u00020\u0013H\u0002¢\u0006\u0004\bH\u0010\u0015J\r\u0010I\u001a\u00020\u0013¢\u0006\u0004\bI\u0010\u0015J\r\u0010J\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010\u0015J\r\u0010K\u001a\u00020\u0013¢\u0006\u0004\bK\u0010\u0015J\r\u0010L\u001a\u00020\u0013¢\u0006\u0004\bL\u0010\u0015J\r\u0010M\u001a\u00020\u0013¢\u0006\u0004\bM\u0010\u0015J\r\u0010N\u001a\u00020\u0013¢\u0006\u0004\bN\u0010\u0015R\u0014\u0010#\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010;\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010WR\u0014\u0010Y\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010XR\u0014\u0010\\\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R!\u0010c\u001a\b\u0012\u0004\u0012\u00020^0]8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR!\u0010g\u001a\b\u0012\u0004\u0012\u00020d0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010bR!\u0010j\u001a\b\u0012\u0004\u0012\u00020h0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bg\u0010`\u001a\u0004\bi\u0010bR!\u0010m\u001a\b\u0012\u0004\u0012\u00020k0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b#\u0010`\u001a\u0004\bl\u0010bR!\u0010o\u001a\b\u0012\u0004\u0012\u00020k0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bY\u0010`\u001a\u0004\bn\u0010bR!\u0010Q\u001a\b\u0012\u0004\u0012\u00020k0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010`\u001a\u0004\bp\u0010bR!\u0010s\u001a\b\u0012\u0004\u0012\u00020q0]8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010`\u001a\u0004\br\u0010bR!\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00130t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bc\u0010`\u001a\u0004\bu\u0010vR!\u0010y\u001a\b\u0012\u0004\u0012\u00020x0t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010`\u001a\u0004\bU\u0010vR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00130t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bz\u0010`\u001a\u0004\b{\u0010vR!\u0010~\u001a\b\u0012\u0004\u0012\u00020|0t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\br\u0010`\u001a\u0004\b}\u0010vR\"\u0010z\u001a\b\u0012\u0004\u0012\u00020\u007f0t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\by\u0010`\u001a\u0005\b\u0080\u0001\u0010vR#\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bj\u0010`\u001a\u0004\be\u0010vR\"\u0010K\u001a\b\u0012\u0004\u0012\u00020B0t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\bl\u0010`\u001a\u0005\b\u0083\u0001\u0010vR#\u0010_\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\bm\u0010`\u001a\u0005\b\u0084\u0001\u0010vR\"\u0010S\u001a\b\u0012\u0004\u0012\u00020B0t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\bp\u0010`\u001a\u0005\b\u0085\u0001\u0010vR$\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020B0t8GX\u0087\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010`\u001a\u0005\b\u0087\u0001\u0010vR#\u0010O\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\b~\u0010`\u001a\u0005\b\u008a\u0001\u0010vR#\u0010U\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010t8GX\u0087\u0084\u0002¢\u0006\r\n\u0004\b\u001b\u0010`\u001a\u0005\b\u0086\u0001\u0010vR#\u0010p\u001a\b\u0012\u0004\u0012\u00020B0t8GX\u0087\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010`\u001a\u0005\b\u008c\u0001\u0010vR\u001a\u0010\u0086\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u008e\u0001R\u0016\u0010r\u001a\u00020B8CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010l\u001a\u00030\u0091\u00018GX\u0087\u0084\u0002¢\u0006\u000e\n\u0004\bw\u0010`\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010e\u001a\u000f\u0012\n\u0012\b*\u00030\u0095\u00010\u0095\u00010\u0094\u00018CX\u0083\u0084\u0002¢\u0006\u000e\n\u0004\bo\u0010`\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u0092\u0001\u001a\u00020B8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bs\u0010\u0098\u0001"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "p3", "Lbr/com/xpinc/finance/financecomponents/allowlist/pix/IPixFeatureFlag;", "p4", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "p5", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "p6", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;Lbr/com/xpinc/finance/financecomponents/allowlist/pix/IPixFeatureFlag;Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;)V", "", "onStart", "()V", "INotificationSideChannel_Parcel", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/PortabilitySectionAction;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;)V", "Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;)V", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "(Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V", "MediaBrowserCompatMediaBrowserImplApi215", "MediaBrowserCompatConnectionCallbackConnectionCallbackInternal", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "AudioAttributesImplBaseParcelizer", "()Lio/reactivex/Flowable;", "Lio/reactivex/disposables/Disposable;", "MediaBrowserCompatMediaBrowserImplApi217", "()Lio/reactivex/disposables/Disposable;", "Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "MediaBrowserCompatMediaBrowserImplApi23", "MediaBrowserCompatCustomActionResultReceiver", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "MediaBrowserCompatItemReceiver", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;)V", "MediaBrowserCompatMediaBrowserImplBase", "MediaBrowserCompatMediaBrowserImplBase1", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)V", "MediaBrowserCompatMediaBrowserServiceCallbackImpl", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)V", "AudioAttributesImplApi21Parcelizer", "MediaBrowserCompatMediaBrowserImplApi211", "", "(Z)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PixClicked;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PixClicked;)V", "MediaBrowserCompatMediaBrowserImplApi21", "MediaBrowserCompatMediaBrowserImplApi214", "MediaBrowserCompatConnectionCallbackConnectionCallbackApi21", "INotificationSideChannelDefault", "ITrustedWebActivityServiceStub", "ICustomTabsCallback_Parcel", "ITrustedWebActivityService_Parcel", "ITrustedWebActivityServiceStubProxy", "read", "ICustomTabsService", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ArtificialStackFrames", "Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "ICustomTabsCallbackStub", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "IEngagementSignalsCallbackDefault", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "Lbr/com/xpinc/finance/financecomponents/allowlist/pix/IPixFeatureFlag;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "Messages_gKt", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;", "ICustomTabsCallbackStubProxy", "Lkotlin/Lazy;", "ITrustedWebActivityCallback", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;", "IPostMessageServiceDefault", "INotificationSideChannel", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "IPostMessageService", "ToggleMessage", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "ICustomTabsService_Parcel", "WakelockPlusApiCompanioncodec2", "IEngagementSignalsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsServiceStubProxy", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "ICustomTabsServiceStub", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "IEngagementSignalsCallback_Parcel", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "CoroutineDebuggingKt", "_BOUNDARY", "IPostMessageService_Parcel", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;", "ITrustedWebActivityCallback_Parcel", "ICustomTabsCallback", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "IPostMessageServiceStub", "", "_CREATION", "ITrustedWebActivityCallbackStubProxy", "IPostMessageServiceStubProxy", "ITrustedWebActivityServiceDefault", "IEngagementSignalsCallback", "ITrustedWebActivityService", "ICustomTabsServiceDefault", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "ITrustedWebActivityCallbackDefault", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "ITrustedWebActivityCallbackStub", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "MediaBrowserCompatCallbackHandler", "()Z", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "IEngagementSignalsCallbackStubProxy", "()Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "MediaBrowserCompatApi21Impl", "()Lio/reactivex/subjects/BehaviorSubject;", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeViewModel extends BaseViewModel implements IActionClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IEngagementSignalsCallbackStub = 0;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IEngagementSignalsCallback_Parcel = 1;
    private static int IPostMessageService;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final IDigitalAccountHomeInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy CoroutineDebuggingKt;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Lazy _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Lazy ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final IOverdraftFeatureToggle WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final IPixFeatureFlag FlutterError;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final IDigitalAccountHomeUIModel ColorUtilsCompanion;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountHomeAnalytics Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy _CREATION;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Lazy IPostMessageServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private ElegibilityStatus IEngagementSignalsCallback;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = (~(i7 | i4)) | i2;
        int i9 = (~(i7 | (~i4))) | (~((~i2) | i7)) | (~(i2 | i | i4));
        int i10 = ~(i4 | i2);
        int i11 = i2 + i + i6 + ((-813770285) * i3) + (135932771 * i5);
        int i12 = i11 * i11;
        int i13 = (526900465 * i2) + 74317824 + ((-1745228167) * i) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i6) + (1331953664 * i3) + ((-366739456) * i5) + ((-1308753920) * i12);
        int i14 = (i2 * 1149714451) + 247108311 + (i * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i6 * 1149713731) + (i3 * 1918847289) + (i5 * (-2006650391)) + (i12 * 460980224);
        switch (i13 + (i14 * i14 * (-1418592256))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                int i15 = 2 % 2;
                SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
                int i16 = IPostMessageService + 87;
                IEngagementSignalsCallback_Parcel = i16 % 128;
                int i17 = i16 % 2;
                return singleLiveEvent;
            case 3:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i18 = 2 % 2;
                int i19 = IPostMessageService + 113;
                IEngagementSignalsCallback_Parcel = i19 % 128;
                int i20 = i19 % 2;
                FlutterError(2129543914, -2129543880, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
                int i21 = IPostMessageService + 89;
                IEngagementSignalsCallback_Parcel = i21 % 128;
                int i22 = i21 % 2;
                return null;
            case 4:
                DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i23 = 2 % 2;
                Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
                Intrinsics.checkNotNullParameter(th, "");
                digitalAccountHomeViewModel.ColorUtils.FlutterError(th);
                digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowError(DigitalAccountHomeAction.BuildUI.INSTANCE));
                Unit unit = Unit.INSTANCE;
                int i24 = IPostMessageService + 31;
                IEngagementSignalsCallback_Parcel = i24 % 128;
                int i25 = i24 % 2;
                return unit;
            case 5:
                return FlutterError(objArr);
            case 6:
                return IsEnabledMessageCompanion(objArr);
            case 7:
                return ColorUtils(objArr);
            case 8:
                DigitalAccountHomeViewModel digitalAccountHomeViewModel2 = (DigitalAccountHomeViewModel) objArr[0];
                int i26 = 2 % 2;
                digitalAccountHomeViewModel2.ITrustedWebActivityCallback_Parcel().setValue(new DigitalAccountHomeState.ShowToast(digitalAccountHomeViewModel2.ColorUtilsCompanion.ColorUtilsCompanion((OnBankCardAction) objArr[1]), null, 2, null));
                int i27 = IEngagementSignalsCallback_Parcel + 63;
                IPostMessageService = i27 % 128;
                int i28 = i27 % 2;
                return null;
            case 9:
                return IsEnabledMessage(objArr);
            case 10:
                return WakelockPlusApiCompanion(objArr);
            case 11:
                return WakelockPlusApi(objArr);
            case 12:
                return ToggleMessageCompanion(objArr);
            case 13:
                return ToggleMessage(objArr);
            case 14:
                return Messages_gKt(objArr);
            case 15:
                return ArtificialStackFrames(objArr);
            case 16:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 17:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 18:
                DigitalAccountHomeViewModel digitalAccountHomeViewModel3 = (DigitalAccountHomeViewModel) objArr[0];
                ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) objArr[1];
                int i29 = 2 % 2;
                Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel3, "");
                SingleLiveEvent<DigitalAccountHomeState.ClipboardBanner> singleLiveEventIEngagementSignalsCallbackDefault = digitalAccountHomeViewModel3.IEngagementSignalsCallbackDefault();
                Intrinsics.checkNotNull(showClipboardBannerVO);
                singleLiveEventIEngagementSignalsCallbackDefault.setValue(new DigitalAccountHomeState.ClipboardBanner.Show(showClipboardBannerVO));
                Unit unit2 = Unit.INSTANCE;
                int i30 = IPostMessageService + 99;
                IEngagementSignalsCallback_Parcel = i30 % 128;
                int i31 = i30 % 2;
                return unit2;
            case 19:
                return WakelockPlusApiCodec(objArr);
            case 20:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 21:
                return ICustomTabsCallbackDefault(objArr);
            case 22:
                return _BOUNDARY(objArr);
            case 23:
                return CoroutineDebuggingKt(objArr);
            case 24:
                return ICustomTabsCallback(objArr);
            case 25:
                return _CREATION(objArr);
            case 26:
                return ICustomTabsCallback_Parcel(objArr);
            case 27:
                return ICustomTabsServiceDefault(objArr);
            case 28:
                return ICustomTabsCallbackStubProxy(objArr);
            case 29:
                return ICustomTabsCallbackStub(objArr);
            case 30:
                return ICustomTabsService(objArr);
            case 31:
                return ICustomTabsService_Parcel(objArr);
            case 32:
                return ICustomTabsServiceStubProxy(objArr);
            case 33:
                DigitalAccountHomeViewModel digitalAccountHomeViewModel4 = (DigitalAccountHomeViewModel) objArr[0];
                String str = (String) objArr[1];
                int i32 = 2 % 2;
                int i33 = IEngagementSignalsCallback_Parcel + 123;
                IPostMessageService = i33 % 128;
                int i34 = i33 % 2;
                Unit unitFlutterError = FlutterError(digitalAccountHomeViewModel4, str);
                int i35 = IPostMessageService + 45;
                IEngagementSignalsCallback_Parcel = i35 % 128;
                int i36 = i35 % 2;
                return unitFlutterError;
            case 34:
                return ICustomTabsServiceStub(objArr);
            case 35:
                return IEngagementSignalsCallback(objArr);
            case 36:
                return IEngagementSignalsCallbackDefault(objArr);
            case 37:
                return IPostMessageServiceDefault(objArr);
            case 38:
                return IEngagementSignalsCallback_Parcel(objArr);
            case 39:
                return IEngagementSignalsCallbackStub(objArr);
            case 40:
                return IEngagementSignalsCallbackStubProxy(objArr);
            case 41:
                int i37 = 2 % 2;
                MutableLiveData mutableLiveData = new MutableLiveData();
                int i38 = IPostMessageService + 45;
                IEngagementSignalsCallback_Parcel = i38 % 128;
                int i39 = i38 % 2;
                return mutableLiveData;
            default:
                DigitalAccountHomeViewModel digitalAccountHomeViewModel5 = (DigitalAccountHomeViewModel) objArr[0];
                int i40 = 2 % 2;
                int i41 = IPostMessageService + 19;
                IEngagementSignalsCallback_Parcel = i41 % 128;
                int i42 = i41 % 2;
                super.onStart();
                digitalAccountHomeViewModel5.Messages_gKt.WakelockPlusApi();
                int i43 = IPostMessageService + 123;
                IEngagementSignalsCallback_Parcel = i43 % 128;
                int i44 = i43 % 2;
                return null;
        }
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 5;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeViewModel.FlutterError(digitalAccountState);
        int i4 = IEngagementSignalsCallback_Parcel + 75;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    @Inject
    public DigitalAccountHomeViewModel(IReporter iReporter, IDigitalAccountHomeInteractor iDigitalAccountHomeInteractor, SchedulerFacade schedulerFacade, IDigitalAccountHomeUIModel iDigitalAccountHomeUIModel, IPixFeatureFlag iPixFeatureFlag, IDigitalAccountHomeAnalytics iDigitalAccountHomeAnalytics, IOverdraftFeatureToggle iOverdraftFeatureToggle) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeUIModel, "");
        Intrinsics.checkNotNullParameter(iPixFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeAnalytics, "");
        Intrinsics.checkNotNullParameter(iOverdraftFeatureToggle, "");
        this.ColorUtils = iReporter;
        this.IsEnabledMessage = iDigitalAccountHomeInteractor;
        this.IsEnabledMessageCompanion = schedulerFacade;
        this.ColorUtilsCompanion = iDigitalAccountHomeUIModel;
        this.FlutterError = iPixFeatureFlag;
        this.Messages_gKt = iDigitalAccountHomeAnalytics;
        this.WakelockPlusApi = iOverdraftFeatureToggle;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataICustomTabsCallbackStubProxy = DigitalAccountHomeViewModel.ICustomTabsCallbackStubProxy();
                int i4 = FlutterError + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataICustomTabsCallbackStubProxy;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataICustomTabsCallback = DigitalAccountHomeViewModel.ICustomTabsCallback();
                int i4 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataICustomTabsCallback;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataICustomTabsService = DigitalAccountHomeViewModel.ICustomTabsService();
                int i4 = ColorUtilsCompanion + 73;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataICustomTabsService;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountHomeViewModel.ToggleMessageCompanion();
                }
                DigitalAccountHomeViewModel.ToggleMessageCompanion();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 27;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountHomeViewModel.WakelockPlusApiCodec();
                }
                int i3 = 2 / 0;
                return DigitalAccountHomeViewModel.WakelockPlusApiCodec();
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 41;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountHomeViewModel._BOUNDARY();
                }
                DigitalAccountHomeViewModel._BOUNDARY();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                MutableLiveData mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda0 = DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
                int i3 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda25
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 63;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtils = DigitalAccountHomeViewModel.ColorUtils();
                int i4 = FlutterError + 49;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventColorUtils;
            }
        });
        this.CoroutineDebuggingKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda26
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanioncodec2 = DigitalAccountHomeViewModel.WakelockPlusApiCompanioncodec2();
                int i4 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventWakelockPlusApiCompanioncodec2;
            }
        });
        this.ICustomTabsCallbackDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEvent_CREATION = DigitalAccountHomeViewModel._CREATION();
                int i4 = ColorUtilsCompanion + 29;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEvent_CREATION;
                }
                throw null;
            }
        });
        this.ICustomTabsCallback = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanion = DigitalAccountHomeViewModel.WakelockPlusApiCompanion();
                int i4 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventWakelockPlusApiCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this._BOUNDARY = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 85;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    DigitalAccountHomeViewModel.ToggleMessage();
                    throw null;
                }
                SingleLiveEvent singleLiveEventToggleMessage = DigitalAccountHomeViewModel.ToggleMessage();
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 10 / 0;
                }
                return singleLiveEventToggleMessage;
            }
        });
        this._CREATION = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return DigitalAccountHomeViewModel.IsEnabledMessageCompanion();
                }
                DigitalAccountHomeViewModel.IsEnabledMessageCompanion();
                throw null;
            }
        });
        this.ICustomTabsCallback_Parcel = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventMessages_gKt = DigitalAccountHomeViewModel.Messages_gKt();
                int i4 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventMessages_gKt;
            }
        });
        this.ICustomTabsCallbackStubProxy = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SingleLiveEvent singleLiveEventWakelockPlusApi;
                int i = 2 % 2;
                int i2 = FlutterError + 19;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    singleLiveEventWakelockPlusApi = DigitalAccountHomeViewModel.WakelockPlusApi();
                    int i3 = 32 / 0;
                } else {
                    singleLiveEventWakelockPlusApi = DigitalAccountHomeViewModel.WakelockPlusApi();
                }
                int i4 = FlutterError + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventWakelockPlusApi;
            }
        });
        this.ICustomTabsCallbackStub = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 43;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
                int i4 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 41 / 0;
                }
                return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        });
        this.ICustomTabsServiceDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventICustomTabsServiceDefault = DigitalAccountHomeViewModel.ICustomTabsServiceDefault();
                if (i3 != 0) {
                    int i4 = 91 / 0;
                }
                return singleLiveEventICustomTabsServiceDefault;
            }
        });
        this.ICustomTabsService = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventArtificialStackFrames = DigitalAccountHomeViewModel.ArtificialStackFrames();
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventArtificialStackFrames;
            }
        });
        this.IEngagementSignalsCallbackDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 111;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessage + 87;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ICustomTabsServiceStubProxy = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion();
                if (i3 != 0) {
                    int i4 = 99 / 0;
                }
                return singleLiveEventColorUtilsCompanion;
            }
        });
        this.IEngagementSignalsCallback = ElegibilityStatus.UNKNOWN;
        this.ICustomTabsService_Parcel = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 47;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapperWakelockPlusApiCompanion = DigitalAccountHomeViewModel.WakelockPlusApiCompanion(this.ColorUtils);
                int i4 = FlutterError + 49;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return lastTransactionsStateObservableWrapperWakelockPlusApiCompanion;
            }
        });
        this.IPostMessageServiceDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda18
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BehaviorSubject behaviorSubjectFlutterError;
                int i = 2 % 2;
                int i2 = FlutterError + 123;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    behaviorSubjectFlutterError = DigitalAccountHomeViewModel.FlutterError();
                    int i3 = 14 / 0;
                } else {
                    behaviorSubjectFlutterError = DigitalAccountHomeViewModel.FlutterError();
                }
                int i4 = IsEnabledMessageCompanion + 109;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return behaviorSubjectFlutterError;
            }
        });
        MediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
        FlutterError(748673793, -748673769, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IEngagementSignalsCallback_Parcel + 15;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<DigitalAccountHomeState.ShowSections> ITrustedWebActivityCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 29;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<DigitalAccountHomeState.ShowSections> mutableLiveData = (MutableLiveData) this.ToggleMessageCompanion.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 111;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IEngagementSignalsCallback_Parcel + 37;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<DigitalAccountHomeState.ViewState> INotificationSideChannel() {
        MutableLiveData<DigitalAccountHomeState.ViewState> mutableLiveData;
        int i = 2 % 2;
        int i2 = IPostMessageService + 93;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
            int i3 = 12 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
        }
        int i4 = IEngagementSignalsCallback_Parcel + 87;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData AudioAttributesCompatParcelizer() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IPostMessageService + 119;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<DigitalAccountHomeState.ToggleEye> IPostMessageService() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 59;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<DigitalAccountHomeState.ToggleEye> mutableLiveData = (MutableLiveData) this.ToggleMessage.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 119;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData AudioAttributesImplApi26Parcelizer() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IEngagementSignalsCallback_Parcel + 51;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<DigitalAccountHomeState.ShowBalance> ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.WakelockPlusApiCompanioncodec2.getValue();
        }
        throw null;
    }

    private static final MutableLiveData MediaBrowserCompatConnectionCallback() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IPostMessageService + 5;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<DigitalAccountHomeState.ShowBalance> IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 105;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<DigitalAccountHomeState.ShowBalance> mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = IPostMessageService + 29;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData RemoteActionCompatParcelizer() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IEngagementSignalsCallback_Parcel + 31;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 125;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData mutableLiveData = (MutableLiveData) digitalAccountHomeViewModel.ArtificialStackFrames.getValue();
        int i3 = IEngagementSignalsCallback_Parcel + 1;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<DigitalAccountHomeState.Disclaimer> ICustomTabsServiceStub() {
        MutableLiveData<DigitalAccountHomeState.Disclaimer> mutableLiveData;
        int i = 2 % 2;
        int i2 = IPostMessageService + 105;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
            int i3 = 85 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        }
        int i4 = IPostMessageService + 51;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageService + 109;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<Unit> IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 51;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        int i4 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent INotificationSideChannelStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 119;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<DigitalAccountHomeState.ClipboardBanner> IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 75;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<DigitalAccountHomeState.ClipboardBanner> singleLiveEvent = (SingleLiveEvent) this.CoroutineDebuggingKt.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 67;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsServiceStubProxy(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 47;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) digitalAccountHomeViewModel.ICustomTabsCallbackDefault.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 89;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplApi216() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 61;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<DigitalAccountHomeState.ShowToast> ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<DigitalAccountHomeState.ShowToast> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallback.getValue();
        int i4 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImpl() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 95;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<DigitalAccountHomeState.NavigateBy> IPostMessageServiceStub() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 83;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEvent = (SingleLiveEvent) this._BOUNDARY.getValue();
        int i4 = IPostMessageService + 23;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> IPostMessageServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 123;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<String> singleLiveEvent = (SingleLiveEvent) this._CREATION.getValue();
        int i4 = IPostMessageService + 15;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplBase4() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 103;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ITrustedWebActivityCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 35;
        IPostMessageService = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallback_Parcel.getValue();
        int i3 = IEngagementSignalsCallback_Parcel + 31;
        IPostMessageService = i3 % 128;
        if (i3 % 2 == 0) {
            return singleLiveEvent;
        }
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent MediaBrowserCompatCustomActionCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 51;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 7;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ICustomTabsCallbackStubProxy.getValue();
        }
        int i3 = 27 / 0;
        return (SingleLiveEvent) this.ICustomTabsCallbackStubProxy.getValue();
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplBase6() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IEngagementSignalsCallback_Parcel + 69;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Boolean> ITrustedWebActivityServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 121;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ICustomTabsCallbackStub.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplBase2() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageService + 111;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ITrustedWebActivityService() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsServiceDefault.getValue();
        int i3 = IPostMessageService + 111;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<SomaShortcutSMVO.Normal> ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 119;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<SomaShortcutSMVO.Normal> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsService.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 121;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 15;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) digitalAccountHomeViewModel.IEngagementSignalsCallbackDefault.getValue();
        int i3 = IEngagementSignalsCallback_Parcel + 87;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent INotificationSideChannelStub() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageService + 71;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplBase3() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageService + 19;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ITrustedWebActivityCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 17;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsServiceStubProxy.getValue();
        int i4 = IPostMessageService + 65;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return singleLiveEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IEngagementSignalsCallbackStub(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel r5 = (br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r2 = r2 + 43
            int r3 = r2 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r3
            int r2 = r2 % r1
            r3 = 1
            if (r2 == 0) goto L20
            br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle r2 = r5.WakelockPlusApi
            boolean r2 = r2.IsEnabledMessage()
            r4 = 42
            int r4 = r4 / r0
            if (r2 == 0) goto L45
            goto L2a
        L20:
            br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle r2 = r5.WakelockPlusApi
            boolean r2 = r2.IsEnabledMessage()
            r2 = r2 ^ r3
            if (r2 == 0) goto L2a
            goto L45
        L2a:
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r2 = br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus.ACTIVE
            int r2 = r2.ordinal()
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r5 = r5.IEngagementSignalsCallback
            int r5 = r5.ordinal()
            if (r2 != r5) goto L45
            int r5 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService
            int r5 = r5 + 69
            int r2 = r5 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel = r2
            int r5 = r5 % r1
            if (r5 != 0) goto L44
            goto L45
        L44:
            r0 = r3
        L45:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallbackStub(java.lang.Object[]):java.lang.Object");
    }

    public final LastTransactionsStateObservableWrapper IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 49;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper = (LastTransactionsStateObservableWrapper) this.ICustomTabsService_Parcel.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 95;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return lastTransactionsStateObservableWrapper;
    }

    private static final LastTransactionsStateObservableWrapper WakelockPlusApiCompanionExternalSyntheticLambda1(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Observable<LastTransactionsState> observableHide = digitalAccountHomeViewModel.MediaBrowserCompatApi21Impl().hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "");
        LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper = new LastTransactionsStateObservableWrapper(observableHide, digitalAccountHomeViewModel.getCompositeDisposable());
        int i2 = IEngagementSignalsCallback_Parcel + 47;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return lastTransactionsStateObservableWrapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final BehaviorSubject<LastTransactionsState> MediaBrowserCompatApi21Impl() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 97;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<LastTransactionsState> behaviorSubject = (BehaviorSubject) this.IPostMessageServiceDefault.getValue();
        int i4 = IEngagementSignalsCallback_Parcel + 3;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return behaviorSubject;
    }

    private static final BehaviorSubject MediaBrowserCompatItemCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 91;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return BehaviorSubject.FlutterError();
        }
        BehaviorSubject.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void INotificationSideChannel_Parcel() {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel = r2
            int r1 = r1 % r0
            java.lang.String r2 = "DigitalAccountHomeFragment"
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L3f
            br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics r1 = r12.Messages_gKt
            r1.IsEnabledMessageCompanion(r2)
            java.lang.Object[] r11 = new java.lang.Object[r3]
            r11[r4] = r12
            int r8 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r10 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r6 = -191797999(0xfffffffff4916511, float:-9.21549E31)
            r5 = 191798008(0xb6e9af8, float:4.5953718E-32)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            r12.MediaBrowserCompatMediaBrowserImplBase1()
            boolean r1 = r12.IEngagementSignalsCallbackStubProxy
            r2 = 58
            int r2 = r2 / r4
            if (r1 == 0) goto L7a
            goto L68
        L3f:
            br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics r1 = r12.Messages_gKt
            r1.IsEnabledMessageCompanion(r2)
            java.lang.Object[] r11 = new java.lang.Object[r3]
            r11[r4] = r12
            int r8 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r10 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r6 = -191797999(0xfffffffff4916511, float:-9.21549E31)
            r5 = 191798008(0xb6e9af8, float:4.5953718E-32)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            r12.MediaBrowserCompatMediaBrowserImplBase1()
            boolean r1 = r12.IEngagementSignalsCallbackStubProxy
            if (r1 == 0) goto L7a
        L68:
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L77
            r12.FlutterError(r4)
            goto L7a
        L77:
            r12.FlutterError(r3)
        L7a:
            r12.MediaBrowserCompatMediaBrowserImplApi217()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.INotificationSideChannel_Parcel():void");
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IActionClickListener
    public final void ColorUtilsCompanion(IHomeAction p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 43;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof DigitalAccountHomeAction.OnPullToRefresh;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof DigitalAccountHomeAction.OnPullToRefresh) {
            MediaBrowserCompatMediaBrowserServiceCallbackImpl();
            FlutterError(false);
            MediaBrowserCompatMediaBrowserImplApi217();
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.BuildUI) {
            int i3 = IPostMessageService + 95;
            IEngagementSignalsCallback_Parcel = i3 % 128;
            int i4 = i3 % 2;
            MediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnDigitalAccountBalanceWidgetClicked) {
            this.Messages_gKt.IsEnabledMessageCompanion();
            MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.HasFocus) {
            MediaBrowserCompatMediaBrowserImplBase1();
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnInvestmentAccountWidgetClicked) {
            int i5 = IEngagementSignalsCallback_Parcel + 65;
            IPostMessageService = i5 % 128;
            int i6 = i5 % 2;
            this.Messages_gKt.ToggleMessage();
            IsEnabledMessageCompanion(DigitalAccountHomeDeepLink.INVESTMENT_ACCOUNT_DEEP_LINK);
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnSettingsClicked) {
            this.Messages_gKt.WakelockPlusApiCompanion();
            IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Navigator(ToDigitalAccountSettingsNavDirection.INSTANCE));
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnEyeToggleClicked) {
            this.Messages_gKt.ColorUtils();
            IsEnabledMessageCompanion(((DigitalAccountHomeAction.OnEyeToggleClicked) p0).IsEnabledMessageCompanion());
            int i7 = IPostMessageService + 71;
            IEngagementSignalsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnDisclaimer) {
            DigitalAccountHomeAction.OnDisclaimer onDisclaimer = (DigitalAccountHomeAction.OnDisclaimer) p0;
            this.Messages_gKt.IsEnabledMessageCompanion(onDisclaimer);
            FlutterError(-1759590956, 1759590991, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, onDisclaimer});
            return;
        }
        if (p0 instanceof OnBankCardAction) {
            int i9 = IEngagementSignalsCallback_Parcel + 33;
            IPostMessageService = i9 % 128;
            if (i9 % 2 == 0) {
                OnBankCardAction onBankCardAction = (OnBankCardAction) p0;
                this.Messages_gKt.IsEnabledMessage(onBankCardAction);
                FlutterError(-1047860814, 1047860822, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, onBankCardAction});
                return;
            }
            OnBankCardAction onBankCardAction2 = (OnBankCardAction) p0;
            this.Messages_gKt.IsEnabledMessage(onBankCardAction2);
            FlutterError(-1047860814, 1047860822, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, onBankCardAction2});
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof DigitalAccountHomeAction.OnShortcut) {
            DigitalAccountHomeAction.OnShortcut onShortcut = (DigitalAccountHomeAction.OnShortcut) p0;
            this.Messages_gKt.IsEnabledMessage(onShortcut);
            FlutterError(1456959087, -1456959056, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, onShortcut});
            return;
        }
        if (p0 instanceof ServiceNavigationAction) {
            ServiceNavigationAction serviceNavigationAction = (ServiceNavigationAction) p0;
            this.Messages_gKt.FlutterError(serviceNavigationAction);
            FlutterError(-2125759638, 2125759653, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, serviceNavigationAction});
            return;
        }
        if (p0 instanceof AssistanceAction) {
            AssistanceAction assistanceAction = (AssistanceAction) p0;
            this.Messages_gKt.ColorUtils(assistanceAction);
            ColorUtils(assistanceAction);
            return;
        }
        if (p0 instanceof TransactionItemAction) {
            TransactionItemAction transactionItemAction = (TransactionItemAction) p0;
            FlutterError(transactionItemAction);
            IsEnabledMessage(transactionItemAction);
            return;
        }
        if (p0 instanceof BannerCardAction) {
            MediaBrowserCompatMediaBrowserImplApi21();
            return;
        }
        if (p0 instanceof BannerCardExpandableAction) {
            this.Messages_gKt.IsEnabledMessage();
            MediaBrowserCompatMediaBrowserImplApi214();
            return;
        }
        if (p0 instanceof DigitalAccountHomeAction.RefreshBalance) {
            MediaBrowserCompatItemReceiver();
            return;
        }
        if (p0 instanceof PortabilitySectionAction) {
            int i10 = IPostMessageService + 93;
            IEngagementSignalsCallback_Parcel = i10 % 128;
            int i11 = i10 % 2;
            IsEnabledMessage((PortabilitySectionAction) p0);
            if (i11 == 0) {
                throw null;
            }
        }
        int i12 = IEngagementSignalsCallback_Parcel + 29;
        IPostMessageService = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(PortabilitySectionAction p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 71;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            if (!(p0 instanceof PortabilitySectionAction.OnCheckCurrentPortabilityClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Navigator(PortabilityListNavigation.INSTANCE));
            int i3 = IEngagementSignalsCallback_Parcel + 115;
            IPostMessageService = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        boolean z = p0 instanceof PortabilitySectionAction.OnCheckCurrentPortabilityClicked;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        DigitalAccountHomeAction.OnDisclaimer onDisclaimer = (DigitalAccountHomeAction.OnDisclaimer) objArr[1];
        int i = 2 % 2;
        Object obj = null;
        if (onDisclaimer instanceof DigitalAccountHomeAction.OnDisclaimer.CloseClicked) {
            digitalAccountHomeViewModel.AudioAttributesImplApi21Parcelizer();
            int i2 = IEngagementSignalsCallback_Parcel + 7;
            IPostMessageService = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 8 / 0;
            }
            return null;
        }
        if (!(onDisclaimer instanceof DigitalAccountHomeAction.OnDisclaimer.KnowMoreClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = IPostMessageService + 105;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsService_Parcel(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        DigitalAccountHomeAction.OnShortcut onShortcut = (DigitalAccountHomeAction.OnShortcut) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 29;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        if (onShortcut instanceof DigitalAccountHomeAction.OnShortcut.PaymentClicked) {
            digitalAccountHomeViewModel.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda0();
            digitalAccountHomeViewModel.IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Navigator(((DigitalAccountHomeAction.OnShortcut.PaymentClicked) onShortcut).ColorUtilsCompanion()));
            return null;
        }
        if (onShortcut instanceof DigitalAccountHomeAction.OnShortcut.TransferenceClicked) {
            digitalAccountHomeViewModel.IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Deeplink(((DigitalAccountHomeAction.OnShortcut.TransferenceClicked) onShortcut).IsEnabledMessageCompanion()));
            return null;
        }
        if (onShortcut instanceof DigitalAccountHomeAction.OnShortcut.PixClicked) {
            int i5 = i2 + 17;
            IPostMessageService = i5 % 128;
            if (i5 % 2 != 0) {
                digitalAccountHomeViewModel.ColorUtilsCompanion((DigitalAccountHomeAction.OnShortcut.PixClicked) onShortcut);
                int i6 = 52 / 0;
            } else {
                digitalAccountHomeViewModel.ColorUtilsCompanion((DigitalAccountHomeAction.OnShortcut.PixClicked) onShortcut);
            }
            return null;
        }
        if (!(onShortcut instanceof DigitalAccountHomeAction.OnShortcut.DepositClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        digitalAccountHomeViewModel.IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Navigator(((DigitalAccountHomeAction.OnShortcut.DepositClicked) onShortcut).ColorUtils()));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ArtificialStackFrames(java.lang.Object[] r7) {
        /*
            r0 = 0
            r0 = r7[r0]
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel r0 = (br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel) r0
            r1 = 1
            r7 = r7[r1]
            br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction r7 = (br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction) r7
            r2 = 2
            int r3 = r2 % r2
            java.lang.String r3 = r7.ColorUtils()
            if (r3 == 0) goto L1f
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r4 = r0.IPostMessageServiceStub()
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Deeplink r5 = new br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Deeplink
            r5.<init>(r3)
            r4.setValue(r5)
        L1f:
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.RouteFlutter r7 = r7.FlutterError()
            boolean r3 = r7 instanceof br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes
            r4 = 0
            if (r3 == 0) goto L82
            int r3 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r3 = r3 + 35
            int r5 = r3 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r5
            int r3 = r3 % r2
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r3 = r0.IPostMessageServiceStub()
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus$Companion r5 = br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus.INSTANCE
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r0 = r0.IEngagementSignalsCallback
            int r0 = r0.ordinal()
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r0 = br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus.Companion.ColorUtils(r0)
            int[] r5 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r5[r0]
            if (r0 == r1) goto L73
            if (r0 == r2) goto L6c
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService
            int r5 = r1 + 51
            int r6 = r5 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel = r6
            int r5 = r5 % r2
            if (r5 != 0) goto L5c
            r5 = 5
            if (r0 == r5) goto L6c
            goto L5f
        L5c:
            r5 = 3
            if (r0 == r5) goto L6c
        L5f:
            r5 = 4
            if (r0 == r5) goto L6c
            int r1 = r1 + 21
            int r7 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel = r7
            int r1 = r1 % r2
            java.lang.String r7 = ""
            goto L79
        L6c:
            br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes r7 = (br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes) r7
            java.lang.String r7 = br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes.FlutterError()
            goto L79
        L73:
            br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes r7 = (br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes) r7
            java.lang.String r7 = br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes.ColorUtilsCompanion()
        L79:
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Flutter r0 = new br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Flutter
            r0.<init>(r7)
            r3.setValue(r0)
            return r4
        L82:
            boolean r1 = r7 instanceof br.com.xpinc.finance.navigations.routes.directdebit.DirectDebitRoutes
            if (r1 == 0) goto La1
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r0.IPostMessageServiceStub()
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Flutter r1 = new br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Flutter
            br.com.xpinc.finance.navigations.routes.directdebit.DirectDebitRoutes r7 = (br.com.xpinc.finance.navigations.routes.directdebit.DirectDebitRoutes) r7
            java.lang.String r7 = br.com.xpinc.finance.navigations.routes.directdebit.DirectDebitRoutes.ColorUtils()
            r1.<init>(r7)
            r0.setValue(r1)
            int r7 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r7 = r7 + 73
            int r0 = r7 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r0
            int r7 = r7 % r2
        La1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.ArtificialStackFrames(java.lang.Object[]):java.lang.Object");
    }

    private final void ColorUtils(AssistanceAction p0) {
        DigitalAccountHomeState.NavigateBy.Intent.ToNeedHelp toNeedHelp;
        int i = 2 % 2;
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEventIPostMessageServiceStub = IPostMessageServiceStub();
        if (p0 instanceof AssistanceAction.OnNeedHelpClicked) {
            int i2 = IPostMessageService + 5;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            toNeedHelp = DigitalAccountHomeState.NavigateBy.Intent.ToNeedHelp.INSTANCE;
        } else {
            if (!(p0 instanceof AssistanceAction.OnFeedbackClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            toNeedHelp = DigitalAccountHomeState.NavigateBy.Intent.ToCustomerServiceForm.INSTANCE;
            int i4 = IEngagementSignalsCallback_Parcel + 81;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
        }
        singleLiveEventIPostMessageServiceStub.setValue(toNeedHelp);
    }

    private final void IsEnabledMessage(TransactionItemAction p0) {
        int i = 2 % 2;
        if ((p0 instanceof TransactionItemAction.OnStatementMenuClicked) || Intrinsics.areEqual(p0, TransactionItemAction.OnStatementItemClicked.INSTANCE)) {
            MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
            return;
        }
        if (!(!(p0 instanceof TransactionItemAction.OnSchedulingMenuClicked))) {
            IsEnabledMessageCompanion(DigitalAccountHomeDeepLink.SCHEDULINGS);
            return;
        }
        if (!(p0 instanceof TransactionItemAction.OnReceiptsMenuClicked)) {
            if (!(p0 instanceof TransactionItemAction.OnFetchLastTransactions)) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = IEngagementSignalsCallback_Parcel + 9;
            IPostMessageService = i2 % 128;
            int i3 = i2 % 2;
            MediaBrowserCompatMediaBrowserImplApi215();
            return;
        }
        int i4 = IPostMessageService + 99;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            IsEnabledMessageCompanion(DigitalAccountHomeDeepLink.RECEIPTS);
            return;
        }
        IsEnabledMessageCompanion(DigitalAccountHomeDeepLink.RECEIPTS);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void MediaBrowserCompatMediaBrowserImplApi215() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        int i3 = IPostMessageService + 59;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final DigitalAccountState IsEnabledMessageCompanion(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function4, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Intrinsics.checkNotNullParameter(obj2, "");
            Intrinsics.checkNotNullParameter(obj3, "");
            Intrinsics.checkNotNullParameter(obj4, "");
            return (DigitalAccountState) function4.invoke(obj, obj2, obj3, obj4);
        }
        Intrinsics.checkNotNullParameter(function4, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Intrinsics.checkNotNullParameter(obj3, "");
        Intrinsics.checkNotNullParameter(obj4, "");
        DigitalAccountState digitalAccountState = (DigitalAccountState) function4.invoke(obj, obj2, obj3, obj4);
        int i3 = 60 / 0;
        return digitalAccountState;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 73;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageService + 7;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowLoading(true));
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 7;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        if (!digitalAccountState.isLoading()) {
            digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowLoading(false));
            int i4 = IEngagementSignalsCallback_Parcel + 125;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void MediaBrowserCompatConnectionCallbackConnectionCallbackInternal() {
        int i = 2 % 2;
        Flowable flowable = this.IsEnabledMessage.IsEnabledMessageCompanion().onErrorComplete().toFlowable();
        Flowable<Unit> flowableMediaBrowserCompatCustomActionResultReceiver = MediaBrowserCompatCustomActionResultReceiver();
        Flowable<DigitalAccountState> flowableMediaBrowserCompatItemReceiver = MediaBrowserCompatItemReceiver();
        Flowable<InvestmentAccountWidgetPortfolio> flowableMediaBrowserCompatMediaBrowserImplApi23 = MediaBrowserCompatMediaBrowserImplApi23();
        Flowable<Overdraft> flowableAudioAttributesImplBaseParcelizer = AudioAttributesImplBaseParcelizer();
        final Function4 function4 = new Function4() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountState digitalAccountStateFlutterError = DigitalAccountHomeViewModel.FlutterError((Unit) obj, (DigitalAccountState) obj2, (InvestmentAccountWidgetPortfolio) obj3, (Overdraft) obj4);
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountStateFlutterError;
            }
        };
        Flowable flowableObserveOn = Flowable.concat(flowable, Flowable.combineLatest(flowableMediaBrowserCompatCustomActionResultReceiver, flowableMediaBrowserCompatItemReceiver, flowableMediaBrowserCompatMediaBrowserImplApi23, flowableAudioAttributesImplBaseParcelizer, new io.reactivex.functions.Function4() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda33
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountState digitalAccountStateColorUtils = DigitalAccountHomeViewModel.ColorUtils(function4, obj, obj2, obj3, obj4);
                int i5 = FlutterError + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountStateColorUtils;
            }
        })).subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda44
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.IsEnabledMessage(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage(this.IsEnabledMessage);
                int i4 = ColorUtils + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Flowable flowableDoOnSubscribe = flowableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda55
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i5 = ColorUtils + 43;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(flowableDoOnSubscribe, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda66
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                int i4 = IsEnabledMessage + 77;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        }, (Function0) null, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda72
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (DigitalAccountState) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }, 2, (Object) null), getCompositeDisposable());
        int i2 = IPostMessageService + 9;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ICustomTabsServiceStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 21;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel r5, br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r2
            int r1 = r1 % r0
            r2 = 13
            java.lang.String r3 = ""
            if (r1 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r1 = r6.getElegibilityStatus()
            r5.IEngagementSignalsCallback = r1
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r3 = br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus.OFFER
            int r4 = r2 / 0
            if (r1 != r3) goto L79
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r1 = r6.getElegibilityStatus()
            r5.IEngagementSignalsCallback = r1
            br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus r3 = br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus.OFFER
            if (r1 != r3) goto L79
        L2f:
            br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle r1 = r5.WakelockPlusApi
            boolean r1 = r1.IsEnabledMessage()
            if (r1 == 0) goto L79
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5d
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r5.ITrustedWebActivityServiceDefault()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r5.IPostMessageServiceStubProxy()
            br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel r5 = r5.ColorUtilsCompanion
            java.lang.String r6 = r6.getAvailableLimit()
            java.lang.String r5 = r5.FlutterError(r6)
            r0.setValue(r5)
            goto L8f
        L5d:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r5.ITrustedWebActivityServiceDefault()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r5.IPostMessageServiceStubProxy()
            br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel r5 = r5.ColorUtilsCompanion
            java.lang.String r6 = r6.getAvailableLimit()
            java.lang.String r5 = r5.FlutterError(r6)
            r0.setValue(r5)
            r5 = 0
            throw r5
        L79:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r5 = r5.ITrustedWebActivityServiceDefault()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.setValue(r6)
            int r5 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService
            int r5 = r5 + r2
            int r6 = r5 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L8f
            r5 = 3
            int r5 = r5 / 5
        L8f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IsEnabledMessage(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel, br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft):kotlin.Unit");
    }

    private final Flowable<Overdraft> AudioAttributesImplBaseParcelizer() {
        int i = 2 % 2;
        Single<Overdraft> singleObserveOn = this.IsEnabledMessage.Messages_gKt().subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda70
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.FlutterError, (Overdraft) obj);
                if (i4 != 0) {
                    int i5 = 84 / 0;
                }
                return unitColorUtils;
            }
        };
        Flowable<Overdraft> flowable = singleObserveOn.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda71
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.FlutterError(1162204732, -1162204729, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
                int i5 = ColorUtils + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }).toFlowable();
        int i2 = IPostMessageService + 75;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return flowable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 1;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 45 / 0;
        }
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 91;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallback_Parcel + 11;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Overdraft overdraft) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            overdraft.getElegibilityStatus();
            ElegibilityStatus elegibilityStatus = ElegibilityStatus.OFFER;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        if (overdraft.getElegibilityStatus() != ElegibilityStatus.OFFER || (!digitalAccountHomeViewModel.WakelockPlusApi.IsEnabledMessage())) {
            digitalAccountHomeViewModel.ITrustedWebActivityServiceDefault().setValue(Boolean.FALSE);
            int i3 = IEngagementSignalsCallback_Parcel + 37;
            IPostMessageService = i3 % 128;
            int i4 = i3 % 2;
        } else {
            int i5 = IPostMessageService + 99;
            IEngagementSignalsCallback_Parcel = i5 % 128;
            int i6 = i5 % 2;
            digitalAccountHomeViewModel.IEngagementSignalsCallback = overdraft.getElegibilityStatus();
            digitalAccountHomeViewModel.ITrustedWebActivityServiceDefault().setValue(Boolean.TRUE);
            digitalAccountHomeViewModel.IPostMessageServiceStubProxy().setValue(digitalAccountHomeViewModel.ColorUtilsCompanion.FlutterError(overdraft.getAvailableLimit()));
        }
        return Unit.INSTANCE;
    }

    private final Disposable MediaBrowserCompatMediaBrowserImplApi217() {
        int i = 2 % 2;
        Single<Overdraft> singleObserveOn = this.IsEnabledMessage.Messages_gKt().subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda67
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel digitalAccountHomeViewModel = this.FlutterError;
                Overdraft overdraft = (Overdraft) obj;
                if (i4 != 0) {
                    return DigitalAccountHomeViewModel.ColorUtilsCompanion(digitalAccountHomeViewModel, overdraft);
                }
                DigitalAccountHomeViewModel.ColorUtilsCompanion(digitalAccountHomeViewModel, overdraft);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Overdraft> consumer = new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda68
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.ArtificialStackFrames(function1, obj);
                if (i4 != 0) {
                    int i5 = 55 / 0;
                }
            }
        };
        final DigitalAccountHomeViewModel$reloadOverdraft$2 digitalAccountHomeViewModel$reloadOverdraft$2 = new DigitalAccountHomeViewModel$reloadOverdraft$2(this.ColorUtils);
        Disposable disposableSubscribe = singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda69
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.ToggleMessage(digitalAccountHomeViewModel$reloadOverdraft$2, obj);
                if (i4 == 0) {
                    int i5 = 48 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        Disposable disposableAddTo = DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = IPostMessageService + 45;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return disposableAddTo;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return null;
    }

    private final Flowable<InvestmentAccountWidgetPortfolio> MediaBrowserCompatMediaBrowserImplApi23() {
        int i = 2 % 2;
        Flowable<InvestmentAccountWidgetPortfolio> flowableObserveOn = this.IsEnabledMessage.ToggleMessageCompanion().distinctUntilChanged().observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda43
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.ColorUtilsCompanion(this.ColorUtils, (InvestmentAccountWidgetPortfolio) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion(this.ColorUtils, (InvestmentAccountWidgetPortfolio) obj);
                int i4 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<InvestmentAccountWidgetPortfolio> flowableDoOnNext = flowableObserveOn.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda45
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 95 / 0;
                }
            }
        });
        int i2 = IEngagementSignalsCallback_Parcel + 73;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableDoOnNext;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        ((MutableLiveData) FlutterError(-1623159799, 1623159812, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel})).setValue(new DigitalAccountHomeState.ShowBalance.InvestmentAccount(investmentAccountWidgetPortfolio.getLabel(), investmentAccountWidgetPortfolio.getBalancePrefix(), investmentAccountWidgetPortfolio.getBalance()));
        Unit unit = Unit.INSTANCE;
        int i2 = IEngagementSignalsCallback_Parcel + 59;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        digitalAccountHomeViewModel.ITrustedWebActivityCallback().setValue(new DigitalAccountHomeState.ShowSections(list));
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageService + 109;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 89;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Unit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final Flowable<Unit> MediaBrowserCompatCustomActionResultReceiver() {
        int i = 2 % 2;
        Single<List<IHomeSection>> singleObserveOn = this.IsEnabledMessage.IsEnabledMessage().subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda53
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.ColorUtils, (List) obj);
                if (i4 != 0) {
                    int i5 = 48 / 0;
                }
                return unitColorUtils;
            }
        };
        Flowable<Unit> flowable = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda54
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = DigitalAccountHomeViewModel.ToggleMessageCompanion(function1, obj);
                int i5 = FlutterError + 7;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitToggleMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toFlowable();
        int i2 = IPostMessageService + 85;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return flowable;
    }

    private static final boolean ColorUtils(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 109;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountState, "");
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountState, "");
        }
        boolean z = !digitalAccountState.isLoading();
        int i3 = IEngagementSignalsCallback_Parcel + 67;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    private static final boolean ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 83;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IEngagementSignalsCallback_Parcel + 77;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService + 111;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Flowable<DigitalAccountState> MediaBrowserCompatItemReceiver() {
        int i = 2 % 2;
        Flowable<DigitalAccountState> flowableObserveOn = this.IsEnabledMessage.FlutterError().observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda63
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object obj2 = null;
                boolean zIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage((DigitalAccountState) obj);
                if (i4 == 0) {
                    Boolean.valueOf(zIsEnabledMessage);
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zIsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 105;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Flowable<DigitalAccountState> flowableFilter = flowableObserveOn.filter(new Predicate() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda64
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtils = DigitalAccountHomeViewModel.ColorUtils(function1, obj);
                int i5 = FlutterError + 57;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return zColorUtils;
                }
                throw null;
            }
        });
        final DigitalAccountHomeViewModel$observeDigitalAccountState$2 digitalAccountHomeViewModel$observeDigitalAccountState$2 = new DigitalAccountHomeViewModel$observeDigitalAccountState$2(this);
        Flowable<DigitalAccountState> flowableDoOnNext = flowableFilter.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda65
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.IsEnabledMessage(digitalAccountHomeViewModel$observeDigitalAccountState$2, obj);
                    int i4 = 29 / 0;
                } else {
                    DigitalAccountHomeViewModel.IsEnabledMessage(digitalAccountHomeViewModel$observeDigitalAccountState$2, obj);
                }
                int i5 = ColorUtils + 69;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 17 / 0;
                }
            }
        });
        int i2 = IPostMessageService + 107;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return flowableDoOnNext;
    }

    private final void FlutterError(DigitalAccountState p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsState lastTransactionsState = p0.getLastTransactionsState();
        if (lastTransactionsState != null) {
            int i4 = IPostMessageService + 33;
            IEngagementSignalsCallback_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                MediaBrowserCompatApi21Impl().onNext(lastTransactionsState);
                int i5 = 68 / 0;
            } else {
                MediaBrowserCompatApi21Impl().onNext(lastTransactionsState);
            }
        }
        AccountBalanceResult balanceResult = p0.getBalanceResult();
        if (balanceResult != null) {
            int i6 = IEngagementSignalsCallback_Parcel + 103;
            int i7 = i6 % 128;
            IPostMessageService = i7;
            if (i6 % 2 != 0) {
                boolean z = balanceResult instanceof AccountBalanceResult.Success;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (balanceResult instanceof AccountBalanceResult.Success) {
                AccountBalanceResult.Success success = (AccountBalanceResult.Success) balanceResult;
                ITrustedWebActivityService().setValue(Boolean.valueOf(this.ColorUtilsCompanion.IsEnabledMessageCompanion(((Boolean) FlutterError(-1246310152, 1246310191, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this})).booleanValue(), success.getData().getAmountFormatted())));
                ICustomTabsService_Parcel().setValue(new DigitalAccountHomeState.ShowBalance.DigitalAccount(success.getData().getPrefix(), success.getData().getAmount()));
                ITrustedWebActivityCallbackDefault().setValue(this.ColorUtilsCompanion.IsEnabledMessage());
                ITrustedWebActivityCallbackStubProxy().setValue(Boolean.valueOf(this.ColorUtilsCompanion.ColorUtilsCompanion(success.getData().getAmount())));
                if (p0.getShowBalanceUpdateAlert()) {
                    int i8 = IEngagementSignalsCallback_Parcel + 39;
                    IPostMessageService = i8 % 128;
                    int i9 = i8 % 2;
                    ((SingleLiveEvent) FlutterError(883357674, -883357642, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this})).setValue(Unit.INSTANCE);
                    int i10 = IPostMessageService + 107;
                    IEngagementSignalsCallback_Parcel = i10 % 128;
                    int i11 = i10 % 2;
                }
            } else {
                if (!(balanceResult instanceof AccountBalanceResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i12 = i7 + 37;
                IEngagementSignalsCallback_Parcel = i12 % 128;
                if (i12 % 2 == 0) {
                    ICustomTabsService_Parcel().setValue(DigitalAccountHomeState.ShowBalance.Error.INSTANCE);
                    this.ColorUtils.FlutterError(((AccountBalanceResult.Failure) balanceResult).getThrowable());
                    int i13 = 44 / 0;
                } else {
                    ICustomTabsService_Parcel().setValue(DigitalAccountHomeState.ShowBalance.Error.INSTANCE);
                    this.ColorUtils.FlutterError(((AccountBalanceResult.Failure) balanceResult).getThrowable());
                }
            }
        }
        double availableOverdraft = p0.getAvailableOverdraft();
        if (((Boolean) FlutterError(-1246310152, 1246310191, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this})).booleanValue()) {
            ITrustedWebActivityCallbackStub().setValue(Boolean.TRUE);
            ((SingleLiveEvent) FlutterError(-1828766534, 1828766561, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this})).setValue(this.ColorUtilsCompanion.ColorUtils(availableOverdraft));
        } else {
            ITrustedWebActivityCallbackStub().setValue(Boolean.FALSE);
        }
        FutureEntriesBalance futureEntriesBalance = p0.getFutureEntriesBalance();
        if (futureEntriesBalance != null) {
            IEngagementSignalsCallbackStub().setValue(new DigitalAccountHomeState.ShowBalance.FutureEntries(futureEntriesBalance.getPrefix(), futureEntriesBalance.getBalance()));
        }
    }

    private static final DigitalAccountHomeState.Disclaimer ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 43;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountHomeState.Disclaimer disclaimer = (DigitalAccountHomeState.Disclaimer) function1.invoke(obj);
        int i4 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return disclaimer;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter((Boolean) objArr[0], "");
        if (!r3.booleanValue()) {
            DigitalAccountHomeState.Disclaimer.Hide hide = DigitalAccountHomeState.Disclaimer.Hide.INSTANCE;
            int i2 = IPostMessageService + 11;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            return hide;
        }
        int i4 = IPostMessageService + 9;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return DigitalAccountHomeState.Disclaimer.Show.INSTANCE;
        }
        int i5 = 27 / 0;
        return DigitalAccountHomeState.Disclaimer.Show.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        Single<Boolean> singleSubscribeOn = digitalAccountHomeViewModel.IsEnabledMessage.WakelockPlusApiCodec().observeOn(digitalAccountHomeViewModel.IsEnabledMessageCompanion.IsEnabledMessage()).subscribeOn(digitalAccountHomeViewModel.IsEnabledMessageCompanion.ColorUtils());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                Boolean bool = (Boolean) obj;
                if (i3 % 2 != 0) {
                    return DigitalAccountHomeViewModel.ColorUtilsCompanion(bool);
                }
                DigitalAccountHomeViewModel.ColorUtilsCompanion(bool);
                throw null;
            }
        };
        Single<R> map = singleSubscribeOn.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
                    throw null;
                }
                DigitalAccountHomeState.Disclaimer disclaimerWakelockPlusApiCompanionExternalSyntheticLambda1 = DigitalAccountHomeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
                int i4 = ColorUtilsCompanion + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 27 / 0;
                }
                return disclaimerWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new DigitalAccountHomeViewModel$shouldShowDisclaimer$3(digitalAccountHomeViewModel.ColorUtils), new DigitalAccountHomeViewModel$shouldShowDisclaimer$2(digitalAccountHomeViewModel.ICustomTabsServiceStub())), digitalAccountHomeViewModel.getCompositeDisposable());
        int i2 = IPostMessageService + 95;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final ShowClipboardBannerVO ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ClipboardData clipboardData) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 85;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(clipboardData, "");
        ShowClipboardBannerVO showClipboardBannerVOIsEnabledMessageCompanion = digitalAccountHomeViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion(clipboardData);
        int i4 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return showClipboardBannerVOIsEnabledMessageCompanion;
    }

    private static final ShowClipboardBannerVO IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 57;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) function1.invoke(obj);
        int i4 = IPostMessageService + 83;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return showClipboardBannerVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 103;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IEngagementSignalsCallback_Parcel + 35;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final CompletableSource ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ShowClipboardBannerVO showClipboardBannerVO) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 7;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(showClipboardBannerVO, "");
        Completable completableWakelockPlusApiCompanioncodec2 = digitalAccountHomeViewModel.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
        int i4 = IPostMessageService + 91;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return completableWakelockPlusApiCompanioncodec2;
    }

    private static final CompletableSource ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 91;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = IPostMessageService + 29;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackDefault(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 73;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.IEngagementSignalsCallbackDefault().setValue(DigitalAccountHomeState.ClipboardBanner.Hide.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void MediaBrowserCompatMediaBrowserImplBase1() {
        int i = 2 % 2;
        Maybe<ClipboardData> maybeColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda56
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (ClipboardData) obj);
                    throw null;
                }
                ShowClipboardBannerVO showClipboardBannerVOIsEnabledMessageCompanion = DigitalAccountHomeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (ClipboardData) obj);
                int i4 = ColorUtils + 17;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 62 / 0;
                }
                return showClipboardBannerVOIsEnabledMessageCompanion;
            }
        };
        Maybe<R> map = maybeColorUtils.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda57
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ShowClipboardBannerVO showClipboardBannerVO_CREATION = DigitalAccountHomeViewModel._CREATION(function1, obj);
                int i5 = IsEnabledMessageCompanion + 83;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return showClipboardBannerVO_CREATION;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda58
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage(this.FlutterError, (ShowClipboardBannerVO) obj);
                    int i4 = 27 / 0;
                } else {
                    unitIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage(this.FlutterError, (ShowClipboardBannerVO) obj);
                }
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Maybe maybeDoOnSuccess = map.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda59
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.WakelockPlusApiCodec(function12, obj);
                int i5 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda60
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel digitalAccountHomeViewModel = this.IsEnabledMessage;
                ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) obj;
                if (i4 != 0) {
                    return DigitalAccountHomeViewModel.FlutterError(digitalAccountHomeViewModel, showClipboardBannerVO);
                }
                DigitalAccountHomeViewModel.FlutterError(digitalAccountHomeViewModel, showClipboardBannerVO);
                throw null;
            }
        };
        Completable completableObserveOn = maybeDoOnSuccess.flatMapCompletable(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda61
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceICustomTabsCallback = DigitalAccountHomeViewModel.ICustomTabsCallback(function13, obj);
                int i5 = FlutterError + 111;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return completableSourceICustomTabsCallback;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableObserveOn, new DigitalAccountHomeViewModel$shouldShowClipboardBanner$4(this.ColorUtils), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda62
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApi = DigitalAccountHomeViewModel.WakelockPlusApi(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 75 / 0;
                }
                return unitWakelockPlusApi;
            }
        }), getCompositeDisposable());
        int i2 = IPostMessageService + 65;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DigitalAccountHomeState.NavigateBy.Deeplink deeplink = new DigitalAccountHomeState.NavigateBy.Deeplink(str);
        int i2 = IEngagementSignalsCallback_Parcel + 97;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return deeplink;
        }
        throw null;
    }

    private static final DigitalAccountHomeState.NavigateBy.Deeplink ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 41;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountHomeState.NavigateBy.Deeplink deeplink = (DigitalAccountHomeState.NavigateBy.Deeplink) function1.invoke(obj);
        int i4 = IPostMessageService + 55;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return deeplink;
    }

    private final void IsEnabledMessageCompanion(HomeDeeplink p0) {
        int i = 2 % 2;
        Single<String> singleObserveOn = this.IsEnabledMessage.ColorUtilsCompanion(p0).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda28
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeState.NavigateBy.Deeplink deeplinkIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage((String) obj);
                int i5 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return deeplinkIsEnabledMessage;
            }
        };
        Single<R> map = singleObserveOn.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda29
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.Messages_gKt(function1, obj);
                    throw null;
                }
                DigitalAccountHomeState.NavigateBy.Deeplink deeplinkMessages_gKt = DigitalAccountHomeViewModel.Messages_gKt(function1, obj);
                int i4 = ColorUtilsCompanion + 59;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 73 / 0;
                }
                return deeplinkMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new DigitalAccountHomeViewModel$navigateBy$2(this.ColorUtils), new DigitalAccountHomeViewModel$navigateBy$3(IPostMessageServiceStub())), getCompositeDisposable());
        int i2 = IPostMessageService + 9;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit _BOUNDARY(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 49;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            digitalAccountHomeViewModel.IsEnabledMessage.ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.IsEnabledMessage.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowLoading(true));
        Unit unit = Unit.INSTANCE;
        int i2 = IEngagementSignalsCallback_Parcel + 29;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 47;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final void CoroutineDebuggingKt(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowLoading(false));
        int i2 = IEngagementSignalsCallback_Parcel + 7;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 39;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 26 / 0;
        }
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 3;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService + 35;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 27;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    private final void MediaBrowserCompatMediaBrowserServiceCallbackImpl() {
        int i = 2 % 2;
        Single singleObserveOn = this.IsEnabledMessage.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).mergeWith(Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda31
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = DigitalAccountHomeViewModel.ToggleMessage(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 85;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitToggleMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        })).toSingleDefault(Unit.INSTANCE).delay(500L, TimeUnit.MILLISECONDS, this.IsEnabledMessageCompanion.ColorUtilsCompanion()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda32
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = DigitalAccountHomeViewModel.ToggleMessageCompanion(this.FlutterError);
                int i5 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessageCompanion;
            }
        };
        Single singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda34
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.CoroutineDebuggingKt(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.FlutterError(-1656975813, 1656975834, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this.ColorUtils});
                    int i4 = ColorUtilsCompanion + 67;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return;
                }
                DigitalAccountHomeViewModel.FlutterError(-1656975813, 1656975834, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this.ColorUtils});
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda36
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitICustomTabsCallbackDefault = DigitalAccountHomeViewModel.ICustomTabsCallbackDefault();
                if (i4 != 0) {
                    int i5 = 20 / 0;
                }
                return unitICustomTabsCallbackDefault;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda37
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel._BOUNDARY(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final DigitalAccountHomeViewModel$updateBalances$5 digitalAccountHomeViewModel$updateBalances$5 = new DigitalAccountHomeViewModel$updateBalances$5(this.ColorUtils);
        Disposable disposableSubscribe = singleDoAfterTerminate.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda38
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.IsEnabledMessageCompanion(digitalAccountHomeViewModel$updateBalances$5, obj);
                if (i4 != 0) {
                    int i5 = 15 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = IPostMessageService + 75;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ArtificialStackFrames(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 9;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            digitalAccountHomeViewModel.ICustomTabsServiceStub().setValue(DigitalAccountHomeState.Disclaimer.Hide.INSTANCE);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.ICustomTabsServiceStub().setValue(DigitalAccountHomeState.Disclaimer.Hide.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallback_Parcel + 21;
        IPostMessageService = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void AudioAttributesImplApi21Parcelizer() {
        int i = 2 % 2;
        Completable completableSubscribeOn = this.IsEnabledMessage.ToggleMessage().observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage()).subscribeOn(this.IsEnabledMessageCompanion.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(completableSubscribeOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableSubscribeOn, new DigitalAccountHomeViewModel$closeDisclaimer$1(this.ColorUtils), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda30
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.FlutterError(this.IsEnabledMessage);
                    obj.hashCode();
                    throw null;
                }
                Unit unitFlutterError = DigitalAccountHomeViewModel.FlutterError(this.IsEnabledMessage);
                int i4 = ColorUtils + 111;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final DigitalAccountHomeState.ToggleEye IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 35;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountHomeState.ToggleEye toggleEye = (DigitalAccountHomeState.ToggleEye) function1.invoke(obj);
        int i4 = IPostMessageService + 87;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return toggleEye;
    }

    private static final DigitalAccountHomeState.ToggleEye IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bool, "");
            Intrinsics.areEqual(bool, Boolean.TRUE);
            throw null;
        }
        Intrinsics.checkNotNullParameter(bool, "");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return new DigitalAccountHomeState.ToggleEye.Closed(R.string.ITrustedWebActivityCallbackDefault);
            }
            throw new NoWhenBranchMatchedException();
        }
        DigitalAccountHomeState.ToggleEye.Opened opened = new DigitalAccountHomeState.ToggleEye.Opened(R.string.IPostMessageService_Parcel);
        int i3 = IPostMessageService + 7;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return opened;
        }
        int i4 = 5 % 3;
        return opened;
    }

    private static final Unit MediaBrowserCompatItemCallbackItemCallbackApi23() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 25;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService + 87;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        Observable<Boolean> observableWakelockPlusApiCompanion = digitalAccountHomeViewModel.IsEnabledMessage.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda46
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeState.ToggleEye toggleEyeIsEnabledMessageCompanion = DigitalAccountHomeViewModel.IsEnabledMessageCompanion((Boolean) obj);
                int i5 = ColorUtils + 113;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return toggleEyeIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<R> map = observableWakelockPlusApiCompanion.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeState.ToggleEye toggleEyeWakelockPlusApiCompanioncodec2 = DigitalAccountHomeViewModel.WakelockPlusApiCompanioncodec2(function1, obj);
                if (i4 == 0) {
                    int i5 = 34 / 0;
                }
                return toggleEyeWakelockPlusApiCompanioncodec2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new DigitalAccountHomeViewModel$observeEyePublication$2(digitalAccountHomeViewModel.ColorUtils), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda48
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return DigitalAccountHomeViewModel.ICustomTabsCallbackStub();
                }
                DigitalAccountHomeViewModel.ICustomTabsCallbackStub();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new DigitalAccountHomeViewModel$observeEyePublication$4(digitalAccountHomeViewModel.IPostMessageService())), digitalAccountHomeViewModel.getCompositeDisposable());
        int i2 = IPostMessageService + 107;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStubProxy(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallback_Parcel + 119;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(this.IsEnabledMessage.IsEnabledMessageCompanion(p0), new DigitalAccountHomeViewModel$onToggleEyeClicked$1(this.ColorUtils), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda42
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitCoroutineDebuggingKt = DigitalAccountHomeViewModel.CoroutineDebuggingKt();
                int i5 = IsEnabledMessage + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitCoroutineDebuggingKt;
            }
        }), getCompositeDisposable());
        int i2 = IPostMessageService + 109;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(DigitalAccountHomeAction.OnShortcut.PixClicked p0) {
        int i = 2 % 2;
        IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Deeplink(p0.IsEnabledMessageCompanion()));
        int i2 = IEngagementSignalsCallback_Parcel + 77;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(TransactionItemAction p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (!(!(p0 instanceof TransactionItemAction.OnStatementItemClicked))) {
            this.Messages_gKt.Messages_gKt();
            int i4 = IEngagementSignalsCallback_Parcel + 37;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        this.Messages_gKt.FlutterError(p0);
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallback_Parcel + 47;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 109;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.IEngagementSignalsCallbackStubProxy = true;
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService + 23;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(DigitalAccountHomeViewModel digitalAccountHomeViewModel, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEventIPostMessageServiceStub = digitalAccountHomeViewModel.IPostMessageServiceStub();
        Intrinsics.checkNotNull(str);
        singleLiveEventIPostMessageServiceStub.setValue(new DigitalAccountHomeState.NavigateBy.Deeplink(str));
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageService + 87;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void MediaBrowserCompatMediaBrowserImplApi21() {
        int i = 2 % 2;
        Single<String> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(DigitalAccountHomeDeepLink.ACTIVATE_DEBIT_CARD);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda39
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.ColorUtils);
                    int i4 = 73 / 0;
                } else {
                    unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.ColorUtils);
                }
                int i5 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Single<String> singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda40
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.FlutterError(980738884, -980738859, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
                    int i4 = 64 / 0;
                } else {
                    DigitalAccountHomeViewModel.FlutterError(980738884, -980738859, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
                }
                int i5 = FlutterError + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(singleDoOnSubscribe, (Function1) null, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.IsEnabledMessage(this.ColorUtils, (String) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = DigitalAccountHomeViewModel.IsEnabledMessage(this.ColorUtils, (String) obj);
                int i4 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        }, 1, (Object) null), getCompositeDisposable());
        int i2 = IPostMessageService + 121;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 13;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageService + 33;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IPostMessageServiceDefault(Object[] objArr) {
        boolean z = false;
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 87;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            z = true;
        }
        digitalAccountHomeViewModel.IEngagementSignalsCallbackStubProxy = z;
        Unit unit = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallback_Parcel + 9;
        IPostMessageService = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackDefault(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEventIPostMessageServiceStub = digitalAccountHomeViewModel.IPostMessageServiceStub();
        Intrinsics.checkNotNull(str);
        singleLiveEventIPostMessageServiceStub.setValue(new DigitalAccountHomeState.NavigateBy.Deeplink(str));
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageService + 101;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 21;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountHomeViewModel.ColorUtils.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountHomeViewModel.ColorUtils.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void MediaBrowserCompatMediaBrowserImplApi214() {
        int i = 2 % 2;
        Single<String> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(DigitalAccountHomeDeepLink.INSURANCE_ACCOUNT_CARD);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda49
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitMessages_gKt = DigitalAccountHomeViewModel.Messages_gKt(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitMessages_gKt;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<String> singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda50
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.WakelockPlusApiCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda51
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel digitalAccountHomeViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return DigitalAccountHomeViewModel.FlutterError(digitalAccountHomeViewModel, th);
                }
                Unit unitFlutterError = DigitalAccountHomeViewModel.FlutterError(digitalAccountHomeViewModel, th);
                int i5 = 82 / 0;
                return unitFlutterError;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda52
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    DigitalAccountHomeViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (String) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (String) obj);
                int i4 = FlutterError + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = IPostMessageService + 5;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 107;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel r4, boolean r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r4.IEngagementSignalsCallbackStubProxy = r2
            if (r5 == 0) goto L2d
            goto L21
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r1 = 0
            r4.IEngagementSignalsCallbackStubProxy = r1
            if (r5 == 0) goto L2d
        L21:
            androidx.lifecycle.MutableLiveData r4 = r4.INotificationSideChannel()
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$ViewState$ShowLoading r5 = new br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$ViewState$ShowLoading
            r5.<init>(r2)
            r4.setValue(r5)
        L2d:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r5 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel
            int r5 = r5 + 49
            int r1 = r5 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.IPostMessageService = r1
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel.ColorUtilsCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel, boolean):kotlin.Unit");
    }

    private static final void _CREATION(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        digitalAccountHomeViewModel.INotificationSideChannel().setValue(new DigitalAccountHomeState.ViewState.ShowLoading(false));
        int i2 = IPostMessageService + 29;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 45;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        if (bool.booleanValue()) {
            int i4 = IEngagementSignalsCallback_Parcel + 47;
            IPostMessageService = i4 % 128;
            if (i4 % 2 != 0) {
                digitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel().setValue(Unit.INSTANCE);
                throw null;
            }
            digitalAccountHomeViewModel.IEngagementSignalsCallback_Parcel().setValue(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final Unit Messages_gKt(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 121;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            digitalAccountHomeViewModel.ColorUtils.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountHomeViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountHomeViewModel.ColorUtils.FlutterError(th);
        int i3 = 79 / 0;
        return Unit.INSTANCE;
    }

    private final void FlutterError(final boolean p0) {
        int i = 2 % 2;
        Single<Boolean> singleObserveOn = this.IsEnabledMessage.WakelockPlusApi().subscribeOn(this.IsEnabledMessageCompanion.ColorUtils()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda73
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.FlutterError, p0);
                    int i4 = 84 / 0;
                } else {
                    unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.FlutterError, p0);
                }
                int i5 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Single<Boolean> singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda74
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 65;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountHomeViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = DigitalAccountHomeViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 33;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountHomeViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (Boolean) obj);
                int i5 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }), getCompositeDisposable());
        int i2 = IEngagementSignalsCallback_Parcel + 17;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void MediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault().setValue("/finance/statement_digital_account");
        int i4 = IEngagementSignalsCallback_Parcel + 9;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
    }

    public final void INotificationSideChannelDefault() {
        int i = 2 % 2;
        this.Messages_gKt.ColorUtilsCompanion();
        IPostMessageServiceStub().setValue(new DigitalAccountHomeState.NavigateBy.Navigator(ToDepositHubNavDirection.INSTANCE));
        int i2 = IPostMessageService + 101;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
    }

    public final void ITrustedWebActivityServiceStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 85;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            this.Messages_gKt.FlutterError();
            int i3 = 24 / 0;
        } else {
            this.Messages_gKt.FlutterError();
        }
        int i4 = IEngagementSignalsCallback_Parcel + 13;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        FlutterError(-2125759638, 2125759653, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, new ServiceNavigationAction(null, null, null, OverdraftRoutes.INSTANCE, 7, null)});
        int i2 = IEngagementSignalsCallback_Parcel + 21;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ITrustedWebActivityService_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 97;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.ColorUtils("DigitalAccountHomeFragment");
        int i4 = IEngagementSignalsCallback_Parcel + 21;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ITrustedWebActivityServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.Messages_gKt.WakelockPlusApiCompanioncodec2();
        } else {
            this.Messages_gKt.WakelockPlusApiCompanioncodec2();
            throw null;
        }
    }

    public final void read() {
        int i = 2 % 2;
        SingleLiveEvent<DigitalAccountHomeState.NavigateBy> singleLiveEventIPostMessageServiceStub = IPostMessageServiceStub();
        OverdraftRoutes overdraftRoutes = OverdraftRoutes.INSTANCE;
        singleLiveEventIPostMessageServiceStub.setValue(new DigitalAccountHomeState.NavigateBy.Flutter(OverdraftRoutes.ColorUtilsCompanion()));
        int i2 = IEngagementSignalsCallback_Parcel + 101;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback_Parcel(Object[] objArr) {
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImplBase4;
        int i = 2 % 2;
        int i2 = IPostMessageService + 121;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEventMediaBrowserCompatMediaBrowserImplBase4 = MediaBrowserCompatMediaBrowserImplBase4();
            int i3 = 78 / 0;
        } else {
            singleLiveEventMediaBrowserCompatMediaBrowserImplBase4 = MediaBrowserCompatMediaBrowserImplBase4();
        }
        int i4 = IPostMessageService + 19;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventMediaBrowserCompatMediaBrowserImplBase4;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 101;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject behaviorSubjectMediaBrowserCompatItemCallback = MediaBrowserCompatItemCallback();
        int i4 = IEngagementSignalsCallback_Parcel + 95;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return behaviorSubjectMediaBrowserCompatItemCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 35;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            MediaBrowserCompatConnectionCallback();
            throw null;
        }
        MutableLiveData mutableLiveDataMediaBrowserCompatConnectionCallback = MediaBrowserCompatConnectionCallback();
        int i3 = IPostMessageService + 125;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataMediaBrowserCompatConnectionCallback;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 101;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(digitalAccountHomeViewModel);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallback_Parcel + 69;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 43;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeState.Disclaimer disclaimerITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault(function1, obj);
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        int i5 = IPostMessageService + 55;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return disclaimerITrustedWebActivityCallbackDefault;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 71;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(digitalAccountHomeViewModel);
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return unitArtificialStackFrames;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(-276816700, 276816718, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, showClipboardBannerVO});
        int i4 = IEngagementSignalsCallback_Parcel + 23;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 31;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountHomeViewModel);
        int i4 = IPostMessageService + 13;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Boolean bool = (Boolean) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 103;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        DigitalAccountHomeState.Disclaimer disclaimer = (DigitalAccountHomeState.Disclaimer) FlutterError(-307246842, 307246856, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bool});
        int i3 = IEngagementSignalsCallback_Parcel + 97;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return disclaimer;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = (DigitalAccountHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 23;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackDefault(digitalAccountHomeViewModel);
        }
        ICustomTabsCallbackDefault(digitalAccountHomeViewModel);
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        FlutterError(-1483672743, 1483672743, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    public final SingleLiveEvent<Unit> IPostMessageService_Parcel() {
        return (SingleLiveEvent) FlutterError(883357674, -883357642, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    public final MutableLiveData<DigitalAccountHomeState.ShowBalance> ICustomTabsServiceStubProxy() {
        return (MutableLiveData) FlutterError(-1623159799, 1623159812, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    public final SingleLiveEvent<InfoSheetVO> IEngagementSignalsCallback() {
        return (SingleLiveEvent) FlutterError(-1828766534, 1828766561, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        FlutterError(1186919881, -1186919861, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final Unit ICustomTabsCallback(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        return (Unit) FlutterError(-1378041302, 1378041330, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplBase5() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (SingleLiveEvent) FlutterError(1251469053, -1251469027, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private static final DigitalAccountHomeState.Disclaimer FlutterError(Boolean bool) {
        return (DigitalAccountHomeState.Disclaimer) FlutterError(-307246842, 307246856, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bool});
    }

    private final void MediaBrowserCompatMediaBrowserImplBase() {
        FlutterError(191798008, -191797999, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ShowClipboardBannerVO showClipboardBannerVO) {
        return (Unit) FlutterError(-276816700, 276816718, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, showClipboardBannerVO});
    }

    private static final MutableLiveData MediaBrowserCompatMediaBrowserImplApi26() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (MutableLiveData) FlutterError(307099957, -307099945, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        FlutterError(-1344604582, 1344604583, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final SingleLiveEvent MediaBrowserCompatMediaBrowserImplApi212() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (SingleLiveEvent) FlutterError(-1995654721, 1995654723, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private static final Unit MediaBrowserCompatMediaBrowserImplApi213() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (Unit) FlutterError(-683490250, 683490290, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private final void FlutterError(DigitalAccountHomeAction.OnShortcut p0) {
        FlutterError(1456959087, -1456959056, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void ColorUtils(ServiceNavigationAction p0) {
        FlutterError(-2125759638, 2125759653, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void FlutterError(DigitalAccountHomeAction.OnDisclaimer p0) {
        FlutterError(-1759590956, 1759590991, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, p0});
    }

    private static final Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, String str) {
        return (Unit) FlutterError(855605999, -855605963, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, str});
    }

    private static final Unit WakelockPlusApiCodec(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        return (Unit) FlutterError(-1393353659, 1393353696, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    private final void IsEnabledMessageCompanion(OnBankCardAction p0) {
        FlutterError(-1047860814, 1047860822, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void MediaBrowserCompatMediaBrowserImplApi211() {
        FlutterError(748673793, -748673769, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this});
    }

    private static final DigitalAccountHomeState.NavigateBy.Deeplink FlutterError(String str) {
        return (DigitalAccountHomeState.NavigateBy.Deeplink) FlutterError(-1309599558, 1309599587, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{str});
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        return (Unit) FlutterError(1887839896, -1887839892, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, th});
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        FlutterError(181984887, -181984857, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final DigitalAccountState ColorUtilsCompanion(Unit unit, DigitalAccountState digitalAccountState, InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio, Overdraft overdraft) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 107;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(unit, "");
        Intrinsics.checkNotNullParameter(digitalAccountState, "");
        if (i3 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountWidgetPortfolio, "");
            Intrinsics.checkNotNullParameter(overdraft, "");
            int i4 = 7 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountWidgetPortfolio, "");
            Intrinsics.checkNotNullParameter(overdraft, "");
        }
        return digitalAccountState;
    }

    private static final SingleLiveEvent MediaBrowserCompat() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (SingleLiveEvent) FlutterError(195866753, -195866736, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private final boolean MediaBrowserCompatCallbackHandler() {
        return ((Boolean) FlutterError(-1246310152, 1246310191, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this})).booleanValue();
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        FlutterError(2129543914, -2129543880, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final SingleLiveEvent IconCompatParcelizer() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (SingleLiveEvent) FlutterError(1399608455, -1399608444, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    private static final MutableLiveData write() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (MutableLiveData) FlutterError(1748593512, -1748593471, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    static {
        int i = IEngagementSignalsCallbackStubProxy + 69;
        IEngagementSignalsCallbackStub = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 95;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService_Parcel(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageService + 13;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ToggleMessage(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 59;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(digitalAccountHomeViewModel);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        int i5 = IEngagementSignalsCallback_Parcel + 21;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return unit_BOUNDARY;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 67;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountHomeViewModel, z);
        int i4 = IPostMessageService + 109;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 61;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(1186919881, -1186919861, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
        } else {
            FlutterError(1186919881, -1186919861, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
            int i3 = 77 / 0;
        }
    }

    public static /* synthetic */ CompletableSource ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 9;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            ITrustedWebActivityCallback(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        CompletableSource completableSourceITrustedWebActivityCallback = ITrustedWebActivityCallback(function1, obj);
        int i3 = IEngagementSignalsCallback_Parcel + 5;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceITrustedWebActivityCallback;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 83;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(-1378041302, 1378041330, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
        }
        int i3 = 41 / 0;
        return (Unit) FlutterError(-1378041302, 1378041330, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    public static /* synthetic */ ShowClipboardBannerVO _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 63;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ShowClipboardBannerVO showClipboardBannerVOIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = IPostMessageService + 53;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return showClipboardBannerVOIEngagementSignalsCallback_Parcel;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 113;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy(function1, obj);
        int i4 = IEngagementSignalsCallback_Parcel + 87;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
    }

    public static /* synthetic */ Unit ICustomTabsCallbackStub() {
        Unit unitMediaBrowserCompatItemCallbackItemCallbackApi23;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 125;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            unitMediaBrowserCompatItemCallbackItemCallbackApi23 = MediaBrowserCompatItemCallbackItemCallbackApi23();
            int i3 = 57 / 0;
        } else {
            unitMediaBrowserCompatItemCallbackItemCallbackApi23 = MediaBrowserCompatItemCallbackItemCallbackApi23();
        }
        int i4 = IPostMessageService + 63;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitMediaBrowserCompatItemCallbackItemCallbackApi23;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountState ColorUtils(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 115;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountState digitalAccountStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(function4, obj, obj2, obj3, obj4);
        int i4 = IPostMessageService + 19;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountStateIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit WakelockPlusApi(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        return (Unit) FlutterError(1618807421, -1618807416, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 115;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(181984887, -181984857, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = IPostMessageService + 97;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    public static /* synthetic */ MutableLiveData ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 97;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage3 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage4 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        MutableLiveData mutableLiveData = (MutableLiveData) FlutterError(307099957, -307099945, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage3, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage4, new Object[0]);
        int i3 = IEngagementSignalsCallback_Parcel + 57;
        IPostMessageService = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 64 / 0;
        }
        return mutableLiveData;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 21;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt(digitalAccountHomeViewModel, th);
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt(digitalAccountHomeViewModel, th);
        int i3 = IEngagementSignalsCallback_Parcel + 59;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, String str) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 35;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(855605999, -855605963, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, str});
        }
        Object[] objArr = {digitalAccountHomeViewModel, str};
        int i3 = 77 / 0;
        return (Unit) FlutterError(855605999, -855605963, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr);
    }

    public static /* synthetic */ MutableLiveData ICustomTabsService() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 91;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataAudioAttributesCompatParcelizer = AudioAttributesCompatParcelizer();
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return mutableLiveDataAudioAttributesCompatParcelizer;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, List list) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 31;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountHomeViewModel, list);
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 57;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeViewModel, bool);
        int i4 = IPostMessageService + 15;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 97;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            MediaBrowserCompatMediaBrowserImplBase2();
            throw null;
        }
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImplBase2 = MediaBrowserCompatMediaBrowserImplBase2();
        int i3 = IPostMessageService + 47;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 68 / 0;
        }
        return singleLiveEventMediaBrowserCompatMediaBrowserImplBase2;
    }

    public static /* synthetic */ ShowClipboardBannerVO IsEnabledMessageCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ClipboardData clipboardData) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 89;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(digitalAccountHomeViewModel, clipboardData);
        }
        ColorUtils(digitalAccountHomeViewModel, clipboardData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountHomeState.ToggleEye WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IEngagementSignalsCallback(function1, obj);
            obj2.hashCode();
            throw null;
        }
        DigitalAccountHomeState.ToggleEye toggleEyeIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        int i3 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return toggleEyeIEngagementSignalsCallback;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountHomeState.Disclaimer WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (DigitalAccountHomeState.Disclaimer) FlutterError(1199865959, -1199865940, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj});
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountHomeViewModel digitalAccountHomeViewModel, String str) {
        return (Unit) FlutterError(763627158, -763627125, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, str});
    }

    public static /* synthetic */ Unit CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 105;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            return (Unit) FlutterError(-683490250, 683490290, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
        }
        int iIsEnabledMessage3 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage4 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ICustomTabsCallbackDefault() {
        Unit unitMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 109;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            unitMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1();
            int i3 = 35 / 0;
        } else {
            unitMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1();
        }
        int i4 = IPostMessageService + 53;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 95;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataRemoteActionCompatParcelizer = RemoteActionCompatParcelizer();
        int i4 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataRemoteActionCompatParcelizer;
    }

    public static /* synthetic */ MutableLiveData ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 73;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection();
        int i4 = IPostMessageService + 91;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataMediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection;
        }
        throw null;
    }

    public static /* synthetic */ LastTransactionsStateObservableWrapper WakelockPlusApiCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 125;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(digitalAccountHomeViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapperWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(digitalAccountHomeViewModel);
        int i3 = IPostMessageService + 23;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 59 / 0;
        }
        return lastTransactionsStateObservableWrapperWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ SingleLiveEvent _CREATION() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 119;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            MediaBrowserCompatMediaBrowserImplApi216();
            throw null;
        }
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImplApi216 = MediaBrowserCompatMediaBrowserImplApi216();
        int i3 = IPostMessageService + 43;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
        return singleLiveEventMediaBrowserCompatMediaBrowserImplApi216;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 25;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStub(function1, obj);
        int i4 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean IsEnabledMessage(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 87;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(digitalAccountState);
        int i4 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        int i4 = IPostMessageService + 55;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 5;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            INotificationSideChannelStubProxy();
            throw null;
        }
        SingleLiveEvent singleLiveEventINotificationSideChannelStubProxy = INotificationSideChannelStubProxy();
        int i3 = IPostMessageService + 85;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 61 / 0;
        }
        return singleLiveEventINotificationSideChannelStubProxy;
    }

    public static /* synthetic */ DigitalAccountState FlutterError(Unit unit, DigitalAccountState digitalAccountState, InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio, Overdraft overdraft) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountState digitalAccountStateColorUtilsCompanion = ColorUtilsCompanion(unit, digitalAccountState, investmentAccountWidgetPortfolio, overdraft);
        int i4 = IPostMessageService + 39;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountStateColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 39;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(-1393353659, 1393353696, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
        }
        int i3 = 58 / 0;
        return (Unit) FlutterError(-1393353659, 1393353696, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        return (Unit) FlutterError(155872645, -155872638, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    public static /* synthetic */ MutableLiveData WakelockPlusApiCodec() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (MutableLiveData) FlutterError(2120933836, -2120933814, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    public static /* synthetic */ void ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 97;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(digitalAccountHomeViewModel);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 63;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            return (SingleLiveEvent) FlutterError(-1995654721, 1995654723, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
        }
        int iIsEnabledMessage3 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage4 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountHomeState.NavigateBy.Deeplink Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 29;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeState.NavigateBy.Deeplink deeplinkICustomTabsServiceDefault = ICustomTabsServiceDefault(function1, obj);
        int i4 = IEngagementSignalsCallback_Parcel + 13;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return deeplinkICustomTabsServiceDefault;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 27;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImplBase6 = MediaBrowserCompatMediaBrowserImplBase6();
        int i4 = IPostMessageService + 107;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return singleLiveEventMediaBrowserCompatMediaBrowserImplBase6;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 51;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(1887839896, -1887839892, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, th});
        }
        Object[] objArr = {digitalAccountHomeViewModel, th};
        int i3 = 65 / 0;
        return (Unit) FlutterError(1887839896, -1887839892, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr);
    }

    public static /* synthetic */ DigitalAccountHomeState.NavigateBy.Deeplink IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 91;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeState.NavigateBy.Deeplink deeplink = (DigitalAccountHomeState.NavigateBy.Deeplink) FlutterError(-1309599558, 1309599587, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{str});
        int i4 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return deeplink;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 23;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i4 = IPostMessageService + 91;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unitICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ MutableLiveData WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage3 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage4 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        MutableLiveData mutableLiveData = (MutableLiveData) FlutterError(1748593512, -1748593471, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage3, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage4, new Object[0]);
        int i3 = IPostMessageService + 41;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 58 / 0;
        }
        return mutableLiveData;
    }

    public static /* synthetic */ MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return AudioAttributesImplApi26Parcelizer();
        }
        AudioAttributesImplApi26Parcelizer();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            MediaBrowserCompatMediaBrowserImpl();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImpl = MediaBrowserCompatMediaBrowserImpl();
        int i3 = IEngagementSignalsCallback_Parcel + 65;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventMediaBrowserCompatMediaBrowserImpl;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 79;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(digitalAccountHomeViewModel, digitalAccountState);
        }
        IsEnabledMessageCompanion(digitalAccountHomeViewModel, digitalAccountState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 37;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) FlutterError(1251469053, -1251469027, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
        int i4 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 37;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        int i4 = IEngagementSignalsCallback_Parcel + 5;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (SingleLiveEvent) FlutterError(1908543876, -1908543838, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        SingleLiveEvent singleLiveEventMediaBrowserCompatCustomActionCallback;
        int i = 2 % 2;
        int i2 = IPostMessageService + 59;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEventMediaBrowserCompatCustomActionCallback = MediaBrowserCompatCustomActionCallback();
            int i3 = 34 / 0;
        } else {
            singleLiveEventMediaBrowserCompatCustomActionCallback = MediaBrowserCompatCustomActionCallback();
        }
        int i4 = IPostMessageService + 53;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventMediaBrowserCompatCustomActionCallback;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsService = ICustomTabsService(function1, obj);
        int i4 = IPostMessageService + 29;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return zICustomTabsService;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 19;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventMediaBrowserCompatMediaBrowserImplBase3 = MediaBrowserCompatMediaBrowserImplBase3();
        int i4 = IPostMessageService + 87;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventMediaBrowserCompatMediaBrowserImplBase3;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Overdraft overdraft) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 53;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(digitalAccountHomeViewModel, overdraft);
        int i4 = IPostMessageService + 35;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        return (Unit) FlutterError(-810042549, 810042565, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel});
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 15;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) FlutterError(1399608455, -1399608444, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
        int i4 = IEngagementSignalsCallback_Parcel + 69;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 83;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStub(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 93;
        IPostMessageService = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            FlutterError(-1344604582, 1344604583, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr);
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        FlutterError(-1344604582, 1344604583, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr);
        int i3 = IPostMessageService + 39;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 73;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        int i4 = IPostMessageService + 105;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ BehaviorSubject FlutterError() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        return (BehaviorSubject) FlutterError(-1196394058, 1196394081, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
    }

    public static /* synthetic */ DigitalAccountHomeState.ToggleEye IsEnabledMessageCompanion(Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeState.ToggleEye toggleEyeIsEnabledMessage = IsEnabledMessage(bool);
        int i4 = IPostMessageService + 69;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return toggleEyeIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Overdraft overdraft) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 119;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(digitalAccountHomeViewModel, overdraft);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeViewModel, overdraft);
        int i3 = IPostMessageService + 77;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 10 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountHomeViewModel digitalAccountHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 93;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(digitalAccountHomeViewModel, th);
        int i4 = IPostMessageService + 111;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ DigitalAccountHomeState.Disclaimer ColorUtilsCompanion(Boolean bool) {
        return (DigitalAccountHomeState.Disclaimer) FlutterError(-2026224940, 2026224946, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{bool});
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 25;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(digitalAccountHomeViewModel);
        int i4 = IPostMessageService + 81;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ CompletableSource FlutterError(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ShowClipboardBannerVO showClipboardBannerVO) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 27;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(digitalAccountHomeViewModel, showClipboardBannerVO);
        int i4 = IPostMessageService + 113;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountHomeViewModel digitalAccountHomeViewModel, ShowClipboardBannerVO showClipboardBannerVO) {
        return (Unit) FlutterError(1100580502, -1100580492, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{digitalAccountHomeViewModel, showClipboardBannerVO});
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 71;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventINotificationSideChannelStub = INotificationSideChannelStub();
        int i4 = IPostMessageService + 93;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventINotificationSideChannelStub;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountHomeViewModel digitalAccountHomeViewModel, InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 49;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeViewModel, investmentAccountWidgetPortfolio);
        int i4 = IEngagementSignalsCallback_Parcel + 1;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[ElegibilityStatus.values().length];
            try {
                iArr[ElegibilityStatus.ACTIVE.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ElegibilityStatus.OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ElegibilityStatus.CANCELED.ordinal()] = 3;
                int i = ColorUtils + 39;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ElegibilityStatus.REQUESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 37;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 43;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        int i4 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 37;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        int iIsEnabledMessage2 = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) FlutterError(195866753, -195866736, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), iIsEnabledMessage2, new Object[0]);
        int i4 = IPostMessageService + 5;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }
}
