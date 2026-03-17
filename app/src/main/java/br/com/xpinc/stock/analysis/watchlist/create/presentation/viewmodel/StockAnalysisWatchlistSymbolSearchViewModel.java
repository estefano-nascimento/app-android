package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.SymbolSearchViewModelState;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0011J\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001a\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0011H\u0002J\u000e\u0010&\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0011J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u001eJ\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistSymbolSearchViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "interactor", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteActivityInteractor;", "analytics", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalytics;", "reporter", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteActivityInteractor;Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "listPicked", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "state", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/SymbolSearchViewModelState;", "getState", "()Landroidx/lifecycle/MutableLiveData;", "onCreate", "", "onCleared", "onNewItem", "symbol", "getSearchQuoteType", "Lio/reactivex/Maybe;", "", "searchTerm", "", "searchQuote", FirebaseAnalytics.Param.TERM, "isScrolled", "", "addQuote", "removeQuote", "getSelectedList", "listPickedSize", "", "create_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistSymbolSearchViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final List<QuoteSearchItem> ColorUtils;
    private final StockAnalysisSymbolSearchAnalytics ColorUtilsCompanion;
    private final Scheduler FlutterError;
    private final SearchQuoteActivityInteractor IsEnabledMessage;
    private final CompositeDisposable IsEnabledMessageCompanion;
    private final Scheduler Messages_gKt;
    private final MutableLiveData<SymbolSearchViewModelState> ToggleMessageCompanion;
    private final CrashReporter WakelockPlusApi;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = i4 | i9;
        int i11 = ~i4;
        int i12 = i9 | (~(i11 | i));
        int i13 = (~(i5 | i7 | i4)) | (~(i8 | i11 | i7));
        int i14 = i + i4 + i3 + ((-619979367) * i2) + (68302741 * i6);
        int i15 = i14 * i14;
        int i16 = (i * 561304900) + 382271488 + (561304900 * i4) + ((-1585293958) * i10) + (792646979 * i12) + ((-792646979) * i13) + ((-231342080) * i3) + (1615200256 * i2) + ((-1821507584) * i6) + (428933120 * i15);
        int i17 = ((i * (-96142684)) - 56799437) + (i4 * (-96142684)) + (i10 * 1642) + (i12 * (-821)) + (i13 * 821) + (i3 * (-96141863)) + (i2 * (-1380774991)) + (i6 * (-1175232947)) + (i15 * (-118947840));
        int i18 = i16 + (i17 * i17 * (-1369505792));
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public StockAnalysisWatchlistSymbolSearchViewModel(SearchQuoteActivityInteractor searchQuoteActivityInteractor, StockAnalysisSymbolSearchAnalytics stockAnalysisSymbolSearchAnalytics, CrashReporter crashReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(searchQuoteActivityInteractor, "");
        Intrinsics.checkNotNullParameter(stockAnalysisSymbolSearchAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = searchQuoteActivityInteractor;
        this.ColorUtilsCompanion = stockAnalysisSymbolSearchAnalytics;
        this.WakelockPlusApi = crashReporter;
        this.Messages_gKt = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        this.ColorUtils = new ArrayList();
        this.ToggleMessageCompanion = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i4 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        super.onCleared();
        int i4 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quoteSearchItem, "");
        if (this.ColorUtils.contains(quoteSearchItem)) {
            int i2 = ToggleMessage + 27;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(-672760794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, quoteSearchItem}, 672760794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
            return;
        }
        if (!(!this.ColorUtils.isEmpty())) {
            int i4 = WakelockPlusApiCompanion + 93;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                this.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.ShowPickedItems.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.ShowPickedItems.INSTANCE);
        }
        IsEnabledMessage(quoteSearchItem);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel = (StockAnalysisWatchlistSymbolSearchViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAnalysisWatchlistSymbolSearchViewModel.IsEnabledMessage.ColorUtilsCompanion(str);
        }
        stockAnalysisWatchlistSymbolSearchViewModel.IsEnabledMessage.ColorUtilsCompanion(str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistSymbolSearchViewModel.FlutterError(str, false);
        int i4 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(String str, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (str != null) {
            CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
            final boolean z2 = false;
            int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
            Maybe maybeObserveOn = ((Maybe) ColorUtils(-1696856237, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, str}, 1696856238, iIsEnabledMessage, JsonToStringWriter.IsEnabledMessage())).subscribeOn(this.FlutterError).observeOn(this.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtils = StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(z2, this, (List) obj);
                    int i7 = FlutterError + 85;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 78 / 0;
                    }
                    return unitColorUtils;
                }
            };
            Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 45;
                    FlutterError = i5 % 128;
                    Object obj2 = null;
                    if (i5 % 2 != 0) {
                        StockAnalysisWatchlistSymbolSearchViewModel.FlutterError(function1, obj);
                        obj2.hashCode();
                        throw null;
                    }
                    StockAnalysisWatchlistSymbolSearchViewModel.FlutterError(function1, obj);
                    int i6 = ColorUtils + 125;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }
            };
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 89;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtils = StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                    int i7 = ColorUtils + 9;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtils;
                }
            };
            compositeDisposable.ColorUtilsCompanion(maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 115;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    StockAnalysisWatchlistSymbolSearchViewModel.ColorUtils(function12, obj);
                    int i7 = ColorUtilsCompanion + 93;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            }));
            int i4 = WakelockPlusApiCompanion + 97;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 49 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(boolean z, StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchViewModel, "");
        if (!list.isEmpty()) {
            MutableLiveData<SymbolSearchViewModelState> mutableLiveData = stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion;
            Intrinsics.checkNotNull(list);
            mutableLiveData.setValue(new SymbolSearchViewModelState.SearchResult(list));
        } else if (!z) {
            int i4 = WakelockPlusApiCompanion + 93;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.NoResult.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.NoResult.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchViewModel, "");
            CrashReporter crashReporter = stockAnalysisWatchlistSymbolSearchViewModel.WakelockPlusApi;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchViewModel, "");
        CrashReporter crashReporter2 = stockAnalysisWatchlistSymbolSearchViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        int i3 = 21 / 0;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(QuoteSearchItem quoteSearchItem) {
        int i = 2 % 2;
        this.ColorUtils.add(quoteSearchItem);
        this.ToggleMessageCompanion.setValue(new SymbolSearchViewModelState.UpdatePickedList(this.ColorUtils));
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel = (StockAnalysisWatchlistSymbolSearchViewModel) objArr[0];
        QuoteSearchItem quoteSearchItem = (QuoteSearchItem) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quoteSearchItem, "");
        stockAnalysisWatchlistSymbolSearchViewModel.ColorUtils.remove(quoteSearchItem);
        stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion.setValue(new SymbolSearchViewModelState.UpdatePickedList(stockAnalysisWatchlistSymbolSearchViewModel.ColorUtils));
        if (((Integer) ColorUtils(-731691577, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{stockAnalysisWatchlistSymbolSearchViewModel}, 731691579, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage())).intValue() == 0) {
            int i2 = ToggleMessage + 101;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.HidePickedItems.INSTANCE);
                throw null;
            }
            stockAnalysisWatchlistSymbolSearchViewModel.ToggleMessageCompanion.setValue(SymbolSearchViewModelState.HidePickedItems.INSTANCE);
            int i3 = ToggleMessage + 81;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel = (StockAnalysisWatchlistSymbolSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockAnalysisWatchlistSymbolSearchViewModel.ColorUtils.size();
            throw null;
        }
        int size = stockAnalysisWatchlistSymbolSearchViewModel.ColorUtils.size();
        int i3 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return Integer.valueOf(size);
    }

    public final void IsEnabledMessageCompanion(QuoteSearchItem quoteSearchItem) {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(-672760794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, quoteSearchItem}, 672760794, iIsEnabledMessage, JsonToStringWriter.IsEnabledMessage());
    }

    public final int ColorUtils() {
        return ((Integer) ColorUtils(-731691577, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this}, 731691579, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage())).intValue();
    }

    public final MutableLiveData<SymbolSearchViewModelState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<SymbolSearchViewModelState> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 77;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final List<QuoteSearchItem> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        List<QuoteSearchItem> list = this.ColorUtils;
        int i5 = i3 + 37;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    private final Maybe<List<QuoteSearchItem>> IsEnabledMessage(String str) {
        return (Maybe) ColorUtils(-1696856237, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, str}, 1696856238, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchViewModel, th);
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(boolean z, StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(z, stockAnalysisWatchlistSymbolSearchViewModel, list);
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
