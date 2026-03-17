package br.com.xpinc.stock.analysis.watchlist.ordination.presentation;

import androidx.view.MutableLiveData;
import androidx.view.Observer;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepository;
import br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalytics;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u000fJ\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0007¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0014\u0010&R \u0010 \u001a\b\u0012\u0004\u0012\u00020'0\"8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b\u0017\u0010&R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\"8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R(\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130(0\"8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b\u001b\u0010&R'\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130(0)8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;)V", "", "onCreate", "()V", "FlutterError", "onCleared", "", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "ColorUtils", "(Ljava/util/List;)V", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Z", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ColorUtilsCompanion", "WakelockPlusApi", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationState;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/OrdinationButtonState;", "", "Landroidx/lifecycle/Observer;", "ToggleMessage", "Lkotlin/Lazy;", "()Landroidx/lifecycle/Observer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<OrdinationButtonState> WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WatchlistOrdinationAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MutableLiveData<List<SymbolArgs>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<WatchlistOrdinationState> WakelockPlusApiCompanion;
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final WatchlistOrdinationRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = (~i4) | i8;
        int i10 = ~(i4 | i8);
        int i11 = i3 + i2 + i + ((-714989572) * i5) + (1142003473 * i6);
        int i12 = i11 * i11;
        int i13 = (((-190873766) * i3) - 1983905792) + (1136689320 * i2) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i) + ((-1891631104) * i5) + ((-1355808768) * i6) + ((-1882259456) * i12);
        int i14 = (i3 * (-1158907614)) + 1427560840 + (i2 * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + (i * (-1158906635)) + (i5 * 1387703340) + (i6 * 1202573125) + (i12 * (-451215360));
        int i15 = i13 + (i14 * i14 * (-310837248));
        if (i15 != 1) {
            return i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr);
        }
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = (WatchlistOrdinationViewModel) objArr[0];
        int i16 = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        watchlistOrdinationViewModel.WakelockPlusApi.setValue(new OrdinationButtonState.Loading());
        int i17 = WakelockPlusApiCodec + 17;
        ArtificialStackFrames = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    @Inject
    public WatchlistOrdinationViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, WatchlistOrdinationAnalytics watchlistOrdinationAnalytics, CrashReporter crashReporter, WatchlistOrdinationRepository watchlistOrdinationRepository) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(watchlistOrdinationAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(watchlistOrdinationRepository, "");
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtils = watchlistOrdinationAnalytics;
        this.ColorUtilsCompanion = crashReporter;
        this.FlutterError = watchlistOrdinationRepository;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.Messages_gKt = mutableLiveData;
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 97;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Observer observerColorUtils = WatchlistOrdinationViewModel.ColorUtils(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 45;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return observerColorUtils;
                }
                throw null;
            }
        });
    }

    private final Observer<List<SymbolArgs>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Observer<List<SymbolArgs>> observer = (Observer) this.ToggleMessage.getValue();
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return observer;
        }
        throw null;
    }

    private static final Observer ColorUtilsCompanion(final WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        Observer observer = new Observer() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistOrdinationViewModel.FlutterError(this.FlutterError, (List) obj);
                int i5 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        int i2 = ArtificialStackFrames + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return observer;
    }

    private static final void ColorUtils(WatchlistOrdinationViewModel watchlistOrdinationViewModel, List list) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
            Intrinsics.checkNotNullParameter(list, "");
            MutableLiveData<Boolean> mutableLiveData = watchlistOrdinationViewModel.Messages_gKt;
            list.size();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        MutableLiveData<Boolean> mutableLiveData2 = watchlistOrdinationViewModel.Messages_gKt;
        if (list.size() >= 0) {
            int i3 = ArtificialStackFrames + 99;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        mutableLiveData2.setValue(Boolean.valueOf(z));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = (WatchlistOrdinationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistOrdinationViewModel.ColorUtils.ColorUtils();
            watchlistOrdinationViewModel.ToggleMessageCompanion.observeForever(watchlistOrdinationViewModel.ColorUtilsCompanion());
            int i3 = 16 / 0;
        } else {
            watchlistOrdinationViewModel.ColorUtils.ColorUtils();
            watchlistOrdinationViewModel.ToggleMessageCompanion.observeForever(watchlistOrdinationViewModel.ColorUtilsCompanion());
        }
        int i4 = WakelockPlusApiCodec + 35;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.getValue();
            throw null;
        }
        List<SymbolArgs> value = this.ToggleMessageCompanion.getValue();
        if (value != null) {
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            WatchlistOrdinationRepository watchlistOrdinationRepository = this.FlutterError;
            List<SymbolArgs> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            int i3 = ArtificialStackFrames + 47;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            while (it.hasNext()) {
                int i5 = ArtificialStackFrames + 81;
                WakelockPlusApiCodec = i5 % 128;
                if (i5 % 2 != 0) {
                    arrayList.add(((SymbolArgs) it.next()).getSymbol());
                    int i6 = 93 / 0;
                } else {
                    arrayList.add(((SymbolArgs) it.next()).getSymbol());
                }
            }
            Single<Boolean> singleObserveOn = watchlistOrdinationRepository.IsEnabledMessageCompanion(arrayList).subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 103;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    Unit unit = (Unit) WatchlistOrdinationViewModel.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1544424913, -1544424910, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
                    int i10 = ColorUtils + 43;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    return unit;
                }
            };
            Single<Boolean> singleDoFinally = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessageCompanion + 23;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    WatchlistOrdinationViewModel.ColorUtilsCompanion(function1, obj);
                    int i10 = ColorUtils + 67;
                    IsEnabledMessageCompanion = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i11 = 65 / 0;
                    }
                }
            }).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda2
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i7 = 2 % 2;
                    int i8 = FlutterError + 99;
                    IsEnabledMessageCompanion = i8 % 128;
                    Object obj = null;
                    if (i8 % 2 != 0) {
                        WatchlistOrdinationViewModel.IsEnabledMessage(this.IsEnabledMessage);
                        throw null;
                    }
                    WatchlistOrdinationViewModel.IsEnabledMessage(this.IsEnabledMessage);
                    int i9 = IsEnabledMessageCompanion + 123;
                    FlutterError = i9 % 128;
                    if (i9 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 45;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    Unit unitIsEnabledMessageCompanion = WatchlistOrdinationViewModel.IsEnabledMessageCompanion(this.FlutterError, (Boolean) obj);
                    int i10 = ColorUtilsCompanion + 103;
                    IsEnabledMessage = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i11 = 32 / 0;
                    }
                    return unitIsEnabledMessageCompanion;
                }
            };
            Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 7;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    WatchlistOrdinationViewModel.FlutterError(function12, obj);
                    if (i9 == 0) {
                        int i10 = 68 / 0;
                    }
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda5
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unitIsEnabledMessage;
                    int i7 = 2 % 2;
                    int i8 = ColorUtilsCompanion + 111;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 == 0) {
                        unitIsEnabledMessage = WatchlistOrdinationViewModel.IsEnabledMessage(this.IsEnabledMessage, (Throwable) obj);
                        int i9 = 49 / 0;
                    } else {
                        unitIsEnabledMessage = WatchlistOrdinationViewModel.IsEnabledMessage(this.IsEnabledMessage, (Throwable) obj);
                    }
                    int i10 = ColorUtils + 17;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    return unitIsEnabledMessage;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel$$ExternalSyntheticLambda6
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 31;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    WatchlistOrdinationViewModel.IsEnabledMessageCompanion(function13, obj);
                    if (i9 != 0) {
                        int i10 = 57 / 0;
                    }
                }
            }));
        }
        int i7 = WakelockPlusApiCodec + 85;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 50 / 0;
        }
    }

    private static final Unit FlutterError(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        watchlistOrdinationViewModel.WakelockPlusApi.setValue(new OrdinationButtonState.Loading());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCodec + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 94 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 25;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 11 / 0;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i;
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = (WatchlistOrdinationViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        if (bool.booleanValue()) {
            watchlistOrdinationViewModel.WakelockPlusApiCompanion.setValue(WatchlistOrdinationState.ColorUtilsCompanion);
            watchlistOrdinationViewModel.ColorUtils.FlutterError();
            i = WakelockPlusApiCodec + 85;
        } else {
            watchlistOrdinationViewModel.WakelockPlusApiCompanion.setValue(WatchlistOrdinationState.IsEnabledMessage);
            i = WakelockPlusApiCodec + 119;
        }
        ArtificialStackFrames = i % 128;
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 123;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 49 / 0;
        }
    }

    private static final Unit FlutterError(WatchlistOrdinationViewModel watchlistOrdinationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
            CrashReporter crashReporter = watchlistOrdinationViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            watchlistOrdinationViewModel.WakelockPlusApiCompanion.setValue(WatchlistOrdinationState.IsEnabledMessage);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistOrdinationViewModel, "");
        CrashReporter crashReporter2 = watchlistOrdinationViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        watchlistOrdinationViewModel.WakelockPlusApiCompanion.setValue(WatchlistOrdinationState.IsEnabledMessage);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCleared();
            this.ToggleMessageCompanion.removeObserver(ColorUtilsCompanion());
            int i3 = 1 / 0;
        } else {
            super.onCleared();
            this.ToggleMessageCompanion.removeObserver(ColorUtilsCompanion());
        }
    }

    public final void ColorUtils(List<SymbolArgs> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!IsEnabledMessageCompanion(p0)) {
            this.WakelockPlusApiCompanion.postValue(WatchlistOrdinationState.ColorUtils);
            int i2 = ArtificialStackFrames + 49;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        int i3 = ArtificialStackFrames + 81;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            this.WakelockPlusApiCompanion.postValue(WatchlistOrdinationState.IsEnabledMessageCompanion);
        } else {
            this.WakelockPlusApiCompanion.postValue(WatchlistOrdinationState.IsEnabledMessageCompanion);
            int i4 = 4 / 0;
        }
    }

    private final boolean IsEnabledMessageCompanion(List<SymbolArgs> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.getValue();
            obj.hashCode();
            throw null;
        }
        ArrayList value = this.ToggleMessageCompanion.getValue();
        if (value == null) {
            value = new ArrayList();
        }
        if (value.isEmpty()) {
            return false;
        }
        Iterator<T> it = p0.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = ArtificialStackFrames + 33;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                it.next();
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (i3 < 0) {
                int i5 = ArtificialStackFrames + 61;
                WakelockPlusApiCodec = i5 % 128;
                if (i5 % 2 != 0) {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual((SymbolArgs) next, CollectionsKt.getOrNull(value, i3))) {
                return true;
            }
            i3++;
        }
        return false;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = (WatchlistOrdinationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(watchlistOrdinationViewModel);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return unitFlutterError;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessage(new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -320057457, 320057459, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public final MutableLiveData<WatchlistOrdinationState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<WatchlistOrdinationState> mutableLiveData = this.WakelockPlusApiCompanion;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<List<SymbolArgs>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<SymbolArgs>> mutableLiveData = this.ToggleMessageCompanion;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<OrdinationButtonState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 21;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        MutableLiveData<OrdinationButtonState> mutableLiveData = this.WakelockPlusApi;
        int i4 = i2 + 91;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return mutableLiveData;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        IsEnabledMessage(new Object[]{function1, obj}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -630024907, 630024907, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(WatchlistOrdinationViewModel watchlistOrdinationViewModel, Boolean bool) {
        return (Unit) IsEnabledMessage(new Object[]{watchlistOrdinationViewModel, bool}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1907704937, -1907704933, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private static final void Messages_gKt(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        IsEnabledMessage(new Object[]{watchlistOrdinationViewModel}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 436062011, -436062010, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(new Object[]{watchlistOrdinationViewModel}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 436062011, -436062010, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        } else {
            IsEnabledMessage(new Object[]{watchlistOrdinationViewModel}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 436062011, -436062010, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
            int i3 = 68 / 0;
        }
    }

    public static /* synthetic */ Observer ColorUtils(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(watchlistOrdinationViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Observer observerColorUtilsCompanion = ColorUtilsCompanion(watchlistOrdinationViewModel);
        int i3 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return observerColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(new Object[]{function1, obj}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -630024907, 630024907, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
            throw null;
        }
        IsEnabledMessage(new Object[]{function1, obj}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -630024907, 630024907, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i3 = ArtificialStackFrames + 45;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistOrdinationViewModel watchlistOrdinationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(watchlistOrdinationViewModel, th);
            throw null;
        }
        Unit unitFlutterError = FlutterError(watchlistOrdinationViewModel, th);
        int i3 = ArtificialStackFrames + 23;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistOrdinationViewModel watchlistOrdinationViewModel) {
        return (Unit) IsEnabledMessage(new Object[]{watchlistOrdinationViewModel}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1544424913, -1544424910, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCodec + 51;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistOrdinationViewModel watchlistOrdinationViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessage(new Object[]{watchlistOrdinationViewModel, bool}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1907704937, -1907704933, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i3 = ArtificialStackFrames + 107;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(WatchlistOrdinationViewModel watchlistOrdinationViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(watchlistOrdinationViewModel, list);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ArtificialStackFrames + 37;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }
}
