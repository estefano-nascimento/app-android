package br.com.xpinc.stock.trading.newturbotrade.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderRequest;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.StockTrade;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepository;
import br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepository;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.settings.domain.model.ValidityEnum;
import br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.progress.R;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0011\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UBY\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002010 H\u0016¢\u0006\u0004\b\u001b\u0010\"J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020+0 H\u0016¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u0010\u001fJ\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0016¢\u0006\u0004\b6\u00107J9\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150 2\u0006\u0010\u0004\u001a\u0002082\b\u0010\u0006\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u0001082\u0006\u0010\n\u001a\u000209H\u0016¢\u0006\u0004\b2\u0010:J\u000f\u0010;\u001a\u00020.H\u0016¢\u0006\u0004\b;\u00100J\u000f\u0010<\u001a\u00020.H\u0016¢\u0006\u0004\b<\u00100J/\u00102\u001a\u0004\u0018\u0001082\b\u0010\u0004\u001a\u0004\u0018\u0001082\b\u0010\u0006\u001a\u0004\u0018\u0001082\b\u0010\b\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b2\u0010=J#\u00102\u001a\u0002082\b\u0010\u0004\u001a\u0004\u0018\u0001082\b\u0010\u0006\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b2\u0010?J\u000f\u0010@\u001a\u00020#H\u0016¢\u0006\u0004\b@\u0010%J%\u0010<\u001a\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010\u0004\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020#H\u0016¢\u0006\u0004\b<\u0010CJ\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020B0D2\u0006\u0010\u0004\u001a\u00020#H\u0016¢\u0006\u0004\b6\u0010EJ\u000f\u0010F\u001a\u00020#H\u0016¢\u0006\u0004\bF\u0010%J\u000f\u0010G\u001a\u00020#H\u0016¢\u0006\u0004\bG\u0010%R\u0014\u00106\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010HR\u0014\u0010<\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010IR\u0014\u00102\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010JR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010KR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010LR\u0014\u0010(\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010MR\u0014\u0010F\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010NR\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010OR\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010PR\u0014\u0010G\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010QR\u0016\u0010,\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010RR\u0016\u00103\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010SR\u0018\u0010;\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b2\u0010T"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractorImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "Lbr/com/xpinc/stock/trading/suitabilityterm/domain/SuitabilityMapper;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "p1", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "p2", "Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;", "p3", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p4", "Landroid/content/res/Resources;", "p5", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;", "p6", "Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;", "p7", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p8", "", "p9", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/res/Resources;Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;)Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "", "ToggleMessageCompanion", "()V", "Lio/reactivex/Single;", "FlutterError", "()Lio/reactivex/Single;", "", "ToggleMessage", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/StockTrade;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "ColorUtils", "()Lio/reactivex/subjects/BehaviorSubject;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "(DLbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Side;)Lio/reactivex/Single;", "ArtificialStackFrames", "IsEnabledMessage", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double;", "", "(Ljava/lang/Double;Ljava/lang/Integer;)D", "WakelockPlusApiCodec", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "(IZ)Ljava/util/List;", "", "(Z)Ljava/util/List;", "WakelockPlusApi", "Messages_gKt", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/StockTrade;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingInteractorImpl extends SuitabilityMapper implements StockTurboTradingInteractor {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int _BOUNDARY = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public StockTrade ArtificialStackFrames;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExchangeOrderDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeBookingDataSource ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private OrderTimeInForce WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Resources WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final StockTurboTradingRepository ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final StockTradingTermRepository WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final StockTradingSettingsRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private StockTradingSettings WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8 | (~i3))) | (~(i6 | i5 | i3));
        int i10 = (~(i8 | i3)) | (~(i8 | i6));
        int i11 = (~(i3 | i5)) | i6;
        int i12 = i6 + i5 + i4 + (1661237432 * i) + (961048624 * i2);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i6) - 281083904) + ((-1329838950) * i5) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i4) + ((-1559232512) * i) + (1553989632 * i2) + (2020540416 * i13);
        int i15 = (i6 * (-2040814728)) + 92927091 + (i5 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i4 * (-2040814133)) + (i * (-1614655000)) + (i2 * 500164112) + (i13 * 184877056);
        switch (i14 + (i15 * i15 * 1800994816)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = (StockTurboTradingInteractorImpl) objArr[0];
                int i16 = 2 % 2;
                int i17 = ArtificialStackFrames + 95;
                WakelockPlusApiCodec = i17 % 128;
                int i18 = i17 % 2;
                boolean zIsEnabledMessage = stockTurboTradingInteractorImpl.ToggleMessage.IsEnabledMessage("stocks_flutter_trading_settings_is_enabled");
                int i19 = WakelockPlusApiCodec + 35;
                ArtificialStackFrames = i19 % 128;
                int i20 = i19 % 2;
                return Boolean.valueOf(zIsEnabledMessage);
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public StockTurboTradingInteractorImpl(ExchangeQuoteDataSource exchangeQuoteDataSource, ExchangeOrderDataSource exchangeOrderDataSource, ExchangeBookingDataSource exchangeBookingDataSource, StockTradingSettingsRepository stockTradingSettingsRepository, CustomerCache customerCache, Resources resources, StockTradingTermRepository stockTradingTermRepository, StockTurboTradingRepository stockTurboTradingRepository, RemoteConfigRepository remoteConfigRepository, String str) {
        super(remoteConfigRepository);
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeOrderDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeBookingDataSource, "");
        Intrinsics.checkNotNullParameter(stockTradingSettingsRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(stockTradingTermRepository, "");
        Intrinsics.checkNotNullParameter(stockTurboTradingRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = exchangeQuoteDataSource;
        this.IsEnabledMessage = exchangeOrderDataSource;
        this.ColorUtilsCompanion = exchangeBookingDataSource;
        this.IsEnabledMessageCompanion = stockTradingSettingsRepository;
        this.FlutterError = customerCache;
        this.WakelockPlusApiCompanion = resources;
        this.WakelockPlusApi = stockTradingTermRepository;
        this.ToggleMessageCompanion = stockTurboTradingRepository;
        this.ToggleMessage = remoteConfigRepository;
        this.Messages_gKt = str;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingSettings stockTradingSettings = (StockTradingSettings) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (stockTradingSettings.getOrderValidity() == ValidityEnum.fillOrKill) {
            int i4 = ArtificialStackFrames + 77;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                return OrderTimeInForce.FILL_OR_KILL;
            }
            OrderTimeInForce orderTimeInForce = OrderTimeInForce.FILL_OR_KILL;
            throw null;
        }
        return OrderTimeInForce.IMEDIATE_OR_CANCEL;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = (StockTurboTradingInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            stockTurboTradingInteractorImpl.ColorUtils.IsEnabledMessageCompanion();
            stockTurboTradingInteractorImpl.ColorUtilsCompanion.IsEnabledMessageCompanion();
            return null;
        }
        stockTurboTradingInteractorImpl.ColorUtils.IsEnabledMessageCompanion();
        stockTurboTradingInteractorImpl.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i3 = 3 / 0;
        return null;
    }

    private static final StockTradingSettings IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockTradingSettings) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final StockTradingSettings ColorUtils(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, StockTradingSettings stockTradingSettings) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingInteractorImpl, "");
        Intrinsics.checkNotNullParameter(stockTradingSettings, "");
        stockTurboTradingInteractorImpl.WakelockPlusApiCompanioncodec2 = (OrderTimeInForce) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{stockTradingSettings}, -1771629675, 1771629681);
        stockTurboTradingInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = stockTradingSettings;
        int i4 = WakelockPlusApiCodec + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSettings;
    }

    private static final StockTradingSettings ColorUtils(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function2, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Intrinsics.checkNotNullParameter(obj2, "");
            return (StockTradingSettings) function2.invoke(obj, obj2);
        }
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        StockTradingSettings stockTradingSettings = (StockTradingSettings) function2.invoke(obj, obj2);
        int i3 = 49 / 0;
        return stockTradingSettings;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Single<StockTradingSettings> FlutterError() {
        int i = 2 % 2;
        Single<StockTradingSettings> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = this.ColorUtilsCompanion;
                StockTradingSettings stockTradingSettings = (StockTradingSettings) obj;
                if (i4 == 0) {
                    return StockTurboTradingInteractorImpl.IsEnabledMessage(stockTurboTradingInteractorImpl, stockTradingSettings);
                }
                StockTurboTradingInteractorImpl.IsEnabledMessage(stockTurboTradingInteractorImpl, stockTradingSettings);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                StockTradingSettings stockTradingSettings = (StockTradingSettings) StockTurboTradingInteractorImpl.IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{function1, obj}, 1865947964, -1865947964);
                int i4 = ColorUtils + 19;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return stockTradingSettings;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Single<Boolean> singleIsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion();
        final Function2 function2 = new Function2() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                StockTradingSettings stockTradingSettings = (StockTradingSettings) obj;
                Boolean bool = (Boolean) obj2;
                if (i3 % 2 == 0) {
                    throw null;
                }
                StockTradingSettings stockTradingSettings2 = (StockTradingSettings) StockTurboTradingInteractorImpl.IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{stockTradingSettings, bool}, -263244586, 263244591);
                int i4 = FlutterError + 31;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 83 / 0;
                }
                return stockTradingSettings2;
            }
        };
        Single<StockTradingSettings> singleZip = Single.zip(map, singleIsEnabledMessageCompanion, new BiFunction() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingSettings stockTradingSettingsFlutterError = StockTurboTradingInteractorImpl.FlutterError(function2, obj, obj2);
                if (i4 != 0) {
                    int i5 = 57 / 0;
                }
                return stockTradingSettingsFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return singleZip;
        }
        throw null;
    }

    private static final StockTradingSettings FlutterError(StockTradingSettings stockTradingSettings, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingSettings, "");
            Intrinsics.checkNotNullParameter(bool, "");
            stockTradingSettings.setTermAccepted(bool);
            return stockTradingSettings;
        }
        Intrinsics.checkNotNullParameter(stockTradingSettings, "");
        Intrinsics.checkNotNullParameter(bool, "");
        stockTradingSettings.setTermAccepted(bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessage();
            throw null;
        }
        boolean zIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        int i3 = WakelockPlusApiCodec + 89;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Observable<StockExchangeConnectionStateResult> observableWakelockPlusApiCompanion = this.ColorUtils.WakelockPlusApiCompanion();
        int i4 = ArtificialStackFrames + 97;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return observableWakelockPlusApiCompanion;
    }

    private static final StockTrade ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockTrade stockTrade = (StockTrade) function1.invoke(obj);
        int i3 = ArtificialStackFrames + 97;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return stockTrade;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Flowable<StockTrade> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        Flowable<Quote> flowableColorUtils = this.ColorUtils.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockTurboTradingInteractorImpl.FlutterError(this.ColorUtils, (Quote) obj);
                    obj2.hashCode();
                    throw null;
                }
                StockTrade stockTradeFlutterError = StockTurboTradingInteractorImpl.FlutterError(this.ColorUtils, (Quote) obj);
                int i4 = FlutterError + 9;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return stockTradeFlutterError;
                }
                throw null;
            }
        };
        Flowable map = flowableColorUtils.map(new Function() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTrade stockTradeIsEnabledMessage = StockTurboTradingInteractorImpl.IsEnabledMessage(function1, obj);
                int i5 = ColorUtils + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 83 / 0;
                }
                return stockTradeIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCodec + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockTrade WakelockPlusApiCompanion(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, Quote quote) {
        StockTrade stockTrade;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        if (Intrinsics.areEqual(quote.getName(), stockTurboTradingInteractorImpl.Messages_gKt)) {
            stockTurboTradingInteractorImpl.ArtificialStackFrames = new StockTrade(quote, null, null, null, 14, null);
            stockTrade = new StockTrade(quote, null, null, null, 14, null);
        } else {
            stockTrade = stockTurboTradingInteractorImpl.ArtificialStackFrames;
        }
        int i4 = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return stockTrade;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Completable WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = this.ColorUtils.FlutterError(CollectionsKt.listOf(this.Messages_gKt));
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Single<ConnectionResult> IsEnabledMessageCompanion() {
        Single<ConnectionResult> singleMessages_gKt;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            singleMessages_gKt = this.ColorUtils.Messages_gKt();
            int i3 = 9 / 0;
        } else {
            singleMessages_gKt = this.ColorUtils.Messages_gKt();
        }
        int i4 = WakelockPlusApiCodec + 51;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return singleMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 42 / 0;
        return singleSource;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = (StockTurboTradingInteractorImpl) objArr[0];
        int i = 2 % 2;
        Maybe<Quote> maybeColorUtilsCompanion = stockTurboTradingInteractorImpl.ColorUtils.ColorUtilsCompanion(stockTurboTradingInteractorImpl.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl2 = this.ColorUtilsCompanion;
                Quote quote = (Quote) obj;
                if (i4 != 0) {
                    return StockTurboTradingInteractorImpl.IsEnabledMessageCompanion(stockTurboTradingInteractorImpl2, quote);
                }
                StockTurboTradingInteractorImpl.IsEnabledMessageCompanion(stockTurboTradingInteractorImpl2, quote);
                throw null;
            }
        };
        SingleSource singleSourceFlatMapSingle = maybeColorUtilsCompanion.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockTurboTradingInteractorImpl.ColorUtilsCompanion(function12, obj);
                }
                StockTurboTradingInteractorImpl.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMapSingle, "");
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return singleSourceFlatMapSingle;
    }

    private static final SingleSource ColorUtilsCompanion(final StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, final Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTrade stockTradeColorUtils = StockTurboTradingInteractorImpl.ColorUtils(this.IsEnabledMessageCompanion, quote);
                int i5 = IsEnabledMessage + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return stockTradeColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCodec + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final StockTrade IsEnabledMessage(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        stockTurboTradingInteractorImpl.ArtificialStackFrames = new StockTrade(quote, null, null, null, 14, null);
        StockTrade stockTrade = new StockTrade(quote, null, null, null, 14, null);
        int i2 = WakelockPlusApiCodec + 53;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTrade;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtilsCompanion();
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final BehaviorSubject<BookingTopPriceBuySell> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<BookingTopPriceBuySell> behaviorSubjectIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        int i4 = WakelockPlusApiCodec + 79;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Single<String> ColorUtilsCompanion(double p0, StockTradingSettings p1, Double p2, Side p3) {
        Double variationFutures;
        Double variationIndAndWin;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p3, "");
        StockTurboTradingRepository stockTurboTradingRepository = this.ToggleMessageCompanion;
        Double variationDolAndWdo = null;
        ValidityEnum orderValidity = p1 != null ? p1.getOrderValidity() : null;
        String str = this.Messages_gKt;
        Double variationVista = p1 != null ? p1.getVariationVista() : null;
        Double variationOptions = p1 != null ? p1.getVariationOptions() : null;
        if (p1 != null) {
            int i2 = ArtificialStackFrames + 39;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            variationFutures = p1.getVariationFutures();
        } else {
            variationFutures = null;
        }
        if (p1 != null) {
            int i4 = ArtificialStackFrames + 71;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            variationIndAndWin = p1.getVariationIndAndWin();
        } else {
            variationIndAndWin = null;
        }
        if (p1 != null) {
            variationDolAndWdo = p1.getVariationDolAndWdo();
            int i6 = WakelockPlusApiCodec + 43;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
        }
        return stockTurboTradingRepository.FlutterError(new TurboTradeOrderRequest(p0, orderValidity, p3, str, p2, variationVista, variationOptions, variationFutures, variationIndAndWin, variationDolAndWdo));
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Completable ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Completable completableIsEnabledMessage = this.ToggleMessageCompanion.IsEnabledMessage(this.Messages_gKt);
        int i4 = WakelockPlusApiCodec + 85;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return completableIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = (StockTurboTradingInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            stockTurboTradingInteractorImpl.ToggleMessageCompanion.FlutterError(stockTurboTradingInteractorImpl.Messages_gKt);
            throw null;
        }
        Completable completableFlutterError = stockTurboTradingInteractorImpl.ToggleMessageCompanion.FlutterError(stockTurboTradingInteractorImpl.Messages_gKt);
        int i3 = ArtificialStackFrames + 61;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            return completableFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Double ColorUtilsCompanion(Double p0, Double p1, Double p2) {
        Double dValueOf;
        int i = 2 % 2;
        if (p2 == null) {
            return null;
        }
        double dDoubleValue = p2.doubleValue();
        if (p1 == null) {
            return null;
        }
        double dDoubleValue2 = p1.doubleValue();
        if (p0 != null) {
            int i2 = ArtificialStackFrames + 117;
            WakelockPlusApiCodec = i2 % 128;
            dValueOf = Double.valueOf(i2 % 2 != 0 ? p0.doubleValue() % dDoubleValue2 : p0.doubleValue() * dDoubleValue2);
        } else {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return null;
        }
        int i3 = ArtificialStackFrames + 51;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return Double.valueOf(dValueOf.doubleValue() * dDoubleValue);
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final double ColorUtilsCompanion(Double p0, Integer p1) {
        double dFlutterError;
        int iIntValue;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            double dDoubleValue = p0.doubleValue();
            if (p1 != null) {
                int i4 = WakelockPlusApiCodec + 51;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 == 0) {
                    iIntValue = p1.intValue();
                    int i5 = 84 / 0;
                } else {
                    iIntValue = p1.intValue();
                }
            } else {
                iIntValue = 2;
            }
            dFlutterError = KotlinExtensionsKt.FlutterError(dDoubleValue, iIntValue);
        } else {
            dFlutterError = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i6 = WakelockPlusApiCodec + 71;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return dFlutterError;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final boolean WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.ColorUtils();
            throw null;
        }
        boolean zColorUtils = this.ToggleMessageCompanion.ColorUtils();
        if (zColorUtils) {
            int i3 = ArtificialStackFrames + 71;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 != 0) {
                this.ToggleMessageCompanion.FlutterError();
                obj.hashCode();
                throw null;
            }
            this.ToggleMessageCompanion.FlutterError();
        }
        int i4 = ArtificialStackFrames + 65;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return zColorUtils;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final List<BottomSheetOption> IsEnabledMessage(int p0, boolean p1) {
        int i = 2 % 2;
        String string = this.WakelockPlusApiCompanion.getString(br.com.xpinc.stock.trading.R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetOption bottomSheetOption = new BottomSheetOption(string, null, "BOOKING", null, p1, Integer.valueOf(br.com.xpinc.stock.trading.R.drawable.IsEnabledMessageCompanion), Integer.valueOf(p0), 10, null);
        String string2 = this.WakelockPlusApiCompanion.getString(br.com.xpinc.stock.trading.R.string.ICustomTabsService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        List<BottomSheetOption> listMutableListOf = CollectionsKt.mutableListOf(bottomSheetOption, new BottomSheetOption(string2, null, "CHARACTERISTICS", null, !p1, Integer.valueOf(br.com.xpinc.stock.trading.R.drawable.ColorUtils), Integer.valueOf(p0), 10, null));
        int i2 = WakelockPlusApiCodec + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return listMutableListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c3  */
    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.stock.widget.input.options.model.BottomSheetOption> ColorUtils(boolean r19) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl.ColorUtils(boolean):java.util.List");
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = this.ToggleMessage.IsEnabledMessage("stocks_show_simple_trading_flutter");
        int i4 = ArtificialStackFrames + 89;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingSettings stockTradingSettings = (StockTradingSettings) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSettings stockTradingSettingsFlutterError = FlutterError(stockTradingSettings, bool);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return stockTradingSettingsFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSettings stockTradingSettingsIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = WakelockPlusApiCodec + 69;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingSettingsIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final boolean WakelockPlusApi() {
        return ((Boolean) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{this}, -427582823, 427582827)).booleanValue();
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final void ToggleMessageCompanion() {
        IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{this}, -1486331218, 1486331221);
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Single<StockTrade> ColorUtilsCompanion() {
        return (Single) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{this}, 365413315, -365413314);
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor
    public final Completable IsEnabledMessage() {
        return (Completable) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{this}, -1670895075, 1670895077);
    }

    private static OrderTimeInForce IsEnabledMessageCompanion(StockTradingSettings p0) {
        return (OrderTimeInForce) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{p0}, -1771629675, 1771629681);
    }

    static {
        int i = _CREATION + 107;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ StockTradingSettings FlutterError(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSettings stockTradingSettingsColorUtils = ColorUtils(function2, obj, obj2);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return stockTradingSettingsColorUtils;
    }

    public static /* synthetic */ StockTrade IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        StockTrade stockTradeToggleMessage = ToggleMessage(function1, obj);
        int i4 = ArtificialStackFrames + 31;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return stockTradeToggleMessage;
    }

    public static /* synthetic */ StockTradingSettings ColorUtils(StockTradingSettings stockTradingSettings, Boolean bool) {
        return (StockTradingSettings) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{stockTradingSettings, bool}, -263244586, 263244591);
    }

    public static /* synthetic */ StockTradingSettings FlutterError(Function1 function1, Object obj) {
        return (StockTradingSettings) IsEnabledMessage(R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), new Object[]{function1, obj}, 1865947964, -1865947964);
    }

    public static /* synthetic */ StockTrade FlutterError(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        StockTrade stockTradeWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockTurboTradingInteractorImpl, quote);
        int i4 = ArtificialStackFrames + 39;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return stockTradeWakelockPlusApiCompanion;
    }

    public static /* synthetic */ StockTrade ColorUtils(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stockTurboTradingInteractorImpl, quote);
            throw null;
        }
        StockTrade stockTradeIsEnabledMessage = IsEnabledMessage(stockTurboTradingInteractorImpl, quote);
        int i3 = ArtificialStackFrames + 67;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return stockTradeIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(stockTurboTradingInteractorImpl, quote);
        int i4 = WakelockPlusApiCodec + 117;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 9;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        int i3 = WakelockPlusApiCodec + 7;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 17 / 0;
        }
        return singleSourceColorUtils;
    }

    public static /* synthetic */ StockTradingSettings IsEnabledMessage(StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl, StockTradingSettings stockTradingSettings) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSettings stockTradingSettingsColorUtils = ColorUtils(stockTurboTradingInteractorImpl, stockTradingSettings);
        int i4 = WakelockPlusApiCodec + 95;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return stockTradingSettingsColorUtils;
    }
}
