package br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.stoptrading.R;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopMapperKt;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u001e\u001a\u00020\u001fJ\r\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J\u000f\u0010#\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0002\b%J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'J\u000e\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020+J\u000e\u00101\u001a\u00020\u001f2\u0006\u00100\u001a\u00020+J\u000e\u00102\u001a\u00020\u001f2\u0006\u00100\u001a\u00020+J\u000e\u00103\u001a\u00020\u001f2\u0006\u00100\u001a\u00020+J\u000e\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u00020\u001f2\b\u00108\u001a\u0004\u0018\u000109J\u0017\u0010:\u001a\u00020\u001f2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010+¢\u0006\u0002\u0010<J\u0017\u0010=\u001a\u00020\u001f2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010+¢\u0006\u0002\u0010<J\u0006\u0010>\u001a\u00020\u001fJ\u0010\u0010?\u001a\u00020\u001f2\b\b\u0002\u0010@\u001a\u00020AJ\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0'J\u0006\u0010D\u001a\u00020!J\u0006\u0010E\u001a\u00020\u001fJ\u0010\u0010F\u001a\u00020\u001f2\b\b\u0002\u0010G\u001a\u00020AJ\u0010\u0010H\u001a\u00020\u001f2\b\b\u0002\u0010G\u001a\u00020AJ\u0006\u0010I\u001a\u00020\u001fJ\u0006\u0010J\u001a\u00020\u001fJ\u000e\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020!J\u0006\u0010M\u001a\u00020\u001fJ\u0006\u0010N\u001a\u00020\u001fJ\u0006\u0010O\u001a\u00020\u001fJ\u000e\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020!J\u0006\u0010R\u001a\u00020\u001fJ\u000e\u0010S\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020!J\u0006\u0010T\u001a\u00020\u001fJ\u000e\u0010U\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020!J\u000e\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020!J\u0006\u0010X\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006Y"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "interactor", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractor;", "analytics", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;", "resources", "Landroid/content/res/Resources;", "report", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "calendar", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "stockTradingStopState", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "stopTradeUIModel", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractor;Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;Landroidx/lifecycle/MutableLiveData;Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;)V", "getCalendar", "()Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "getStockTradingStopState", "()Landroidx/lifecycle/MutableLiveData;", "getStopTradeUIModel", "()Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "setStopTradeUIModel", "(Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;)V", "sendStopOrder", "", "getOverviewDialogTittle", "", "getOverviewDialogTittle$stoptrading_release", "getOverviewInfoView", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "getOverviewInfoView$stoptrading_release", "buildOverviewList", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "setCurrentQuantity", "newQuantity", "", "setTradingSide", "newSide", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "setCurrentLimitPriceLoss", "newPrice", "setCurrentShootingPriceLoss", "setCurrentLimitPriceGain", "setCurrentShootingPriceGain", "setCurrentTimeInForce", "timeInForce", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "setCurrentDateScheduled", "date", "Ljava/util/Date;", "setLimitPriceGain", "defaultPrice", "(Ljava/lang/Double;)V", "setShootingPriceGain", "resendOrder", "isStopLossGain", "value", "", "populateBottomsheetValidaty", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "getSuccessFeedbackDialogTittle", "sendOverviewScreenView", "sendTooltipsEventClick", "isStopGain", "sendTooltipsFAQEventClick", "sendSideScreenView", "sendSideEventClick", "sendMessageFeedbackScreenView", "errorType", "sendInvestorProfileFeedbackMessage", "sendInvestorProfileFeedbackEventClick", "sendErrorFeedbackScreenView", "sendErrorFeedbackEventClick", "event", "sendErrorTimeoutFeedbackScreenView", "sendErrorTimeoutFeedbackEventClick", "sendSuccessFeedbackScreenView", "sendSuccessFeedbackEventClick", "sendSendOrderPurchaseEvent", "orderId", "sendSendOrderAddToCartEvent", "stoptrading_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final StockTradingStopTradeInteractor ColorUtils;
    private final Scheduler ColorUtilsCompanion;
    private final XPCalendarDialog FlutterError;
    private final StockTradingStopTradeAnalytics IsEnabledMessage;
    private final Scheduler IsEnabledMessageCompanion;
    private final Resources Messages_gKt;
    private final IReporter ToggleMessage;
    private final MutableLiveData<StopTradeState> WakelockPlusApi;
    private StockTradingStopTradeUIModel WakelockPlusApiCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = i6 | i9;
        int i11 = ~i6;
        int i12 = i9 | (~(i11 | i2));
        int i13 = (~(i4 | i7 | i6)) | (~(i8 | i11 | i7));
        int i14 = i2 + i6 + i + ((-619979367) * i3) + (68302741 * i5);
        int i15 = i14 * i14;
        int i16 = (i2 * 561304900) + 382271488 + (561304900 * i6) + ((-1585293958) * i10) + (792646979 * i12) + ((-792646979) * i13) + ((-231342080) * i) + (1615200256 * i3) + ((-1821507584) * i5) + (428933120 * i15);
        int i17 = ((i2 * (-96142684)) - 56799437) + (i6 * (-96142684)) + (i10 * 1642) + (i12 * (-821)) + (i13 * 821) + (i * (-96141863)) + (i3 * (-1380774991)) + (i5 * (-1175232947)) + (i15 * (-118947840));
        switch (i16 + (i17 * i17 * (-1369505792))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
                String str = (String) objArr[1];
                int i18 = 2 % 2;
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
                ToggleMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                Unit unitFlutterError = FlutterError(stockTradingStopTradeViewModel, str);
                int i21 = ToggleMessageCompanion + 123;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i21 % 128;
                int i22 = i21 % 2;
                return unitFlutterError;
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                StockTradingStopTradeViewModel stockTradingStopTradeViewModel2 = (StockTradingStopTradeViewModel) objArr[0];
                int i23 = 2 % 2;
                int i24 = ToggleMessageCompanion + 17;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i24 % 128;
                int i25 = i24 % 2;
                stockTradingStopTradeViewModel2.IsEnabledMessage.WakelockPlusApi(stockTradingStopTradeViewModel2.WakelockPlusApiCompanion.getSymbol(), stockTradingStopTradeViewModel2.WakelockPlusApiCompanion.isBuySide(), stockTradingStopTradeViewModel2.WakelockPlusApiCompanion.isStopLossGain());
                int i26 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
                ToggleMessageCompanion = i26 % 128;
                int i27 = i26 % 2;
                return null;
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTradingStopTradeViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, StockTradingStopTradeInteractor stockTradingStopTradeInteractor, StockTradingStopTradeAnalytics stockTradingStopTradeAnalytics, Resources resources, IReporter iReporter, XPCalendarDialog xPCalendarDialog, MutableLiveData<StopTradeState> mutableLiveData, StockTradingStopTradeUIModel stockTradingStopTradeUIModel) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalytics, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeUIModel, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = stockTradingStopTradeInteractor;
        this.IsEnabledMessage = stockTradingStopTradeAnalytics;
        this.Messages_gKt = resources;
        this.ToggleMessage = iReporter;
        this.FlutterError = xPCalendarDialog;
        this.WakelockPlusApi = mutableLiveData;
        this.WakelockPlusApiCompanion = stockTradingStopTradeUIModel;
    }

    public final void _CREATION() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockTradingStopTradeInteractor stockTradingStopTradeInteractor = this.ColorUtils;
        TradeModule tradeModule = TradeModule.SWING_TRADE;
        String symbol = this.WakelockPlusApiCompanion.getSymbol();
        double quantity = this.WakelockPlusApiCompanion.getQuantity();
        StockTradingStopType stopType = this.WakelockPlusApiCompanion.getStopType();
        Side side = this.WakelockPlusApiCompanion.getSide();
        double limitPriceLoss = this.WakelockPlusApiCompanion.getLimitPriceLoss();
        double shootingPriceLoss = this.WakelockPlusApiCompanion.getShootingPriceLoss();
        OrderTimeInForce timeInForce = this.WakelockPlusApiCompanion.getTimeInForce();
        Date dateScheduled = this.WakelockPlusApiCompanion.getDateScheduled();
        Double limitPriceGain = this.WakelockPlusApiCompanion.getLimitPriceGain();
        Single<String> singleObserveOn = stockTradingStopTradeInteractor.ColorUtilsCompanion(quantity, tradeModule, timeInForce, side, symbol, dateScheduled, this.WakelockPlusApiCompanion.getSecurityType(), this.WakelockPlusApiCompanion.getShootingPriceGain(), limitPriceGain, shootingPriceLoss, limitPriceLoss, stopType, this.WakelockPlusApiCompanion.getByPassOutdatedProfile()).subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingStopTradeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StockTradingStopTradeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<String> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingStopTradeViewModel.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingStopTradeViewModel.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, (String) obj}, -2051736893, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 2051736899);
                int i5 = ColorUtils + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 85 / 0;
                }
                return unit;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingStopTradeViewModel.IsEnabledMessage(function12, obj);
                    int i4 = 17 / 0;
                } else {
                    StockTradingStopTradeViewModel.IsEnabledMessage(function12, obj);
                }
                int i5 = ColorUtils + 33;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingStopTradeViewModel stockTradingStopTradeViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return StockTradingStopTradeViewModel.FlutterError(stockTradingStopTradeViewModel, th);
                }
                Unit unitFlutterError = StockTradingStopTradeViewModel.FlutterError(stockTradingStopTradeViewModel, th);
                int i5 = 66 / 0;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingStopTradeViewModel.IsEnabledMessageCompanion(function13, obj);
                if (i4 != 0) {
                    int i5 = 84 / 0;
                }
            }
        }));
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingStopTradeViewModel stockTradingStopTradeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingStopTradeViewModel, "");
            stockTradingStopTradeViewModel.WakelockPlusApi.setValue(StopTradeState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingStopTradeViewModel, "");
        stockTradingStopTradeViewModel.WakelockPlusApi.setValue(StopTradeState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(StockTradingStopTradeViewModel stockTradingStopTradeViewModel, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeViewModel, "");
        MutableLiveData<StopTradeState> mutableLiveData = stockTradingStopTradeViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(str);
        StockTradingStopTradeInteractor stockTradingStopTradeInteractor = stockTradingStopTradeViewModel.ColorUtils;
        String symbol = stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getSymbol();
        String formattedLimitPriceLoss = stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getFormattedLimitPriceLoss();
        String formattedShootingPriceLoss = stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getFormattedShootingPriceLoss();
        String formattedLimitPriceGain = stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getFormattedLimitPriceGain();
        String formattedShootingPriceGain = stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getFormattedShootingPriceGain();
        int quantity = (int) stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getQuantity();
        mutableLiveData.setValue(new StopTradeState.Success(str, stockTradingStopTradeInteractor.IsEnabledMessage(symbol, formattedLimitPriceLoss, formattedShootingPriceLoss, formattedLimitPriceGain, formattedShootingPriceGain, String.valueOf(quantity), StockTradingStopMapperKt.FlutterError(stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getTimeInForce(), stockTradingStopTradeViewModel.Messages_gKt), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.estimatedPrice(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain())));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockTradingStopTradeViewModel stockTradingStopTradeViewModel, Throwable th) {
        StopTradeState.Error error;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeViewModel, "");
        MutableLiveData<StopTradeState> mutableLiveData = stockTradingStopTradeViewModel.WakelockPlusApi;
        Intrinsics.checkNotNull(th);
        if (KotlinExtensionsKt.ColorUtils(th)) {
            int i2 = ToggleMessageCompanion + 91;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            error = StopTradeState.ErrorTimeout.INSTANCE;
        } else {
            Object[] objArr = {th};
            if (((Boolean) KotlinExtensionsKt.ColorUtils(621277575, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -621277572, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
                int i4 = ToggleMessageCompanion + 73;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                int i5 = i4 % 2;
                error = StopTradeState.ErrorProfile.INSTANCE;
            } else {
                error = StopTradeState.Error.INSTANCE;
            }
        }
        mutableLiveData.setValue(error);
        stockTradingStopTradeViewModel.ToggleMessage.FlutterError(th);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str;
        int i;
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i2 = 2 % 2;
        if (WhenMappings.$EnumSwitchMapping$0[stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getSide().ordinal()] == 1) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = stockTradingStopTradeViewModel.Messages_gKt.getString(R.string.IEngagementSignalsCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string, "");
            str = String.format(string, Arrays.copyOf(new Object[]{stockTradingStopTradeViewModel.Messages_gKt.getString(R.string.ICustomTabsCallbackStub)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            i = ToggleMessageCompanion + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = stockTradingStopTradeViewModel.Messages_gKt.getString(R.string.IEngagementSignalsCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            str = String.format(string2, Arrays.copyOf(new Object[]{stockTradingStopTradeViewModel.Messages_gKt.getString(R.string.IsEnabledMessageCompanion)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
            ToggleMessageCompanion = i % 128;
        }
        int i5 = i % 2;
        return str;
    }

    public final OverviewInfoView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion.getSide(), this.WakelockPlusApiCompanion.getQuantity(), this.WakelockPlusApiCompanion.getCustodyQuantity());
            throw null;
        }
        OverviewInfoView overviewInfoViewColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion.getSide(), this.WakelockPlusApiCompanion.getQuantity(), this.WakelockPlusApiCompanion.getCustodyQuantity());
        int i3 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return overviewInfoViewColorUtilsCompanion;
    }

    public final List<OverviewItem> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeInteractor stockTradingStopTradeInteractor = this.ColorUtils;
        String symbol = this.WakelockPlusApiCompanion.getSymbol();
        String formattedLimitPriceLoss = this.WakelockPlusApiCompanion.getFormattedLimitPriceLoss();
        String formattedShootingPriceLoss = this.WakelockPlusApiCompanion.getFormattedShootingPriceLoss();
        String formattedLimitPriceGain = this.WakelockPlusApiCompanion.getFormattedLimitPriceGain();
        String formattedShootingPriceGain = this.WakelockPlusApiCompanion.getFormattedShootingPriceGain();
        int quantity = (int) this.WakelockPlusApiCompanion.getQuantity();
        List<OverviewItem> listIsEnabledMessageCompanion = stockTradingStopTradeInteractor.IsEnabledMessageCompanion(symbol, formattedLimitPriceLoss, formattedShootingPriceLoss, formattedLimitPriceGain, formattedShootingPriceGain, String.valueOf(quantity), StockTradingStopMapperKt.FlutterError(this.WakelockPlusApiCompanion.getTimeInForce(), this.Messages_gKt), this.WakelockPlusApiCompanion.estimatedPrice(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(double d) {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.setQuantity(d);
        this.WakelockPlusApi.setValue(new StopTradeState.UpdateQuantity(this.WakelockPlusApiCompanion.getQuantity()));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
    }

    public final void ColorUtils(Side side) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(side, "");
        this.WakelockPlusApiCompanion.setSide(side);
        int i4 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.setLimitPriceLoss(d);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.setShootingPriceLoss(d);
        int i4 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCompanion.setLimitPriceGain(Double.valueOf(d));
        } else {
            this.WakelockPlusApiCompanion.setLimitPriceGain(Double.valueOf(d));
            int i3 = 98 / 0;
        }
    }

    public final void IsEnabledMessage(double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.setShootingPriceGain(Double.valueOf(d));
            return;
        }
        this.WakelockPlusApiCompanion.setShootingPriceGain(Double.valueOf(d));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
            this.WakelockPlusApiCompanion.setTimeInForce(orderTimeInForce);
        } else {
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
            this.WakelockPlusApiCompanion.setTimeInForce(orderTimeInForce);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void FlutterError(Date date) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.setDateScheduled(date);
            return;
        }
        this.WakelockPlusApiCompanion.setDateScheduled(date);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingStopTradeViewModel stockTradingStopTradeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = stockTradingStopTradeViewModel.WakelockPlusApiCompanion;
        if (i3 == 0) {
            stockTradingStopTradeViewModel.IsEnabledMessageCompanion(Double.valueOf(stockTradingStopTradeUIModel.getDefaultPrice()));
        } else {
            stockTradingStopTradeViewModel.IsEnabledMessageCompanion(Double.valueOf(stockTradingStopTradeUIModel.getDefaultPrice()));
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(Double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCompanion.setLimitPriceGain(d);
            throw null;
        }
        this.WakelockPlusApiCompanion.setLimitPriceGain(d);
        int i3 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void FlutterError(StockTradingStopTradeViewModel stockTradingStopTradeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        stockTradingStopTradeViewModel.ColorUtils(Double.valueOf(stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getDefaultPrice()));
        int i4 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.setShootingPriceGain(d);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stockTradingStopTradeViewModel.WakelockPlusApiCompanion.setByPassOutdatedProfile(false);
        } else {
            stockTradingStopTradeViewModel.WakelockPlusApiCompanion.setByPassOutdatedProfile(true);
        }
        stockTradingStopTradeViewModel._CREATION();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 70 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        stockTradingStopTradeViewModel.IsEnabledMessageCompanion(i2 % 2 != 0);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.setStopLossGain(z);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
    }

    public final List<BottomSheetOption> WakelockPlusApiCompanion() {
        List<BottomSheetOption> listIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            listIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
            int i3 = 2 / 0;
        } else {
            listIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0054, code lost:
    
        r1 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        r1 = r7.Messages_gKt.getString(br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallback);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r1 = java.lang.String.format(r1, java.util.Arrays.copyOf(new java.lang.Object[]{r7.Messages_gKt.getString(br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallbackStub)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r2 = br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.ToggleMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0082, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r7.WakelockPlusApiCompanion.isBuySide() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r7.WakelockPlusApiCompanion.isBuySide() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r1 = br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.ToggleMessageCompanion = r1 % 128;
        r1 = r1 % 2;
        r0 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        r0 = r7.Messages_gKt.getString(br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallback);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r0 = java.lang.String.format(r0, java.util.Arrays.copyOf(new java.lang.Object[]{r7.Messages_gKt.getString(br.com.xpinc.stock.trading.stoptrading.R.string.IsEnabledMessageCompanion)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String WakelockPlusApi() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 == 0) goto L1e
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel r1 = r7.WakelockPlusApiCompanion
            boolean r1 = r1.isBuySide()
            r5 = 49
            int r5 = r5 / r2
            if (r1 == 0) goto L54
            goto L26
        L1e:
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel r1 = r7.WakelockPlusApiCompanion
            boolean r1 = r1.isBuySide()
            if (r1 == 0) goto L54
        L26:
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 79
            int r5 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.ToggleMessageCompanion = r5
            int r1 = r1 % r0
            kotlin.jvm.internal.StringCompanionObject r0 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            android.content.res.Resources r0 = r7.Messages_gKt
            int r1 = br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallback
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            android.content.res.Resources r1 = r7.Messages_gKt
            int r5 = br.com.xpinc.stock.trading.stoptrading.R.string.IsEnabledMessageCompanion
            java.lang.String r1 = r1.getString(r5)
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r5[r2] = r1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r5, r3)
            java.lang.String r0 = java.lang.String.format(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            goto L82
        L54:
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            android.content.res.Resources r1 = r7.Messages_gKt
            int r5 = br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallback
            java.lang.String r1 = r1.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.content.res.Resources r5 = r7.Messages_gKt
            int r6 = br.com.xpinc.stock.trading.stoptrading.R.string.ICustomTabsCallbackStub
            java.lang.String r5 = r5.getString(r6)
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r2] = r5
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r6, r3)
            java.lang.String r1 = java.lang.String.format(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            int r2 = br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r2 = r2 + 83
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            r0 = r1
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel.WakelockPlusApi():java.lang.String");
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.getSymbol(), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingStopTradeViewModel stockTradingStopTradeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeViewModel, false}, 1068584161, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1068584156);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stockTradingStopTradeViewModel.IsEnabledMessage.ColorUtils(zBooleanValue);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return null;
    }

    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion(z);
        int i4 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingStopTradeViewModel.IsEnabledMessage.Messages_gKt(stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getSymbol(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isBuySide(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain());
            return null;
        }
        stockTradingStopTradeViewModel.IsEnabledMessage.Messages_gKt(stockTradingStopTradeViewModel.WakelockPlusApiCompanion.getSymbol(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isBuySide(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain());
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stockTradingStopTradeViewModel.IsEnabledMessage.FlutterError(stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return null;
    }

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.getSymbol(), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain(), str);
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.getSymbol(), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain(), str);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessage(this.WakelockPlusApiCompanion.isStopLossGain());
            return;
        }
        this.IsEnabledMessage.IsEnabledMessage(this.WakelockPlusApiCompanion.isStopLossGain());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.getSymbol(), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
    }

    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage.FlutterError(str, this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(this.WakelockPlusApiCompanion.getSymbol(), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            stockTradingStopTradeViewModel.IsEnabledMessage.ColorUtils(str, stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isBuySide(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        stockTradingStopTradeViewModel.IsEnabledMessage.ColorUtils(str, stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isBuySide(), stockTradingStopTradeViewModel.WakelockPlusApiCompanion.isStopLossGain());
        int i3 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.WakelockPlusApiCompanion(str, this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.WakelockPlusApiCompanion(str, this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
            int i3 = 3 / 0;
        }
    }

    public final void FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage.FlutterError(new StockTradingStopTradeAnalyticsModel(str, this.WakelockPlusApiCompanion.getEstimatedPriceWithoutSymbol(), this.WakelockPlusApiCompanion.getSymbol(), StockTradingStopMapperKt.FlutterError(this.WakelockPlusApiCompanion.getTimeInForce(), this.Messages_gKt), this.WakelockPlusApiCompanion.getShootingPriceLoss(), this.WakelockPlusApiCompanion.getLimitPriceLoss(), this.WakelockPlusApiCompanion.getQuantity(), this.WakelockPlusApiCompanion.getShootingPriceLoss(), this.WakelockPlusApiCompanion.getLimitPriceGain(), this.WakelockPlusApiCompanion.getShootingPriceGain()), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        this.IsEnabledMessage.ColorUtils(new StockTradingStopTradeAnalyticsModel(null, this.WakelockPlusApiCompanion.getEstimatedPriceWithoutSymbol(), this.WakelockPlusApiCompanion.getSymbol(), StockTradingStopMapperKt.FlutterError(this.WakelockPlusApiCompanion.getTimeInForce(), this.Messages_gKt), this.WakelockPlusApiCompanion.getShootingPriceLoss(), this.WakelockPlusApiCompanion.getLimitPriceLoss(), this.WakelockPlusApiCompanion.getQuantity(), this.WakelockPlusApiCompanion.getShootingPriceLoss(), this.WakelockPlusApiCompanion.getLimitPriceGain(), this.WakelockPlusApiCompanion.getShootingPriceGain(), 1, null), this.WakelockPlusApiCompanion.isBuySide(), this.WakelockPlusApiCompanion.isStopLossGain());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = (StockTradingStopTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        XPCalendarDialog xPCalendarDialog = stockTradingStopTradeViewModel.FlutterError;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 99;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xPCalendarDialog;
    }

    public final void FlutterError(boolean z) {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, Boolean.valueOf(z)}, 1068584161, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1068584156);
    }

    public final void ICustomTabsCallback() {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, -1112161677, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1112161686);
    }

    public final void _BOUNDARY() {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 399986903, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -399986900);
    }

    public final void CoroutineDebuggingKt() {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 456108797, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -456108789);
    }

    public final void ColorUtilsCompanion(String str) {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, str}, 599301179, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -599301179);
    }

    public final void Messages_gKt() {
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, 1648380887, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1648380886);
    }

    public final StockTradingStopTradeUIModel ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = this.WakelockPlusApiCompanion;
        int i4 = i2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeUIModel;
    }

    public final MutableLiveData<StopTradeState> FlutterError() {
        MutableLiveData<StopTradeState> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 69;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            mutableLiveData = this.WakelockPlusApi;
            int i4 = 89 / 0;
        } else {
            mutableLiveData = this.WakelockPlusApi;
        }
        int i5 = i2 + 39;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final String IsEnabledMessage() {
        return (String) IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, -256386983, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 256386987);
    }

    public final XPCalendarDialog IsEnabledMessageCompanion() {
        return (XPCalendarDialog) IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, -228830553, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 228830560);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingStopTradeViewModel stockTradingStopTradeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion(stockTradingStopTradeViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTradingStopTradeViewModel);
        int i3 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingStopTradeViewModel stockTradingStopTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingStopTradeViewModel, th);
        int i4 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[Side.values().length];
            try {
                iArr[Side.SELL.ordinal()] = 1;
                int i = FlutterError + 91;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessage + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingStopTradeViewModel stockTradingStopTradeViewModel, String str) {
        return (Unit) IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{stockTradingStopTradeViewModel, str}, -2051736893, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 2051736899);
    }
}
