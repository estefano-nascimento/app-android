package br.com.xpinc.stock.exchange.data;

import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.domain.ExchangeDataSource;
import br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt;
import br.com.xpinc.stock.exchange.domain.mapper.ExchangeModelMapperKt;
import br.com.xpinc.stock.exchange.domain.mapper.FactorStressMapperKt;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Limit;
import br.com.xpinc.stock.exchange.domain.model.OrderRequest;
import br.com.xpinc.stock.exchange.domain.model.OrderRequestKt;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.FactorStress;
import rico.com.br.library.bull.socketsdk.data.model.Order;
import rico.com.br.library.bull.socketsdk.data.model.OrderStatus;
import rico.com.br.library.bull.socketsdk.data.model.OrderTimeInForce;
import rico.com.br.library.bull.socketsdk.data.model.Side;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0#0\u00122\u0006\u0010\u0004\u001a\u00020!2\b\u0010\u0006\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u001b\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0#0\u0012H\u0016¢\u0006\u0004\b$\u0010\u0015J\u0019\u0010$\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b$\u0010(J\u0017\u0010$\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010)¢\u0006\u0004\b$\u0010*J\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010'¢\u0006\u0004\b\u0010\u0010(R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0014\u0010$\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;", "p2", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "p3", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p4", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "FlutterError", "()Z", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "IsEnabledMessageCompanion", "()Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "WakelockPlusApiCompanion", "()Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "", "IsEnabledMessage", "(Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;)Z", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;)Z", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeOrderDataSourceImpl extends ExchangeDataSource implements ExchangeOrderDataSource {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangeAveragePriceService IsEnabledMessageCompanion;
    private final CustomerCache ColorUtilsCompanion;
    private final RemoteConfigRepository FlutterError;
    private final ExchangeBffService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeService ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = i7 | i5;
        int i10 = (~(i7 | i8)) | (~i9) | (~(i8 | i5));
        int i11 = (~(i6 | i5)) | (~(i7 | i6));
        int i12 = i9 | i8;
        int i13 = i5 + i + i3 + (988256597 * i4) + ((-695401848) * i2);
        int i14 = i13 * i13;
        int i15 = (((-880163897) * i5) - 1270611968) + ((-1462879173) * i) + (i10 * 291357638) + (291357638 * i11) + ((-291357638) * i12) + ((-1171521536) * i3) + (479985664 * i4) + (1063256064 * i2) + (1273561088 * i14);
        int i16 = (i5 * (-1367684995)) + 376186498 + (i * (-1367684423)) + (i10 * (-286)) + (i11 * (-286)) + (i12 * 286) + (i3 * (-1367684709)) + (i4 * 1512018807) + (i2 * 1127043160) + (i14 * (-418185216));
        switch (i15 + (i16 * i16 * 1903099904)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                FactorStress factorStress = (FactorStress) objArr[0];
                int i17 = 2 % 2;
                int i18 = ToggleMessageCompanion + 17;
                Messages_gKt = i18 % 128;
                int i19 = i18 % 2;
                Intrinsics.checkNotNullParameter(factorStress, "");
                br.com.xpinc.stock.exchange.domain.model.FactorStress factorStressColorUtils = FactorStressMapperKt.ColorUtils(factorStress);
                int i20 = Messages_gKt + 107;
                ToggleMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return factorStressColorUtils;
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public ExchangeOrderDataSourceImpl(ExchangeService exchangeService, CustomerCache customerCache, ExchangeAveragePriceService exchangeAveragePriceService, ExchangeBffService exchangeBffService, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(exchangeService, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(exchangeAveragePriceService, "");
        Intrinsics.checkNotNullParameter(exchangeBffService, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtils = exchangeService;
        this.ColorUtilsCompanion = customerCache;
        this.IsEnabledMessageCompanion = exchangeAveragePriceService;
        this.IsEnabledMessage = exchangeBffService;
        this.FlutterError = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils(TypeChannel.ORDER);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zColorUtils = this.ColorUtils.ColorUtils(TypeChannel.ORDER);
        int i3 = Messages_gKt + 29;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return zColorUtils;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i = 2 % 2;
        SingleSource map = ((ExchangeOrderDataSourceImpl) objArr[0]).ColorUtils.IsEnabledMessageCompanion().map(new ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2(new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ConnectionResult connectionResultColorUtils = ExchangeOrderDataSourceImpl.ColorUtils((StockConnectionResult) obj);
                if (i4 == 0) {
                    int i5 = 68 / 0;
                }
                int i6 = FlutterError + 47;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return connectionResultColorUtils;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return map;
    }

    private static final ConnectionResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ConnectionResult connectionResult = (ConnectionResult) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return connectionResult;
    }

    private static final ConnectionResult IsEnabledMessage(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionResult, "");
        ConnectionResult connectionResult = new ConnectionResult(stockConnectionResult.getConnected(), stockConnectionResult.getServerName(), null, 4, null);
        int i2 = ToggleMessageCompanion + 55;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return connectionResult;
    }

    private static final Limit _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Limit limit = (Limit) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return limit;
        }
        throw null;
    }

    private static final Limit FlutterError(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        rico.com.br.library.bull.socketsdk.data.model.Limit limit = (rico.com.br.library.bull.socketsdk.data.model.Limit) CollectionsKt.firstOrNull(list);
        if (limit == null) {
            return null;
        }
        int i2 = ToggleMessageCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Limit limitIsEnabledMessage = ExchangeModelMapperKt.IsEnabledMessage(limit);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = ToggleMessageCompanion + 101;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return limitIsEnabledMessage;
    }

    private static final Limit ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Limit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Limit ColorUtilsCompanion(rico.com.br.library.bull.socketsdk.data.model.Limit limit) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(limit, "");
        Limit limitIsEnabledMessage = ExchangeModelMapperKt.IsEnabledMessage(limit);
        int i4 = ToggleMessageCompanion + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return limitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl = (ExchangeOrderDataSourceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = exchangeOrderDataSourceImpl.ColorUtils.ColorUtils();
        int i4 = Messages_gKt + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableColorUtils;
        }
        throw null;
    }

    private static final StockExchangeConnectionState WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) function1.invoke(obj);
        int i4 = Messages_gKt + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionState;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Observable<StockExchangeConnectionState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Observable<StockConnectionState> observableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(StockTypeChannel.ORDER);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockExchangeConnectionState stockExchangeConnectionStateFlutterError = ExchangeOrderDataSourceImpl.FlutterError((StockConnectionState) obj);
                if (i4 == 0) {
                    int i5 = 60 / 0;
                }
                return stockExchangeConnectionStateFlutterError;
            }
        };
        Observable map = observableColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ExchangeOrderDataSourceImpl.WakelockPlusApi(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockExchangeConnectionState stockExchangeConnectionStateWakelockPlusApi = ExchangeOrderDataSourceImpl.WakelockPlusApi(function1, obj);
                int i4 = ColorUtils + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return stockExchangeConnectionStateWakelockPlusApi;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessageCompanion + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockExchangeConnectionState IsEnabledMessageCompanion(StockConnectionState stockConnectionState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockConnectionState, "");
            return ConnectStateMapperKt.ColorUtils(stockConnectionState);
        }
        Intrinsics.checkNotNullParameter(stockConnectionState, "");
        int i3 = 15 / 0;
        return ConnectStateMapperKt.ColorUtils(stockConnectionState);
    }

    private static final StockExchangeConnectionStateResult WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResult = (StockExchangeConnectionStateResult) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return stockExchangeConnectionStateResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final StockExchangeConnectionStateResult IsEnabledMessageCompanion(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultIsEnabledMessage = ConnectStateMapperKt.IsEnabledMessage(stockConnectionStateResult);
        int i4 = Messages_gKt + 107;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionStateResultIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        OrderRequest orderRequest = (OrderRequest) objArr[0];
        rico.com.br.library.bull.socketsdk.data.model.OrderRequest orderRequest2 = (rico.com.br.library.bull.socketsdk.data.model.OrderRequest) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderRequest, "");
        Intrinsics.checkNotNullParameter(orderRequest2, "");
        orderRequest2.setQuantity(orderRequest.getQuantity());
        Side sideIsEnabledMessage = ExchangeModelMapperKt.IsEnabledMessage(orderRequest.getSide());
        Intrinsics.checkNotNull(sideIsEnabledMessage);
        orderRequest2.setSide(sideIsEnabledMessage);
        orderRequest2.setModule(OrderRequestKt.IsEnabledMessage(orderRequest.getModule()));
        OrderTimeInForce orderTimeInForceIsEnabledMessage = ExchangeModelMapperKt.IsEnabledMessage(orderRequest.getTimeInForce());
        Intrinsics.checkNotNull(orderTimeInForceIsEnabledMessage);
        orderRequest2.setTimeInForce(orderTimeInForceIsEnabledMessage);
        orderRequest2.setValidityDateUnix(orderRequest.getValidityDate());
        orderRequest2.setSkipCheckAuthorizerSuitability(Boolean.valueOf(orderRequest.isSuitabilityByPass()));
        orderRequest2.setCustomByPassIntention(Boolean.valueOf(orderRequest.isCustomByPassIntention()));
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = Messages_gKt + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ColorUtils(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, Custody custody) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeOrderDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(custody, "");
        boolean z = !exchangeOrderDataSourceImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = ToggleMessageCompanion + 57;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Flowable<Custody> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Flowable<Custody> flowableWakelockPlusApiCompanion = this.ColorUtils.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(ExchangeOrderDataSourceImpl.IsEnabledMessage(this.ColorUtilsCompanion, (Custody) obj));
                int i5 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Flowable<Custody> flowableFilter = flowableWakelockPlusApiCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ExchangeOrderDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                boolean zWakelockPlusApiCompanion = ExchangeOrderDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return zWakelockPlusApiCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter, "");
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return flowableFilter;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        String account;
        ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl = (ExchangeOrderDataSourceImpl) objArr[0];
        String str = (String) objArr[1];
        TradeModule tradeModule = (TradeModule) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            ExchangeService exchangeService = exchangeOrderDataSourceImpl.ColorUtils;
            exchangeOrderDataSourceImpl.ColorUtilsCompanion.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        ExchangeService exchangeService2 = exchangeOrderDataSourceImpl.ColorUtils;
        Customer customerColorUtils = exchangeOrderDataSourceImpl.ColorUtilsCompanion.ColorUtils();
        Single<List<Custody>> singleFlutterError = exchangeService2.FlutterError((customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) ? 0L : Long.parseLong(account), str, tradeModule);
        int i3 = Messages_gKt + 13;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleFlutterError;
    }

    private static final boolean _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = ToggleMessageCompanion + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean IsEnabledMessageCompanion(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, Order order) {
        boolean zIsEnabledMessage;
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeOrderDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(order, "");
            exchangeOrderDataSourceImpl.IsEnabledMessage(order.getStatus());
            zIsEnabledMessage = exchangeOrderDataSourceImpl.IsEnabledMessage(order.getOrderTicket());
            int i3 = 65 / 0;
        } else {
            Intrinsics.checkNotNullParameter(exchangeOrderDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(order, "");
            exchangeOrderDataSourceImpl.IsEnabledMessage(order.getStatus());
            zIsEnabledMessage = exchangeOrderDataSourceImpl.IsEnabledMessage(order.getOrderTicket());
        }
        int i4 = Messages_gKt + 57;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    private static final br.com.xpinc.stock.exchange.domain.model.Order ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        br.com.xpinc.stock.exchange.domain.model.Order order = (br.com.xpinc.stock.exchange.domain.model.Order) function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 49;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return order;
    }

    private static final br.com.xpinc.stock.exchange.domain.model.Order IsEnabledMessage(Order order) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(order, "");
        br.com.xpinc.stock.exchange.domain.model.Order orderFlutterError = ExchangeModelMapperKt.FlutterError(order);
        int i4 = ToggleMessageCompanion + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return orderFlutterError;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (br.com.xpinc.stock.exchange.domain.model.FactorStress) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final br.com.xpinc.stock.exchange.domain.model.FactorStress IsEnabledMessageCompanion(FactorStress factorStress) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(factorStress, "");
            FactorStressMapperKt.ColorUtils(factorStress);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(factorStress, "");
        br.com.xpinc.stock.exchange.domain.model.FactorStress factorStressColorUtils = FactorStressMapperKt.ColorUtils(factorStress);
        int i3 = Messages_gKt + 107;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return factorStressColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static final br.com.xpinc.stock.exchange.domain.model.FactorStress CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        br.com.xpinc.stock.exchange.domain.model.FactorStress factorStress = (br.com.xpinc.stock.exchange.domain.model.FactorStress) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return factorStress;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Single<List<StockPositionAveragePriceResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!this.FlutterError.ICustomTabsCallbackStubProxy()) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }
        int i4 = Messages_gKt + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Single<List<StockPositionAveragePriceResponse>> singleFlutterError = this.IsEnabledMessage.FlutterError();
        int i6 = ToggleMessageCompanion + 49;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return singleFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.OrderStatus r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.FlutterError
            boolean r1 = r1.ICustomTabsCallbackStub()
            if (r1 != 0) goto L2c
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.FlutterError
            boolean r1 = r1.ICustomTabsCallbackStub()
            r2 = 0
            if (r1 != 0) goto L2d
            int r1 = br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.ToggleMessageCompanion
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L27
            rico.com.br.library.bull.socketsdk.data.model.OrderStatus r1 = rico.com.br.library.bull.socketsdk.data.model.OrderStatus.CONFIRMATION
            r3 = 21
            int r3 = r3 / r2
            if (r5 != r1) goto L2c
            goto L2d
        L27:
            rico.com.br.library.bull.socketsdk.data.model.OrderStatus r1 = rico.com.br.library.bull.socketsdk.data.model.OrderStatus.CONFIRMATION
            if (r5 != r1) goto L2c
            goto L2d
        L2c:
            r2 = 1
        L2d:
            int r5 = br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.Messages_gKt
            int r5 = r5 + 109
            int r1 = r5 % 128
            br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.OrderStatus):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002a, code lost:
    
        if (r5 != rico.com.br.library.bull.socketsdk.data.model.OrderTicket.REGULAR) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.OrderTicket r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.ToggleMessageCompanion
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.Messages_gKt = r2
            int r1 = r1 % r0
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.FlutterError
            boolean r1 = r1.IsEnabledMessage()
            r2 = 1
            if (r1 != 0) goto L2e
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.FlutterError
            boolean r1 = r1.IsEnabledMessage()
            r1 = r1 ^ r2
            if (r1 == r2) goto L1f
            goto L2c
        L1f:
            int r1 = br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.Messages_gKt
            int r1 = r1 + 57
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            rico.com.br.library.bull.socketsdk.data.model.OrderTicket r1 = rico.com.br.library.bull.socketsdk.data.model.OrderTicket.REGULAR
            if (r5 == r1) goto L2e
        L2c:
            r2 = 0
            goto L37
        L2e:
            int r5 = br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.ToggleMessageCompanion
            int r5 = r5 + 81
            int r1 = r5 % 128
            br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.Messages_gKt = r1
            int r5 = r5 % r0
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl.IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.OrderTicket):boolean");
    }

    private boolean FlutterError(OrderStatus p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        Integer numValueOf = null;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessageCompanion();
            throw null;
        }
        List<Integer> listIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        if (p0 != null) {
            int i3 = ToggleMessageCompanion + 19;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            int code = p0.getCode();
            if (i4 != 0) {
                Integer.valueOf(code);
                numValueOf.hashCode();
                throw null;
            }
            numValueOf = Integer.valueOf(code);
        }
        boolean z = !CollectionsKt.contains(listIsEnabledMessageCompanion, numValueOf);
        int i5 = Messages_gKt + 49;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return z;
    }

    private static final List ColorUtils(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, List list) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeOrderDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int i2 = ToggleMessageCompanion + 117;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(ExchangeModelMapperKt.FlutterError((Order) it.next()));
                int i3 = 10 / 0;
            } else {
                arrayList.add(ExchangeModelMapperKt.FlutterError((Order) it.next()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int i4 = Messages_gKt + 7;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                next = it2.next();
                int i5 = 52 / 0;
                if (exchangeOrderDataSourceImpl.IsEnabledMessage(((br.com.xpinc.stock.exchange.domain.model.Order) next).getStatus())) {
                    arrayList2.add(next);
                }
            } else {
                next = it2.next();
                if (exchangeOrderDataSourceImpl.IsEnabledMessage(((br.com.xpinc.stock.exchange.domain.model.Order) next).getStatus())) {
                    arrayList2.add(next);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (!(!it3.hasNext())) {
            Object next2 = it3.next();
            if (exchangeOrderDataSourceImpl.IsEnabledMessage(((br.com.xpinc.stock.exchange.domain.model.Order) next2).getOrderTicket())) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int i6 = Messages_gKt + 11;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        for (Object obj : arrayList3) {
            int i8 = Messages_gKt + 41;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            if (exchangeOrderDataSourceImpl.FlutterError(((br.com.xpinc.stock.exchange.domain.model.Order) obj).getStatus())) {
                arrayList4.add(obj);
            }
        }
        return arrayList4;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        br.com.xpinc.stock.exchange.domain.model.FactorStress factorStress = (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(-410483676, new Object[]{function1, obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 410483682, a.IsEnabledMessageCompanion());
        int i4 = ToggleMessageCompanion + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return factorStress;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        OrderRequest orderRequest = (OrderRequest) objArr[0];
        rico.com.br.library.bull.socketsdk.data.model.OrderRequest orderRequest2 = (rico.com.br.library.bull.socketsdk.data.model.OrderRequest) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(-2098306495, new Object[]{orderRequest, orderRequest2}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2098306495, a.IsEnabledMessageCompanion());
        int i4 = ToggleMessageCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            _BOUNDARY(function1, obj);
            throw null;
        }
        boolean z_BOUNDARY = _BOUNDARY(function1, obj);
        int i3 = ToggleMessageCompanion + 95;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(z_BOUNDARY);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return CoroutineDebuggingKt(function1, obj);
        }
        CoroutineDebuggingKt(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FactorStress factorStress = (FactorStress) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        br.com.xpinc.stock.exchange.domain.model.FactorStress factorStress2 = (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(-373976147, new Object[]{factorStress}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 373976151, a.IsEnabledMessageCompanion());
        int i3 = Messages_gKt + 19;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return factorStress2;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Single<List<Custody>> IsEnabledMessage(String p0, TradeModule p1) {
        return (Single) IsEnabledMessage(-1804003660, new Object[]{this, p0, p1}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1804003667, a.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Completable ColorUtilsCompanion() {
        return (Completable) IsEnabledMessage(-1311448444, new Object[]{this}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1311448447, a.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource
    public final Single<ConnectionResult> ColorUtils() {
        return (Single) IsEnabledMessage(-1640488676, new Object[]{this}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1640488684, a.IsEnabledMessageCompanion());
    }

    private static final br.com.xpinc.stock.exchange.domain.model.FactorStress ICustomTabsCallbackStub(Function1 function1, Object obj) {
        return (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(-410483676, new Object[]{function1, obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 410483682, a.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtilsCompanion(OrderRequest orderRequest, rico.com.br.library.bull.socketsdk.data.model.OrderRequest orderRequest2) {
        return (Unit) IsEnabledMessage(-2098306495, new Object[]{orderRequest, orderRequest2}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2098306495, a.IsEnabledMessageCompanion());
    }

    private static final br.com.xpinc.stock.exchange.domain.model.FactorStress ColorUtils(FactorStress factorStress) {
        return (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(-373976147, new Object[]{factorStress}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 373976151, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ ConnectionResult ColorUtils(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockConnectionResult);
            throw null;
        }
        ConnectionResult connectionResultIsEnabledMessage = IsEnabledMessage(stockConnectionResult);
        int i3 = ToggleMessageCompanion + 67;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 96 / 0;
        }
        return connectionResultIsEnabledMessage;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.FactorStress WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(386001059, new Object[]{function1, obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -386001049, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ StockExchangeConnectionState WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockExchangeConnectionState stockExchangeConnectionStateWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i4 = Messages_gKt + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionStateWakelockPlusApiCodec;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zArtificialStackFrames = ArtificialStackFrames(function1, obj);
        int i4 = ToggleMessageCompanion + 69;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return zArtificialStackFrames;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ StockExchangeConnectionState FlutterError(StockConnectionState stockConnectionState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(stockConnectionState);
            throw null;
        }
        StockExchangeConnectionState stockExchangeConnectionStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockConnectionState);
        int i3 = Messages_gKt + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockExchangeConnectionStateIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Limit IsEnabledMessageCompanion(rico.com.br.library.bull.socketsdk.data.model.Limit limit) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(limit);
            obj.hashCode();
            throw null;
        }
        Limit limitColorUtilsCompanion = ColorUtilsCompanion(limit);
        int i3 = ToggleMessageCompanion + 65;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return limitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.Order FlutterError(Order order) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        br.com.xpinc.stock.exchange.domain.model.Order orderIsEnabledMessage = IsEnabledMessage(order);
        int i4 = ToggleMessageCompanion + 75;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return orderIsEnabledMessage;
    }

    public static /* synthetic */ Limit Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Limit limit_CREATION = _CREATION(function1, obj);
        int i4 = ToggleMessageCompanion + 77;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return limit_CREATION;
    }

    public static /* synthetic */ List ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsServiceDefault = ICustomTabsServiceDefault(function1, obj);
        int i4 = ToggleMessageCompanion + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return listICustomTabsServiceDefault;
    }

    public static /* synthetic */ List IsEnabledMessage(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(exchangeOrderDataSourceImpl, list);
        int i4 = Messages_gKt + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtils;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.Order ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        br.com.xpinc.stock.exchange.domain.model.Order orderICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i4 = ToggleMessageCompanion + 111;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return orderICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Limit IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallback(function1, obj);
            throw null;
        }
        Limit limitICustomTabsCallback = ICustomTabsCallback(function1, obj);
        int i3 = ToggleMessageCompanion + 17;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
        return limitICustomTabsCallback;
    }

    public static /* synthetic */ ConnectionResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
            obj2.hashCode();
            throw null;
        }
        ConnectionResult connectionResultWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i3 = Messages_gKt + 105;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return connectionResultWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        throw null;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.FactorStress FlutterError(FactorStress factorStress) {
        return (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(-2104408484, new Object[]{factorStress}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2104408485, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Limit IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Limit limitFlutterError = FlutterError(list);
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return limitFlutterError;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.FactorStress ColorUtils(Function1 function1, Object obj) {
        return (br.com.xpinc.stock.exchange.domain.model.FactorStress) IsEnabledMessage(1593734571, new Object[]{function1, obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1593734569, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ StockExchangeConnectionStateResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2(function1, obj);
            throw null;
        }
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i3 = Messages_gKt + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockExchangeConnectionStateResultWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ boolean ColorUtils(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, Order order) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangeOrderDataSourceImpl, order);
        int i4 = ToggleMessageCompanion + 71;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(OrderRequest orderRequest, rico.com.br.library.bull.socketsdk.data.model.OrderRequest orderRequest2) {
        return (Unit) IsEnabledMessage(1803379374, new Object[]{orderRequest, orderRequest2}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1803379365, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ boolean IsEnabledMessage(ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl, Custody custody) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(exchangeOrderDataSourceImpl, custody);
        int i4 = Messages_gKt + 37;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ br.com.xpinc.stock.exchange.domain.model.FactorStress ColorUtilsCompanion(FactorStress factorStress) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        br.com.xpinc.stock.exchange.domain.model.FactorStress factorStressIsEnabledMessageCompanion = IsEnabledMessageCompanion(factorStress);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        int i5 = Messages_gKt + 115;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return factorStressIsEnabledMessageCompanion;
    }

    public static /* synthetic */ StockExchangeConnectionStateResult FlutterError(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockConnectionStateResult);
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return stockExchangeConnectionStateResultIsEnabledMessageCompanion;
    }
}
