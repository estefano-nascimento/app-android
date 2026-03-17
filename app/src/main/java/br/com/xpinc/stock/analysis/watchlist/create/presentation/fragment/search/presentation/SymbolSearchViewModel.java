package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SymbolSearchAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001:Bc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0001\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u0012\u000e\b\u0001\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0002J\u000e\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0010J$\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0/2\u0006\u00100\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u00101\u001a\u00020'2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u00102\u001a\u000203J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0010\u00105\u001a\u0002032\u0006\u0010-\u001a\u00020\u0010H\u0002J\u000e\u00106\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0010J\u0006\u00107\u001a\u00020'J\b\u00108\u001a\u00020'H\u0014J\u0006\u00109\u001a\u00020'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "interactor", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteActivityInteractor;", "analytics", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalytics;", "reporter", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "remoteConfig", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "publisherSubject", "Lio/reactivex/subjects/PublishSubject;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "publisherSearchText", "", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteActivityInteractor;Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SymbolSearchAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;)V", FirebaseAnalytics.Param.TERM, PageLog.TYPE, "", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "list", "Landroidx/lifecycle/MutableLiveData;", "getList", "()Landroidx/lifecycle/MutableLiveData;", "state", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModelState;", "getState", "listPicked", "", "getListPicked", "()Ljava/util/List;", "compositeDisposableConnectState", "onCreate", "", "onResume", "startConnection", "attachConnect", "attachConnectionListener", "onNewItem", "symbol", "getSearchQuoteType", "Lio/reactivex/Maybe;", "searchTerm", "searchQuote", "isScrolled", "", "getSelectedList", "addQuote", "removeQuote", "nextPage", "onCleared", "clearSearchTerm", "Companion", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SymbolSearchViewModel extends BaseViewModel {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int _BOUNDARY = 1;
    private static int _CREATION;
    private final CrashReporter ArtificialStackFrames;
    private final SearchQuoteActivityInteractor ColorUtils;
    private final SymbolSearchAnalytics ColorUtilsCompanion;
    private final CompositeDisposable FlutterError;
    private String ICustomTabsCallback;
    private final CompositeDisposable IsEnabledMessage;
    private final Scheduler Messages_gKt;
    private final MutableLiveData<List<QuoteSearchItem>> ToggleMessage;
    private final List<QuoteSearchItem> ToggleMessageCompanion;
    private final Scheduler WakelockPlusApi;
    private final RemoteConfigRepository WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final PublishSubject<List<QuoteSearchItem>> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final PublishSubject<String> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final MutableLiveData<SymbolSearchViewModelState> WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i4 | i);
        int i9 = (~((~i) | i4)) | (~(i4 | i3));
        int i10 = i4 + i3 + i5 + (32217706 * i6) + (238734613 * i2);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i4) - 528416768) + (677943110 * i3) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i5) + ((-154927104) * i6) + ((-131989504) * i2) + ((-1876361216) * i11);
        int i13 = ((i4 * 1127137324) - 440746823) + (i3 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i5 * 1127136485) + (i6 * 976419026) + (i2 * 1106960329) + (i11 * 279773184);
        switch (i12 + (i13 * i13 * (-1943076864))) {
            case 1:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i14 = 2 % 2;
                int i15 = _BOUNDARY + 27;
                CoroutineDebuggingKt = i15 % 128;
                int i16 = i15 % 2;
                WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i17 = CoroutineDebuggingKt + 5;
                _BOUNDARY = i17 % 128;
                int i18 = i17 % 2;
                return null;
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public SymbolSearchViewModel(SearchQuoteActivityInteractor searchQuoteActivityInteractor, SymbolSearchAnalytics symbolSearchAnalytics, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "PublisherSubjectList") PublishSubject<List<QuoteSearchItem>> publishSubject, @Named(IsEnabledMessage = "PublisherSearchTextChanged") PublishSubject<String> publishSubject2) {
        Intrinsics.checkNotNullParameter(searchQuoteActivityInteractor, "");
        Intrinsics.checkNotNullParameter(symbolSearchAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(publishSubject2, "");
        this.ColorUtils = searchQuoteActivityInteractor;
        this.ColorUtilsCompanion = symbolSearchAnalytics;
        this.ArtificialStackFrames = crashReporter;
        this.WakelockPlusApiCodec = remoteConfigRepository;
        this.Messages_gKt = scheduler;
        this.WakelockPlusApi = scheduler2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = publishSubject;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = publishSubject2;
        this.WakelockPlusApiCompanion = 1;
        this.IsEnabledMessage = new CompositeDisposable();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        this.ToggleMessageCompanion = new ArrayList();
        this.FlutterError = new CompositeDisposable();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 125;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            symbolSearchViewModel.ColorUtilsCompanion.FlutterError();
            int i3 = _BOUNDARY + 37;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        super.onCreate();
        symbolSearchViewModel.ColorUtilsCompanion.FlutterError();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion();
        WakelockPlusApi();
        ToggleMessageCompanion();
        int i4 = _BOUNDARY + 69;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.FlutterError;
        Single<ConnectionResult> singleObserveOn = this.ColorUtils.FlutterError().subscribeOn(this.WakelockPlusApi).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = SymbolSearchViewModel.IsEnabledMessage(this.FlutterError, (ConnectionResult) obj);
                    int i4 = 40 / 0;
                } else {
                    unitIsEnabledMessage = SymbolSearchViewModel.IsEnabledMessage(this.FlutterError, (ConnectionResult) obj);
                }
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SymbolSearchViewModel.ColorUtils(function1, obj);
                    int i4 = 6 / 0;
                } else {
                    SymbolSearchViewModel.ColorUtils(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = SymbolSearchViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SymbolSearchViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = FlutterError + 7;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = _BOUNDARY + 115;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 63;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final Unit ColorUtils(SymbolSearchViewModel symbolSearchViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        if (connectionResult.getConnected()) {
            int i4 = _BOUNDARY + 77;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 != 0) {
                FlutterError(symbolSearchViewModel, symbolSearchViewModel.ICustomTabsCallback, symbolSearchViewModel.WakelockPlusApiCompanion);
                throw null;
            }
            FlutterError(symbolSearchViewModel, symbolSearchViewModel.ICustomTabsCallback, symbolSearchViewModel.WakelockPlusApiCompanion);
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 83;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 56 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = _BOUNDARY + 67;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
    }

    private static final Unit IsEnabledMessage(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        CrashReporter crashReporter = symbolSearchViewModel.ArtificialStackFrames;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 29;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return unit;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.IsEnabledMessage;
        Observable<StockExchangeConnectionState> observableObserveOn = this.ColorUtils.ColorUtilsCompanion().subscribeOn(this.WakelockPlusApi).observeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SymbolSearchViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (StockExchangeConnectionState) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SymbolSearchViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (StockExchangeConnectionState) obj);
                int i4 = ColorUtilsCompanion + 7;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super StockExchangeConnectionState> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SymbolSearchViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) SymbolSearchViewModel.IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -760065185, 760065185, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this.FlutterError, (Throwable) obj}, CardManager$$ExternalSyntheticLambda10.FlutterError());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SymbolSearchViewModel.IsEnabledMessage(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = CoroutineDebuggingKt + 85;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 27;
        _BOUNDARY = i2 % 128;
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

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i;
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) objArr[1];
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 53;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        if (stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED) {
            symbolSearchViewModel.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.FlutterError);
            i = CoroutineDebuggingKt + 41;
            _BOUNDARY = i % 128;
        } else {
            if (stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTING) {
                symbolSearchViewModel.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.ColorUtilsCompanion);
                return Unit.INSTANCE;
            }
            symbolSearchViewModel.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.ColorUtils);
            i = _BOUNDARY + 103;
            CoroutineDebuggingKt = i % 128;
        }
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        CrashReporter crashReporter = symbolSearchViewModel.ArtificialStackFrames;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 113;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 37;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 35 / 0;
        }
    }

    public final void IsEnabledMessage(QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quoteSearchItem, "");
        if (this.ToggleMessageCompanion.contains(quoteSearchItem)) {
            int i4 = CoroutineDebuggingKt + 77;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                ColorUtilsCompanion(quoteSearchItem);
                throw null;
            }
            ColorUtilsCompanion(quoteSearchItem);
        } else {
            if (this.ToggleMessageCompanion.isEmpty()) {
                int i5 = _BOUNDARY + 55;
                CoroutineDebuggingKt = i5 % 128;
                int i6 = i5 % 2;
                this.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.WakelockPlusApiCompanion);
            }
            ((Boolean) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -243864811, 243864815, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this, quoteSearchItem}, CardManager$$ExternalSyntheticLambda10.FlutterError())).booleanValue();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.onNext(CollectionsKt.toList(this.ToggleMessageCompanion));
    }

    private final Maybe<List<QuoteSearchItem>> ColorUtils(String str, int i) {
        int i2 = 2 % 2;
        if (!this.WakelockPlusApiCodec.IsEnabledMessage("stock_watchlist_search_bff")) {
            int i3 = _BOUNDARY + 117;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            if (!this.WakelockPlusApiCodec.IsEnabledMessage("stocks_connection_signalr")) {
                int i5 = CoroutineDebuggingKt + 123;
                _BOUNDARY = i5 % 128;
                int i6 = i5 % 2;
                return this.ColorUtils.ColorUtilsCompanion(str, i);
            }
        }
        return this.ColorUtils.IsEnabledMessage(str);
    }

    public static /* synthetic */ void FlutterError(SymbolSearchViewModel symbolSearchViewModel, String str, int i) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 21;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        symbolSearchViewModel.FlutterError(str, i, false);
        int i5 = CoroutineDebuggingKt + 97;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }

    private void FlutterError(String str, int i, final boolean z) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 111;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            this.ICustomTabsCallback = str;
            this.WakelockPlusApiCompanion = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.onNext(str);
            CompositeDisposable compositeDisposable = this.IsEnabledMessage;
            Maybe<List<QuoteSearchItem>> maybeObserveOn = ColorUtils(str, this.WakelockPlusApiCompanion).subscribeOn(this.WakelockPlusApi).observeOn(this.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 25;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessage = SymbolSearchViewModel.IsEnabledMessage(z, this, (List) obj);
                    int i7 = ColorUtils + 81;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitIsEnabledMessage;
                }
            };
            Consumer<? super List<QuoteSearchItem>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 95;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SymbolSearchViewModel.IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1503948130, 1503948131, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{function1, obj}, CardManager$$ExternalSyntheticLambda10.FlutterError());
                    int i7 = IsEnabledMessageCompanion + 51;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda4
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 71;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitFlutterError = SymbolSearchViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                    int i7 = IsEnabledMessageCompanion + 27;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return unitFlutterError;
                }
            };
            compositeDisposable.ColorUtilsCompanion(maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 31;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    SymbolSearchViewModel.FlutterError(function12, obj);
                    int i7 = IsEnabledMessage + 71;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            }));
        }
        int i4 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = CoroutineDebuggingKt + 21;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(boolean z, SymbolSearchViewModel symbolSearchViewModel, List list) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
            list.isEmpty();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        if (!list.isEmpty()) {
            symbolSearchViewModel.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.IsEnabledMessage);
        } else if (!z) {
            int i3 = CoroutineDebuggingKt + 99;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            symbolSearchViewModel.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.Messages_gKt);
            int i5 = _BOUNDARY + 105;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
        }
        symbolSearchViewModel.ToggleMessage.setValue(list);
        return Unit.INSTANCE;
    }

    private static final Unit Messages_gKt(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
            th.getMessage();
            CrashReporter crashReporter = symbolSearchViewModel.ArtificialStackFrames;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(symbolSearchViewModel, "");
        th.getMessage();
        CrashReporter crashReporter2 = symbolSearchViewModel.ArtificialStackFrames;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = CoroutineDebuggingKt + 99;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        QuoteSearchItem quoteSearchItem = (QuoteSearchItem) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(symbolSearchViewModel.ToggleMessageCompanion.add(quoteSearchItem));
        }
        symbolSearchViewModel.ToggleMessageCompanion.add(quoteSearchItem);
        throw null;
    }

    public final void ColorUtilsCompanion(QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 15;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(quoteSearchItem, "");
            this.ToggleMessageCompanion.remove(quoteSearchItem);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.onNext(CollectionsKt.toList(this.ToggleMessageCompanion));
            int i3 = 63 / 0;
            if (this.ToggleMessageCompanion.size() != 0) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(quoteSearchItem, "");
            this.ToggleMessageCompanion.remove(quoteSearchItem);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.onNext(CollectionsKt.toList(this.ToggleMessageCompanion));
            if (this.ToggleMessageCompanion.size() != 0) {
                return;
            }
        }
        this.WakelockPlusApiCompanioncodec2.setValue(SymbolSearchViewModelState.IsEnabledMessageCompanion);
        int i4 = _BOUNDARY + 73;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i;
        String str;
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 59;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            i = this.WakelockPlusApiCompanion - 1;
            this.WakelockPlusApiCompanion = i;
            str = this.ICustomTabsCallback;
        } else {
            i = this.WakelockPlusApiCompanion + 1;
            this.WakelockPlusApiCompanion = i;
            str = this.ICustomTabsCallback;
        }
        FlutterError(str, i, true);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 1;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion();
        super.onCleared();
        int i4 = _BOUNDARY + 11;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 103;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        MutableLiveData<SymbolSearchViewModelState> mutableLiveData = symbolSearchViewModel.WakelockPlusApiCompanioncodec2;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 5;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 77;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        symbolSearchViewModel.ICustomTabsCallback = "";
        int i5 = i3 + 5;
        CoroutineDebuggingKt = i5 % 128;
        Object obj = null;
        if (i5 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SymbolSearchViewModel symbolSearchViewModel = (SymbolSearchViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -97045022, 97045029, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{symbolSearchViewModel, th}, CardManager$$ExternalSyntheticLambda10.FlutterError());
        }
        Object[] objArr2 = {symbolSearchViewModel, th};
        int i3 = 97 / 0;
        return (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -97045022, 97045029, CardManager$$ExternalSyntheticLambda10.FlutterError(), objArr2, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1595282155, 1595282157, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    public final MutableLiveData<SymbolSearchViewModelState> FlutterError() {
        return (MutableLiveData) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1515283711, 1515283717, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    public final List<QuoteSearchItem> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 111;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }

    public final List<QuoteSearchItem> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        List<QuoteSearchItem> list = this.ToggleMessageCompanion;
        int i5 = i3 + 91;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final MutableLiveData<List<QuoteSearchItem>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 9;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData<List<QuoteSearchItem>> mutableLiveData = this.ToggleMessage;
        int i4 = i3 + 113;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils() {
        IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1861980817, 1861980820, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    private static final Unit ColorUtilsCompanion(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -97045022, 97045029, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{symbolSearchViewModel, th}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    private static final Unit FlutterError(SymbolSearchViewModel symbolSearchViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        return (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1478354514, 1478354519, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{symbolSearchViewModel, stockExchangeConnectionState}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    private final boolean FlutterError(QuoteSearchItem quoteSearchItem) {
        return ((Boolean) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -243864811, 243864815, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this, quoteSearchItem}, CardManager$$ExternalSyntheticLambda10.FlutterError())).booleanValue();
    }

    static {
        int i = ICustomTabsCallbackDefault + 15;
        _CREATION = i % 128;
        if (i % 2 != 0) {
            int i2 = 34 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 53;
        CoroutineDebuggingKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(symbolSearchViewModel, th);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(symbolSearchViewModel, th);
        int i3 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(boolean z, SymbolSearchViewModel symbolSearchViewModel, List list) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(z, symbolSearchViewModel, list);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = CoroutineDebuggingKt + 45;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SymbolSearchViewModel symbolSearchViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 39;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -1478354514, 1478354519, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{symbolSearchViewModel, stockExchangeConnectionState}, CardManager$$ExternalSyntheticLambda10.FlutterError());
        int i4 = _BOUNDARY + 69;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 63;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 43;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SymbolSearchViewModel symbolSearchViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(symbolSearchViewModel, connectionResult);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(symbolSearchViewModel, connectionResult);
        int i3 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 26 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(symbolSearchViewModel, th);
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        int i5 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(SymbolSearchViewModel symbolSearchViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -760065185, 760065185, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{symbolSearchViewModel, th}, CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = _BOUNDARY + 21;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 123;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        int i5 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }
}
