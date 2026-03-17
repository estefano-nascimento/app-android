package br.com.xpinc.stock.trading.termtrading.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.exceptions.ClosedMarketStockException;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor;
import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModelKt;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeListState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b\u0018\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010\u0016J\u0017\u0010#\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010\u0016J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b#\u0010'J\u0015\u0010(\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010\u0016J\r\u0010*\u001a\u00020\u0014¢\u0006\u0004\b*\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b\u0018\u0010'J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u0016J\u0015\u0010 \u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b \u0010'J\r\u0010,\u001a\u00020\u0014¢\u0006\u0004\b,\u0010\u0016J\u0015\u0010-\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020&¢\u0006\u0004\b-\u0010'J\r\u0010.\u001a\u00020\u0014¢\u0006\u0004\b.\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010/R\u0014\u0010#\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00100R\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00101R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R\u0014\u00103\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u0010,\u001a\u00020\r8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\b3\u00106R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u00107\u001a\u0004\b#\u00108R\u001c\u0010\u001a\u001a\u00020\u00178\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b*\u00109\u001a\u0004\b-\u0010:R\u0016\u0010*\u001a\u00020\u00178\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b#\u00109R \u0010.\u001a\b\u0012\u0004\u0012\u00020;0\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u00107\u001a\u0004\b(\u00108"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "p2", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;", "p3", "Landroid/content/res/Resources;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "p6", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "p7", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;Landroidx/lifecycle/MutableLiveData;)V", "", "onCreate", "()V", "", "IsEnabledMessageCompanion", "(D)V", "WakelockPlusApi", "ArtificialStackFrames", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "()Ljava/util/List;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "WakelockPlusApiCodec", "ColorUtils", "(Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;)V", "WakelockPlusApiCompanioncodec2", "", "(Ljava/lang/String;)V", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;", "Landroid/content/res/Resources;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "()Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "D", "()D", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private StockTradingTermTradeUIModel Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public double WakelockPlusApiCompanion;
    private final StockTradingTermTradeAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingTermTradeInteractor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<TermTradeListState> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final MutableLiveData<TermTradeState> ToggleMessage;
    private final IReporter ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private double WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~(i | i7);
        int i9 = i5 | i8;
        int i10 = ~i5;
        int i11 = i8 | (~(i7 | i10));
        int i12 = (~(i7 | i5)) | (~(i10 | i2));
        int i13 = i2 + i5 + i3 + (513088896 * i6) + ((-1342203445) * i4);
        int i14 = i13 * i13;
        int i15 = (665020156 * i2) + 661520384 + (1303681286 * i5) + ((-638661130) * i9) + (638661130 * i11) + (319330565 * i12) + (984350720 * i3) + ((-771751936) * i6) + (1382285312 * i4) + ((-350355456) * i14);
        int i16 = ((i2 * (-363642324)) - 614971735) + (i5 * (-363641282)) + (i9 * (-1042)) + (i11 * 1042) + (i12 * 521) + (i3 * (-363641803)) + (i6 * (-2127225984)) + (i4 * (-1080704249)) + (i14 * (-1523187712));
        switch (i15 + (i16 * i16 * (-227409920))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
                WakelockPlusApiCodec = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
                stockTradingTermTradeViewModel.ToggleMessage.setValue(TermTradeState.Loading.INSTANCE);
                Unit unit = Unit.INSTANCE;
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
                WakelockPlusApiCodec = i20 % 128;
                int i21 = i20 % 2;
                return unit;
            case 4:
                return ColorUtils(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                StockTradingTermTradeViewModel stockTradingTermTradeViewModel2 = (StockTradingTermTradeViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i22 = 2 % 2;
                int i23 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
                WakelockPlusApiCodec = i23 % 128;
                int i24 = i23 % 2;
                Unit unitFlutterError = FlutterError(stockTradingTermTradeViewModel2, th);
                int i25 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
                WakelockPlusApiCodec = i25 % 128;
                int i26 = i25 % 2;
                return unitFlutterError;
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public StockTradingTermTradeViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, StockTradingTermTradeInteractor stockTradingTermTradeInteractor, StockTradingTermTradeAnalytics stockTradingTermTradeAnalytics, Resources resources, IReporter iReporter, StockTradingTermTradeUIModel stockTradingTermTradeUIModel, MutableLiveData<TermTradeState> mutableLiveData) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(stockTradingTermTradeInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingTermTradeAnalytics, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(stockTradingTermTradeUIModel, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtils = stockTradingTermTradeInteractor;
        this.ColorUtilsCompanion = stockTradingTermTradeAnalytics;
        this.FlutterError = resources;
        this.ToggleMessageCompanion = iReporter;
        this.Messages_gKt = stockTradingTermTradeUIModel;
        this.ToggleMessage = mutableLiveData;
        this.WakelockPlusApi = stockTradingTermTradeUIModel.getQuantity();
        this.WakelockPlusApiCompanion = this.Messages_gKt.getPrice();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        WakelockPlusApi();
        int i4 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
        int i = 2 % 2;
        stockTradingTermTradeViewModel.Messages_gKt.setQuantity(((Number) objArr[1]).doubleValue());
        stockTradingTermTradeViewModel.ToggleMessage.setValue(new TermTradeState.UpdateQuantity(stockTradingTermTradeViewModel.Messages_gKt.getQuantity()));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<StockTradingTermTrade>> singleObserveOn = this.ColorUtils.FlutterError(this.Messages_gKt.getTicker(), this.Messages_gKt.getQuantity(), this.Messages_gKt.getPrice()).subscribeOn(this.IsEnabledMessage).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingTermTradeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i5 = FlutterError + 37;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<List<StockTradingTermTrade>> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTradingTermTradeViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 101;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingTermTradeViewModel.FlutterError(this.FlutterError, (List) obj);
                int i5 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super List<StockTradingTermTrade>> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingTermTradeViewModel.ColorUtils(function12, obj);
                int i5 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTermTradeViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingTermTradeViewModel.FlutterError(function13, obj);
                int i5 = ColorUtilsCompanion + 89;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(StockTradingTermTradeViewModel stockTradingTermTradeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
            stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(TermTradeListState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
        stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(TermTradeListState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
        if (list.isEmpty()) {
            stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(TermTradeListState.Empty.INSTANCE);
            stockTradingTermTradeViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
            stockTradingTermTradeViewModel.ToggleMessage.setValue(new TermTradeState.EnableSendButton(false));
            int i2 = WakelockPlusApiCodec + 121;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 3;
            }
        } else {
            MutableLiveData<TermTradeListState> mutableLiveData = stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(list);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            int i4 = WakelockPlusApiCodec + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            while (it.hasNext()) {
                int i6 = WakelockPlusApiCodec + 39;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                if (i6 % 2 == 0) {
                    arrayList.add(StockTradingTermTradeItemUIModelKt.IsEnabledMessageCompanion((StockTradingTermTrade) it.next()));
                    int i7 = 45 / 0;
                } else {
                    arrayList.add(StockTradingTermTradeItemUIModelKt.IsEnabledMessageCompanion((StockTradingTermTrade) it.next()));
                }
            }
            mutableLiveData.setValue(new TermTradeListState.Success(arrayList));
            stockTradingTermTradeViewModel.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
            stockTradingTermTradeViewModel.ToggleMessage.setValue(new TermTradeState.EnableSendButton(true));
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
        if (th instanceof ClosedMarketStockException) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            ClosedMarketStockException closedMarketStockException = (ClosedMarketStockException) th;
            String strIsEnabledMessageCompanion = StringExtensionsKt.IsEnabledMessageCompanion(closedMarketStockException.ColorUtilsCompanion().getTitle());
            if (strIsEnabledMessageCompanion == null) {
                int i4 = WakelockPlusApiCodec + 117;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                int i5 = i4 % 2;
                strIsEnabledMessageCompanion = stockTradingTermTradeViewModel.FlutterError.getString(R.string.IEngagementSignalsCallback);
                Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
            }
            String strIsEnabledMessageCompanion2 = StringExtensionsKt.IsEnabledMessageCompanion(closedMarketStockException.ColorUtilsCompanion().getMessage());
            if (strIsEnabledMessageCompanion2 == null) {
                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
                WakelockPlusApiCodec = i6 % 128;
                if (i6 % 2 != 0) {
                    Intrinsics.checkNotNullExpressionValue(stockTradingTermTradeViewModel.FlutterError.getString(R.string.ICustomTabsService_Parcel), "");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                strIsEnabledMessageCompanion2 = stockTradingTermTradeViewModel.FlutterError.getString(R.string.ICustomTabsService_Parcel);
                Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion2, "");
            }
            stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new TermTradeListState.ClosedMarket(strIsEnabledMessageCompanion, strIsEnabledMessageCompanion2));
            stockTradingTermTradeViewModel.ColorUtilsCompanion.IsEnabledMessage(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
        } else {
            stockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(TermTradeListState.Error.INSTANCE);
            stockTradingTermTradeViewModel.ColorUtilsCompanion.WakelockPlusApiCompanion(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
        }
        stockTradingTermTradeViewModel.ToggleMessage.setValue(new TermTradeState.EnableSendButton(false));
        IReporter iReporter = stockTradingTermTradeViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        return Unit.INSTANCE;
    }

    public final void ArtificialStackFrames() {
        long founderConditionId;
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockTradingTermTradeInteractor stockTradingTermTradeInteractor = this.ColorUtils;
        StockTradingTermTradeItemUIModel itemSelected = this.Messages_gKt.getItemSelected();
        if (itemSelected != null) {
            int i2 = WakelockPlusApiCodec + 61;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 == 0) {
                founderConditionId = itemSelected.getFounderConditionId();
                int i3 = 63 / 0;
            } else {
                founderConditionId = itemSelected.getFounderConditionId();
            }
        } else {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            founderConditionId = 0;
        }
        Single<String> singleObserveOn = stockTradingTermTradeInteractor.ColorUtils(founderConditionId, this.Messages_gKt.getPrice(), this.Messages_gKt.getQuantity()).subscribeOn(this.IsEnabledMessage).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 117;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtils = StockTradingTermTradeViewModel.ColorUtils(this.ColorUtils);
                int i9 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unitColorUtils;
            }
        };
        Single<String> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 868594559, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -868594557, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{function1, obj});
                } else {
                    StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 868594559, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -868594557, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{function1, obj});
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTradingTermTradeViewModel stockTradingTermTradeViewModel = this.IsEnabledMessage;
                String str = (String) obj;
                if (i8 != 0) {
                    return StockTradingTermTradeViewModel.FlutterError(stockTradingTermTradeViewModel, str);
                }
                StockTradingTermTradeViewModel.FlutterError(stockTradingTermTradeViewModel, str);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTradingTermTradeViewModel.IsEnabledMessage(function12, obj);
                int i9 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StockTradingTermTradeViewModel.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1902622840, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1902622846, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (Throwable) obj});
                int i8 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 51;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                StockTradingTermTradeViewModel.ToggleMessageCompanion(function13, obj);
                int i9 = FlutterError + 23;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 10 / 0;
                }
            }
        }));
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel r13, java.lang.String r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState> r2 = r13.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor r3 = r13.ColorUtils
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r4 = r13.Messages_gKt
            java.lang.String r4 = r4.getTicker()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r5 = r13.Messages_gKt
            double r5 = r5.getPrice()
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            java.lang.String r5 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r5)
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r6 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r6 = r6.getItemSelected()
            if (r6 == 0) goto L45
            int r7 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r7 = r7 + 57
            int r8 = r7 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r8
            int r7 = r7 % r0
            if (r7 == 0) goto L3d
            java.lang.String r6 = r6.getPrice()
            if (r6 != 0) goto L46
            goto L45
        L3d:
            r6.getPrice()
            r13 = 0
            r13.hashCode()
            throw r13
        L45:
            r6 = r1
        L46:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r7 = r13.Messages_gKt
            double r7 = r7.getQuantity()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r9 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r9 = r9.getItemSelected()
            if (r9 == 0) goto L5a
            java.lang.String r9 = r9.getTax()
            if (r9 != 0) goto L5b
        L5a:
            r9 = r1
        L5b:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r10 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r10 = r10.getItemSelected()
            if (r10 == 0) goto L72
            int r11 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r11 = r11 + 67
            int r12 = r11 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r12
            int r11 = r11 % r0
            java.lang.String r10 = r10.getDueDate()
            if (r10 != 0) goto L73
        L72:
            r10 = r1
        L73:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r13 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r13 = r13.getItemSelected()
            if (r13 == 0) goto L84
            java.lang.String r13 = r13.getVolumeCurrency()
            if (r13 != 0) goto L82
            goto L84
        L82:
            r11 = r13
            goto L8e
        L84:
            int r13 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r13 = r13 + 11
            int r11 = r13 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r11
            int r13 = r13 % r0
            r11 = r1
        L8e:
            java.util.ArrayList r13 = r3.IsEnabledMessageCompanion(r4, r5, r6, r7, r9, r10, r11)
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState$Success r0 = new br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState$Success
            r0.<init>(r14, r13)
            r2.setValue(r0)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.IsEnabledMessage(br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel, java.lang.String):kotlin.Unit");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCodec = i2 % 128;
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

    private static final Unit FlutterError(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, Throwable th) {
        TermTradeState.Error errorClosedMarket;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeViewModel, "");
        MutableLiveData<TermTradeState> mutableLiveData = stockTradingTermTradeViewModel.ToggleMessage;
        if (th instanceof TimeoutException) {
            errorClosedMarket = TermTradeState.ErrorTimeout.INSTANCE;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 % 2;
            }
        } else if (th instanceof ClosedMarketStockException) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            ClosedMarketStockException closedMarketStockException = (ClosedMarketStockException) th;
            String strIsEnabledMessageCompanion = StringExtensionsKt.IsEnabledMessageCompanion(closedMarketStockException.ColorUtilsCompanion().getTitle());
            if (strIsEnabledMessageCompanion == null) {
                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
                WakelockPlusApiCodec = i6 % 128;
                if (i6 % 2 != 0) {
                    strIsEnabledMessageCompanion = stockTradingTermTradeViewModel.FlutterError.getString(R.string.IEngagementSignalsCallback);
                    Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
                    int i7 = 26 / 0;
                } else {
                    strIsEnabledMessageCompanion = stockTradingTermTradeViewModel.FlutterError.getString(R.string.IEngagementSignalsCallback);
                    Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
                }
            }
            String strIsEnabledMessageCompanion2 = StringExtensionsKt.IsEnabledMessageCompanion(closedMarketStockException.ColorUtilsCompanion().getMessage());
            if (strIsEnabledMessageCompanion2 == null) {
                int i8 = WakelockPlusApiCodec + 33;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
                if (i8 % 2 == 0) {
                    Intrinsics.checkNotNullExpressionValue(stockTradingTermTradeViewModel.FlutterError.getString(R.string.ICustomTabsService_Parcel), "");
                    throw null;
                }
                strIsEnabledMessageCompanion2 = stockTradingTermTradeViewModel.FlutterError.getString(R.string.ICustomTabsService_Parcel);
                Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion2, "");
            }
            errorClosedMarket = new TermTradeState.ErrorClosedMarket(strIsEnabledMessageCompanion, strIsEnabledMessageCompanion2);
        } else {
            errorClosedMarket = TermTradeState.Error.INSTANCE;
        }
        mutableLiveData.setValue(errorClosedMarket);
        IReporter iReporter = stockTradingTermTradeViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.stock.widget.overview.model.OverviewItem> IsEnabledMessageCompanion() {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor r2 = r13.ColorUtils
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r1 = r13.Messages_gKt
            java.lang.String r3 = r1.getTicker()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r1 = r13.Messages_gKt
            double r4 = r1.getPrice()
            java.lang.Double r1 = java.lang.Double.valueOf(r4)
            java.lang.String r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            java.lang.String r4 = ""
            if (r1 != 0) goto L1e
            r1 = r4
        L1e:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r5 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r5 = r5.getItemSelected()
            if (r5 == 0) goto L2c
            java.lang.String r5 = r5.getPrice()
            if (r5 != 0) goto L2d
        L2c:
            r5 = r4
        L2d:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r6 = r13.Messages_gKt
            double r6 = r6.getQuantity()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r8 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r8 = r8.getItemSelected()
            if (r8 == 0) goto L41
            java.lang.String r8 = r8.getTax()
            if (r8 != 0) goto L42
        L41:
            r8 = r4
        L42:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r9 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r9 = r9.getItemSelected()
            if (r9 == 0) goto L50
            java.lang.String r9 = r9.getDueDate()
            if (r9 != 0) goto L5a
        L50:
            int r9 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r9 = r9 + 99
            int r10 = r9 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r10
            int r9 = r9 % r0
            r9 = r4
        L5a:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r10 = r13.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r10 = r10.getItemSelected()
            if (r10 == 0) goto L74
            int r11 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r11 = r11 + 77
            int r12 = r11 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec = r12
            int r11 = r11 % r0
            java.lang.String r0 = r10.getVolumeCurrency()
            if (r0 != 0) goto L72
            goto L74
        L72:
            r10 = r0
            goto L75
        L74:
            r10 = r4
        L75:
            r4 = r1
            java.util.List r0 = r2.IsEnabledMessage(r3, r4, r5, r6, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.IsEnabledMessageCompanion():java.util.List");
    }

    public final OverviewInfoView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        OverviewInfoView overviewInfoViewColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return overviewInfoViewColorUtilsCompanion;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        stockTradingTermTradeViewModel.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtils(OverviewInfoView p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeAnalytics stockTradingTermTradeAnalytics = this.ColorUtilsCompanion;
        String ticker = this.Messages_gKt.getTicker();
        String string = null;
        if (p0 != null) {
            int i4 = WakelockPlusApiCodec + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                this.FlutterError.getString(R.string.ICustomTabsCallback);
                string.hashCode();
                throw null;
            }
            string = this.FlutterError.getString(R.string.ICustomTabsCallback);
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
        }
        stockTradingTermTradeAnalytics.ColorUtilsCompanion(ticker, string);
    }

    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(this.Messages_gKt.getTicker());
            throw null;
        }
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(this.Messages_gKt.getTicker());
        int i3 = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 78 / 0;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.ToggleMessage(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ToggleMessage(p0);
        int i3 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r19) {
        /*
            r0 = 0
            r1 = r19[r0]
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel r1 = (br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel) r1
            r2 = 1
            r2 = r19[r2]
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r3 = r3 + 111
            int r5 = r3 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r5
            int r3 = r3 % r2
            r17 = 0
            java.lang.String r5 = ""
            if (r3 == 0) goto Lad
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics r15 = r1.ColorUtilsCompanion
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L33
            java.lang.String r3 = r3.getVolumeCurrency()
            if (r3 != 0) goto L31
            goto L33
        L31:
            r6 = r3
            goto L34
        L33:
            r6 = r5
        L34:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            java.lang.String r7 = r3.getTicker()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L4b
            java.lang.String r3 = r3.getDueDate()
            if (r3 != 0) goto L49
            goto L4b
        L49:
            r8 = r3
            goto L4c
        L4b:
            r8 = r5
        L4c:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            double r9 = r3.getPrice()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            double r11 = r3.getQuantity()
            double r13 = r1.WakelockPlusApiCompanion
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            java.lang.String r16 = r3.getNetChange()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r1.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L72
            java.lang.String r3 = r3.getVolume()
            if (r3 != 0) goto L6f
            goto L72
        L6f:
            r18 = r3
            goto L74
        L72:
            r18 = r5
        L74:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r1 = r1.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r1 = r1.getItemSelected()
            if (r1 == 0) goto L98
            int r3 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r3 = r3 + 73
            int r0 = r3 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0
            int r3 = r3 % r2
            if (r3 != 0) goto L92
            java.lang.String r0 = r1.getTax()
            r1 = 86
            r2 = 0
            int r1 = r1 / r2
            if (r0 != 0) goto L99
            goto L98
        L92:
            java.lang.String r0 = r1.getTax()
            if (r0 != 0) goto L99
        L98:
            r0 = r5
        L99:
            br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeAnalyticsModel r1 = new br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeAnalyticsModel
            r3 = r1
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r10 = r11
            r12 = r13
            r14 = r18
            r2 = r15
            r15 = r0
            r3.<init>(r4, r5, r6, r7, r8, r10, r12, r14, r15, r16)
            r2.ColorUtils(r1)
            return r17
        Lad:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics r0 = r1.ColorUtilsCompanion
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r0 = r1.Messages_gKt
            r0.getItemSelected()
            r17.hashCode()
            throw r17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        /*
            r21 = this;
            r0 = r21
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r2 = r2 + 123
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L9b
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics r2 = r0.ColorUtilsCompanion
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            java.lang.String r4 = ""
            if (r3 == 0) goto L25
            java.lang.String r3 = r3.getVolumeCurrency()
            if (r3 != 0) goto L23
            goto L25
        L23:
            r7 = r3
            goto L26
        L25:
            r7 = r4
        L26:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            java.lang.String r8 = r3.getTicker()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L3d
            java.lang.String r3 = r3.getDueDate()
            if (r3 != 0) goto L3b
            goto L3d
        L3b:
            r9 = r3
            goto L3e
        L3d:
            r9 = r4
        L3e:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            double r10 = r3.getPrice()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            double r12 = r3.getQuantity()
            double r14 = r0.WakelockPlusApiCompanion
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            java.lang.String r18 = r3.getNetChange()
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L6d
            int r5 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec
            int r5 = r5 + 61
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
            int r5 = r5 % r1
            java.lang.String r3 = r3.getVolume()
            if (r3 != 0) goto L6a
            goto L6d
        L6a:
            r16 = r3
            goto L6f
        L6d:
            r16 = r4
        L6f:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r3 = r0.Messages_gKt
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel r3 = r3.getItemSelected()
            if (r3 == 0) goto L81
            java.lang.String r3 = r3.getTax()
            if (r3 != 0) goto L7e
            goto L81
        L7e:
            r17 = r3
            goto L8c
        L81:
            int r3 = br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r3 + 101
            int r5 = r3 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCodec = r5
            int r3 = r3 % r1
            r17 = r4
        L8c:
            br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeAnalyticsModel r1 = new br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeAnalyticsModel
            r6 = 0
            r19 = 1
            r20 = 0
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r12, r14, r16, r17, r18, r19, r20)
            r2.IsEnabledMessage(r1)
            return
        L9b:
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r1 = r0.Messages_gKt
            r1.getItemSelected()
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0():void");
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApi(this.Messages_gKt.getTicker());
        int i4 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.FlutterError(p0);
        int i4 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingTermTradeViewModel.ColorUtilsCompanion.ToggleMessageCompanion(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
            int i3 = 49 / 0;
        } else {
            stockTradingTermTradeViewModel.ColorUtilsCompanion.ToggleMessageCompanion(stockTradingTermTradeViewModel.Messages_gKt.getTicker());
        }
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.Messages_gKt(p0);
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(this.Messages_gKt.getTicker());
            int i3 = 5 / 0;
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion(this.Messages_gKt.getTicker());
        }
        int i4 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ColorUtils(p0);
        int i4 = WakelockPlusApiCodec + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.WakelockPlusApiCodec(this.Messages_gKt.getTicker());
            return;
        }
        this.ColorUtilsCompanion.WakelockPlusApiCodec(this.Messages_gKt.getTicker());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        double d;
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            d = stockTradingTermTradeViewModel.WakelockPlusApi;
            int i4 = 66 / 0;
        } else {
            d = stockTradingTermTradeViewModel.WakelockPlusApi;
        }
        int i5 = i2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return Double.valueOf(d);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = (StockTradingTermTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = stockTradingTermTradeViewModel.Messages_gKt;
        int i5 = i3 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return stockTradingTermTradeUIModel;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 == 0) {
            return null;
        }
        int i4 = 1 / 0;
        return null;
    }

    public final void IsEnabledMessageCompanion(double p0) {
        IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 1655767888, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1655767884, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, Double.valueOf(p0)});
    }

    public final void WakelockPlusApiCodec() {
        IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1272695872, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1272695879, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this});
    }

    public final void FlutterError(String p0) {
        IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), 499659837, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -499659836, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, p0});
    }

    public final void ToggleMessage() {
        IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1136972923, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1136972923, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this});
    }

    public final StockTradingTermTradeUIModel ToggleMessageCompanion() {
        return (StockTradingTermTradeUIModel) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1916416435, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1916416440, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this});
    }

    public final MutableLiveData<TermTradeState> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double IsEnabledMessage() {
        return ((Double) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1227596035, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1227596043, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this})).doubleValue();
    }

    public final MutableLiveData<TermTradeListState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    private static final Unit FlutterError(StockTradingTermTradeViewModel stockTradingTermTradeViewModel) {
        return (Unit) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1547840717, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1547840720, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeViewModel});
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingTermTradeViewModel, list);
        int i4 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingTermTradeViewModel stockTradingTermTradeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingTermTradeViewModel);
        int i4 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stockTradingTermTradeViewModel, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingTermTradeViewModel, str);
        int i3 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingTermTradeViewModel, th);
        int i4 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeViewModel stockTradingTermTradeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1547840717, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1547840720, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeViewModel});
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingTermTradeViewModel stockTradingTermTradeViewModel, Throwable th) {
        return (Unit) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), -1902622840, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1902622846, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeViewModel, th});
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }
}
