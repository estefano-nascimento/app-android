package rico.com.br.library.bull.socketsdk.connection.socket;

import com.google.firebase.iid.FirebaseInstanceId;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.mapper.AuthMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.CancelOrderMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ChangeOrderMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.FactorStressMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.GenioEntityMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.HandshakeMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ListCustodyMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ListLimitMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ListOrderEntityMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.NewOrderMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.OfferBookEntityMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.PushConfirmationMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.QuoteMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ResetEverythingOrderMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.ReversePositionOrderMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.SearchStockMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.StockDetailMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.TradesMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.UnsubscribeMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.WatchDogMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionState;
import rico.com.br.library.bull.socketsdk.data.model.Custody;
import rico.com.br.library.bull.socketsdk.data.model.EventResult;
import rico.com.br.library.bull.socketsdk.data.model.FactorStress;
import rico.com.br.library.bull.socketsdk.data.model.GenioSimulateResponse;
import rico.com.br.library.bull.socketsdk.data.model.HandshakeResponse;
import rico.com.br.library.bull.socketsdk.data.model.Limit;
import rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity;
import rico.com.br.library.bull.socketsdk.data.model.Order;
import rico.com.br.library.bull.socketsdk.data.model.Quote;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.data.model.StockDetail;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.data.model.Trade;
import rico.com.br.library.bull.socketsdk.data.model.TradeModule;
import rico.com.br.library.bull.socketsdk.extentions.AtomicReferenceExtentionKt;
import rico.com.br.library.bull.socketsdk.extentions.BookingEntityExtensionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R0\u0010\u001f\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/SocketConnection;", "", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p0", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "p1", "<init>", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;)V", "Lio/reactivex/Single;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "ColorUtils", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/ConcurrentSkipListSet;", "Ljava/util/concurrent/atomic/AtomicReference;", "WakelockPlusApi", "IsEnabledMessageCompanion", "Lkotlin/Pair;", "", "Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "Lkotlin/Pair;", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AtomicReference<ConcurrentSkipListSet<String>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final BaseSocket IsEnabledMessage;
    public final SocketConfig FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AtomicReference<ConcurrentSkipListSet<String>> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private AtomicReference<ConcurrentSkipListSet<String>> IsEnabledMessageCompanion;

    public SocketConnection(SocketConfig socketConfig, BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(socketConfig, "");
        Intrinsics.checkNotNullParameter(baseSocket, "");
        this.FlutterError = socketConfig;
        this.IsEnabledMessage = baseSocket;
        this.ColorUtilsCompanion = new AtomicReference<>(new ConcurrentSkipListSet());
        this.IsEnabledMessageCompanion = new AtomicReference<>(new ConcurrentSkipListSet());
        this.ColorUtils = new AtomicReference<>(new ConcurrentSkipListSet());
        SocketRequestResponseMapper<Boolean> socketRequestResponseMapperResponse = AuthMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse.getMessageType(), socketRequestResponseMapperResponse);
        SocketRequestResponseMapper<Boolean> socketRequestResponseMapperResponse2 = WatchDogMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse2, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse2.getMessageType(), socketRequestResponseMapperResponse2);
        SocketRequestResponseMapper<HandshakeResponse> socketRequestResponseMapperResponse3 = HandshakeMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse3, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse3.getMessageType(), socketRequestResponseMapperResponse3);
        SocketRequestResponseMapper<List<Quote>> socketRequestResponseMapperResponse4 = QuoteMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse4, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse4.getMessageType(), socketRequestResponseMapperResponse4);
        SocketRequestResponseMapper<List<StockDetail>> socketRequestResponseMapperResponse5 = StockDetailMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse5, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse5.getMessageType(), socketRequestResponseMapperResponse5);
        SocketRequestResponseMapper<List<SymbolSearch>> socketRequestResponseMapperResponse6 = SearchStockMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse6, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse6.getMessageType(), socketRequestResponseMapperResponse6);
        SocketRequestResponseMapper<List<Trade>> socketRequestResponseMapperResponse7 = TradesMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse7, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse7.getMessageType(), socketRequestResponseMapperResponse7);
        SocketRequestResponseMapper<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> socketRequestResponseMapperResponse8 = OfferBookEntityMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse8, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse8.getMessageType(), socketRequestResponseMapperResponse8);
        SocketRequestResponseMapper<List<Custody>> socketRequestResponseMapperResponse9 = ListCustodyMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse9, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse9.getMessageType(), socketRequestResponseMapperResponse9);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse10 = UnsubscribeMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse10, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse10.getMessageType(), socketRequestResponseMapperResponse10);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse11 = NewOrderMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse11, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse11.getMessageType(), socketRequestResponseMapperResponse11);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse12 = CancelOrderMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse12, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse12.getMessageType(), socketRequestResponseMapperResponse12);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse13 = ChangeOrderMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse13, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse13.getMessageType(), socketRequestResponseMapperResponse13);
        SocketRequestResponseMapper<List<Order>> socketRequestResponseMapperResponse14 = ListOrderEntityMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse14, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse14.getMessageType(), socketRequestResponseMapperResponse14);
        SocketRequestResponseMapper<List<Limit>> socketRequestResponseMapperResponse15 = ListLimitMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse15, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse15.getMessageType(), socketRequestResponseMapperResponse15);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse16 = ResetEverythingOrderMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse16, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse16.getMessageType(), socketRequestResponseMapperResponse16);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse17 = ReversePositionOrderMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse17, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse17.getMessageType(), socketRequestResponseMapperResponse17);
        SocketRequestResponseMapper<FactorStress> socketRequestResponseMapperResponse18 = FactorStressMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse18, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse18.getMessageType(), socketRequestResponseMapperResponse18);
        SocketRequestResponseMapper<Unit> socketRequestResponseMapperResponse19 = PushConfirmationMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse19, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse19.getMessageType(), socketRequestResponseMapperResponse19);
        SocketRequestResponseMapper<GenioSimulateResponse> socketRequestResponseMapperResponse20 = GenioEntityMapper.INSTANCE.response();
        Intrinsics.checkNotNullParameter(socketRequestResponseMapperResponse20, "");
        baseSocket.ToggleMessageCompanion.put(socketRequestResponseMapperResponse20.getMessageType(), socketRequestResponseMapperResponse20);
        SocketPublicationMapper<Quote> socketPublicationMapperPublication = QuoteMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication.getMessageType(), socketPublicationMapperPublication);
        SocketPublicationMapper<Trade> socketPublicationMapperPublication2 = TradesMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication2, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication2.getMessageType(), socketPublicationMapperPublication2);
        SocketPublicationMapper<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> socketPublicationMapperPublication3 = OfferBookEntityMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication3, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication3.getMessageType(), socketPublicationMapperPublication3);
        SocketPublicationMapper<Order> socketPublicationMapperPublication4 = ListOrderEntityMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication4, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication4.getMessageType(), socketPublicationMapperPublication4);
        SocketPublicationMapper<Limit> socketPublicationMapperPublication5 = ListLimitMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication5, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication5.getMessageType(), socketPublicationMapperPublication5);
        SocketPublicationMapper<FactorStress> socketPublicationMapperPublication6 = FactorStressMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication6, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication6.getMessageType(), socketPublicationMapperPublication6);
        SocketPublicationMapper<Custody> socketPublicationMapperPublication7 = ListCustodyMapper.INSTANCE.publication();
        Intrinsics.checkNotNullParameter(socketPublicationMapperPublication7, "");
        baseSocket.ToggleMessageCompanion.put(socketPublicationMapperPublication7.getMessageType(), socketPublicationMapperPublication7);
        BaseSocket.SocketEvent socketEvent = BaseSocket.SocketEvent.IsEnabledMessage;
        Function1<EventResult, Unit> function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocketConnection.FlutterError(this.FlutterError, (EventResult) obj);
            }
        };
        Intrinsics.checkNotNullParameter(socketEvent, "");
        Intrinsics.checkNotNullParameter(function1, "");
        baseSocket.Messages_gKt.put(socketEvent, function1);
    }

    public final Single<ConnectionResult> FlutterError() {
        String strIsEnabledMessage;
        BaseSocket baseSocket = this.IsEnabledMessage;
        StringValueProvider stringValueProvider = this.FlutterError.ToggleMessageCompanion;
        if (stringValueProvider == null || (strIsEnabledMessage = stringValueProvider.IsEnabledMessage()) == null) {
            strIsEnabledMessage = "";
        }
        Single<ConnectionResult> singleColorUtils = baseSocket.ColorUtils(strIsEnabledMessage, ColorUtils());
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocketConnection.IsEnabledMessageCompanion(this.FlutterError, (ConnectionResult) obj);
            }
        };
        Single<ConnectionResult> singleDoOnSuccess = singleColorUtils.doOnSuccess(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda18
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SocketConnection.ToggleMessageCompanion(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "");
        return singleDoOnSuccess;
    }

    public final Observable<ConnectionState> ColorUtilsCompanion() {
        PublishSubject<EventResult> publishSubject = this.IsEnabledMessage.WakelockPlusApi;
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SocketConnection.ColorUtilsCompanion((EventResult) obj));
            }
        };
        Observable<EventResult> observableFilter = publishSubject.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return SocketConnection.ToggleMessage(function1, obj);
            }
        });
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocketConnection.IsEnabledMessage((EventResult) obj);
            }
        };
        Observable map = observableFilter.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda15
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return SocketConnection.FlutterError(function12, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ Unit FlutterError(SocketConnection socketConnection, EventResult eventResult) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        Intrinsics.checkNotNullParameter(eventResult, "");
        if (eventResult.getState() == BaseSocket.SocketState.WakelockPlusApiCompanion) {
            socketConnection.FlutterError().onErrorReturnItem(new ConnectionResult(null, false, null, 5, null)).subscribeOn(Schedulers.ColorUtilsCompanion()).subscribe();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ ConnectionState FlutterError(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (ConnectionState) function1.invoke(obj);
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "");
        return Intrinsics.areEqual(connectionState, ConnectionState.DISCONNECTED.INSTANCE);
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (List) function1.invoke(obj);
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        return eventResult.getState() == BaseSocket.SocketState.IsEnabledMessage || eventResult.getState() == BaseSocket.SocketState.ColorUtilsCompanion || eventResult.getState() == BaseSocket.SocketState.ColorUtils || eventResult.getState() == BaseSocket.SocketState.FlutterError;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(TradeModule tradeModule, List list) {
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Custody custody = (Custody) obj;
            if (tradeModule == null || custody.getModule() == tradeModule) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Unit IsEnabledMessage(final List list, AtomicReference atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "");
        if (list != null) {
            Object obj = atomicReference.get();
            Intrinsics.checkNotNullExpressionValue(obj, "");
            CollectionsKt.removeAll((Iterable) obj, new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(list.contains((String) obj2));
                }
            });
        } else {
            ((ConcurrentSkipListSet) atomicReference.get()).clear();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(final SocketConnection socketConnection, ConnectionResult connectionResult) {
        final Maybe maybeEmpty;
        Maybe maybeFlatMap;
        final Maybe maybeEmpty2;
        Maybe maybeFlatMap2;
        final Maybe maybeEmpty3;
        Maybe map;
        Intrinsics.checkNotNullParameter(socketConnection, "");
        if (connectionResult.getConnected()) {
            MaybeSource[] maybeSourceArr = new MaybeSource[3];
            ConcurrentSkipListSet<String> concurrentSkipListSet = socketConnection.ColorUtilsCompanion.get();
            Intrinsics.checkNotNullExpressionValue(concurrentSkipListSet, "");
            List list = CollectionsKt.toList(concurrentSkipListSet);
            Intrinsics.checkNotNullParameter(list, "");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                SocketLogKt.IsEnabledMessage("Stock list is empty", 4, 0, 4);
                maybeFlatMap = Maybe.empty();
                Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
            } else {
                SocketRequest socketRequest = new SocketRequest(MessageType.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, QuoteMapper.INSTANCE.request(arrayList2, socketConnection.FlutterError.IsEnabledMessage.isTCP$socketsdk_release()));
                AtomicReferenceExtentionKt.ColorUtilsCompanion(socketConnection.ColorUtilsCompanion, arrayList2);
                BaseSocket baseSocket = socketConnection.IsEnabledMessage;
                int iNextInt = Random.INSTANCE.nextInt(10, 32000);
                Maybe maybeCreate = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest, baseSocket, iNextInt, true));
                Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
                if (socketRequest.getResponseType() != null) {
                    MessageType responseType = socketRequest.getResponseType();
                    maybeEmpty = baseSocket.IsEnabledMessageCompanion(responseType).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends List<? extends Quote>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStocks$$inlined$sendMessage$default$1
                        final /* synthetic */ boolean FlutterError = true;

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ MaybeSource<? extends List<? extends Quote>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                            Maybe map2;
                            final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                            Intrinsics.checkNotNullParameter(requestResponse2, "");
                            if (!requestResponse2.getIsSuccess() && this.FlutterError) {
                                map2 = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                            } else {
                                map2 = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStocks$$inlined$sendMessage$default$1.1
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return requestResponse2.getData();
                                    }
                                }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStocks$$inlined$sendMessage$default$1.2
                                    @Override // io.reactivex.functions.Function
                                    public final T apply(Object obj2) {
                                        Intrinsics.checkNotNullParameter(obj2, "");
                                        return (T) ((List) obj2);
                                    }
                                });
                            }
                            return map2;
                        }
                    }));
                    Intrinsics.checkNotNullExpressionValue(maybeEmpty, "");
                } else {
                    maybeEmpty = Maybe.empty();
                }
                maybeFlatMap = maybeCreate.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends List<? extends Quote>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeStocks$$inlined$sendMessage$default$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ MaybeSource<? extends List<? extends Quote>> invoke(Unit unit) {
                        Intrinsics.checkNotNullParameter(unit, "");
                        return maybeEmpty;
                    }
                }));
                Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
            }
            maybeSourceArr[0] = maybeFlatMap.defaultIfEmpty(CollectionsKt.emptyList());
            ConcurrentSkipListSet<String> concurrentSkipListSet2 = socketConnection.IsEnabledMessageCompanion.get();
            Intrinsics.checkNotNullExpressionValue(concurrentSkipListSet2, "");
            List list2 = CollectionsKt.toList(concurrentSkipListSet2);
            Intrinsics.checkNotNullParameter(list2, "");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (((String) obj2).length() > 0) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (arrayList4.isEmpty()) {
                SocketLogKt.IsEnabledMessage("Stock list is empty", 4, 0, 4);
                maybeFlatMap2 = Maybe.empty();
                Intrinsics.checkNotNullExpressionValue(maybeFlatMap2, "");
            } else {
                SocketRequest socketRequest2 = new SocketRequest(MessageType.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, TradesMapper.Companion.request$default(TradesMapper.INSTANCE, arrayList4, socketConnection.FlutterError.IsEnabledMessage.isTCP$socketsdk_release(), null, 4, null));
                AtomicReferenceExtentionKt.ColorUtilsCompanion(socketConnection.IsEnabledMessageCompanion, arrayList4);
                BaseSocket baseSocket2 = socketConnection.IsEnabledMessage;
                int iNextInt2 = Random.INSTANCE.nextInt(10, 32000);
                Maybe maybeCreate2 = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest2, baseSocket2, iNextInt2, true));
                Intrinsics.checkNotNullExpressionValue(maybeCreate2, "");
                if (socketRequest2.getResponseType() != null) {
                    MessageType responseType2 = socketRequest2.getResponseType();
                    maybeEmpty2 = baseSocket2.IsEnabledMessageCompanion(responseType2).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType2))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt2))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends List<? extends Trade>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeTrades$$inlined$sendMessage$default$1
                        final /* synthetic */ boolean IsEnabledMessageCompanion = true;

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ MaybeSource<? extends List<? extends Trade>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                            Maybe map2;
                            final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                            Intrinsics.checkNotNullParameter(requestResponse2, "");
                            if (!requestResponse2.getIsSuccess() && this.IsEnabledMessageCompanion) {
                                map2 = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                            } else {
                                map2 = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeTrades$$inlined$sendMessage$default$1.1
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return requestResponse2.getData();
                                    }
                                }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeTrades$$inlined$sendMessage$default$1.2
                                    @Override // io.reactivex.functions.Function
                                    public final T apply(Object obj3) {
                                        Intrinsics.checkNotNullParameter(obj3, "");
                                        return (T) ((List) obj3);
                                    }
                                });
                            }
                            return map2;
                        }
                    }));
                    Intrinsics.checkNotNullExpressionValue(maybeEmpty2, "");
                } else {
                    maybeEmpty2 = Maybe.empty();
                }
                maybeFlatMap2 = maybeCreate2.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends List<? extends Trade>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeTrades$$inlined$sendMessage$default$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ MaybeSource<? extends List<? extends Trade>> invoke(Unit unit) {
                        Intrinsics.checkNotNullParameter(unit, "");
                        return maybeEmpty2;
                    }
                }));
                Intrinsics.checkNotNullExpressionValue(maybeFlatMap2, "");
            }
            maybeSourceArr[1] = maybeFlatMap2.defaultIfEmpty(CollectionsKt.emptyList());
            ConcurrentSkipListSet<String> concurrentSkipListSet3 = socketConnection.ColorUtils.get();
            Intrinsics.checkNotNullExpressionValue(concurrentSkipListSet3, "");
            List list3 = CollectionsKt.toList(concurrentSkipListSet3);
            Intrinsics.checkNotNullParameter(list3, "");
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list3) {
                if (((String) obj3).length() > 0) {
                    arrayList5.add(obj3);
                }
            }
            ArrayList arrayList6 = arrayList5;
            if (arrayList6.isEmpty()) {
                SocketLogKt.IsEnabledMessage("Stock list is empty", 4, 0, 4);
                map = Maybe.empty();
                Intrinsics.checkNotNullExpressionValue(map, "");
            } else {
                SocketRequest socketRequest3 = new SocketRequest(MessageType.INotificationSideChannelStub, OfferBookEntityMapper.INSTANCE.request(arrayList6, 50, socketConnection.FlutterError.IsEnabledMessage.isTCP$socketsdk_release()));
                AtomicReferenceExtentionKt.ColorUtilsCompanion(socketConnection.ColorUtils, arrayList6);
                BaseSocket baseSocket3 = socketConnection.IsEnabledMessage;
                int iNextInt3 = Random.INSTANCE.nextInt(10, 32000);
                Maybe maybeCreate3 = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest3, baseSocket3, iNextInt3, true));
                Intrinsics.checkNotNullExpressionValue(maybeCreate3, "");
                if (socketRequest3.getResponseType() != null) {
                    MessageType responseType3 = socketRequest3.getResponseType();
                    maybeEmpty3 = baseSocket3.IsEnabledMessageCompanion(responseType3).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType3))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt3))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeOfferBookEntity$$inlined$sendMessage$default$1
                        final /* synthetic */ boolean FlutterError = true;

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ MaybeSource<? extends Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                            Maybe map2;
                            final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                            Intrinsics.checkNotNullParameter(requestResponse2, "");
                            if (!requestResponse2.getIsSuccess() && this.FlutterError) {
                                map2 = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                            } else {
                                map2 = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeOfferBookEntity$$inlined$sendMessage$default$1.1
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return requestResponse2.getData();
                                    }
                                }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeOfferBookEntity$$inlined$sendMessage$default$1.2
                                    @Override // io.reactivex.functions.Function
                                    public final T apply(Object obj4) {
                                        Intrinsics.checkNotNullParameter(obj4, "");
                                        return (T) ((Pair) obj4);
                                    }
                                });
                            }
                            return map2;
                        }
                    }));
                    Intrinsics.checkNotNullExpressionValue(maybeEmpty3, "");
                } else {
                    maybeEmpty3 = Maybe.empty();
                }
                Maybe maybeFlatMap3 = maybeCreate3.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeOfferBookEntity$$inlined$sendMessage$default$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ MaybeSource<? extends Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>> invoke(Unit unit) {
                        Intrinsics.checkNotNullParameter(unit, "");
                        return maybeEmpty3;
                    }
                }));
                Intrinsics.checkNotNullExpressionValue(maybeFlatMap3, "");
                final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return SocketConnection.IsEnabledMessage(this.IsEnabledMessage, (Pair) obj4);
                    }
                };
                map = maybeFlatMap3.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda10
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj4) {
                        return SocketConnection.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj4);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map, "");
            }
            maybeSourceArr[2] = map.defaultIfEmpty(new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList()));
            Maybe.mergeArray(maybeSourceArr).ignoreElements().onErrorComplete().subscribeOn(Schedulers.ColorUtilsCompanion()).subscribe();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (CompletableSource) function1.invoke(obj);
    }

    public static /* synthetic */ CompletableSource FlutterError(final SocketConnection socketConnection, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        Intrinsics.checkNotNullParameter(connectionState, "");
        return Completable.fromAction(new Action() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda16
            @Override // io.reactivex.functions.Action
            public final void run() {
                SocketConnection.ColorUtils(this.IsEnabledMessage);
            }
        });
    }

    public static /* synthetic */ Pair IsEnabledMessageCompanion(SocketConnection socketConnection, Pair pair) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        Intrinsics.checkNotNullParameter(pair, "");
        if (socketConnection.Messages_gKt != null) {
            List list = (List) pair.getFirst();
            List list2 = (List) pair.getSecond();
            Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> pair2 = socketConnection.Messages_gKt;
            List<OfferBookEntity> first = pair2 != null ? pair2.getFirst() : null;
            Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> pair3 = socketConnection.Messages_gKt;
            List<OfferBookEntity> second = pair3 != null ? pair3.getSecond() : null;
            BookingEntityExtensionKt.ColorUtilsCompanion((List<OfferBookEntity>) list, first);
            BookingEntityExtensionKt.ColorUtilsCompanion((List<OfferBookEntity>) list2, second);
        }
        return socketConnection.Messages_gKt;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ boolean Messages_gKt(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ ConnectionState IsEnabledMessage(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        int i = WhenMappings.$EnumSwitchMapping$0[eventResult.getState().ordinal()];
        return (i == 1 || i == 2) ? ConnectionState.CONNECTING.INSTANCE : i != 3 ? i != 4 ? ConnectionState.DISCONNECTED.INSTANCE : ConnectionState.DISCONNECTED.INSTANCE : new ConnectionState.CONNECTED(eventResult.getServerName());
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ void ColorUtils(SocketConnection socketConnection) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        socketConnection.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "");
        return connectionState instanceof ConnectionState.CONNECTED;
    }

    public static /* synthetic */ boolean ToggleMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SocketConnection socketConnection) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        socketConnection.Messages_gKt = null;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean ColorUtils(ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "");
        return Intrinsics.areEqual(connectionState, ConnectionState.DISCONNECTED.INSTANCE);
    }

    public static /* synthetic */ void IsEnabledMessage(SocketConnection socketConnection) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        socketConnection.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    public static /* synthetic */ Pair IsEnabledMessage(SocketConnection socketConnection, Pair pair) {
        Intrinsics.checkNotNullParameter(socketConnection, "");
        Intrinsics.checkNotNullParameter(pair, "");
        socketConnection.Messages_gKt = new Pair<>(CollectionsKt.toMutableList((Collection) pair.getFirst()), CollectionsKt.toMutableList((Collection) pair.getSecond()));
        return pair;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ Pair WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Pair) function1.invoke(obj);
    }

    public static /* synthetic */ List FlutterError(List list, List list2) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        List<Quote> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (Quote quote : list3) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((StockDetail) next).getStock(), quote.getName())) {
                    break;
                }
            }
            arrayList.add(quote.withDetail((StockDetail) next));
        }
        return arrayList;
    }

    private String ColorUtils() {
        String strIsEnabledMessage;
        StringValueProvider stringValueProvider = this.FlutterError.WakelockPlusApi;
        if (stringValueProvider != null && (strIsEnabledMessage = stringValueProvider.IsEnabledMessage()) != null) {
            return strIsEnabledMessage;
        }
        String id = FirebaseInstanceId.getInstance().getId();
        Intrinsics.checkNotNullExpressionValue(id, "");
        return id;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseSocket.SocketState.values().length];
            try {
                iArr[BaseSocket.SocketState.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseSocket.SocketState.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseSocket.SocketState.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseSocket.SocketState.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
