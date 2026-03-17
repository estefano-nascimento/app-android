package br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistException;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetListAnalytics;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListMapper;
import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.AssetsListState;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\u0004\b\u0019\u0010\u0013J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0017J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R!\u0010)\u001a\b\u0012\u0004\u0012\u00020%0$8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0019\u0010(R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0019\u0010+"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/StockAssetsListViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "p3", "Ljava/util/Locale;", "p4", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalytics;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;Ljava/util/Locale;Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalytics;)V", "", "", "", "FlutterError", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "IsEnabledMessage", "ColorUtils", "()V", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "Messages_gKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "WakelockPlusApi", "Ljava/util/Locale;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetListAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "ToggleMessageCompanion", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Ljava/util/List;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<StockAssetItemVO> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String Messages_gKt;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockAssetListAnalytics WakelockPlusApi;
    private final StockAssetsListInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CrashReporter ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Locale IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i4 | i6;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = ~(i8 | i9);
        int i11 = ~i4;
        int i12 = i10 | (~(i11 | i));
        int i13 = ~(i9 | i4);
        int i14 = i12 | i13;
        int i15 = (~(i | i11 | i6)) | i13;
        int i16 = i4 + i6 + i3 + (1881146393 * i2) + ((-1035018111) * i5);
        int i17 = i16 * i16;
        int i18 = ((i4 * (-1924067824)) - 304087040) + ((-1924067824) * i6) + (i7 * (-674303503)) + ((-674303503) * i14) + (674303503 * i15) + (1696595968 * i3) + (1612709888 * i2) + ((-182452224) * i5) + ((-1611137024) * i17);
        int i19 = (i4 * (-928100048)) + 945860906 + (i6 * (-928100048)) + (i7 * (-189)) + (i14 * (-189)) + (i15 * PsExtractor.PRIVATE_STREAM_1) + (i3 * (-928100237)) + (i2 * (-1331189957)) + (i5 * 1329932787) + (i17 * 1550319616);
        switch (i18 + (i19 * i19 * 1690828800)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public StockAssetsListViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, CrashReporter crashReporter, StockAssetsListInteractor stockAssetsListInteractor, Locale locale, StockAssetListAnalytics stockAssetListAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(stockAssetsListInteractor, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(stockAssetListAnalytics, "");
        this.ColorUtilsCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.ColorUtils = crashReporter;
        this.IsEnabledMessageCompanion = stockAssetsListInteractor;
        this.IsEnabledMessage = locale;
        this.WakelockPlusApi = stockAssetListAnalytics;
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 55;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = StockAssetsListViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtils + 115;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        this.ToggleMessageCompanion = CollectionsKt.emptyList();
    }

    private static final MutableLiveData Messages_gKt() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<AssetsListState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.ToggleMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final StockAssetsListViewModel stockAssetsListViewModel = (StockAssetsListViewModel) objArr[0];
        List<String> list = (List) objArr[1];
        int i = 2 % 2;
        stockAssetsListViewModel.getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = stockAssetsListViewModel.getCompositeDisposable();
        Single<Pair<List<Quote>, List<SecurityListResponse>>> singleObserveOn = stockAssetsListViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(list).subscribeOn(stockAssetsListViewModel.FlutterError).observeOn(stockAssetsListViewModel.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockAssetsListViewModel.FlutterError(this.ColorUtils, (Pair) obj);
                    throw null;
                }
                Unit unitFlutterError = StockAssetsListViewModel.FlutterError(this.ColorUtils, (Pair) obj);
                int i4 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super Pair<List<Quote>, List<SecurityListResponse>>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1963105664, R.animator.FlutterError(), 1963105669);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockAssetsListViewModel.ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1963105664, R.animator.FlutterError(), 1963105669);
                int i4 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockAssetsListViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 57;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockAssetsListViewModel.ColorUtils(function12, obj);
                    int i4 = 84 / 0;
                } else {
                    StockAssetsListViewModel.ColorUtils(function12, obj);
                }
                int i5 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 49 / 0;
                }
            }
        }));
        int i2 = ToggleMessage + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockAssetsListViewModel stockAssetsListViewModel, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
        MutableLiveData<AssetsListState> mutableLiveDataColorUtilsCompanion = stockAssetsListViewModel.ColorUtilsCompanion();
        Iterable iterable = (Iterable) pair.getFirst();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Quote quote = (Quote) it.next();
                StockAssetsListMapper stockAssetsListMapper = StockAssetsListMapper.INSTANCE;
                arrayList.add(StockAssetsListMapper.FlutterError(quote, stockAssetsListViewModel.IsEnabledMessage));
                int i3 = 20 / 0;
            } else {
                Quote quote2 = (Quote) it.next();
                StockAssetsListMapper stockAssetsListMapper2 = StockAssetsListMapper.INSTANCE;
                arrayList.add(StockAssetsListMapper.FlutterError(quote2, stockAssetsListViewModel.IsEnabledMessage));
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        mutableLiveDataColorUtilsCompanion.postValue(new AssetsListState.Success(arrayList));
        stockAssetsListViewModel.IsEnabledMessage((List<SecurityListResponse>) pair.getSecond());
        return Unit.INSTANCE;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
        stockAssetsListViewModel.ColorUtils.FlutterError(new StockWatchlistException("/analysis/v1/api/securitylist/symbols", th));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage(final List<SecurityListResponse> p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.IsEnabledMessageCompanion.ColorUtils().subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockAssetsListViewModel.IsEnabledMessage(this.ColorUtilsCompanion, p0, (ConnectionResult) obj);
                int i5 = FlutterError + 123;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockAssetsListViewModel.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                StockAssetsListViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = FlutterError + 25;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockAssetsListViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockAssetsListViewModel.IsEnabledMessageCompanion(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ToggleMessage + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockAssetsListViewModel stockAssetsListViewModel, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (connectionResult.getConnected()) {
            int i2 = ToggleMessage + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                stockAssetsListViewModel.ColorUtils((List<SecurityListResponse>) list);
                throw null;
            }
            stockAssetsListViewModel.ColorUtils((List<SecurityListResponse>) list);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
        CrashReporter crashReporter = stockAssetsListViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        CrashReporter.DefaultImpls.IsEnabledMessageCompanion(crashReporter, th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtils(List<SecurityListResponse> p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<StockAssetItemVO> flowableObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessage(p0).subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockAssetsListViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (StockAssetItemVO) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockAssetsListViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (StockAssetItemVO) obj);
                int i4 = IsEnabledMessage + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super StockAssetItemVO> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockAssetsListViewModel.FlutterError(function1, obj);
                int i5 = FlutterError + 29;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 92 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockAssetsListViewModel.IsEnabledMessage(this.FlutterError, (Throwable) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = StockAssetsListViewModel.IsEnabledMessage(this.FlutterError, (Throwable) obj);
                int i4 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockAssetsListViewModel.IsEnabledMessage(function12, obj);
                if (i4 != 0) {
                    int i5 = 74 / 0;
                }
            }
        }));
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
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

    private static final Unit IsEnabledMessage(StockAssetsListViewModel stockAssetsListViewModel, StockAssetItemVO stockAssetItemVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
        MutableLiveData<AssetsListState> mutableLiveDataColorUtilsCompanion = stockAssetsListViewModel.ColorUtilsCompanion();
        Intrinsics.checkNotNull(stockAssetItemVO);
        mutableLiveDataColorUtilsCompanion.postValue(new AssetsListState.Update(stockAssetItemVO));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Unit unit;
        StockAssetsListViewModel stockAssetsListViewModel = (StockAssetsListViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
            CrashReporter crashReporter = stockAssetsListViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            CrashReporter.DefaultImpls.IsEnabledMessageCompanion(crashReporter, th);
            unit = Unit.INSTANCE;
            int i3 = 1 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockAssetsListViewModel, "");
            CrashReporter crashReporter2 = stockAssetsListViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            CrashReporter.DefaultImpls.IsEnabledMessageCompanion(crashReporter2, th);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AssetsListState> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            mutableLiveDataColorUtilsCompanion.setValue(AssetsListState.Loading.INSTANCE);
            return;
        }
        mutableLiveDataColorUtilsCompanion.setValue(AssetsListState.Loading.INSTANCE);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(java.util.List<br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO> r13) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel.ColorUtilsCompanion(java.util.List):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockAssetsListViewModel stockAssetsListViewModel = (StockAssetsListViewModel) objArr[0];
        int i = 2 % 2;
        stockAssetsListViewModel.getCompositeDisposable().ColorUtilsCompanion(stockAssetsListViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion().subscribeOn(stockAssetsListViewModel.FlutterError).observeOn(stockAssetsListViewModel.ColorUtilsCompanion).subscribe(new Action() { // from class: br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel.StockAssetsListViewModel$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockAssetsListViewModel.ColorUtils();
                if (i4 == 0) {
                    int i5 = 3 / 0;
                }
            }
        }));
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = "";
        StockAssetsListViewModel stockAssetsListViewModel = (StockAssetsListViewModel) objArr[0];
        String str2 = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        StockAssetListAnalytics stockAssetListAnalytics = stockAssetsListViewModel.WakelockPlusApi;
        String str3 = stockAssetsListViewModel.Messages_gKt;
        if (str3 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = str3;
        }
        stockAssetListAnalytics.ColorUtilsCompanion(str2, str);
        int i6 = ToggleMessage + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 195237496, R.animator.FlutterError(), -195237494);
        int i4 = ToggleMessage + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void FlutterError() {
        ColorUtilsCompanion(new Object[]{this}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1332555025, R.animator.FlutterError(), 1332555029);
    }

    public final void FlutterError(String p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 51038499, R.animator.FlutterError(), -51038498);
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt = p0;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -51957015, R.animator.FlutterError(), 51957021);
    }

    private static final Unit WakelockPlusApi(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(new Object[]{stockAssetsListViewModel, th}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1861626009, R.animator.FlutterError(), 1861626012);
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 195237496, R.animator.FlutterError(), -195237494);
    }

    private final void FlutterError(List<String> p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 1021288178, R.animator.FlutterError(), -1021288178);
    }

    public static /* synthetic */ void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockAssetsListViewModel stockAssetsListViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stockAssetsListViewModel, pair);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockAssetsListViewModel, pair);
        int i3 = ToggleMessage + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockAssetsListViewModel, th);
        int i4 = ToggleMessage + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -51957015, R.animator.FlutterError(), 51957021);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ColorUtilsCompanion(new Object[]{function1, obj}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -51957015, R.animator.FlutterError(), 51957021);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataMessages_gKt = Messages_gKt();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAssetsListViewModel stockAssetsListViewModel, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockAssetsListViewModel, list, connectionResult);
        int i4 = ToggleMessage + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(new Object[]{stockAssetsListViewModel, th}, R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1861626009, R.animator.FlutterError(), 1861626012);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockAssetsListViewModel stockAssetsListViewModel, StockAssetItemVO stockAssetItemVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockAssetsListViewModel, stockAssetItemVO);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockAssetsListViewModel, stockAssetItemVO);
        int i3 = ToggleMessage + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockAssetsListViewModel stockAssetsListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(stockAssetsListViewModel, th);
        }
        ColorUtils(stockAssetsListViewModel, th);
        throw null;
    }
}
