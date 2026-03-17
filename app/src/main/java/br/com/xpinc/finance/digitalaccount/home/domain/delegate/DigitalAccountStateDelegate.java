package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState;
import br.com.xpinc.finance.digitalaccount.home.domain.model.FutureEntriesBalance;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceResult;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableTransformer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 B2\u00020\u0001:\u0003BCDB5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0013\u0010\u0018J'\u0010\u0019\u001a\u001a\u0012\b\u0012\u0006*\u00020\n0\n*\f\u0012\b\u0012\u0006*\u00020\n0\n0\u00160\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010.R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00102R \u0010!\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00102R,\u00107\u001a\u001a\u0012\b\u0012\u0006*\u00020505*\f\u0012\b\u0012\u0006*\u000205050\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00106R,\u0010)\u001a\u001a\u0012\b\u0012\u0006*\u00020808*\f\u0012\b\u0012\u0006*\u000208080\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R,\u0010:\u001a\u001a\u0012\b\u0012\u0006*\u00020909*\f\u0012\b\u0012\u0006*\u000209090\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00106R,\u0010'\u001a\u001a\u0012\b\u0012\u0006*\u00020\n0\n*\f\u0012\b\u0012\u0006*\u00020\n0\n0\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020>008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00102R,\u0010%\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\b\u0000\u0012\u00020>\u0012\u0006\u0012\u0004\u0018\u00010\u000f0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010AR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "p3", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "FlutterError", "()Lio/reactivex/Flowable;", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent;", "(Lio/reactivex/Observable;)V", "ColorUtils", "()Lio/reactivex/Observable;", "IsEnabledMessage", "CoroutineDebuggingKt", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "_CREATION", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApiCodec", "Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ForceUpdate;", "_BOUNDARY", "Lio/reactivex/subjects/PublishSubject;", "WakelockPlusApiCompanioncodec2", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "", "Z", "ToggleMessage", "Lio/reactivex/FlowableTransformer;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$ForceUpdateResult;", "Lio/reactivex/FlowableTransformer;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveFirebase;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "Lio/reactivex/Flowable;", "ArtificialStackFrames", "", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveDigitalAccountState;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "ICustomTabsCallback", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result;", "ICustomTabsCallbackDefault", "Lio/reactivex/functions/BiFunction;", "Lio/reactivex/functions/BiFunction;", "Companion", "Intent", "Result"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountStateDelegate implements IDigitalAccountStateDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsService = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final BiFunction<DigitalAccountState, ? super Result, DigitalAccountState> _BOUNDARY;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Flowable<AccountBalanceResult> ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Flowable<Double> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final IDigitalAccountHomeRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FlowableTransformer<Intent.ObserveFirebase, Result.FirebaseResult> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Flowable<DigitalAccountState> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FlowableTransformer<Intent.ObserveDigitalAccountState, Result.DigitalAccountStateResult> ICustomTabsCallback;
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FlowableTransformer<Intent, Result> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Flowable<FutureEntriesBalance> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final FlowableTransformer<Intent.ForceUpdate, Result.ForceUpdateResult> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final PublishSubject<Intent> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final PublishSubject<Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Flowable<LastTransactionsState> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final PublishSubject<Unit> Messages_gKt;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final PublishSubject<Intent.ForceUpdate> IsEnabledMessage;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        PublishSubject<Intent.ForceUpdate> publishSubject;
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i2;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i2 | i3 | i4);
        int i13 = i11 | i12;
        int i14 = i10 | i3;
        int i15 = i3 + i4 + i6 + (112060874 * i) + ((-1891258303) * i5);
        int i16 = i15 * i15;
        int i17 = ((i3 * (-1669307009)) - 1771304782) + (i4 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + ((-1669306445) * i6) + ((-1582645698) * i) + ((-198941581) * i5) + (i16 * (-203030528));
        switch ((i3 * 1286644997) + 1783103488 + (1286644997 * i4) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i6) + ((-1427111936) * i) + (1712848896 * i5) + (159514624 * i16) + (i17 * i17 * (-2008154112))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
                int i18 = 2 % 2;
                int i19 = ICustomTabsService + 71;
                ICustomTabsCallbackDefault = i19 % 128;
                if (i19 % 2 != 0) {
                    digitalAccountStateDelegate.ToggleMessage = false;
                    publishSubject = digitalAccountStateDelegate.IsEnabledMessage;
                } else {
                    digitalAccountStateDelegate.ToggleMessage = true;
                    publishSubject = digitalAccountStateDelegate.IsEnabledMessage;
                }
                publishSubject.onNext(Intent.ForceUpdate.INSTANCE);
                return null;
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i20 = 2 % 2;
                int i21 = ICustomTabsCallbackDefault + 23;
                ICustomTabsService = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                DigitalAccountState digitalAccountState = (DigitalAccountState) function1.invoke(obj);
                int i23 = ICustomTabsService + 87;
                ICustomTabsCallbackDefault = i23 % 128;
                int i24 = i23 % 2;
                return digitalAccountState;
            case 12:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i25 = 2 % 2;
                int i26 = ICustomTabsCallbackDefault + 95;
                ICustomTabsService = i26 % 128;
                int i27 = i26 % 2;
                Result.FirebaseResult firebaseResultICustomTabsService_Parcel = ICustomTabsService_Parcel(function12, obj2);
                int i28 = ICustomTabsCallbackDefault + 103;
                ICustomTabsService = i28 % 128;
                int i29 = i28 % 2;
                return firebaseResultICustomTabsService_Parcel;
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 14:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                AccountBalanceResult accountBalanceResult = (AccountBalanceResult) objArr[0];
                Double d = (Double) objArr[1];
                FutureEntriesBalance futureEntriesBalance = (FutureEntriesBalance) objArr[2];
                LastTransactionsState lastTransactionsState = (LastTransactionsState) objArr[3];
                int i30 = 2 % 2;
                Intrinsics.checkNotNullParameter(accountBalanceResult, "");
                Intrinsics.checkNotNullParameter(d, "");
                Intrinsics.checkNotNullParameter(futureEntriesBalance, "");
                Intrinsics.checkNotNullParameter(lastTransactionsState, "");
                DigitalAccountState digitalAccountState2 = new DigitalAccountState(accountBalanceResult, d.doubleValue(), futureEntriesBalance, lastTransactionsState, false, false, null, 112, null);
                int i31 = ICustomTabsCallbackDefault + 69;
                ICustomTabsService = i31 % 128;
                int i32 = i31 % 2;
                return digitalAccountState2;
            case 17:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public DigitalAccountStateDelegate(IDigitalAccountHomeRepository iDigitalAccountHomeRepository, CustomerCache customerCache, SchedulerFacade schedulerFacade, ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState> responseToStateMapper) {
        Intrinsics.checkNotNullParameter(iDigitalAccountHomeRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(responseToStateMapper, "");
        this.ColorUtilsCompanion = iDigitalAccountHomeRepository;
        this.IsEnabledMessageCompanion = customerCache;
        this.ColorUtils = schedulerFacade;
        this.FlutterError = responseToStateMapper;
        PublishSubject<Intent.ForceUpdate> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.IsEnabledMessage = publishSubjectIsEnabledMessage;
        PublishSubject<Unit> publishSubjectIsEnabledMessage2 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage2, "");
        this.Messages_gKt = publishSubjectIsEnabledMessage2;
        PublishSubject<Unit> publishSubjectIsEnabledMessage3 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage3, "");
        this.WakelockPlusApi = publishSubjectIsEnabledMessage3;
        PublishSubject<Intent> publishSubjectIsEnabledMessage4 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage4, "");
        this.ToggleMessageCompanion = publishSubjectIsEnabledMessage4;
        this.WakelockPlusApiCompanion = new FlowableTransformer() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda33
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.FlowableTransformer
            public final Publisher apply(Flowable flowable) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 93;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtils, flowable}, PigeonApiWebResourceError.ColorUtils(), -589004706, 589004709, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                int i3 = 68 / 0;
                return (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtils, flowable}, PigeonApiWebResourceError.ColorUtils(), -589004706, 589004709, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            }
        };
        this.WakelockPlusApiCodec = new FlowableTransformer() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.FlowableTransformer
            public final Publisher apply(Flowable flowable) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Publisher publisherColorUtilsCompanion = DigitalAccountStateDelegate.ColorUtilsCompanion(this.FlutterError, flowable);
                int i4 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return publisherColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        this.ArtificialStackFrames = iDigitalAccountHomeRepository.Messages_gKt().distinctUntilChanged().toFlowable(BackpressureStrategy.LATEST);
        Observable<Unit> observableStartWith = publishSubjectIsEnabledMessage3.startWith(Unit.INSTANCE);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda42
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 29;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ObservableSource observableSourceFlutterError = DigitalAccountStateDelegate.FlutterError(this.ColorUtilsCompanion, (Unit) obj);
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 60 / 0;
                }
                return observableSourceFlutterError;
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = observableStartWith.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda43
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ObservableSource observableSourceWakelockPlusApiCompanioncodec2 = DigitalAccountStateDelegate.WakelockPlusApiCompanioncodec2(function1, obj);
                int i4 = ColorUtils + 29;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return observableSourceWakelockPlusApiCompanioncodec2;
                }
                throw null;
            }
        }).toFlowable(BackpressureStrategy.LATEST);
        Observable<FutureEntriesBalanceResult> observableDistinctUntilChanged = iDigitalAccountHomeRepository.WakelockPlusApi().distinctUntilChanged();
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                String strIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage((FutureEntriesBalanceResult) obj);
                int i4 = ColorUtilsCompanion + 11;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return strIsEnabledMessage;
            }
        };
        Observable<R> map = observableDistinctUntilChanged.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String str = (String) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function12, obj}, PigeonApiWebResourceError.ColorUtils(), -152455815, 152455817, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i4 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return str;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                FutureEntriesBalance futureEntriesBalanceColorUtilsCompanion = DigitalAccountStateDelegate.ColorUtilsCompanion((String) obj);
                int i4 = ColorUtilsCompanion + 115;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return futureEntriesBalanceColorUtilsCompanion;
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = map.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    DigitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(function13, obj);
                    throw null;
                }
                FutureEntriesBalance futureEntriesBalanceWakelockPlusApiCompanionExternalSyntheticLambda1 = DigitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(function13, obj);
                int i3 = FlutterError + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return futureEntriesBalanceWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }).toFlowable(BackpressureStrategy.LATEST);
        Observable<LastTransactionsState> observableColorUtils = ColorUtils();
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ObservableSource observableSourceIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Unit) obj);
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return observableSourceIsEnabledMessageCompanion;
            }
        };
        this.WakelockPlusApiCompanioncodec2 = observableColorUtils.mergeWith(publishSubjectIsEnabledMessage2.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Function1 function15 = function14;
                if (i3 == 0) {
                    return DigitalAccountStateDelegate._CREATION(function15, obj);
                }
                DigitalAccountStateDelegate._CREATION(function15, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        })).toFlowable(BackpressureStrategy.LATEST);
        this.ICustomTabsCallback = new FlowableTransformer() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda38
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.FlowableTransformer
            public final Publisher apply(Flowable flowable) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DigitalAccountStateDelegate digitalAccountStateDelegate = this.IsEnabledMessageCompanion;
                if (i3 != 0) {
                    return DigitalAccountStateDelegate.FlutterError(digitalAccountStateDelegate, flowable);
                }
                DigitalAccountStateDelegate.FlutterError(digitalAccountStateDelegate, flowable);
                throw null;
            }
        };
        this.ICustomTabsCallbackDefault = new FlowableTransformer() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda39
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.FlowableTransformer
            public final Publisher apply(Flowable flowable) {
                Publisher publisher;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    publisher = (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtils, flowable}, PigeonApiWebResourceError.ColorUtils(), 823675180, -823675171, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    int i3 = 40 / 0;
                } else {
                    publisher = (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtils, flowable}, PigeonApiWebResourceError.ColorUtils(), 823675180, -823675171, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                int i4 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 91 / 0;
                }
                return publisher;
            }
        };
        this._BOUNDARY = new BiFunction() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda40
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DigitalAccountState digitalAccountStateIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage(this.IsEnabledMessageCompanion, (DigitalAccountState) obj, (DigitalAccountStateDelegate.Result) obj2);
                if (i3 == 0) {
                    int i4 = 13 / 0;
                }
                return digitalAccountStateIsEnabledMessage;
            }
        };
        this.CoroutineDebuggingKt = IsEnabledMessage();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent;", "", "<init>", "()V", "ForceUpdate", "ObserveDigitalAccountState", "ObserveFirebase", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ForceUpdate;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveDigitalAccountState;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveFirebase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class Intent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ForceUpdate;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ForceUpdate extends Intent {
            private static int ColorUtils = 0;
            public static final ForceUpdate INSTANCE = new ForceUpdate();
            private static int IsEnabledMessage = 1;

            private ForceUpdate() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 115;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 62 / 0;
                }
            }
        }

        private Intent() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveDigitalAccountState;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ObserveDigitalAccountState extends Intent {
            private static int FlutterError = 1;
            public static final ObserveDigitalAccountState INSTANCE = new ObserveDigitalAccountState();
            private static int IsEnabledMessage;

            private ObserveDigitalAccountState() {
                super(null);
            }

            static {
                int i = FlutterError + 23;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent$ObserveFirebase;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Intent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ObserveFirebase extends Intent {
            private static int FlutterError = 1;
            public static final ObserveFirebase INSTANCE = new ObserveFirebase();
            private static int IsEnabledMessage;

            private ObserveFirebase() {
                super(null);
            }

            static {
                int i = FlutterError + 113;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ Intent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result;", "", "<init>", "()V", "ForceUpdateResult", "FirebaseResult", "DigitalAccountStateResult", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$ForceUpdateResult;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class Result {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$ForceUpdateResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ForceUpdateResult extends Result {
            private static int ColorUtilsCompanion = 1;
            public static final ForceUpdateResult INSTANCE = new ForceUpdateResult();
            private static int IsEnabledMessage;

            private ForceUpdateResult() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 9;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        private Result() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result;", "<init>", "()V", "Success", "Failure", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult$Failure;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class FirebaseResult extends Result {

            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult$Success;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Success extends FirebaseResult {
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
                private final String ColorUtilsCompanion;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Success(String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "");
                    this.ColorUtilsCompanion = str;
                }

                public final String toString() {
                    int i = 2 % 2;
                    String str = this.ColorUtilsCompanion;
                    StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
                    sb.append(str);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = IsEnabledMessage + 91;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 != 0) {
                        return string;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 101;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = this.ColorUtilsCompanion.hashCode();
                    int i4 = IsEnabledMessage + 11;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 92 / 0;
                    }
                    return iHashCode;
                }

                public final boolean equals(Object p0) {
                    int i = 2 % 2;
                    if (this == p0) {
                        int i2 = IsEnabledMessage + 121;
                        ColorUtils = i2 % 128;
                        int i3 = i2 % 2;
                        return true;
                    }
                    if (!(p0 instanceof Success)) {
                        return false;
                    }
                    if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((Success) p0).ColorUtilsCompanion)) {
                        int i4 = IsEnabledMessage + 5;
                        ColorUtils = i4 % 128;
                        int i5 = i4 % 2;
                        return true;
                    }
                    int i6 = IsEnabledMessage + 95;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return false;
                }
            }

            private FirebaseResult() {
                super(null);
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult$Failure;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$FirebaseResult;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/Throwable;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Failure extends FirebaseResult {
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final Throwable ColorUtils;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Failure(Throwable th) {
                    super(null);
                    Intrinsics.checkNotNullParameter(th, "");
                    this.ColorUtils = th;
                }

                public final String toString() {
                    int i = 2 % 2;
                    Throwable th = this.ColorUtils;
                    StringBuilder sb = new StringBuilder("Failure(ColorUtils=");
                    sb.append(th);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = IsEnabledMessage + 39;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 47;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = this.ColorUtils.hashCode();
                    if (i3 == 0) {
                        int i4 = 79 / 0;
                    }
                    return iHashCode;
                }

                public final boolean equals(Object p0) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 45;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 == 0) {
                        throw null;
                    }
                    if (this == p0) {
                        return true;
                    }
                    if (!(p0 instanceof Failure)) {
                        return false;
                    }
                    if (Intrinsics.areEqual(this.ColorUtils, ((Failure) p0).ColorUtils)) {
                        return true;
                    }
                    int i3 = IsEnabledMessage + 15;
                    ColorUtils = i3 % 128;
                    return i3 % 2 == 0;
                }
            }

            public /* synthetic */ FirebaseResult(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result;", "<init>", "()V", "Loading", "Success", "Failure", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Failure;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Loading;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class DigitalAccountStateResult extends Result {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Loading;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Loading extends DigitalAccountStateResult {
                private static int ColorUtils = 0;
                public static final Loading INSTANCE = new Loading();
                private static int IsEnabledMessage = 1;

                private Loading() {
                    super(null);
                }

                static {
                    int i = ColorUtils + 37;
                    IsEnabledMessage = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            private DigitalAccountStateResult() {
                super(null);
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Success;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Success extends DigitalAccountStateResult {
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;
                private final DigitalAccountState ColorUtils;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Success(DigitalAccountState digitalAccountState) {
                    super(null);
                    Intrinsics.checkNotNullParameter(digitalAccountState, "");
                    this.ColorUtils = digitalAccountState;
                }

                public final String toString() {
                    int i = 2 % 2;
                    DigitalAccountState digitalAccountState = this.ColorUtils;
                    StringBuilder sb = new StringBuilder("Success(ColorUtils=");
                    sb.append(digitalAccountState);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = FlutterError + 91;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion + 107;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    DigitalAccountState digitalAccountState = this.ColorUtils;
                    if (i3 == 0) {
                        return digitalAccountState.hashCode();
                    }
                    digitalAccountState.hashCode();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final DigitalAccountState ColorUtilsCompanion() {
                    int i = 2 % 2;
                    int i2 = ColorUtilsCompanion;
                    int i3 = i2 + 107;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    DigitalAccountState digitalAccountState = this.ColorUtils;
                    int i5 = i2 + 29;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        return digitalAccountState;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final boolean equals(Object p0) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 119;
                    ColorUtilsCompanion = i2 % 128;
                    Object obj = null;
                    if (i2 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    if (this == p0) {
                        return true;
                    }
                    if (!(p0 instanceof Success) || !Intrinsics.areEqual(this.ColorUtils, ((Success) p0).ColorUtils)) {
                        return false;
                    }
                    int i3 = FlutterError + 103;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return true;
                    }
                    obj.hashCode();
                    throw null;
                }
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Failure;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate$Result$DigitalAccountStateResult;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class Failure extends DigitalAccountStateResult {
                private static int ColorUtils = 1;
                private static int FlutterError;

                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
                private final Throwable FlutterError;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Failure(Throwable th) {
                    super(null);
                    Intrinsics.checkNotNullParameter(th, "");
                    this.FlutterError = th;
                }

                public final String toString() {
                    int i = 2 % 2;
                    Throwable th = this.FlutterError;
                    StringBuilder sb = new StringBuilder("Failure(FlutterError=");
                    sb.append(th);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = FlutterError + 115;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = FlutterError + 93;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = this.FlutterError.hashCode();
                    int i4 = ColorUtils + 83;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return iHashCode;
                }

                public final Throwable IsEnabledMessageCompanion() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 33;
                    int i3 = i2 % 128;
                    FlutterError = i3;
                    int i4 = i2 % 2;
                    Throwable th = this.FlutterError;
                    int i5 = i3 + 77;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 68 / 0;
                    }
                    return th;
                }

                public final boolean equals(Object p0) {
                    int i = 2 % 2;
                    if (this == p0) {
                        return true;
                    }
                    if (!(p0 instanceof Failure)) {
                        return false;
                    }
                    if (Intrinsics.areEqual(this.FlutterError, ((Failure) p0).FlutterError)) {
                        int i2 = ColorUtils + 59;
                        FlutterError = i2 % 128;
                        int i3 = i2 % 2;
                        return true;
                    }
                    int i4 = ColorUtils + 77;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
            }

            public /* synthetic */ DigitalAccountStateResult(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Publisher IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
        }
        int i4 = ICustomTabsCallbackDefault + 71;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return publisher;
    }

    private static final Publisher Messages_gKt(final DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtilsCompanion = DigitalAccountStateDelegate.ColorUtilsCompanion(this.ColorUtilsCompanion, (DigitalAccountStateDelegate.Intent.ForceUpdate) obj);
                int i5 = IsEnabledMessage + 39;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 44 / 0;
                }
                return publisherColorUtilsCompanion;
            }
        };
        Flowable flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherArtificialStackFrames = DigitalAccountStateDelegate.ArtificialStackFrames(function1, obj);
                int i5 = ColorUtilsCompanion + 123;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherArtificialStackFrames;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 103;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return flowableFlatMap;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 67;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            digitalAccountStateDelegate.Messages_gKt.onNext(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        digitalAccountStateDelegate.Messages_gKt.onNext(Unit.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Unit unit;
        DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 85;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            digitalAccountStateDelegate.WakelockPlusApi.onNext(Unit.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            digitalAccountStateDelegate.WakelockPlusApi.onNext(Unit.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsCallbackDefault + 105;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Result.ForceUpdateResult IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Result.ForceUpdateResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result.ForceUpdateResult forceUpdateResult = (Result.ForceUpdateResult) function1.invoke(obj);
        int i3 = 35 / 0;
        return forceUpdateResult;
    }

    private static final Result.ForceUpdateResult IsEnabledMessage(Unit unit) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 123;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(unit, "");
            Result.ForceUpdateResult forceUpdateResult = Result.ForceUpdateResult.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(unit, "");
        Result.ForceUpdateResult forceUpdateResult2 = Result.ForceUpdateResult.INSTANCE;
        int i3 = ICustomTabsCallbackDefault + 95;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return forceUpdateResult2;
    }

    private static final Publisher IsEnabledMessageCompanion(final DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ForceUpdate forceUpdate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(forceUpdate, "");
        Flowable flowableMerge = Flowable.merge(digitalAccountStateDelegate.ColorUtilsCompanion.ColorUtils().toSingleDefault(Unit.INSTANCE).toFlowable(), Flowable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda31
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion(this.FlutterError);
                    int i4 = 80 / 0;
                } else {
                    unitIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion(this.FlutterError);
                }
                int i5 = ColorUtils + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }), Flowable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda32
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = DigitalAccountStateDelegate.FlutterError(this.IsEnabledMessage);
                int i5 = FlutterError + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda34
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountStateDelegate.Result.ForceUpdateResult forceUpdateResultIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion((Unit) obj);
                int i5 = ColorUtilsCompanion + 91;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return forceUpdateResultIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Flowable map = flowableMerge.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                DigitalAccountStateDelegate.Result.ForceUpdateResult forceUpdateResultIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    forceUpdateResultIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage(function1, obj);
                    int i4 = 81 / 0;
                } else {
                    forceUpdateResultIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage(function1, obj);
                }
                int i5 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return forceUpdateResultIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ICustomTabsService + 31;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Publisher IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 31;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 99;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static final Publisher WakelockPlusApiCompanion(final DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda36
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountStateDelegate.FlutterError(this.IsEnabledMessageCompanion, (DigitalAccountStateDelegate.Intent.ObserveFirebase) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherFlutterError = DigitalAccountStateDelegate.FlutterError(this.IsEnabledMessageCompanion, (DigitalAccountStateDelegate.Intent.ObserveFirebase) obj);
                int i4 = ColorUtils + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return publisherFlutterError;
            }
        };
        Flowable flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda37
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherICustomTabsCallbackDefault = DigitalAccountStateDelegate.ICustomTabsCallbackDefault(function1, obj);
                int i5 = ColorUtilsCompanion + 87;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return publisherICustomTabsCallbackDefault;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ICustomTabsService + 69;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return flowableFlatMap;
    }

    private static final String WakelockPlusApi(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        String account;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Customer customerColorUtils = digitalAccountStateDelegate.IsEnabledMessageCompanion.ColorUtils();
        if (customerColorUtils != null) {
            int i2 = ICustomTabsService + 81;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            account = customerColorUtils.getAccount();
        } else {
            int i4 = ICustomTabsService + 43;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            account = null;
        }
        Intrinsics.checkNotNull(account);
        return account;
    }

    private static final Publisher IsEnabledMessage(final DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ObserveFirebase observeFirebase) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(observeFirebase, "");
        Flowable flowableFromCallable = Flowable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    strColorUtils = DigitalAccountStateDelegate.ColorUtils(this.ColorUtilsCompanion);
                    int i4 = 88 / 0;
                } else {
                    strColorUtils = DigitalAccountStateDelegate.ColorUtils(this.ColorUtilsCompanion);
                }
                int i5 = IsEnabledMessageCompanion + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return strColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Publisher publisher = (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (String) obj}, PigeonApiWebResourceError.ColorUtils(), -235618985, 235618995, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i4 = IsEnabledMessage + 65;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return publisher;
            }
        };
        Flowable flowableFlatMap = flowableFromCallable.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisher = (Publisher) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1363786749, -1363786743, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = ColorUtils + 91;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return publisher;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 71;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return flowableFlatMap;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Publisher publisher;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 27;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
            int i3 = 26 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
        }
        int i4 = ICustomTabsCallbackDefault + 121;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 25;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -1985445161, 1985445168, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -1985445161, 1985445168, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i3 = 26 / 0;
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 0 / 0;
        }
    }

    private static final Result.FirebaseResult.Success IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 57;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result.FirebaseResult.Success success = (Result.FirebaseResult.Success) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 39;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return success;
    }

    private static final Publisher ColorUtils(final DigitalAccountStateDelegate digitalAccountStateDelegate, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(str, "");
        Flowable<String> flowableDebounce = digitalAccountStateDelegate.ColorUtilsCompanion.FlutterError(str, "xp").skip(1L).debounce(1L, TimeUnit.SECONDS, digitalAccountStateDelegate.ColorUtils.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<String> flowableDoOnNext = flowableDebounce.doOnNext(new Consumer() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda28
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountStateDelegate.ToggleMessage(function1, obj);
                int i5 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2 digitalAccountStateDelegate$firebaseProcessor$1$1$2$2 = DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2.ColorUtils;
        Flowable flowableCast = flowableDoOnNext.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda29
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = digitalAccountStateDelegate$firebaseProcessor$1$1$2$2;
                if (i4 != 0) {
                    return DigitalAccountStateDelegate.Messages_gKt(function12, obj);
                }
                DigitalAccountStateDelegate.Messages_gKt(function12, obj);
                throw null;
            }
        }).cast(Result.FirebaseResult.class);
        final DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3 digitalAccountStateDelegate$firebaseProcessor$1$1$2$3 = DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3.IsEnabledMessageCompanion;
        Flowable flowableOnErrorReturn = flowableCast.onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda30
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (DigitalAccountStateDelegate.Result.FirebaseResult) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate$firebaseProcessor$1$1$2$3, obj}, PigeonApiWebResourceError.ColorUtils(), -1042465331, 1042465343, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                throw null;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 3;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return flowableOnErrorReturn;
    }

    private static final Result.FirebaseResult ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 7;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result.FirebaseResult firebaseResult = (Result.FirebaseResult) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 81;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 94 / 0;
        }
        return firebaseResult;
    }

    private static final ObservableSource ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final ObservableSource IsEnabledMessage(DigitalAccountStateDelegate digitalAccountStateDelegate, Unit unit) {
        Observable<Double> observable;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 37;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            Intrinsics.checkNotNullParameter(unit, "");
            observable = digitalAccountStateDelegate.ColorUtilsCompanion.IsEnabledMessageCompanion().toObservable();
            int i3 = 18 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
            Intrinsics.checkNotNullParameter(unit, "");
            observable = digitalAccountStateDelegate.ColorUtilsCompanion.IsEnabledMessageCompanion().toObservable();
        }
        int i4 = ICustomTabsCallbackDefault + 85;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return observable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String FlutterError(FutureEntriesBalanceResult futureEntriesBalanceResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 5;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(futureEntriesBalanceResult, "");
        Double amount = futureEntriesBalanceResult.getAmount();
        if (amount != null) {
            int i4 = ICustomTabsCallbackDefault + 103;
            ICustomTabsService = i4 % 128;
            int i5 = i4 % 2;
            String strIsEnabledMessage = FinanceCurrencyExtKt.IsEnabledMessage(amount.doubleValue(), "", Global.HYPHEN);
            if (strIsEnabledMessage != null) {
                return strIsEnabledMessage;
            }
        }
        return "----";
    }

    private static final String IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 11;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 39;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    private static final FutureEntriesBalance FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        FutureEntriesBalance futureEntriesBalance = new FutureEntriesBalance("R$", str);
        int i2 = ICustomTabsService + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return futureEntriesBalance;
    }

    private static final FutureEntriesBalance IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 17;
        ICustomTabsService = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FutureEntriesBalance futureEntriesBalance = (FutureEntriesBalance) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 31;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 != 0) {
            return futureEntriesBalance;
        }
        obj2.hashCode();
        throw null;
    }

    private static final ObservableSource IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 123;
        ICustomTabsService = i2 % 128;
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

    private static final ObservableSource ColorUtilsCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Unit unit) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 65;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(unit, "");
        Observable<LastTransactionsState> observableStartWith = digitalAccountStateDelegate.ColorUtils().startWith(LastTransactionsState.Loading.INSTANCE);
        int i4 = ICustomTabsService + 103;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return observableStartWith;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 105;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ICustomTabsService + 49;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        Flowable flowable = (Flowable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Publisher publisherIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    publisherIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion(this.ColorUtils, (DigitalAccountStateDelegate.Intent.ObserveDigitalAccountState) obj);
                    int i4 = 3 / 0;
                } else {
                    publisherIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion(this.ColorUtils, (DigitalAccountStateDelegate.Intent.ObserveDigitalAccountState) obj);
                }
                int i5 = ColorUtilsCompanion + 73;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountStateDelegate.ToggleMessageCompanion(function1, obj);
                    throw null;
                }
                Publisher publisherToggleMessageCompanion = DigitalAccountStateDelegate.ToggleMessageCompanion(function1, obj);
                int i4 = ColorUtils + 121;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return publisherToggleMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 41;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 80 / 0;
        }
        return flowableFlatMap;
    }

    private static final DigitalAccountState ColorUtilsCompanion(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 103;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function4, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Intrinsics.checkNotNullParameter(obj3, "");
        Intrinsics.checkNotNullParameter(obj4, "");
        DigitalAccountState digitalAccountState = (DigitalAccountState) function4.invoke(obj, obj2, obj3, obj4);
        int i4 = ICustomTabsService + 125;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountState;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result.DigitalAccountStateResult.Success success = (Result.DigitalAccountStateResult.Success) function1.invoke(obj);
        int i4 = ICustomTabsService + 15;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return success;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Result.DigitalAccountStateResult ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result.DigitalAccountStateResult digitalAccountStateResult = (Result.DigitalAccountStateResult) function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 53;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountStateResult;
    }

    private static final Publisher ColorUtilsCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ObserveDigitalAccountState observeDigitalAccountState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(observeDigitalAccountState, "");
        Flowable<AccountBalanceResult> flowable = digitalAccountStateDelegate.ArtificialStackFrames;
        Flowable<Double> flowable2 = digitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Flowable<FutureEntriesBalance> flowable3 = digitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Flowable<LastTransactionsState> flowable4 = digitalAccountStateDelegate.WakelockPlusApiCompanioncodec2;
        final Function4 function4 = new Function4() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountState digitalAccountState = (DigitalAccountState) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{(AccountBalanceResult) obj, (Double) obj2, (FutureEntriesBalance) obj3, (LastTransactionsState) obj4}, PigeonApiWebResourceError.ColorUtils(), 1532358170, -1532358169, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = ColorUtilsCompanion + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountState;
            }
        };
        Flowable flowableCombineLatest = Flowable.combineLatest(flowable, flowable2, flowable3, flowable4, new io.reactivex.functions.Function4() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function4 function42 = function4;
                if (i4 != 0) {
                    return DigitalAccountStateDelegate.ColorUtils(function42, obj, obj2, obj3, obj4);
                }
                DigitalAccountStateDelegate.ColorUtils(function42, obj, obj2, obj3, obj4);
                throw null;
            }
        });
        final DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2 digitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2 = DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2.ColorUtilsCompanion;
        Flowable flowableCast = flowableCombineLatest.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda25
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success successWakelockPlusApiCompanion = DigitalAccountStateDelegate.WakelockPlusApiCompanion(digitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2, obj);
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 97 / 0;
                }
                return successWakelockPlusApiCompanion;
            }
        }).cast(Result.DigitalAccountStateResult.class);
        final DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3 digitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3 = DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3.FlutterError;
        Flowable flowableStartWith = flowableCast.onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda26
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = digitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3;
                if (i4 == 0) {
                    return DigitalAccountStateDelegate.ICustomTabsCallback(function1, obj);
                }
                DigitalAccountStateDelegate.ICustomTabsCallback(function1, obj);
                throw null;
            }
        }).startWith(Result.DigitalAccountStateResult.Loading.INSTANCE);
        int i2 = ICustomTabsCallbackDefault + 57;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return flowableStartWith;
    }

    private static final Publisher IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 117;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Publisher WakelockPlusApi(final DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage(this.FlutterError, (Flowable) obj);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessage;
            }
        };
        Flowable flowablePublish = flowable.publish(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtilsCompanion = DigitalAccountStateDelegate.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 83;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherColorUtilsCompanion;
            }
        });
        int i2 = ICustomTabsCallbackDefault + 79;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return flowablePublish;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher ToggleMessage(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountStateDelegate, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        Flowable flowableCompose = flowable.ofType(Intent.ObserveDigitalAccountState.class).compose(digitalAccountStateDelegate.ICustomTabsCallback);
        Flowable flowableCompose2 = flowable.ofType(Intent.ObserveFirebase.class).compose(digitalAccountStateDelegate.WakelockPlusApiCodec);
        Flowable flowableCompose3 = flowable.ofType(Intent.ForceUpdate.class).compose(digitalAccountStateDelegate.WakelockPlusApiCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda12
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(DigitalAccountStateDelegate.ColorUtils((DigitalAccountStateDelegate.Intent) obj));
                int i5 = FlutterError + 109;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Flowable flowableFilter = flowable.filter(new Predicate() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtils = DigitalAccountStateDelegate.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return zColorUtils;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessageCompanion = DigitalAccountStateDelegate.IsEnabledMessageCompanion((DigitalAccountStateDelegate.Intent) obj);
                int i5 = IsEnabledMessageCompanion + 15;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessageCompanion;
            }
        };
        Flowable flowableMerge = Flowable.merge(flowableCompose, flowableCompose2, flowableCompose3, flowableFilter.flatMap(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherWakelockPlusApiCodec = DigitalAccountStateDelegate.WakelockPlusApiCodec(function12, obj);
                if (i4 != 0) {
                    int i5 = 86 / 0;
                }
                return publisherWakelockPlusApiCodec;
            }
        }));
        int i2 = ICustomTabsCallbackDefault + 25;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return flowableMerge;
    }

    private static final boolean ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ICustomTabsCallbackDefault + 99;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean FlutterError(Intent intent) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 23;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            int i3 = 94 / 0;
            if (intent instanceof Intent.ForceUpdate) {
                return false;
            }
        } else {
            Intrinsics.checkNotNullParameter(intent, "");
            if (intent instanceof Intent.ForceUpdate) {
                return false;
            }
        }
        if (intent instanceof Intent.ObserveFirebase) {
            return false;
        }
        int i4 = ICustomTabsCallbackDefault + 3;
        int i5 = i4 % 128;
        ICustomTabsService = i5;
        int i6 = i4 % 2;
        if (intent instanceof Intent.ObserveDigitalAccountState) {
            return false;
        }
        int i7 = i5 + 25;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    private static final Publisher IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 63;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ICustomTabsService + 121;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static final Publisher IsEnabledMessage(Intent intent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        StringBuilder sb = new StringBuilder("Unknown Intent type: ");
        sb.append(intent);
        Flowable flowableError = Flowable.error(new IllegalArgumentException(sb.toString()));
        int i2 = ICustomTabsCallbackDefault + 117;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return flowableError;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1 A[PHI: r3
      0x00a1: PHI (r3v22 br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Success) = 
      (r3v21 br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Success)
      (r3v28 br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$Result$DigitalAccountStateResult$Success)
     binds: [B:20:0x009f, B:17:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState FlutterError(br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate r15, br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState r16, br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate.Result r17) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate.FlutterError(br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate, br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState, br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$Result):br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState");
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate
    public final Flowable<DigitalAccountState> FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 13;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Observable<Intent> observableMerge = Observable.merge(Observable.just(Intent.ObserveDigitalAccountState.INSTANCE), Observable.just(Intent.ObserveFirebase.INSTANCE), this.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(observableMerge, "");
        ColorUtilsCompanion(observableMerge);
        Flowable<DigitalAccountState> flowable = this.CoroutineDebuggingKt;
        int i4 = ICustomTabsCallbackDefault + 13;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return flowable;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate
    public final void ColorUtilsCompanion() {
        PublishSubject<Intent.ForceUpdate> publishSubject;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 119;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessage = true;
            publishSubject = this.IsEnabledMessage;
        } else {
            this.ToggleMessage = false;
            publishSubject = this.IsEnabledMessage;
        }
        publishSubject.onNext(Intent.ForceUpdate.INSTANCE);
        int i3 = ICustomTabsService + 61;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(Observable<Intent> p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 119;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            p0.subscribe(this.ToggleMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        p0.subscribe(this.ToggleMessageCompanion);
        int i3 = ICustomTabsService + 31;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final LastTransactionsState IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 125;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        LastTransactionsState lastTransactionsState = (LastTransactionsState) function1.invoke(obj);
        int i4 = ICustomTabsService + 13;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return lastTransactionsState;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final LastTransactionsState ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 89;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (LastTransactionsState) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        LastTransactionsState lastTransactionsState = (LastTransactionsState) function1.invoke(obj);
        int i3 = 25 / 0;
        return lastTransactionsState;
    }

    private final Observable<LastTransactionsState> ColorUtils() {
        int i = 2 % 2;
        Observable<LastTransactionsResponse> observable = this.ColorUtilsCompanion.ColorUtilsCompanion().toObservable();
        final DigitalAccountStateDelegate$getLastTransactionsObservable$1 digitalAccountStateDelegate$getLastTransactionsObservable$1 = new DigitalAccountStateDelegate$getLastTransactionsObservable$1(this.FlutterError);
        Observable<R> map = observable.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                LastTransactionsState lastTransactionsState = (LastTransactionsState) DigitalAccountStateDelegate.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate$getLastTransactionsObservable$1, obj}, PigeonApiWebResourceError.ColorUtils(), -78966351, 78966359, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = ColorUtils + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return lastTransactionsState;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        Observable observableCast = map.cast(LastTransactionsState.class);
        Intrinsics.checkExpressionValueIsNotNull(observableCast, "");
        final DigitalAccountStateDelegate$getLastTransactionsObservable$2 digitalAccountStateDelegate$getLastTransactionsObservable$2 = new DigitalAccountStateDelegate$getLastTransactionsObservable$2(this.FlutterError);
        Observable<LastTransactionsState> observableSubscribeOn = observableCast.onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    DigitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountStateDelegate$getLastTransactionsObservable$2, obj);
                    obj2.hashCode();
                    throw null;
                }
                LastTransactionsState lastTransactionsStateWakelockPlusApiCompanionExternalSyntheticLambda0 = DigitalAccountStateDelegate.WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountStateDelegate$getLastTransactionsObservable$2, obj);
                int i4 = ColorUtils + 3;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return lastTransactionsStateWakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                obj2.hashCode();
                throw null;
            }
        }).subscribeOn(this.ColorUtils.ColorUtils());
        int i2 = ICustomTabsService + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return observableSubscribeOn;
    }

    private final Flowable<DigitalAccountState> IsEnabledMessage() {
        int i = 2 % 2;
        Flowable flowableScan = this.ToggleMessageCompanion.toFlowable(BackpressureStrategy.LATEST).compose(this.ICustomTabsCallbackDefault).scan(new DigitalAccountState(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, false, false, null, 127, null), this._BOUNDARY);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountState digitalAccountStateIsEnabledMessage = DigitalAccountStateDelegate.IsEnabledMessage((DigitalAccountState) obj);
                int i5 = FlutterError + 39;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return digitalAccountStateIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        ConnectableFlowable connectableFlowableReplay = flowableScan.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountState digitalAccountStateFlutterError = DigitalAccountStateDelegate.FlutterError(function1, obj);
                int i5 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountStateFlutterError;
            }
        }).distinctUntilChanged().replay(1);
        connectableFlowableReplay.ColorUtils(Functions.IsEnabledMessageCompanion());
        ConnectableFlowable connectableFlowableIsEnabledMessage = RxJavaPlugins.IsEnabledMessage(connectableFlowableReplay);
        Intrinsics.checkNotNullExpressionValue(connectableFlowableIsEnabledMessage, "");
        int i2 = ICustomTabsCallbackDefault + 63;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return connectableFlowableIsEnabledMessage;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        DigitalAccountState digitalAccountState = (DigitalAccountState) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 63;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountState, "");
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = ICustomTabsCallbackDefault + 67;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountState;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(digitalAccountStateDelegate, str);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        int i5 = ICustomTabsService + 77;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return publisherColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        Flowable flowable = (Flowable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApi = WakelockPlusApi(digitalAccountStateDelegate, flowable);
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        return publisherWakelockPlusApi;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 77;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsState lastTransactionsStateIPostMessageServiceDefault = IPostMessageServiceDefault(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 53;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return lastTransactionsStateIPostMessageServiceDefault;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 23;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -452320241, 452320255, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsCallbackDefault + 43;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountStateDelegate digitalAccountStateDelegate = (DigitalAccountStateDelegate) objArr[0];
        Flowable flowable = (Flowable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 125;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherMessages_gKt = Messages_gKt(digitalAccountStateDelegate, flowable);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return publisherMessages_gKt;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 91;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        String strIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = ICustomTabsService + 83;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return strIEngagementSignalsCallback_Parcel;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AccountBalanceResult accountBalanceResult = (AccountBalanceResult) objArr[0];
        Double d = (Double) objArr[1];
        FutureEntriesBalance futureEntriesBalance = (FutureEntriesBalance) objArr[2];
        LastTransactionsState lastTransactionsState = (LastTransactionsState) objArr[3];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 71;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{accountBalanceResult, d, futureEntriesBalance, lastTransactionsState}, PigeonApiWebResourceError.ColorUtils(), 614088235, -614088219, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        throw null;
    }

    private static final Unit ToggleMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -230619921, 230619934, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit WakelockPlusApiCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -564291969, 564291973, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Publisher ICustomTabsServiceStub(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -452320241, 452320255, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private final void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -1985445161, 1985445168, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Publisher ICustomTabsService(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 103939815, -103939815, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Result.DigitalAccountStateResult.Success ICustomTabsServiceDefault(Function1 function1, Object obj) {
        return (Result.DigitalAccountStateResult.Success) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1858761917, 1858761932, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final DigitalAccountState IsEnabledMessageCompanion(AccountBalanceResult accountBalanceResult, Double d, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState) {
        return (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{accountBalanceResult, d, futureEntriesBalance, lastTransactionsState}, PigeonApiWebResourceError.ColorUtils(), 614088235, -614088219, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Publisher ToggleMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate, flowable}, PigeonApiWebResourceError.ColorUtils(), -1398932078, 1398932083, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final DigitalAccountState ICustomTabsCallbackStub(Function1 function1, Object obj) {
        return (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -661252245, 661252256, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final DigitalAccountState IsEnabledMessageCompanion(DigitalAccountState digitalAccountState) {
        return (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountState}, PigeonApiWebResourceError.ColorUtils(), -1942571427, 1942571444, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    static {
        int i = ICustomTabsCallbackStubProxy + 19;
        ICustomTabsCallbackStub = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Result.DigitalAccountStateResult ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 37;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsCallbackStubProxy(function1, obj);
        }
        ICustomTabsCallbackStubProxy(function1, obj);
        throw null;
    }

    public static /* synthetic */ boolean ColorUtils(Intent intent) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 11;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(intent);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        int i5 = ICustomTabsService + 37;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return zFlutterError;
    }

    public static /* synthetic */ DigitalAccountState ColorUtils(AccountBalanceResult accountBalanceResult, Double d, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState) {
        return (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{accountBalanceResult, d, futureEntriesBalance, lastTransactionsState}, PigeonApiWebResourceError.ColorUtils(), 1532358170, -1532358169, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 23;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            IEngagementSignalsCallback(function1, obj);
            obj2.hashCode();
            throw null;
        }
        Publisher publisherIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        int i3 = ICustomTabsCallbackDefault + 95;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 != 0) {
            return publisherIEngagementSignalsCallback;
        }
        throw null;
    }

    public static /* synthetic */ ObservableSource _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 43;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIPostMessageService_Parcel = IPostMessageService_Parcel(function1, obj);
        int i4 = ICustomTabsService + 37;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceIPostMessageService_Parcel;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Unit unit) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtilsCompanion = ColorUtilsCompanion(digitalAccountStateDelegate, unit);
        int i4 = ICustomTabsCallbackDefault + 61;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSourceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ LastTransactionsState CoroutineDebuggingKt(Function1 function1, Object obj) {
        return (LastTransactionsState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -78966351, 78966359, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ DigitalAccountState IsEnabledMessage(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 91;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountState digitalAccountState2 = (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountState}, PigeonApiWebResourceError.ColorUtils(), -1942571427, 1942571444, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService + 11;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountState2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountState IsEnabledMessage(DigitalAccountStateDelegate digitalAccountStateDelegate, DigitalAccountState digitalAccountState, Result result) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 5;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(digitalAccountStateDelegate, digitalAccountState, result);
        }
        FlutterError(digitalAccountStateDelegate, digitalAccountState, result);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessage(FutureEntriesBalanceResult futureEntriesBalanceResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(futureEntriesBalanceResult);
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        int i5 = ICustomTabsService + 11;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate, flowable}, PigeonApiWebResourceError.ColorUtils(), -589004706, 589004709, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher FlutterError(DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ObserveFirebase observeFirebase) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 111;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessage = IsEnabledMessage(digitalAccountStateDelegate, observeFirebase);
        int i4 = ICustomTabsCallbackDefault + 17;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return publisherIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ String _BOUNDARY(Function1 function1, Object obj) {
        return (String) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -152455815, 152455817, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIEngagementSignalsCallbackStub = IEngagementSignalsCallbackStub(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 109;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return publisherIEngagementSignalsCallbackStub;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ObserveDigitalAccountState observeDigitalAccountState) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtilsCompanion = ColorUtilsCompanion(digitalAccountStateDelegate, observeDigitalAccountState);
        int i4 = ICustomTabsService + 119;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountStateDelegate);
        int i4 = ICustomTabsCallbackDefault + 115;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ LastTransactionsState WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            ITrustedWebActivityCallback(function1, obj);
            throw null;
        }
        LastTransactionsState lastTransactionsStateITrustedWebActivityCallback = ITrustedWebActivityCallback(function1, obj);
        int i3 = ICustomTabsService + 101;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 49 / 0;
        }
        return lastTransactionsStateITrustedWebActivityCallback;
    }

    public static /* synthetic */ FutureEntriesBalance WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 107;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            IPostMessageService(function1, obj);
            throw null;
        }
        FutureEntriesBalance futureEntriesBalanceIPostMessageService = IPostMessageService(function1, obj);
        int i3 = ICustomTabsService + 117;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return futureEntriesBalanceIPostMessageService;
    }

    public static /* synthetic */ FutureEntriesBalance ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 35;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(str);
        }
        FlutterError(str);
        throw null;
    }

    public static /* synthetic */ Publisher WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 65;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            IPostMessageServiceStub(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Publisher publisherIPostMessageServiceStub = IPostMessageServiceStub(function1, obj);
        int i3 = ICustomTabsCallbackDefault + 89;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return publisherIPostMessageServiceStub;
    }

    public static /* synthetic */ Publisher FlutterError(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 39;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate, flowable}, PigeonApiWebResourceError.ColorUtils(), -1398932078, 1398932083, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService + 19;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 27;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -564291969, 564291973, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 51;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(digitalAccountStateDelegate, flowable);
        }
        ToggleMessage(digitalAccountStateDelegate, flowable);
        throw null;
    }

    public static /* synthetic */ DigitalAccountState ColorUtils(Function4 function4, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 117;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function4, obj, obj2, obj3, obj4);
        }
        ColorUtilsCompanion(function4, obj, obj2, obj3, obj4);
        throw null;
    }

    public static /* synthetic */ ObservableSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 51;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallback_Parcel(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ObservableSource observableSourceICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i3 = ICustomTabsCallbackDefault + 29;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 32 / 0;
        }
        return observableSourceICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 91;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        int i4 = ICustomTabsService + 81;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ToggleMessageCompanion(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 95;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            publisher = (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 103939815, -103939815, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            int i3 = 34 / 0;
        } else {
            publisher = (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 103939815, -103939815, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        int i4 = ICustomTabsCallbackDefault + 41;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    public static /* synthetic */ Result.DigitalAccountStateResult.Success WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Result.DigitalAccountStateResult.Success success = (Result.DigitalAccountStateResult.Success) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1858761917, 1858761932, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsCallbackDefault + 3;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return success;
    }

    public static /* synthetic */ Result.FirebaseResult.Success Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 37;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Result.FirebaseResult.Success successIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = ICustomTabsService + 79;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return successIEngagementSignalsCallbackDefault;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(intent);
        }
        IsEnabledMessage(intent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher WakelockPlusApi(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1363786749, -1363786743, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApiCompanion = WakelockPlusApiCompanion(digitalAccountStateDelegate, flowable);
        int i4 = ICustomTabsService + 27;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return publisherWakelockPlusApiCompanion;
    }

    public static /* synthetic */ ObservableSource FlutterError(DigitalAccountStateDelegate digitalAccountStateDelegate, Unit unit) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 43;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIsEnabledMessage = IsEnabledMessage(digitalAccountStateDelegate, unit);
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return observableSourceIsEnabledMessage;
    }

    public static /* synthetic */ DigitalAccountState FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 5;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountState digitalAccountState = (DigitalAccountState) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -661252245, 661252256, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsCallbackDefault + 55;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return digitalAccountState;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        boolean zITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault(function1, obj);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return zITrustedWebActivityCallbackDefault;
    }

    public static /* synthetic */ String ColorUtils(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApi = WakelockPlusApi(digitalAccountStateDelegate);
        int i4 = ICustomTabsCallbackDefault + 91;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return strWakelockPlusApi;
    }

    public static /* synthetic */ Result.ForceUpdateResult IsEnabledMessageCompanion(Unit unit) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 123;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Result.ForceUpdateResult forceUpdateResultIsEnabledMessage = IsEnabledMessage(unit);
        int i4 = ICustomTabsCallbackDefault + 105;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return forceUpdateResultIsEnabledMessage;
    }

    public static /* synthetic */ Result.FirebaseResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Result.FirebaseResult) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1042465331, 1042465343, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountStateDelegate digitalAccountStateDelegate) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -230619921, 230619934, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        int i3 = 19 / 0;
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate}, PigeonApiWebResourceError.ColorUtils(), -230619921, 230619934, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(DigitalAccountStateDelegate digitalAccountStateDelegate, Intent.ForceUpdate forceUpdate) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 67;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountStateDelegate, forceUpdate);
        int i4 = ICustomTabsService + 105;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return publisherIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Publisher ColorUtils(DigitalAccountStateDelegate digitalAccountStateDelegate, Flowable flowable) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate, flowable}, PigeonApiWebResourceError.ColorUtils(), 823675180, -823675171, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Result.ForceUpdateResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 103;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            IEngagementSignalsCallbackStubProxy(function1, obj);
            throw null;
        }
        Result.ForceUpdateResult forceUpdateResultIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy(function1, obj);
        int i3 = ICustomTabsService + 119;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return forceUpdateResultIEngagementSignalsCallbackStubProxy;
    }

    public static /* synthetic */ Publisher FlutterError(DigitalAccountStateDelegate digitalAccountStateDelegate, String str) {
        return (Publisher) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), new Object[]{digitalAccountStateDelegate, str}, PigeonApiWebResourceError.ColorUtils(), -235618985, 235618995, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIPostMessageServiceStubProxy = IPostMessageServiceStubProxy(function1, obj);
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        int i5 = ICustomTabsCallbackDefault + 49;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return publisherIPostMessageServiceStubProxy;
    }
}
