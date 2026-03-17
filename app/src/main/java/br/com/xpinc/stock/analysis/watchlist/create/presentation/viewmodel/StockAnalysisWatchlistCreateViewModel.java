package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepository;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateButtonState;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 52\u00020\u0001:\u00015B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001c¢\u0006\u0004\b\u0015\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020(0'8\u0007¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b\u0017\u0010*R \u0010,\u001a\b\u0012\u0004\u0012\u00020+0'8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b\u0013\u0010*R\"\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0'8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b\u0016\u0010*R\u0016\u0010\u001e\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0017\u00101R!\u00104\u001a\b\u0012\u0004\u0012\u00020(0\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b\u001f\u00103"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "(Ljava/util/List;)V", "", "(I)V", "WakelockPlusApi", "ToggleMessage", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalytics;", "ToggleMessageCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;", "Messages_gKt", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateViewModelState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState;", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/lang/String;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/util/List;", "Lkotlin/Lazy;", "()Ljava/util/List;", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackDefault = 0;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<WatchlistCreateButtonState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<QuoteSearchItem> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockAnalysisWatchlistCreateInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockAnalysisWatchlistCreateAnalytics ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final StockAnalysisWatchlistCreateRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CrashReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<WatchlistCreateViewModelState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private MutableLiveData<Integer> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i5));
        int i10 = ~(i6 | i5);
        int i11 = ~i5;
        int i12 = (~(i | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i6 + i5 + i3 + ((-1570926368) * i2) + ((-1409401439) * i4);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i6) - 657981440) + (821186744 * i5) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i3) + (1124073472 * i2) + ((-332922880) * i4) + ((-1182662656) * i15);
        int i17 = (i6 * 1410161459) + 847508490 + (i5 * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i3 * 1410159841) + (i2 * 1126552800) + (i4 * (-1948647807)) + (i15 * (-1287520256));
        int i18 = i16 + (i17 * i17 * (-1577189376));
        if (i18 == 1) {
            return FlutterError(objArr);
        }
        if (i18 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 == 3) {
            return ColorUtils(objArr);
        }
        if (i18 == 4) {
            int i19 = 2 % 2;
            int i20 = ArtificialStackFrames + 105;
            WakelockPlusApiCompanioncodec2 = i20 % 128;
            if (i20 % 2 == 0) {
                return CollectionsKt.listOf((Object[]) new WatchlistCreateViewModelState[]{WatchlistCreateViewModelState.CreateName.INSTANCE, WatchlistCreateViewModelState.ChooseSymbols.INSTANCE});
            }
            WatchlistCreateViewModelState[] watchlistCreateViewModelStateArr = new WatchlistCreateViewModelState[5];
            watchlistCreateViewModelStateArr[1] = WatchlistCreateViewModelState.CreateName.INSTANCE;
            watchlistCreateViewModelStateArr[0] = WatchlistCreateViewModelState.ChooseSymbols.INSTANCE;
            return CollectionsKt.listOf((Object[]) watchlistCreateViewModelStateArr);
        }
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) objArr[0];
        int i21 = 2 % 2;
        int i22 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i22 % 128;
        int i23 = i22 % 2;
        stockAnalysisWatchlistCreateViewModel.ColorUtils.IsEnabledMessageCompanion();
        int i24 = WakelockPlusApiCompanioncodec2 + 119;
        ArtificialStackFrames = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    @Inject
    public StockAnalysisWatchlistCreateViewModel(StockAnalysisWatchlistCreateRepository stockAnalysisWatchlistCreateRepository, StockAnalysisWatchlistCreateAnalytics stockAnalysisWatchlistCreateAnalytics, CrashReporter crashReporter, StockAnalysisWatchlistCreateInteractor stockAnalysisWatchlistCreateInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateRepository, "");
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = stockAnalysisWatchlistCreateRepository;
        this.ColorUtils = stockAnalysisWatchlistCreateAnalytics;
        this.FlutterError = crashReporter;
        this.IsEnabledMessageCompanion = stockAnalysisWatchlistCreateInteractor;
        this.IsEnabledMessage = scheduler;
        this.ToggleMessage = scheduler2;
        this.ToggleMessageCompanion = new MutableLiveData<>(WatchlistCreateViewModelState.CreateName.INSTANCE);
        this.WakelockPlusApiCompanion = new MutableLiveData<>(WatchlistCreateButtonState.Enable.INSTANCE);
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApi = "";
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = "";
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                List listIsEnabledMessageCompanion = StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return listIsEnabledMessageCompanion;
            }
        });
    }

    private final List<WatchlistCreateViewModelState> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<WatchlistCreateViewModelState> list = (List) this.ArtificialStackFrames.getValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 81;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WatchlistCreateViewModelState value = this.ToggleMessageCompanion.getValue();
        if (Intrinsics.areEqual(value, WatchlistCreateViewModelState.CreateName.INSTANCE)) {
            int i2 = WakelockPlusApiCompanioncodec2 + 9;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(1);
            this.WakelockPlusApiCompanion.setValue(WatchlistCreateButtonState.Disable.INSTANCE);
            this.ToggleMessageCompanion.setValue(WatchlistCreateViewModelState.ChooseSymbols.INSTANCE);
            return;
        }
        if (Intrinsics.areEqual(value, WatchlistCreateViewModelState.ChooseSymbols.INSTANCE)) {
            int i4 = ArtificialStackFrames + 67;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            this.ColorUtils.ColorUtils(p0);
            IsEnabledMessageCompanion(p0);
            int i6 = WakelockPlusApiCompanioncodec2 + 11;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private void IsEnabledMessageCompanion(String p0) {
        int size;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            List<QuoteSearchItem> list = this.WakelockPlusApiCodec;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        List<QuoteSearchItem> list2 = this.WakelockPlusApiCodec;
        if (list2 == null || list2.isEmpty() || StringsKt.isBlank(this.WakelockPlusApi)) {
            this.ToggleMessageCompanion.setValue(WatchlistCreateViewModelState.Error.INSTANCE);
            return;
        }
        List<QuoteSearchItem> list3 = this.WakelockPlusApiCodec;
        int i3 = 0;
        if (list3 != null) {
            int i4 = ArtificialStackFrames + 7;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 != 0) {
                size = list3.size();
                int i5 = 90 / 0;
            } else {
                size = list3.size();
            }
            i3 = size;
        }
        if (i3 >= this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
            this.ToggleMessageCompanion.setValue(new WatchlistCreateViewModelState.SymbolsListLimitReached(this.IsEnabledMessageCompanion.ColorUtils()));
        } else {
            this.WakelockPlusApiCompanion.setValue(WatchlistCreateButtonState.Loading.INSTANCE);
            ColorUtils(p0);
        }
    }

    private void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockAnalysisWatchlistCreateRepository stockAnalysisWatchlistCreateRepository = this.ColorUtilsCompanion;
        String str = this.WakelockPlusApi;
        String str2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        List<QuoteSearchItem> list = this.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(list);
        Single<Watchlist> singleObserveOn = stockAnalysisWatchlistCreateRepository.IsEnabledMessage(str, str2, list).subscribeOn(this.ToggleMessage).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(stockAnalysisWatchlistCreateViewModel, p0, (Watchlist) obj);
                }
                Unit unitIsEnabledMessageCompanion = StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(stockAnalysisWatchlistCreateViewModel, p0, (Watchlist) obj);
                int i5 = 21 / 0;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super Watchlist> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(function1, obj);
                    throw null;
                }
                StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1920442637, 1920442640, new Object[]{this.ColorUtilsCompanion});
                    int i4 = 66 / 0;
                } else {
                    unit = (Unit) StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1920442637, 1920442640, new Object[]{this.ColorUtilsCompanion});
                }
                int i5 = IsEnabledMessage + 7;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 83 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockAnalysisWatchlistCreateViewModel.ColorUtils(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateViewModel, "");
        MutableLiveData<WatchlistCreateViewModelState> mutableLiveData = stockAnalysisWatchlistCreateViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(watchlist);
        mutableLiveData.setValue(new WatchlistCreateViewModelState.Success(watchlist));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) objArr[0];
        String str = (String) objArr[1];
        final Watchlist watchlist = (Watchlist) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        stockAnalysisWatchlistCreateViewModel.WakelockPlusApiCompanion.setValue(WatchlistCreateButtonState.Disable.INSTANCE);
        stockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(watchlist.getId());
        IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -759639550, 759639552, new Object[]{stockAnalysisWatchlistCreateViewModel});
        KotlinExtensionsKt.IsEnabledMessageCompanion(stockAnalysisWatchlistCreateViewModel, 600L, stockAnalysisWatchlistCreateViewModel.ToggleMessage, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, watchlist);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StockAnalysisWatchlistCreateViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, watchlist);
                int i4 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
        stockAnalysisWatchlistCreateViewModel.ColorUtils.FlutterError(str);
        Unit unit = Unit.INSTANCE;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateViewModel, "");
        stockAnalysisWatchlistCreateViewModel.ToggleMessageCompanion.setValue(WatchlistCreateViewModelState.Error.INSTANCE);
        stockAnalysisWatchlistCreateViewModel.WakelockPlusApiCompanion.setValue(WatchlistCreateButtonState.Disable.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void FlutterError(String p0) {
        WatchlistCreateButtonState.Disable disable;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(p0, 3);
        MutableLiveData<WatchlistCreateButtonState> mutableLiveData = this.WakelockPlusApiCompanion;
        if (zIsEnabledMessageCompanion) {
            int i2 = ArtificialStackFrames + 35;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            this.WakelockPlusApi = p0;
            disable = WatchlistCreateButtonState.Enable.INSTANCE;
        } else {
            disable = WatchlistCreateButtonState.Disable.INSTANCE;
            int i4 = ArtificialStackFrames + 105;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        mutableLiveData.setValue(disable);
        int i6 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void ColorUtils(List<QuoteSearchItem> p0) {
        WatchlistCreateButtonState.Disable disable;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i2 % 128;
        Boolean boolValueOf = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCodec = p0;
            boolValueOf.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCodec = p0;
        MutableLiveData<WatchlistCreateButtonState> mutableLiveData = this.WakelockPlusApiCompanion;
        if (p0 != null) {
            int i3 = ArtificialStackFrames + 63;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            boolValueOf = Boolean.valueOf(p0.isEmpty());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            IsEnabledMessageCompanion(2);
            disable = WatchlistCreateButtonState.Enable.INSTANCE;
        } else {
            IsEnabledMessageCompanion(1);
            disable = WatchlistCreateButtonState.Disable.INSTANCE;
        }
        mutableLiveData.setValue(disable);
        int i5 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(1);
        this.ToggleMessageCompanion.setValue(WatchlistCreateViewModelState.CreateName.INSTANCE);
        int i4 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.setValue(Integer.valueOf(p0 * (100 / (ToggleMessage().size() + 1))));
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistCreateViewModel.Messages_gKt.setValue(100);
        int i4 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockAnalysisWatchlistCreateViewModel);
        int i4 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 728336128, -728336128, new Object[]{this});
    }

    public final MutableLiveData<WatchlistCreateViewModelState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 3;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<WatchlistCreateViewModelState> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i2 + 109;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 17;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 87;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<WatchlistCreateButtonState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<WatchlistCreateButtonState> mutableLiveData = this.WakelockPlusApiCompanion;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return mutableLiveData;
    }

    private static final List Messages_gKt() {
        int iColorUtilsCompanion = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        return (List) IsEnabledMessageCompanion(iColorUtilsCompanion, UserContentController.AnonymousClass2.ColorUtilsCompanion(), iColorUtilsCompanion2, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 148480411, -148480407, new Object[0]);
    }

    private final void WakelockPlusApi() {
        IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -759639550, 759639552, new Object[]{this});
    }

    private static final Unit ColorUtilsCompanion(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel, String str, Watchlist watchlist) {
        return (Unit) IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 625294247, -625294246, new Object[]{stockAnalysisWatchlistCreateViewModel, str, watchlist});
    }

    static {
        int i = ICustomTabsCallbackDefault + 57;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockAnalysisWatchlistCreateViewModel, watchlist);
        int i4 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel, String str, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 625294247, -625294246, new Object[]{stockAnalysisWatchlistCreateViewModel, str, watchlist});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = UserContentController.AnonymousClass2.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = UserContentController.AnonymousClass2.ColorUtilsCompanion();
            return (List) IsEnabledMessageCompanion(iColorUtilsCompanion, UserContentController.AnonymousClass2.ColorUtilsCompanion(), iColorUtilsCompanion2, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 148480411, -148480407, new Object[0]);
        }
        int iColorUtilsCompanion3 = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        List list = (List) IsEnabledMessageCompanion(iColorUtilsCompanion3, UserContentController.AnonymousClass2.ColorUtilsCompanion(), iColorUtilsCompanion4, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 148480411, -148480407, new Object[0]);
        int i3 = 14 / 0;
        return list;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel) {
        return (Unit) IsEnabledMessageCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1920442637, 1920442640, new Object[]{stockAnalysisWatchlistCreateViewModel});
    }
}
