package br.com.xpinc.stock.trading.simpletrading.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalytics;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B]\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010!\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010&\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u001b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\u001b\u0010)R\u001a\u0010\u0017\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,R\u001a\u0010\u0018\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b\u0019\u0010,R\u0014\u0010*\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u001c\u0010#\u001a\u00020\u000e8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b\u0017\u0010+\"\u0004\b!\u0010-R\u001c\u0010.\u001a\u00020\u000e8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b\u001d\u0010+\"\u0004\b\u001d\u0010-R\u001c\u0010 \u001a\u00020/8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b.\u00100\"\u0004\b!\u00101R\u001e\u00105\u001a\u0004\u0018\u0001028\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b&\u00103\"\u0004\b&\u00104"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p1", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;", "p2", "", "p3", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "p4", "p5", "", "p6", "p7", "p8", "<init>", "(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;Ljava/lang/String;Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;Ljava/lang/String;DDD)V", "", "onCreate", "()V", "Messages_gKt", "ToggleMessageCompanion", "FlutterError", "(Ljava/lang/String;)V", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "ColorUtilsCompanion", "()Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessageCompanion", "WakelockPlusApiCodec", "ColorUtils", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "ArtificialStackFrames", "()Ljava/lang/String;", "ToggleMessage", "D", "()D", "(D)V", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)V", "Ljava/util/Date;", "Ljava/util/Date;", "(Ljava/util/Date;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSimpleTradeViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XPCalendarDialog IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private double WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final double ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Date WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockTradingSimpleTradeAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private double WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final double Messages_gKt;
    private final double ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableLiveData<Side> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private OrderTimeInForce WakelockPlusApiCodec;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i4 | i7);
        int i9 = i6 | i8;
        int i10 = ~i6;
        int i11 = i8 | (~(i7 | i10));
        int i12 = (~(i7 | i6)) | (~(i10 | i2));
        int i13 = i2 + i6 + i + (513088896 * i5) + ((-1342203445) * i3);
        int i14 = i13 * i13;
        int i15 = (665020156 * i2) + 661520384 + (1303681286 * i6) + ((-638661130) * i9) + (638661130 * i11) + (319330565 * i12) + (984350720 * i) + ((-771751936) * i5) + (1382285312 * i3) + ((-350355456) * i14);
        int i16 = ((i2 * (-363642324)) - 614971735) + (i6 * (-363641282)) + (i9 * (-1042)) + (i11 * 1042) + (i12 * 521) + (i * (-363641803)) + (i5 * (-2127225984)) + (i3 * (-1080704249)) + (i14 * (-1523187712));
        return i15 + ((i16 * i16) * (-227409920)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StockTradingSimpleTradeViewModel(MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData, MutableLiveData<Side> mutableLiveData2, StockTradingSimpleTradeAnalytics stockTradingSimpleTradeAnalytics, String str, XPCalendarDialog xPCalendarDialog, String str2, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(mutableLiveData2, "");
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = mutableLiveData;
        this.FlutterError = mutableLiveData2;
        this.ColorUtilsCompanion = stockTradingSimpleTradeAnalytics;
        this.ColorUtils = str;
        this.IsEnabledMessage = xPCalendarDialog;
        this.WakelockPlusApi = str2;
        this.Messages_gKt = d;
        this.ToggleMessageCompanion = d2;
        this.ToggleMessage = d3;
        this.WakelockPlusApiCompanion = d;
        this.WakelockPlusApiCompanioncodec2 = d2;
        this.WakelockPlusApiCodec = OrderTimeInForce.DAY;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        Messages_gKt();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.setValue(new StockTradingSimpleTradeUIModel(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.ToggleMessage, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda1));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingSimpleTradeViewModel stockTradingSimpleTradeViewModel = (StockTradingSimpleTradeViewModel) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        Object obj = null;
        stockTradingSimpleTradeViewModel.WakelockPlusApiCompanioncodec2 = dDoubleValue;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingSimpleTradeViewModel stockTradingSimpleTradeViewModel = (StockTradingSimpleTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            double d = stockTradingSimpleTradeViewModel.ToggleMessageCompanion;
            throw null;
        }
        double d2 = stockTradingSimpleTradeViewModel.ToggleMessageCompanion;
        int i4 = i2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return Double.valueOf(d2);
        }
        throw null;
    }

    public final void ColorUtils(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.WakelockPlusApiCodec = orderTimeInForce;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanion = d;
        if (i4 != 0) {
            int i5 = 76 / 0;
        }
        int i6 = i2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void ColorUtilsCompanion(double d) {
        Object[] objArr = {this, Double.valueOf(d)};
        FlutterError(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1825622937, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1825622938);
    }

    public final void IsEnabledMessage(Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = date;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApi;
        int i5 = i2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final MutableLiveData<Side> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Side> mutableLiveData = this.FlutterError;
        int i5 = i2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<StockTradingSimpleTradeUIModel> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData = this.IsEnabledMessageCompanion;
        int i4 = i2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return mutableLiveData;
    }

    public final double IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        double d = this.Messages_gKt;
        int i5 = i3 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double FlutterError() {
        Object[] objArr = {this};
        return ((Double) FlutterError(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1507082664, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1507082664)).doubleValue();
    }

    public final XPCalendarDialog IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        XPCalendarDialog xPCalendarDialog = this.IsEnabledMessage;
        int i5 = i3 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return xPCalendarDialog;
    }
}
