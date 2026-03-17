package br.com.xpinc.stock.exchange.data.service;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Exchange;
import br.com.xpinc.stock.exchange.domain.model.OrderRequestKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.QuoteKt;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.BullSdk;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionState;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionStateResult;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;
import rico.com.br.library.bull.socketsdk.domain.BullSdkConnection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J9\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00180\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0014\u0010\u001dJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0003\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0014\u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010#\u001a\u00020\u00132\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b#\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010\u0015J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010\u0015J+\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00180\u001b2\u0006\u0010\u0003\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020(H\u0016¢\u0006\u0004\b\u0011\u0010*J1\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00180\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020+H\u0016¢\u0006\u0004\b\u0011\u0010,J1\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00180\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020+H\u0002¢\u0006\u0004\b\u0014\u0010,J\u0017\u0010\u0017\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020-H\u0016¢\u0006\u0004\b\u0017\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0016¢\u0006\u0004\b1\u00102J5\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00180\u000f2\u0006\u0010\u0003\u001a\u0002032\u0006\u0010\u0005\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b\u0011\u00105J;\u0010\u0016\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0018060\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u0016\u00108J-\u00109\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u0018060/H\u0016¢\u0006\u0004\b9\u00102J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001c0/H\u0016¢\u0006\u0004\b:\u00102J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0/H\u0002¢\u0006\u0004\b<\u00102J\u0017\u0010\u0014\u001a\u0002002\u0006\u0010\u0003\u001a\u00020=H\u0002¢\u0006\u0004\b\u0014\u0010>J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020?H\u0016¢\u0006\u0004\b#\u0010@J\u0017\u0010\u0014\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020AH\u0016¢\u0006\u0004\b\u0014\u0010BJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020C0\u000fH\u0016¢\u0006\u0004\b\u0014\u0010DJ\u0019\u0010#\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b#\u0010EJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020?0\u001fH\u0002¢\u0006\u0004\b\u0014\u0010FR\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010GR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010HR\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010IR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010KR\u0014\u00109\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010KR\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010L"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/service/ExchangeServiceImpl;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "Lrico/com/br/library/bull/socketsdk/BullSdk;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "p2", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "p3", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "p4", "p5", "<init>", "(Lrico/com/br/library/bull/socketsdk/BullSdk;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "ColorUtils", "", "", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/util/List;Ljava/util/List;)Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;)Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "(Ljava/util/List;)Lio/reactivex/Completable;", "ToggleMessage", "WakelockPlusApi", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "(Ljava/lang/String;I)Lio/reactivex/Maybe;", "", "(Ljava/util/List;Z)Lio/reactivex/Maybe;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)Z", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "WakelockPlusApiCompanion", "()Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "(JLjava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Messages_gKt", "ToggleMessageCompanion", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "WakelockPlusApiCompanioncodec2", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "(Lrico/com/br/library/bull/socketsdk/data/model/Custody;)Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "(Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;)Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "(Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;)Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "(Lio/reactivex/Observable;)Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/BullSdk;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeServiceImpl implements ExchangeService {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangeBookSignalRDataSource FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final BullSdk IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WebSocketEnvironment ColorUtils;
    private final ExchangeQuoteSignalRDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public List<String> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final WebSocketEnvironment Messages_gKt;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i5);
        int i11 = i9 | i10 | (~(i | i6));
        int i12 = i8 | i;
        int i13 = (~((~i6) | i)) | i10;
        int i14 = i + i5 + i2 + (111814883 * i3) + (1975835455 * i4);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i) - 1583611904) + (47848387 * i5) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i2) + ((-648806400) * i3) + (1432616960 * i4) + (442957824 * i15);
        int i17 = ((i * 961080817) - 60187382) + (i5 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i2 * 961079685) + (i3 * 1618335983) + (i4 * 193609403) + (i15 * 1988296704);
        switch (i16 + (i17 * i17 * 176226304)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public ExchangeServiceImpl(BullSdk bullSdk, RemoteConfigRepository remoteConfigRepository, ExchangeQuoteSignalRDataSource exchangeQuoteSignalRDataSource, ExchangeBookSignalRDataSource exchangeBookSignalRDataSource, WebSocketEnvironment webSocketEnvironment, WebSocketEnvironment webSocketEnvironment2) {
        Intrinsics.checkNotNullParameter(bullSdk, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeBookSignalRDataSource, "");
        Intrinsics.checkNotNullParameter(webSocketEnvironment, "");
        Intrinsics.checkNotNullParameter(webSocketEnvironment2, "");
        this.IsEnabledMessageCompanion = bullSdk;
        this.ColorUtilsCompanion = remoteConfigRepository;
        this.IsEnabledMessage = exchangeQuoteSignalRDataSource;
        this.FlutterError = exchangeBookSignalRDataSource;
        this.ColorUtils = webSocketEnvironment;
        this.Messages_gKt = webSocketEnvironment2;
        this.WakelockPlusApi = CollectionsKt.emptyList();
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Single<StockConnectionResult> FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.ColorUtils();
        }
        this.IsEnabledMessage.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        ExchangeServiceImpl exchangeServiceImpl = (ExchangeServiceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            exchangeServiceImpl.IsEnabledMessage.IsEnabledMessage();
            throw null;
        }
        Completable completableIsEnabledMessage = exchangeServiceImpl.IsEnabledMessage.IsEnabledMessage();
        int i3 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return completableIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Single<StockConnectionResult> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<StockConnectionResult> singleColorUtilsCompanion = ColorUtilsCompanion(((BullSdkConnection) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getValue()).IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Completable ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableIsEnabledMessage = ((BullSdkConnection) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getValue()).IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return completableIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Maybe<List<Quote>> ColorUtilsCompanion(List<String> p0, List<SecurityListResponse> p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApi = p0;
            this.IsEnabledMessage.IsEnabledMessage(p1);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApi = p0;
        Maybe<List<Quote>> maybeIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p1);
        int i3 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return maybeIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockConnectionStateResult stockConnectionStateResult = (StockConnectionStateResult) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
            return stockConnectionStateResult.getState();
        }
        Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
        int i3 = 4 / 0;
        return stockConnectionStateResult.getState();
    }

    private static final StockConnectionState WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockConnectionState) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Observable<StockConnectionState> ColorUtilsCompanion(StockTypeChannel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Observable<StockConnectionStateResult> observableFlutterError = this.IsEnabledMessage.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                IsEnabledMessageCompanion = i3 % 128;
                StockConnectionStateResult stockConnectionStateResult = (StockConnectionStateResult) obj;
                if (i3 % 2 != 0) {
                    ExchangeServiceImpl.ColorUtilsCompanion(stockConnectionStateResult);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockConnectionState stockConnectionStateColorUtilsCompanion = ExchangeServiceImpl.ColorUtilsCompanion(stockConnectionStateResult);
                int i4 = IsEnabledMessageCompanion + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return stockConnectionStateColorUtilsCompanion;
            }
        };
        Observable map = observableFlutterError.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (StockConnectionState) ExchangeServiceImpl.IsEnabledMessage(-1997797137, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1997797140, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Observable<StockConnectionStateResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observable<StockConnectionStateResult> observableColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.FlutterError(TypeChannel.values()));
        int i4 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return observableColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Completable IsEnabledMessage(List<String> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = this.IsEnabledMessage.ColorUtils(p0);
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ExchangeServiceImpl exchangeServiceImpl = (ExchangeServiceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = exchangeServiceImpl.FlutterError.ColorUtils(exchangeServiceImpl.WakelockPlusApi);
        int i4 = Messages_gKt + 25;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ExchangeServiceImpl exchangeServiceImpl = (ExchangeServiceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = exchangeServiceImpl.IsEnabledMessage.ColorUtils(exchangeServiceImpl.WakelockPlusApi);
        int i4 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtils;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Maybe<List<SymbolSearch>> FlutterError(String p0, int p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<SymbolSearch>> maybeFlutterError = ((BullSdkConnection) this.IsEnabledMessageCompanion.ColorUtils.getValue()).FlutterError(p0, p1);
        int i4 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return maybeFlutterError;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Maybe<List<Quote>> FlutterError(List<String> p0, boolean p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApi = p0;
        Maybe<List<Quote>> maybeColorUtilsCompanion = ColorUtilsCompanion(p0, p1);
        int i4 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return maybeColorUtilsCompanion;
        }
        throw null;
    }

    private final Maybe<List<Quote>> ColorUtilsCompanion(List<String> p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.FlutterError(p0, p1);
        }
        this.IsEnabledMessage.FlutterError(p0, p1);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Object next;
        boolean connected = false;
        ExchangeServiceImpl exchangeServiceImpl = (ExchangeServiceImpl) objArr[0];
        TypeChannel typeChannel = (TypeChannel) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(typeChannel, "");
        if (exchangeServiceImpl.ColorUtilsCompanion.IsEnabledMessage("stocks_connection_signalr")) {
            int i2 = Messages_gKt + 119;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            connected = exchangeServiceImpl.IsEnabledMessage.ColorUtilsCompanion();
        } else {
            Iterator it = exchangeServiceImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(TypeChannel.values()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (typeChannel == ((ConnectionResult) next).getTypeChannel()) {
                    break;
                }
            }
            ConnectionResult connectionResult = (ConnectionResult) next;
            if (connectionResult != null) {
                int i4 = WakelockPlusApiCompanion + 51;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                connected = connectionResult.getConnected();
            }
        }
        return Boolean.valueOf(connected);
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Custody custody = (Custody) function1.invoke(obj);
        int i4 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return custody;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Flowable<Custody> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Flowable<rico.com.br.library.bull.socketsdk.data.model.Custody> flowableToggleMessage = ((BullSdkConnection) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getValue()).ToggleMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Custody custodyColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    custodyColorUtils = ExchangeServiceImpl.ColorUtils(this.FlutterError, (rico.com.br.library.bull.socketsdk.data.model.Custody) obj);
                    int i4 = 21 / 0;
                } else {
                    custodyColorUtils = ExchangeServiceImpl.ColorUtils(this.FlutterError, (rico.com.br.library.bull.socketsdk.data.model.Custody) obj);
                }
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return custodyColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable map = flowableToggleMessage.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return ExchangeServiceImpl.IsEnabledMessageCompanion(function12, obj);
                }
                ExchangeServiceImpl.IsEnabledMessageCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Custody FlutterError(ExchangeServiceImpl exchangeServiceImpl, rico.com.br.library.bull.socketsdk.data.model.Custody custody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeServiceImpl, "");
            Intrinsics.checkNotNullParameter(custody, "");
            return ColorUtilsCompanion(custody);
        }
        Intrinsics.checkNotNullParameter(exchangeServiceImpl, "");
        Intrinsics.checkNotNullParameter(custody, "");
        ColorUtilsCompanion(custody);
        throw null;
    }

    private static final List WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Single<List<Custody>> FlutterError(long p0, String p1, TradeModule p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        rico.com.br.library.bull.socketsdk.data.model.TradeModule tradeModuleIsEnabledMessage = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        BullSdkConnection bullSdkConnection = (BullSdkConnection) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getValue();
        if (p2 != null) {
            tradeModuleIsEnabledMessage = OrderRequestKt.IsEnabledMessage(p2);
            int i3 = Messages_gKt + 45;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Single<List<rico.com.br.library.bull.socketsdk.data.model.Custody>> singleIsEnabledMessageCompanion = bullSdkConnection.IsEnabledMessageCompanion(p0, p1, tradeModuleIsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                List listIsEnabledMessageCompanion = ExchangeServiceImpl.IsEnabledMessageCompanion(this.FlutterError, (List) obj);
                int i8 = ColorUtilsCompanion + 71;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return listIsEnabledMessageCompanion;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 57;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                List listIsEnabledMessage = ExchangeServiceImpl.IsEnabledMessage(function1, obj);
                int i8 = FlutterError + 63;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return listIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> IsEnabledMessageCompanion(List<String> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.FlutterError.ColorUtilsCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.ColorUtilsCompanion(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> flowableIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        int i4 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flowableIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Quote quote = (Quote) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return quote;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Flowable<Quote> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtilsCompanion.IsEnabledMessage("stocks_connection_signalr")) {
            int i4 = WakelockPlusApiCompanion + 99;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
        Flowable<rico.com.br.library.bull.socketsdk.data.model.Quote> flowableWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i7 % 128;
                rico.com.br.library.bull.socketsdk.data.model.Quote quote = (rico.com.br.library.bull.socketsdk.data.model.Quote) obj;
                if (i7 % 2 != 0) {
                    ExchangeServiceImpl.FlutterError(quote);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Quote quoteFlutterError = ExchangeServiceImpl.FlutterError(quote);
                int i8 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 6 / 0;
                }
                return quoteFlutterError;
            }
        };
        Flowable map = flowableWakelockPlusApiCompanioncodec2.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 51;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Quote quoteFlutterError = ExchangeServiceImpl.FlutterError(function1, obj);
                if (i8 != 0) {
                    int i9 = 81 / 0;
                }
                return quoteFlutterError;
            }
        });
        Intrinsics.checkNotNull(map);
        return map;
    }

    private static final Quote IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quote, "");
            QuoteKt.IsEnabledMessage(quote);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(quote, "");
        Quote quoteIsEnabledMessage = QuoteKt.IsEnabledMessage(quote);
        int i3 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
        return quoteIsEnabledMessage;
    }

    private final Flowable<rico.com.br.library.bull.socketsdk.data.model.Quote> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Flowable<rico.com.br.library.bull.socketsdk.data.model.Quote> flowableWakelockPlusApi = ((BullSdkConnection) this.IsEnabledMessageCompanion.ColorUtils.getValue()).WakelockPlusApi();
        int i4 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return flowableWakelockPlusApi;
    }

    private static Custody ColorUtilsCompanion(rico.com.br.library.bull.socketsdk.data.model.Custody p0) {
        Exchange exchangeColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            p0.getClientCode();
            p0.getStock();
            p0.getExchange();
            obj.hashCode();
            throw null;
        }
        long clientCode = p0.getClientCode();
        String stock = p0.getStock();
        rico.com.br.library.bull.socketsdk.data.model.Exchange exchange = p0.getExchange();
        if (exchange != null) {
            int i3 = Messages_gKt + 51;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                QuoteKt.ColorUtilsCompanion(exchange);
                obj.hashCode();
                throw null;
            }
            exchangeColorUtilsCompanion = QuoteKt.ColorUtilsCompanion(exchange);
        } else {
            exchangeColorUtilsCompanion = null;
        }
        Custody custody = new Custody(clientCode, stock, exchangeColorUtilsCompanion, OrderRequestKt.ColorUtils(p0.getModule()), p0.getQuantity(), p0.getGainLoss(), p0.getGainLossReported(), p0.getGainLossProjected(), p0.getAverage(), p0.getOpeningQuantity(), p0.getAvailableQuantity(), p0.getBtcQuantity(), p0.getTotalQuantity(), p0.getProjectedQuantity());
        int i4 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return custody;
        }
        obj.hashCode();
        throw null;
    }

    private StockConnectionStateResult IsEnabledMessage(ConnectionStateResult p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockConnectionStateResult stockConnectionStateResult = new StockConnectionStateResult((StockTypeChannel) IsEnabledMessage(-835636320, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{p0.getTypeChannel()}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 835636325, CrashlyticsController.AnonymousClass5.IsEnabledMessage()), ColorUtilsCompanion(p0.getState()));
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockConnectionStateResult;
    }

    private StockConnectionState ColorUtilsCompanion(ConnectionState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof ConnectionState.CONNECTED) {
            return new StockConnectionState.CONNECTED(this.ColorUtilsCompanion.IsEnabledMessage("stocks_connection_signalr") ? "SignalR" : ((ConnectionState.CONNECTED) p0).getServerName());
        }
        if (!(!(p0 instanceof ConnectionState.CONNECTING))) {
            int i4 = WakelockPlusApiCompanion + 91;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            StockConnectionState.CONNECTING connecting = StockConnectionState.CONNECTING.INSTANCE;
            int i6 = WakelockPlusApiCompanion + 109;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            return connecting;
        }
        if (!(p0 instanceof ConnectionState.DISCONNECTED)) {
            throw new NoWhenBranchMatchedException();
        }
        int i8 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i8 % 128;
        if (i8 % 2 == 0) {
            return StockConnectionState.DISCONNECTED.INSTANCE;
        }
        StockConnectionState.DISCONNECTED disconnected = StockConnectionState.DISCONNECTED.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Single<StockConnectionResult> ColorUtilsCompanion(Single<ConnectionResult> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ExchangeServiceImpl exchangeServiceImpl = this.ColorUtils;
                ConnectionResult connectionResult = (ConnectionResult) obj;
                if (i4 == 0) {
                    return ExchangeServiceImpl.ColorUtilsCompanion(exchangeServiceImpl, connectionResult);
                }
                ExchangeServiceImpl.ColorUtilsCompanion(exchangeServiceImpl, connectionResult);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = p0.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return ExchangeServiceImpl.ToggleMessage(function12, obj);
                }
                ExchangeServiceImpl.ToggleMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockConnectionResult WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockConnectionResult stockConnectionResult = (StockConnectionResult) function1.invoke(obj);
        int i4 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockConnectionResult;
    }

    private static final StockConnectionResult ColorUtils(ExchangeServiceImpl exchangeServiceImpl, ConnectionResult connectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeServiceImpl, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        StockConnectionResult stockConnectionResult = new StockConnectionResult((StockTypeChannel) IsEnabledMessage(-835636320, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{connectionResult.getTypeChannel()}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 835636325, CrashlyticsController.AnonymousClass5.IsEnabledMessage()), connectionResult.getConnected(), connectionResult.getServerName());
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return stockConnectionResult;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Integer numValueOf;
        TypeChannel typeChannel = (TypeChannel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 101;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (typeChannel != null) {
            int i5 = i2 + 39;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            numValueOf = Integer.valueOf(typeChannel.getCode());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != 0) {
            return StockTypeChannel.ORDER;
        }
        int i7 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return StockTypeChannel.QUOTE;
        }
        StockTypeChannel stockTypeChannel = StockTypeChannel.QUOTE;
        obj.hashCode();
        throw null;
    }

    private final Observable<StockConnectionStateResult> ColorUtilsCompanion(Observable<ConnectionStateResult> p0) {
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ExchangeServiceImpl.ColorUtils(this.ColorUtils, (ConnectionStateResult) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockConnectionStateResult stockConnectionStateResultColorUtils = ExchangeServiceImpl.ColorUtils(this.ColorUtils, (ConnectionStateResult) obj);
                int i4 = FlutterError + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return stockConnectionStateResultColorUtils;
            }
        };
        Observable map = p0.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                StockConnectionStateResult stockConnectionStateResultColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    stockConnectionStateResultColorUtils = ExchangeServiceImpl.ColorUtils(function1, obj);
                    int i4 = 79 / 0;
                } else {
                    stockConnectionStateResultColorUtils = ExchangeServiceImpl.ColorUtils(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return stockConnectionStateResultColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final StockConnectionStateResult IsEnabledMessage(ExchangeServiceImpl exchangeServiceImpl, ConnectionStateResult connectionStateResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeServiceImpl, "");
        Intrinsics.checkNotNullParameter(connectionStateResult, "");
        StockConnectionStateResult stockConnectionStateResultIsEnabledMessage = exchangeServiceImpl.IsEnabledMessage(connectionStateResult);
        int i4 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockConnectionStateResultIsEnabledMessage;
        }
        throw null;
    }

    private static final StockConnectionStateResult Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockConnectionStateResult stockConnectionStateResult = (StockConnectionStateResult) function1.invoke(obj);
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockConnectionStateResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ExchangeServiceImpl exchangeServiceImpl = (ExchangeServiceImpl) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeServiceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = Messages_gKt + 19;
        while (true) {
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            arrayList.add(ColorUtilsCompanion((rico.com.br.library.bull.socketsdk.data.model.Custody) it.next()));
            i2 = Messages_gKt + 9;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(function1, obj);
        }
        WakelockPlusApi(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Completable WakelockPlusApi() {
        return (Completable) IsEnabledMessage(133029116, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -133029116, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Completable ToggleMessage() {
        return (Completable) IsEnabledMessage(-1912890346, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1912890348, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static StockTypeChannel IsEnabledMessage(TypeChannel p0) {
        return (StockTypeChannel) IsEnabledMessage(-835636320, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{p0}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 835636325, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final boolean ColorUtils(TypeChannel p0) {
        return ((Boolean) IsEnabledMessage(-726567719, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this, p0}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 726567727, CrashlyticsController.AnonymousClass5.IsEnabledMessage())).booleanValue();
    }

    @Override // br.com.xpinc.stock.exchange.data.service.ExchangeService
    public final Completable ColorUtilsCompanion() {
        return (Completable) IsEnabledMessage(-2050747141, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{this}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 2050747148, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final List ColorUtils(ExchangeServiceImpl exchangeServiceImpl, List list) {
        return (List) IsEnabledMessage(-1573497524, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{exchangeServiceImpl, list}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1573497528, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final Quote WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        return (Quote) IsEnabledMessage(1497666598, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1497666597, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final Custody ToggleMessageCompanion(Function1 function1, Object obj) {
        return (Custody) IsEnabledMessage(962180746, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -962180737, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final StockConnectionState FlutterError(StockConnectionStateResult stockConnectionStateResult) {
        return (StockConnectionState) IsEnabledMessage(-212802567, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{stockConnectionStateResult}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 212802573, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ StockConnectionResult ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionResult stockConnectionResultWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockConnectionResultWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Quote FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Quote quote = (Quote) IsEnabledMessage(1497666598, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1497666597, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return quote;
    }

    public static /* synthetic */ Custody IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Custody custody = (Custody) IsEnabledMessage(962180746, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -962180737, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return custody;
    }

    public static /* synthetic */ StockConnectionStateResult ColorUtils(ExchangeServiceImpl exchangeServiceImpl, ConnectionStateResult connectionStateResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionStateResult stockConnectionStateResultIsEnabledMessage = IsEnabledMessage(exchangeServiceImpl, connectionStateResult);
        int i4 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockConnectionStateResultIsEnabledMessage;
    }

    public static /* synthetic */ StockConnectionResult ColorUtilsCompanion(ExchangeServiceImpl exchangeServiceImpl, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionResult stockConnectionResultColorUtils = ColorUtils(exchangeServiceImpl, connectionResult);
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockConnectionResultColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Custody ColorUtils(ExchangeServiceImpl exchangeServiceImpl, rico.com.br.library.bull.socketsdk.data.model.Custody custody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Custody custodyFlutterError = FlutterError(exchangeServiceImpl, custody);
        int i4 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return custodyFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ StockConnectionState ColorUtilsCompanion(Function1 function1, Object obj) {
        return (StockConnectionState) IsEnabledMessage(-1997797137, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1997797140, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(ExchangeServiceImpl exchangeServiceImpl, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List list2 = (List) IsEnabledMessage(-1573497524, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{exchangeServiceImpl, list}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1573497528, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return list2;
    }

    public static /* synthetic */ StockConnectionStateResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionStateResult stockConnectionStateResultMessages_gKt = Messages_gKt(function1, obj);
        int i4 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockConnectionStateResultMessages_gKt;
    }

    public static /* synthetic */ Quote FlutterError(rico.com.br.library.bull.socketsdk.data.model.Quote quote) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteIsEnabledMessage = IsEnabledMessage(quote);
        int i4 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return quoteIsEnabledMessage;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec(function1, obj);
            throw null;
        }
        List listWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i3 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return listWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ StockConnectionState ColorUtilsCompanion(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionState stockConnectionState = (StockConnectionState) IsEnabledMessage(-212802567, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{stockConnectionStateResult}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 212802573, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return stockConnectionState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
