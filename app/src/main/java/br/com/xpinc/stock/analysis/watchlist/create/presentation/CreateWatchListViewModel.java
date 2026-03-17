package br.com.xpinc.stock.analysis.watchlist.create.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateTradeListViewModelState;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0014\b\u0001\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0015J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020-0,8\u0007¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0017\u00100R \u0010\u001d\u001a\b\u0012\u0004\u0012\u0002010,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\b\u001b\u00100R\"\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b!\u00100R \u0010.\u001a\b\u0012\u0004\u0012\u0002030,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b)\u00100R\u0016\u0010#\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u001f\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u00107R!\u00108\u001a\b\u0012\u0004\u0012\u00020-0\u000e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b2\u0010:R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0014\u0010<\u001a\u00020\u001a8\u0002X\u0083D¢\u0006\u0006\n\u0004\b2\u0010;"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "Lio/reactivex/subjects/PublishSubject;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p6", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;)V", "", "onCreate", "()V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "", "FlutterError", "(I)V", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "WakelockPlusApiCodec", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ArtificialStackFrames", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "ToggleMessage", "Lio/reactivex/Scheduler;", "ToggleMessageCompanion", "Lio/reactivex/subjects/PublishSubject;", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateTradeListViewModelState;", "WakelockPlusApiCompanioncodec2", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "Messages_gKt", "", "_BOUNDARY", "Ljava/lang/String;", "ICustomTabsCallback", "Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/Lazy;", "()Ljava/util/List;", "I", "ICustomTabsCallbackDefault"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreateWatchListViewModel extends BaseViewModel {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<QuoteSearchItem> ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public MutableLiveData<Integer> ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private String WakelockPlusApiCodec;
    private final CreateWatchlistAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Watchlist> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<List<QuoteSearchItem>> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final CreateWatchlistRepository ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private MutableLiveData<Integer> Messages_gKt;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableLiveData<CreateTradeListViewModelState> ToggleMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i | i4 | i2));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i2 | i4)) | (~(i13 | i8)) | (~(i | i2));
        int i16 = i + i4 + i3 + ((-298151579) * i6) + ((-427515960) * i5);
        int i17 = i16 * i16;
        int i18 = (i * (-431502880)) + 875560960 + ((-431502880) * i4) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i3) + ((-16252928) * i6) + (423624704 * i5) + (1109590016 * i17);
        int i19 = ((i * (-2003555040)) - 1632655964) + (i4 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i3 * (-2003554617)) + (i6 * 1812671363) + (i5 * (-1519508360)) + (i17 * (-1288372224));
        int i20 = i18 + (i19 * i19 * (-1796407296));
        if (i20 == 1) {
            return ColorUtils(objArr);
        }
        if (i20 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i20 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i20 != 4) {
            return i20 != 5 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) objArr[0];
        String str = (String) objArr[1];
        int i21 = 2 % 2;
        int i22 = ICustomTabsCallbackDefault + 67;
        CoroutineDebuggingKt = i22 % 128;
        int i23 = i22 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        createWatchListViewModel.WakelockPlusApiCompanioncodec2.setValue(Boolean.valueOf(KotlinExtensionsKt.IsEnabledMessageCompanion(str, createWatchListViewModel.ICustomTabsCallbackDefault)));
        createWatchListViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        int i24 = CoroutineDebuggingKt + 25;
        ICustomTabsCallbackDefault = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    @Inject
    public CreateWatchListViewModel(CreateWatchlistRepository createWatchlistRepository, CreateWatchlistAnalytics createWatchlistAnalytics, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "PublisherSubjectList") PublishSubject<List<QuoteSearchItem>> publishSubject) {
        Intrinsics.checkNotNullParameter(createWatchlistRepository, "");
        Intrinsics.checkNotNullParameter(createWatchlistAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.ColorUtils = createWatchlistRepository;
        this.IsEnabledMessage = createWatchlistAnalytics;
        this.ColorUtilsCompanion = crashReporter;
        this.IsEnabledMessageCompanion = remoteConfigRepository;
        this.FlutterError = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.WakelockPlusApi = publishSubject;
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = "";
        this.WakelockPlusApiCodec = "";
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    CreateWatchListViewModel.IsEnabledMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                List listIsEnabledMessageCompanion = CreateWatchListViewModel.IsEnabledMessageCompanion();
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return listIsEnabledMessageCompanion;
            }
        });
        this.ICustomTabsCallback = new MutableLiveData<>(0);
        this.ICustomTabsCallbackDefault = 3;
    }

    private final List<CreateTradeListViewModelState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 91;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (List) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        }
        throw null;
    }

    private static final List ToggleMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        List listListOf = CollectionsKt.listOf((Object[]) new CreateTradeListViewModelState[]{CreateTradeListViewModelState.CreateName.INSTANCE, CreateTradeListViewModelState.ChooseSymbols.INSTANCE});
        int i4 = ICustomTabsCallbackDefault + 11;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 15;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 89;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit FlutterError(CreateWatchListViewModel createWatchListViewModel, List list) {
        Boolean boolValueOf;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
        createWatchListViewModel.ArtificialStackFrames = list;
        MutableLiveData<Boolean> mutableLiveData = createWatchListViewModel.WakelockPlusApiCompanioncodec2;
        if (list != null) {
            int i4 = CoroutineDebuggingKt + 25;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            boolValueOf = Boolean.valueOf(!list.isEmpty());
        } else {
            boolValueOf = null;
        }
        mutableLiveData.setValue(boolValueOf);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessageCompanion(CreateWatchListViewModel createWatchListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 43;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
            CrashReporter crashReporter = createWatchListViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
        CrashReporter crashReporter2 = createWatchListViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 115;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int iIntValue;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 15;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt();
            this.ICustomTabsCallback.getValue();
            throw null;
        }
        MutableLiveData<CreateTradeListViewModelState> mutableLiveData = this.ToggleMessage;
        List<CreateTradeListViewModelState> listMessages_gKt = Messages_gKt();
        Integer value = this.ICustomTabsCallback.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            int i3 = CoroutineDebuggingKt + 85;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            iIntValue = 0;
        }
        mutableLiveData.setValue(listMessages_gKt.get(iIntValue));
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        PublishSubject<List<QuoteSearchItem>> publishSubject = this.WakelockPlusApi;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 37;
                ColorUtils = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 != 0) {
                    CreateWatchListViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = CreateWatchListViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                int i7 = FlutterError + 109;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super List<QuoteSearchItem>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 67;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    CreateWatchListViewModel.ColorUtils(function1, obj);
                    int i7 = 52 / 0;
                } else {
                    CreateWatchListViewModel.ColorUtils(function1, obj);
                }
                int i8 = ColorUtilsCompanion + 47;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 23;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Unit unit = (Unit) CreateWatchListViewModel.IsEnabledMessageCompanion(new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, 697323821, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -697323818, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
                int i8 = IsEnabledMessage + 109;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 69 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(publishSubject.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 107;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                CreateWatchListViewModel.IsEnabledMessageCompanion(function12, obj);
                int i8 = ColorUtilsCompanion + 73;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 8 / 0;
                }
            }
        }));
        this.WakelockPlusApiCompanioncodec2.setValue(Boolean.FALSE);
        this.IsEnabledMessage.FlutterError();
    }

    public final void IsEnabledMessage(String p0) {
        int iIntValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MutableLiveData<Integer> mutableLiveData = this.ICustomTabsCallback;
        Integer value = mutableLiveData.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            int i2 = CoroutineDebuggingKt + 1;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = 0;
        }
        mutableLiveData.setValue(Integer.valueOf(iIntValue + 1));
        Integer value2 = this.ICustomTabsCallback.getValue();
        if (value2 != null) {
            int i4 = ICustomTabsCallbackDefault + 73;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 != 0 ? value2.intValue() == 1 : value2.intValue() == 1) {
                this.IsEnabledMessage.ColorUtilsCompanion(p0);
                this.WakelockPlusApiCompanioncodec2.setValue(Boolean.FALSE);
                MutableLiveData<CreateTradeListViewModelState> mutableLiveData2 = this.ToggleMessage;
                List<CreateTradeListViewModelState> listMessages_gKt = Messages_gKt();
                Integer value3 = this.ICustomTabsCallback.getValue();
                mutableLiveData2.setValue(listMessages_gKt.get(value3 != null ? value3.intValue() : 0));
                return;
            }
        }
        IsEnabledMessageCompanion(new Object[]{this, p0}, -286774748, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 286774748, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
        int i5 = CoroutineDebuggingKt + 45;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 1;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.ICustomTabsCallback.getValue();
            throw null;
        }
        MutableLiveData<Integer> mutableLiveData = this.ICustomTabsCallback;
        Integer value = mutableLiveData.getValue();
        int iIntValue = 0;
        if (value != null) {
            int i3 = CoroutineDebuggingKt + 117;
            ICustomTabsCallbackDefault = i3 % 128;
            if (i3 % 2 != 0) {
                int iIntValue2 = value.intValue();
                int i4 = 93 / 0;
                iIntValue = iIntValue2;
            } else {
                iIntValue = value.intValue();
            }
        }
        mutableLiveData.setValue(Integer.valueOf(iIntValue - 1));
        this.WakelockPlusApiCompanioncodec2.setValue(Boolean.valueOf(!StringsKt.isBlank(this.WakelockPlusApiCompanionExternalSyntheticLambda1)));
    }

    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 111;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.setValue(Integer.valueOf(p0 * (100 / (Messages_gKt().size() + 1))));
        int i4 = CoroutineDebuggingKt + 95;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 49;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.setValue(100);
        int i4 = ICustomTabsCallbackDefault + 65;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        List<QuoteSearchItem> list = createWatchListViewModel.ArtificialStackFrames;
        if (list != null && !list.isEmpty()) {
            int i2 = ICustomTabsCallbackDefault + 119;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 == 0) {
                StringsKt.isBlank(createWatchListViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1);
                throw null;
            }
            if (!StringsKt.isBlank(createWatchListViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                List<QuoteSearchItem> list2 = createWatchListViewModel.ArtificialStackFrames;
                if ((list2 != null ? list2.size() : 0) >= createWatchListViewModel.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    createWatchListViewModel.ToggleMessage.setValue(new CreateTradeListViewModelState.SymbolsListLimitReached(createWatchListViewModel.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2()));
                    return null;
                }
                createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.ButtonLoading.INSTANCE);
                CompositeDisposable compositeDisposable = createWatchListViewModel.getCompositeDisposable();
                CreateWatchlistRepository createWatchlistRepository = createWatchListViewModel.ColorUtils;
                String str2 = createWatchListViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1;
                String str3 = createWatchListViewModel.WakelockPlusApiCodec;
                List<QuoteSearchItem> list3 = createWatchListViewModel.ArtificialStackFrames;
                Intrinsics.checkNotNull(list3);
                Single<Pair<Boolean, Watchlist>> singleObserveOn = createWatchlistRepository.ColorUtils(str2, str3, list3).subscribeOn(createWatchListViewModel.ToggleMessageCompanion).observeOn(createWatchListViewModel.FlutterError);
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 83;
                        ColorUtils = i4 % 128;
                        int i5 = i4 % 2;
                        Unit unitFlutterError = CreateWatchListViewModel.FlutterError(this.ColorUtilsCompanion, str, (Pair) obj);
                        int i6 = FlutterError + 79;
                        ColorUtils = i6 % 128;
                        int i7 = i6 % 2;
                        return unitFlutterError;
                    }
                };
                Consumer<? super Pair<Boolean, Watchlist>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda1
                    private static int FlutterError = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i3 = 2 % 2;
                        int i4 = IsEnabledMessageCompanion + 43;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        CreateWatchListViewModel.IsEnabledMessage(function1, obj);
                        if (i5 != 0) {
                            throw null;
                        }
                    }
                };
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda2
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i3 = 2 % 2;
                        int i4 = IsEnabledMessage + 95;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Unit unitColorUtils = CreateWatchListViewModel.ColorUtils(this.ColorUtils);
                        if (i5 != 0) {
                            int i6 = 45 / 0;
                        }
                        return unitColorUtils;
                    }
                };
                compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda3
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtils + 95;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        CreateWatchListViewModel.IsEnabledMessageCompanion(new Object[]{function12, obj}, 1276225377, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1276225372, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
                        int i6 = ColorUtils + 45;
                        FlutterError = i6 % 128;
                        if (i6 % 2 != 0) {
                            return;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                }));
                int i3 = CoroutineDebuggingKt + 31;
                ICustomTabsCallbackDefault = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 33 / 0;
                }
                return null;
            }
        }
        createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.ButtonNotLoading.INSTANCE);
        createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.CreationFailed.INSTANCE);
        return null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 45;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(CreateWatchListViewModel createWatchListViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 81;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        createWatchListViewModel.WakelockPlusApiCompanion.setValue(watchlist);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 41;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(final CreateWatchListViewModel createWatchListViewModel, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 117;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        final Watchlist watchlist = (Watchlist) pair.component2();
        createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.ButtonNotLoading.INSTANCE);
        if (zBooleanValue) {
            createWatchListViewModel.WakelockPlusApiCompanion();
            KotlinExtensionsKt.IsEnabledMessageCompanion(createWatchListViewModel, 600L, createWatchListViewModel.ToggleMessageCompanion, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel$$ExternalSyntheticLambda5
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unitColorUtils;
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 45;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        unitColorUtils = CreateWatchListViewModel.ColorUtils(this.IsEnabledMessage, watchlist);
                        int i6 = 62 / 0;
                    } else {
                        unitColorUtils = CreateWatchListViewModel.ColorUtils(this.IsEnabledMessage, watchlist);
                    }
                    int i7 = ColorUtils + 3;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtils;
                }
            });
            createWatchListViewModel.IsEnabledMessage.IsEnabledMessageCompanion(str);
            int i4 = CoroutineDebuggingKt + 9;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
        } else {
            createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.CreationFailed.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 31;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 83;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(CreateWatchListViewModel createWatchListViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 37;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchListViewModel, "");
        createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.ButtonNotLoading.INSTANCE);
        createWatchListViewModel.ToggleMessage.setValue(CreateTradeListViewModelState.CreationFailed.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 3;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = CoroutineDebuggingKt + 59;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 107;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(createWatchListViewModel, th);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 5;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<CreateTradeListViewModelState> mutableLiveData = createWatchListViewModel.ToggleMessage;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 33;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        IsEnabledMessageCompanion(new Object[]{this, p0}, 1409259426, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1409259422, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCodec = p0;
        int i4 = ICustomTabsCallbackDefault + 25;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(String p0) {
        IsEnabledMessageCompanion(new Object[]{this, p0}, -286774748, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 286774748, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 47;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanioncodec2;
        int i4 = i2 + 67;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<CreateTradeListViewModelState> IsEnabledMessage() {
        return (MutableLiveData) IsEnabledMessageCompanion(new Object[]{this}, -1590342101, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1590342103, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 85;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 69;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Watchlist> FlutterError() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 113;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(new Object[]{function1, obj}, -264768637, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 264768638, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(CreateWatchListViewModel createWatchListViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 89;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(createWatchListViewModel);
        }
        IsEnabledMessageCompanion(createWatchListViewModel);
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 53;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 111;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(CreateWatchListViewModel createWatchListViewModel, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 7;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(createWatchListViewModel, str, pair);
        int i4 = CoroutineDebuggingKt + 85;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(new Object[]{function1, obj}, -264768637, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 264768638, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
            int i3 = 34 / 0;
        } else {
            IsEnabledMessageCompanion(new Object[]{function1, obj}, -264768637, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 264768638, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
        }
        int i4 = CoroutineDebuggingKt + 7;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CreateWatchListViewModel createWatchListViewModel, List list) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 11;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(createWatchListViewModel, list);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 37;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
    }

    public static /* synthetic */ List IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 119;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listToggleMessage = ToggleMessage();
        int i3 = CoroutineDebuggingKt + 67;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return listToggleMessage;
    }

    public static /* synthetic */ Unit ColorUtils(CreateWatchListViewModel createWatchListViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(createWatchListViewModel, watchlist);
        int i4 = CoroutineDebuggingKt + 9;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CreateWatchListViewModel createWatchListViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{createWatchListViewModel, th}, 697323821, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -697323818, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils());
    }
}
