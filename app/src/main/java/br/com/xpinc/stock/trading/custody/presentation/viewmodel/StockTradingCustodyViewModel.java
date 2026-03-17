package br.com.xpinc.stock.trading.custody.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt;
import br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody;
import br.com.xpinc.stock.trading.custody.presentation.mapper.StockTradingCustodyUiModelMapperKt;
import br.com.xpinc.stock.trading.custody.presentation.model.StockCustodyState;
import com.facetec.sdk.fp;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0017H\u0000¢\u0006\u0004\b \u0010\u0019J\u000f\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020'0&H\u0000¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u00020\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020'0&2\b\u0010\u0005\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010\u0019J\u000f\u0010.\u001a\u00020\u0017H\u0000¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\u0017H\u0000¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u0010\u0019J\u000f\u00101\u001a\u00020\u0017H\u0002¢\u0006\u0004\b1\u0010\u0019J\u000f\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u0010\u0019J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00107R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00107R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00108R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\u0006\n\u0004\b(\u00109R\u0014\u00101\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010;R\u0014\u0010\u001f\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0014\u00100\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010=R\u0014\u0010-\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010>R\u0016\u0010\u001b\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010@R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010@R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020B0\n8\u0007¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\b(\u0010C"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/viewmodel/StockTradingCustodyViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p3", "Landroidx/lifecycle/MutableLiveData;", "", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "Landroid/content/res/Resources;", "p6", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p7", "Ljava/util/Locale;", "p8", "<init>", "(Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/BehaviorSubject;Landroidx/lifecycle/MutableLiveData;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/content/res/Resources;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Ljava/util/Locale;)V", "", "onStart", "()V", "onStop", "WakelockPlusApiCompanion", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ColorUtilsCompanion", "Messages_gKt", "ICustomTabsCallback", "", "_CREATION", "()Z", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)V", "", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "IsEnabledMessage", "(Ljava/util/List;Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;)V", "ToggleMessage", "CoroutineDebuggingKt", "_BOUNDARY", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/Completable;", "WakelockPlusApiCodec", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "Lio/reactivex/Scheduler;", "Lio/reactivex/subjects/BehaviorSubject;", "Landroidx/lifecycle/MutableLiveData;", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Ljava/util/Locale;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingCustodyViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Resources Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private CompositeDisposable WakelockPlusApiCompanion;
    private final StockTradingCustodyInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Locale ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Double> FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RemoteConfigRepository ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private CompositeDisposable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableLiveData<StockCustodyState> WakelockPlusApiCompanionExternalSyntheticLambda0;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i4) | i5);
        int i11 = i9 | i10 | (~(i5 | i6));
        int i12 = (~(i6 | i4)) | (~(i7 | i4));
        int i13 = i8 | i10;
        int i14 = i4 + i5 + i2 + (793188503 * i) + (2090109681 * i3);
        int i15 = i14 * i14;
        int i16 = (837707615 * i4) + 1286602752 + ((-1676358574) * i5) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i2) + (1186463744 * i) + (1166540800 * i3) + ((-1956446208) * i15);
        int i17 = ((i4 * 1389925299) - 652765764) + (i5 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i2 * 1389926445) + (i * (-1551828341)) + (i3 * (-2047638435)) + (i15 * 1214709760);
        switch (i16 + (i17 * i17 * 445972480)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            case 10:
                return ArtificialStackFrames(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 13:
                StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
                List list = (List) objArr[1];
                int i18 = 2 % 2;
                Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
                MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
                Intrinsics.checkNotNull(list);
                mutableLiveData.postValue(new StockCustodyState.Success(list));
                Unit unit = Unit.INSTANCE;
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i19 % 128;
                int i20 = i19 % 2;
                return unit;
            case 14:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i21 = 2 % 2;
                int i22 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i22 % 128;
                int i23 = i22 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                function1.invoke(obj);
                int i24 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i24 % 128;
                int i25 = i24 % 2;
                return null;
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 17:
                return ICustomTabsCallback(objArr);
            case 18:
                StockTradingCustodyViewModel stockTradingCustodyViewModel2 = (StockTradingCustodyViewModel) objArr[0];
                StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) objArr[1];
                int i26 = 2 % 2;
                int i27 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i27 % 128;
                int i28 = i27 % 2;
                Unit unit2 = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel2, stockExchangeConnectionState}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1655192357, 1655192359, fp.AnonymousClass4.ColorUtils());
                int i29 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i29 % 128;
                int i30 = i29 % 2;
                return unit2;
            case 19:
                return _CREATION(objArr);
            case 20:
                return ICustomTabsCallbackDefault(objArr);
            case 21:
                return _BOUNDARY(objArr);
            case 22:
                return CoroutineDebuggingKt(objArr);
            case 23:
                final StockTradingCustodyViewModel stockTradingCustodyViewModel3 = (StockTradingCustodyViewModel) objArr[0];
                int i31 = 2 % 2;
                CompositeDisposable compositeDisposable = stockTradingCustodyViewModel3.getCompositeDisposable();
                Single<List<Custody>> singleObserveOn = stockTradingCustodyViewModel3.ColorUtilsCompanion.IsEnabledMessageCompanion().subscribeOn(stockTradingCustodyViewModel3.IsEnabledMessageCompanion).observeOn(stockTradingCustodyViewModel3.IsEnabledMessage);
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda25
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i32 = 2 % 2;
                        int i33 = FlutterError + 37;
                        IsEnabledMessage = i33 % 128;
                        int i34 = i33 % 2;
                        StockTradingCustodyViewModel stockTradingCustodyViewModel4 = this.IsEnabledMessageCompanion;
                        List list2 = (List) obj2;
                        if (i34 == 0) {
                            return StockTradingCustodyViewModel.FlutterError(stockTradingCustodyViewModel4, list2);
                        }
                        StockTradingCustodyViewModel.FlutterError(stockTradingCustodyViewModel4, list2);
                        throw null;
                    }
                };
                Consumer<? super List<Custody>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda26
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        int i32 = 2 % 2;
                        int i33 = ColorUtilsCompanion + 87;
                        FlutterError = i33 % 128;
                        int i34 = i33 % 2;
                        StockTradingCustodyViewModel.Messages_gKt(function12, obj2);
                        if (i34 == 0) {
                            return;
                        }
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                };
                final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda27
                    private static int FlutterError = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i32 = 2 % 2;
                        int i33 = FlutterError + 65;
                        IsEnabledMessageCompanion = i33 % 128;
                        int i34 = i33 % 2;
                        Unit unitWakelockPlusApiCompanion = StockTradingCustodyViewModel.WakelockPlusApiCompanion(this.ColorUtilsCompanion, (Throwable) obj2);
                        int i35 = FlutterError + 95;
                        IsEnabledMessageCompanion = i35 % 128;
                        int i36 = i35 % 2;
                        return unitWakelockPlusApiCompanion;
                    }
                };
                compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda28
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        int i32 = 2 % 2;
                        int i33 = FlutterError + 107;
                        IsEnabledMessage = i33 % 128;
                        int i34 = i33 % 2;
                        StockTradingCustodyViewModel.ICustomTabsCallback_Parcel(function13, obj2);
                        int i35 = IsEnabledMessage + 27;
                        FlutterError = i35 % 128;
                        int i36 = i35 % 2;
                    }
                }));
                int i32 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i32 % 128;
                int i33 = i32 % 2;
                return null;
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public StockTradingCustodyViewModel(StockTradingCustodyInteractor stockTradingCustodyInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, BehaviorSubject<Quote> behaviorSubject, MutableLiveData<Double> mutableLiveData, IReporter iReporter, Resources resources, RemoteConfigRepository remoteConfigRepository, Locale locale) {
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(locale, "");
        this.ColorUtilsCompanion = stockTradingCustodyInteractor;
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtils = behaviorSubject;
        this.FlutterError = mutableLiveData;
        this.WakelockPlusApi = iReporter;
        this.Messages_gKt = resources;
        this.ToggleMessageCompanion = remoteConfigRepository;
        this.ToggleMessage = locale;
        this.WakelockPlusApiCompanion = new CompositeDisposable();
        this.WakelockPlusApiCompanioncodec2 = new CompositeDisposable();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onStart();
            stockTradingCustodyViewModel.WakelockPlusApiCompanion();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            if (i3 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        super.onStart();
        stockTradingCustodyViewModel.WakelockPlusApiCompanion();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onStop();
        this.WakelockPlusApiCompanion.ColorUtilsCompanion();
        WakelockPlusApiCodec();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -843234450, 843234451, fp.AnonymousClass4.ColorUtils());
        if (this.ColorUtilsCompanion.ToggleMessageCompanion()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            ColorUtilsCompanion();
            return;
        }
        ArtificialStackFrames();
    }

    private void ArtificialStackFrames() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.ColorUtilsCompanion.ColorUtils().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda31
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingCustodyViewModel.IsEnabledMessage();
                if (i4 == 0) {
                    int i5 = 19 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.FlutterError(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda34
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = StockTradingCustodyViewModel.FlutterError(this.FlutterError, (Throwable) obj);
                    int i4 = 74 / 0;
                } else {
                    unitFlutterError = StockTradingCustodyViewModel.FlutterError(this.FlutterError, (Throwable) obj);
                }
                int i5 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda35
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return null;
    }

    private static final Unit WakelockPlusApiCodec(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter2 = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        stockTradingCustodyViewModel.WakelockPlusApiCompanion.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = stockTradingCustodyViewModel.WakelockPlusApiCompanion;
        Observable<StockExchangeConnectionState> observableWakelockPlusApiCompanion = stockTradingCustodyViewModel.ColorUtilsCompanion.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda48
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (StockExchangeConnectionState) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1053280401, -1053280383, fp.AnonymousClass4.ColorUtils());
                int i5 = IsEnabledMessage + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Consumer<? super StockExchangeConnectionState> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda49
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.WakelockPlusApiCompanioncodec2(function1, obj);
                if (i4 == 0) {
                    int i5 = 23 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.FlutterError, (Throwable) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 11875160, -11875152, fp.AnonymousClass4.ColorUtils());
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableWakelockPlusApiCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.WakelockPlusApiCodec(function12, obj);
                int i5 = ColorUtils + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return null;
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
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

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i;
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) objArr[1];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        if (!(stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED)) {
            stockTradingCustodyViewModel.getCompositeDisposable().ColorUtilsCompanion();
            i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        } else {
            stockTradingCustodyViewModel.WakelockPlusApiCompanion();
            i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        }
        int i3 = i % 2;
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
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

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -843234450, 843234451, fp.AnonymousClass4.ColorUtils());
            IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -843234450, 843234451, fp.AnonymousClass4.ColorUtils());
        IReporter iReporter2 = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockCustodyState.Loading.INSTANCE);
        if (this.ToggleMessageCompanion.IsEnabledMessage("stocks_connection_signalr")) {
            ToggleMessageCompanion();
            return;
        }
        if (!this.ToggleMessageCompanion.ICustomTabsService_Parcel()) {
            CoroutineDebuggingKt();
            FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -634154121, 634154133, fp.AnonymousClass4.ColorUtils());
            return;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        _BOUNDARY();
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 851578803, -851578780, fp.AnonymousClass4.ColorUtils());
        _CREATION();
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        final StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = stockTradingCustodyViewModel.getCompositeDisposable();
        Single<List<List<String>>> singleObserveOn = stockTradingCustodyViewModel.ColorUtilsCompanion.ColorUtilsCompanion().subscribeOn(stockTradingCustodyViewModel.IsEnabledMessageCompanion).observeOn(stockTradingCustodyViewModel.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingCustodyViewModel.IsEnabledMessage(this.IsEnabledMessage, (List) obj);
                int i5 = ColorUtils + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super List<List<String>>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingCustodyViewModel.ArtificialStackFrames(function1, obj);
                    throw null;
                }
                StockTradingCustodyViewModel.ArtificialStackFrames(function1, obj);
                int i4 = IsEnabledMessage + 11;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingCustodyViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 11;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ICustomTabsCallbackDefault(function12, obj);
                int i5 = ColorUtils + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ArtificialStackFrames(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.postValue(new StockCustodyState.Success(StockTradingCustodyMapperKt.IsEnabledMessage(stockTradingCustodyViewModel.Messages_gKt)));
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit Messages_gKt(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            stockTradingCustodyViewModel.IsEnabledMessageCompanion((List<Custody>) list);
        } else {
            stockTradingCustodyViewModel.ToggleMessage();
        }
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        stockTradingCustodyViewModel.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private boolean _CREATION() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Observable<Quote> observableObserveOn = this.ColorUtils.subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda29
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.ColorUtils, (Quote) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 348662935, -348662926, fp.AnonymousClass4.ColorUtils());
                int i5 = IsEnabledMessage + 117;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 33 / 0;
                }
                return unit;
            }
        };
        boolean zColorUtilsCompanion = compositeDisposable.ColorUtilsCompanion(observableObserveOn.doOnNext(new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda30
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingCustodyViewModel.ICustomTabsCallbackStubProxy(function1, obj);
                    throw null;
                }
                StockTradingCustodyViewModel.ICustomTabsCallbackStubProxy(function1, obj);
                int i4 = IsEnabledMessage + 7;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }).subscribe());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        stockTradingCustodyViewModel.ColorUtils(quote);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void ColorUtils(Quote p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Single<List<List<String>>> singleObserveOn = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0).subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.ColorUtils, (List) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1402456887, -1402456884, fp.AnonymousClass4.ColorUtils());
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super List<List<String>>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.CoroutineDebuggingKt(function1, obj);
                if (i4 == 0) {
                    int i5 = 30 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda23
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTradingCustodyViewModel.ColorUtils();
                    throw null;
                }
                Unit unitColorUtils = StockTradingCustodyViewModel.ColorUtils();
                int i4 = FlutterError + 45;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel._BOUNDARY(function12, obj);
                int i5 = ColorUtils + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void INotificationSideChannel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(list);
        mutableLiveData.postValue(new StockCustodyState.Success(list));
        stockTradingCustodyViewModel.FlutterError.setValue(Double.valueOf(stockTradingCustodyViewModel.ColorUtilsCompanion.FlutterError()));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private void IsEnabledMessageCompanion(final List<Custody> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<StockPositionAveragePriceResponse> singleObserveOn = this.ColorUtilsCompanion.IsEnabledMessage().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingCustodyViewModel.FlutterError(this.ColorUtils, p0, (StockPositionAveragePriceResponse) obj);
                int i5 = ColorUtilsCompanion + 43;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 58 / 0;
                }
                return unitFlutterError;
            }
        };
        Consumer<? super StockPositionAveragePriceResponse> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ToggleMessageCompanion(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel stockTradingCustodyViewModel = this.ColorUtils;
                if (i4 == 0) {
                    return StockTradingCustodyViewModel.FlutterError(stockTradingCustodyViewModel, p0, (Throwable) obj);
                }
                Unit unitFlutterError = StockTradingCustodyViewModel.FlutterError(stockTradingCustodyViewModel, p0, (Throwable) obj);
                int i5 = 68 / 0;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ICustomTabsCallback(function12, obj);
                int i5 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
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

    private static final Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list, StockPositionAveragePriceResponse stockPositionAveragePriceResponse) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            Intrinsics.checkNotNullParameter(list, "");
            stockTradingCustodyViewModel.IsEnabledMessage((List<Custody>) list, stockPositionAveragePriceResponse);
            unit = Unit.INSTANCE;
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            Intrinsics.checkNotNullParameter(list, "");
            stockTradingCustodyViewModel.IsEnabledMessage((List<Custody>) list, stockPositionAveragePriceResponse);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            Intrinsics.checkNotNullParameter(list, "");
            IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            stockTradingCustodyViewModel.IsEnabledMessage((List<Custody>) list, (StockPositionAveragePriceResponse) null);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        IReporter iReporter2 = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        stockTradingCustodyViewModel.IsEnabledMessage((List<Custody>) list, (StockPositionAveragePriceResponse) null);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void IsEnabledMessage(List<Custody> p0, StockPositionAveragePriceResponse p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<List<String>>> singleObserveOn = this.ColorUtilsCompanion.ColorUtils(p0, p1).subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingCustodyViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (List) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockTradingCustodyViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (List) obj);
                int i4 = FlutterError + 123;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 89 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super List<List<String>>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingCustodyViewModel.WakelockPlusApiCompanion(function1, obj);
                    int i4 = 60 / 0;
                } else {
                    StockTradingCustodyViewModel.WakelockPlusApiCompanion(function1, obj);
                }
                int i5 = FlutterError + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.ColorUtils, (Throwable) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 327552688, -327552667, fp.AnonymousClass4.ColorUtils());
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ToggleMessage(function12, obj);
                if (i4 != 0) {
                    int i5 = 42 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 38 / 0;
        }
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        stockTradingCustodyViewModel.FlutterError.setValue(Double.valueOf(stockTradingCustodyViewModel.ColorUtilsCompanion.FlutterError()));
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(list);
        mutableLiveData.postValue(new StockCustodyState.Success(list));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.postValue(new StockCustodyState.Success(StockTradingCustodyMapperKt.IsEnabledMessage(this.Messages_gKt)));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private void CoroutineDebuggingKt() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<List<List<String>>> flowableObserveOn = this.ColorUtilsCompanion.Messages_gKt().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this.FlutterError, (List) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 393464382, -393464362, fp.AnonymousClass4.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super List<List<String>>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 388189933, -388189914, fp.AnonymousClass4.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingCustodyViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTradingCustodyViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i4 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 15 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda33
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingCustodyViewModel.WakelockPlusApi(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockTradingCustodyViewModel.WakelockPlusApi(function12, obj);
                int i4 = FlutterError + 113;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 39 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ToggleMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        stockTradingCustodyViewModel.FlutterError.setValue(Double.valueOf(stockTradingCustodyViewModel.ColorUtilsCompanion.FlutterError()));
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(list);
        mutableLiveData.postValue(new StockCustodyState.Success(list));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit CoroutineDebuggingKt(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
            IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter2 = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private void _BOUNDARY() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<Custody> flowableObserveOn = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda40
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = StockTradingCustodyViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                    int i4 = 7 / 0;
                } else {
                    unitColorUtils = StockTradingCustodyViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                }
                int i5 = FlutterError + 83;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super Custody> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel._CREATION(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda42
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTradingCustodyViewModel.ToggleMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                    throw null;
                }
                Unit unitToggleMessage = StockTradingCustodyViewModel.ToggleMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = FlutterError + 87;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitToggleMessage;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda43
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function12, obj);
                int i5 = ColorUtilsCompanion + 91;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 74 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 851578803, -851578780, fp.AnonymousClass4.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit _CREATION(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<StockTradingCustody> singleObserveOn = this.ColorUtilsCompanion.ToggleMessage().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda36
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingCustodyViewModel.IsEnabledMessageCompanion(this.ColorUtils, (StockTradingCustody) obj);
                int i5 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super StockTradingCustody> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda37
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ICustomTabsService(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda38
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingCustodyViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda39
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ColorUtilsCompanion(function12, obj);
                if (i4 != 0) {
                    int i5 = 37 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        StockTradingCustody stockTradingCustody = (StockTradingCustody) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(stockTradingCustody);
        mutableLiveData.postValue(new StockCustodyState.SuccessBySSE(StockTradingCustodyUiModelMapperKt.ColorUtils(stockTradingCustody, stockTradingCustodyViewModel.ToggleMessage, stockTradingCustodyViewModel.Messages_gKt)));
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1296255085, 1296255101, fp.AnonymousClass4.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ICustomTabsCallbackDefault(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(new StockCustodyState.StockCustodyDefault(StockTradingCustodyUiModelMapperKt.ColorUtilsCompanion(stockTradingCustodyViewModel.Messages_gKt)));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        final StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = stockTradingCustodyViewModel.getCompositeDisposable();
        Maybe<Quote> maybeRetry = stockTradingCustodyViewModel.ColorUtilsCompanion.ArtificialStackFrames().subscribeOn(stockTradingCustodyViewModel.IsEnabledMessageCompanion).observeOn(stockTradingCustodyViewModel.IsEnabledMessage).retry(3L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingCustodyViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTradingCustodyViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                int i4 = FlutterError + 109;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Maybe<Quote> maybeDoOnSuccess = maybeRetry.doOnSuccess(new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ColorUtils(function1, obj);
                int i5 = ColorUtilsCompanion + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda18
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitMessages_gKt;
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitMessages_gKt = StockTradingCustodyViewModel.Messages_gKt(this.ColorUtilsCompanion, (Throwable) obj);
                    int i4 = 24 / 0;
                } else {
                    unitMessages_gKt = StockTradingCustodyViewModel.Messages_gKt(this.ColorUtilsCompanion, (Throwable) obj);
                }
                int i5 = IsEnabledMessage + 77;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitMessages_gKt;
            }
        };
        compositeDisposable.ColorUtilsCompanion(maybeDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.ICustomTabsCallbackStub(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }).subscribe());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ITrustedWebActivityService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit _BOUNDARY(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<StockTradingCustody> flowableRetry = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage).retry(3L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda44
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingCustodyViewModel.ColorUtilsCompanion(this.ColorUtils, (StockTradingCustody) obj);
                int i5 = FlutterError + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super StockTradingCustody> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda45
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                if (i4 != 0) {
                    int i5 = 98 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda46
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingCustodyViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 73;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableRetry.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.custody.presentation.viewmodel.StockTradingCustodyViewModel$$ExternalSyntheticLambda47
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingCustodyViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtils + 111;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 33 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    private static final Unit IsEnabledMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockTradingCustody stockTradingCustody) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(stockTradingCustody);
        mutableLiveData.postValue(new StockCustodyState.SuccessBySSE(StockTradingCustodyUiModelMapperKt.ColorUtils(stockTradingCustody, stockTradingCustodyViewModel.ToggleMessage, stockTradingCustodyViewModel.Messages_gKt)));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return unit;
    }

    private static final void INotificationSideChannelDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ICustomTabsCallback(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyViewModel, "");
        IReporter iReporter = stockTradingCustodyViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return unit;
    }

    private final Completable WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockTradingCustodyViewModel, list);
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return unitToggleMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -811926926, 811926936, fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockTradingCustodyViewModel, quote);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingCustodyViewModel, quote);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, th}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 519990157, -519990140, fp.AnonymousClass4.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockCustodyState> mutableLiveData = stockTradingCustodyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingCustodyViewModel stockTradingCustodyViewModel = (StockTradingCustodyViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingCustodyViewModel, list);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1659161822, -1659161807, fp.AnonymousClass4.ColorUtils());
    }

    private void ICustomTabsCallback() {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 851578803, -851578780, fp.AnonymousClass4.ColorUtils());
    }

    public final MutableLiveData<StockCustodyState> IsEnabledMessageCompanion() {
        return (MutableLiveData) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 874258507, -874258503, fp.AnonymousClass4.ColorUtils());
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -843234450, 843234451, fp.AnonymousClass4.ColorUtils());
    }

    private static final void ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1141301577, -1141301566, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -691430514, 691430521, fp.AnonymousClass4.ColorUtils());
    }

    private final void WakelockPlusApi() {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1296255085, 1296255101, fp.AnonymousClass4.ColorUtils());
    }

    private static final void ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -811926926, 811926936, fp.AnonymousClass4.ColorUtils());
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -2083134508, 2083134508, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockTradingCustody stockTradingCustody) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, stockTradingCustody}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -380648731, 380648753, fp.AnonymousClass4.ColorUtils());
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -574144680, 574144694, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit ToggleMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1740230400, -1740230387, fp.AnonymousClass4.ColorUtils());
    }

    private final void Messages_gKt() {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -634154121, 634154133, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit WakelockPlusApi(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1712652443, 1712652449, fp.AnonymousClass4.ColorUtils());
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -483117690, 483117695, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, th}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 519990157, -519990140, fp.AnonymousClass4.ColorUtils());
    }

    private static final Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, stockExchangeConnectionState}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1655192357, 1655192359, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, th}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 327552688, -327552667, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -2083134508, 2083134508, fp.AnonymousClass4.ColorUtils());
            throw null;
        }
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -2083134508, 2083134508, fp.AnonymousClass4.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit Messages_gKt(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit_BOUNDARY;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 393464382, -393464362, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityService_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, th}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 11875160, -11875152, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1402456887, -1402456884, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockTradingCustodyViewModel, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = stockTradingCustodyViewModel;
            objArr[1] = list;
            int iColorUtils = fp.AnonymousClass4.ColorUtils();
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTradingCustodyViewModel;
        objArr[1] = list;
        int iColorUtils2 = fp.AnonymousClass4.ColorUtils();
        Unit unit = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), objArr, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1712652443, 1712652449, iColorUtils2);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_CREATION = _CREATION(stockTradingCustodyViewModel, th);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return unit_CREATION;
    }

    public static /* synthetic */ void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list, StockPositionAveragePriceResponse stockPositionAveragePriceResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTradingCustodyViewModel, list, stockPositionAveragePriceResponse);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannel(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStub(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1740230400, -1740230387, fp.AnonymousClass4.ColorUtils());
            int i3 = 69 / 0;
        } else {
            unit = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, list}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1740230400, -1740230387, fp.AnonymousClass4.ColorUtils());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(stockTradingCustodyViewModel, th);
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(stockTradingCustodyViewModel, th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStubProxy(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stockTradingCustodyViewModel, th);
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return unitICustomTabsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStub(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStubProxy(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockTradingCustody stockTradingCustody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, stockTradingCustody}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -380648731, 380648753, fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, Quote quote) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, quote}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 348662935, -348662926, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitICustomTabsCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockTradingCustody stockTradingCustody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingCustodyViewModel, stockTradingCustody);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback_Parcel(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityService(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingCustodyViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStub(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -574144680, 574144694, fp.AnonymousClass4.ColorUtils());
            int i3 = 19 / 0;
        } else {
            FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -574144680, 574144694, fp.AnonymousClass4.ColorUtils());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingCustodyViewModel stockTradingCustodyViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -691430514, 691430521, fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        return (Unit) FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{stockTradingCustodyViewModel, stockExchangeConnectionState}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1053280401, -1053280383, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockTradingCustodyViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1141301577, -1141301566, fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -483117690, 483117695, fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingCustodyViewModel stockTradingCustodyViewModel, List list, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(stockTradingCustodyViewModel, list, th);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingCustodyViewModel, list, th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ICustomTabsService_Parcel(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelDefault(function1, obj);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
