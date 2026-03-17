package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepository;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.scope.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R'\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00178GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;)V", "", "ToggleMessage", "()V", "IsEnabledMessageCompanion", "WakelockPlusApi", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessage", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetState;", "Messages_gKt", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetAction;", "WakelockPlusApiCompanion", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistBottomSheetViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WatchlistsBottomSheetRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final Lazy Messages_gKt;
    private final Lazy WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i3 | i | i6);
        int i13 = i11 | i12;
        int i14 = i10 | i;
        int i15 = i + i6 + i2 + (112060874 * i5) + ((-1891258303) * i4);
        int i16 = i15 * i15;
        int i17 = (i * 1286644997) + 1783103488 + (1286644997 * i6) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i2) + ((-1427111936) * i5) + (1712848896 * i4) + (159514624 * i16);
        int i18 = ((i * (-1669307009)) - 1771304782) + (i6 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i2 * (-1669306445)) + (i5 * (-1582645698)) + (i4 * (-198941581)) + (i16 * (-203030528));
        int i19 = i17 + (i18 * i18 * (-2008154112));
        if (i19 != 1) {
            return i19 != 2 ? i19 != 3 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }
        int i20 = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i21 = ToggleMessage + 17;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % 2;
        return mutableLiveData;
    }

    @Inject
    public WatchlistBottomSheetViewModel(WatchlistsBottomSheetRepository watchlistsBottomSheetRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, String str) {
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = watchlistsBottomSheetRepository;
        this.FlutterError = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessage = WatchlistBottomSheetViewModel.IsEnabledMessage();
                if (i3 == 0) {
                    int i4 = 95 / 0;
                }
                return mutableLiveDataIsEnabledMessage;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 125;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtils = WatchlistBottomSheetViewModel.ColorUtils();
                int i4 = ColorUtilsCompanion + 65;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 109;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int iIsEnabledMessage = R.dimen.IsEnabledMessage();
                    int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
                    int iIsEnabledMessage3 = R.dimen.IsEnabledMessage();
                    return (MutableLiveData) WatchlistBottomSheetViewModel.ColorUtils(1702178187, iIsEnabledMessage2, iIsEnabledMessage, R.dimen.IsEnabledMessage(), iIsEnabledMessage3, -1702178187, new Object[0]);
                }
                int iIsEnabledMessage4 = R.dimen.IsEnabledMessage();
                int iIsEnabledMessage5 = R.dimen.IsEnabledMessage();
                int iIsEnabledMessage6 = R.dimen.IsEnabledMessage();
                throw null;
            }
        });
        ToggleMessage();
    }

    private static final MutableLiveData WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApi + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<List<WatchlistVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<List<WatchlistVO>> mutableLiveData = (MutableLiveData) this.ColorUtilsCompanion.getValue();
        int i3 = ToggleMessage + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData ArtificialStackFrames() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<WatchlistBottomSheetState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<WatchlistBottomSheetState> mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
        int i4 = ToggleMessage + 117;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<WatchlistsBottomSheetAction> ToggleMessageCompanion() {
        MutableLiveData<WatchlistsBottomSheetAction> mutableLiveData;
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
            int i3 = 32 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
        }
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<WatchlistVO>> singleObserveOn = this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessage).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistBottomSheetViewModel.ColorUtilsCompanion(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitColorUtilsCompanion = WatchlistBottomSheetViewModel.ColorUtilsCompanion(this.IsEnabledMessage);
                int i4 = ColorUtilsCompanion + 21;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<List<WatchlistVO>> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function1, obj};
                WatchlistBottomSheetViewModel.ColorUtils(-2038626243, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 2038626246, objArr);
                int i5 = IsEnabledMessage + 99;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistBottomSheetViewModel.IsEnabledMessageCompanion(this.FlutterError, (List) obj);
                int i5 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super List<WatchlistVO>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistBottomSheetViewModel.IsEnabledMessage(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.FlutterError};
                    return (Unit) WatchlistBottomSheetViewModel.ColorUtils(63944806, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -63944804, objArr);
                }
                Object[] objArr2 = {this.FlutterError};
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    WatchlistBottomSheetViewModel.IsEnabledMessageCompanion(function13, obj);
                    throw null;
                }
                WatchlistBottomSheetViewModel.IsEnabledMessageCompanion(function13, obj);
                int i4 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
            watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.ColorUtils);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
        watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.ColorUtils);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
            watchlistBottomSheetViewModel.ColorUtilsCompanion().setValue(list);
            watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.ColorUtilsCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
        watchlistBottomSheetViewModel.ColorUtilsCompanion().setValue(list);
        watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.ColorUtilsCompanion);
        int i3 = 2 / 0;
        return Unit.INSTANCE;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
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

    private static final Unit IsEnabledMessage(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
            watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.IsEnabledMessage);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
        watchlistBottomSheetViewModel.Messages_gKt().setValue(WatchlistBottomSheetState.IsEnabledMessage);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion().setValue(WatchlistsBottomSheetAction.FlutterError);
            throw null;
        }
        ToggleMessageCompanion().setValue(WatchlistsBottomSheetAction.FlutterError);
        int i3 = WakelockPlusApi + 41;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage();
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        int i5 = ToggleMessage + 25;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModel = (WatchlistBottomSheetViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(watchlistBottomSheetViewModel);
        int i4 = WakelockPlusApi + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage3 = R.dimen.IsEnabledMessage();
        MutableLiveData mutableLiveData = (MutableLiveData) ColorUtils(1693449653, iIsEnabledMessage2, iIsEnabledMessage, R.dimen.IsEnabledMessage(), iIsEnabledMessage3, -1693449652, new Object[0]);
        int i4 = ToggleMessage + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData WakelockPlusApiCompanion() {
        int iIsEnabledMessage = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage3 = R.dimen.IsEnabledMessage();
        return (MutableLiveData) ColorUtils(1693449653, iIsEnabledMessage2, iIsEnabledMessage, R.dimen.IsEnabledMessage(), iIsEnabledMessage3, -1693449652, new Object[0]);
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = ToggleMessage + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataWakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ToggleMessage + 123;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessage + 123;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.dimen.IsEnabledMessage();
        ColorUtils(-2038626243, R.dimen.IsEnabledMessage(), iIsEnabledMessage, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 2038626246, new Object[]{function1, obj});
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        Object[] objArr = {watchlistBottomSheetViewModel};
        return (Unit) ColorUtils(63944806, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -63944804, objArr);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(watchlistBottomSheetViewModel);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistBottomSheetViewModel);
        int i3 = WakelockPlusApi + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(watchlistBottomSheetViewModel, list);
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int iIsEnabledMessage = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
        int iIsEnabledMessage3 = R.dimen.IsEnabledMessage();
        return (MutableLiveData) ColorUtils(1702178187, iIsEnabledMessage2, iIsEnabledMessage, R.dimen.IsEnabledMessage(), iIsEnabledMessage3, -1702178187, new Object[0]);
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataArtificialStackFrames = ArtificialStackFrames();
        int i4 = WakelockPlusApi + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataArtificialStackFrames;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
