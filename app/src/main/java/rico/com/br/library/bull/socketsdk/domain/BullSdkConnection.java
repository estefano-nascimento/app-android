package rico.com.br.library.bull.socketsdk.domain;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import okhttp3.OkHttpClient;
import org.reactivestreams.Publisher;
import rico.com.br.library.bull.socketsdk.connection.rest.RestConnection;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenPublicationMessage$2;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenPublicationMessage$3;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenPublicationMessage$4;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenResponseMessage$2;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenResponseMessage$3;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenResponseMessage$4;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$listenResponseMessage$5;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$sam$i$io_reactivex_functions_Function$0;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$sam$i$io_reactivex_functions_Predicate$0;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$sendMessage$sendMessage$1;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseTcpSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseWebSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.mapper.ListCustodyMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.SearchStockMapper;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionState;
import rico.com.br.library.bull.socketsdk.data.model.Custody;
import rico.com.br.library.bull.socketsdk.data.model.Quote;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.data.model.TcpEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.TradeModule;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\t2\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u000b\u0010\u001fJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u0015H\u0016¢\u0006\u0004\b \u0010\u0018J+\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001d0\"2\u0006\u0010\u0004\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020!H\u0016¢\u0006\u0004\b\u0011\u0010$J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020!HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b'\u00100R\u0011\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0016\u0010'\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0015\u0010\u000b\u001a\u0002048CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b \u00105R\u0015\u0010\u0011\u001a\u0002048CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0013\u00105R\u0014\u00106\u001a\u0002048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010\u0017\u001a\u0002088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00109"}, d2 = {"Lrico/com/br/library/bull/socketsdk/domain/BullSdkConnection;", "Lrico/com/br/library/bull/socketsdk/domain/IOrderConnection;", "Lrico/com/br/library/bull/socketsdk/domain/IQuoteConnection;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p0", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "p1", "<init>", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)V", "Lio/reactivex/Single;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "", "FlutterError", "()Z", "ColorUtils", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "Lio/reactivex/Flowable;", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "WakelockPlusApi", "()Lio/reactivex/Flowable;", "", "", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "p2", "", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "(JLjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;)Lio/reactivex/Single;", "ToggleMessage", "", "Lio/reactivex/Maybe;", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "(Ljava/lang/String;I)Lio/reactivex/Maybe;", "Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "Lrico/com/br/library/bull/socketsdk/connection/socket/SocketConnection;", "Lkotlin/Lazy;", "Messages_gKt", "()Lrico/com/br/library/bull/socketsdk/connection/socket/SocketConnection;", "Lrico/com/br/library/bull/socketsdk/connection/rest/RestConnection;", "Lrico/com/br/library/bull/socketsdk/connection/rest/RestConnection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BullSdkConnection implements IOrderConnection, IQuoteConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SocketConfig ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private OkHttpClient ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private RestConnection WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TypeChannel IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    public BullSdkConnection(SocketConfig socketConfig, TypeChannel typeChannel) {
        Intrinsics.checkNotNullParameter(socketConfig, "");
        Intrinsics.checkNotNullParameter(typeChannel, "");
        this.ColorUtils = socketConfig;
        this.IsEnabledMessage = typeChannel;
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().pingInterval(socketConfig.IsEnabledMessageCompanion, TimeUnit.SECONDS).build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        this.ColorUtilsCompanion = okHttpClientBuild;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: rico.com.br.library.bull.socketsdk.domain.BullSdkConnection$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BullSdkConnection.ColorUtilsCompanion(this.ColorUtilsCompanion);
            }
        });
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: rico.com.br.library.bull.socketsdk.domain.BullSdkConnection$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BullSdkConnection.FlutterError(this.IsEnabledMessage);
            }
        });
        String uRL$socketsdk_release = socketConfig.IsEnabledMessage.getURL$socketsdk_release();
        StringBuilder sb = new StringBuilder();
        sb.append(uRL$socketsdk_release);
        sb.append("/");
        this.WakelockPlusApi = new RestConnection(sb.toString(), socketConfig.WakelockPlusApiCompanion, null, null, 12, null);
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler
    public final Single<ConnectionResult> IsEnabledMessageCompanion() {
        return Messages_gKt().FlutterError();
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler
    public final Completable IsEnabledMessage() {
        Completable completableFromAction;
        final SocketConnection socketConnectionMessages_gKt = Messages_gKt();
        if (socketConnectionMessages_gKt.IsEnabledMessage.ToggleMessage.get() == BaseSocket.SocketState.IsEnabledMessage) {
            Observable<ConnectionState> observableOnErrorReturnItem = socketConnectionMessages_gKt.ColorUtilsCompanion().timeout(1L, TimeUnit.SECONDS).onErrorReturnItem(ConnectionState.DISCONNECTED.INSTANCE);
            final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SocketConnection.ColorUtils((ConnectionState) obj));
                }
            };
            Observable<ConnectionState> observableTakeUntil = observableOnErrorReturnItem.takeUntil(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda1
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return SocketConnection.ColorUtils(function1, obj);
                }
            });
            final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SocketConnection.ColorUtilsCompanion((ConnectionState) obj));
                }
            };
            Observable<ConnectionState> observableFilter = observableTakeUntil.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda3
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return SocketConnection.IsEnabledMessage(function12, obj);
                }
            });
            final Function1 function13 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SocketConnection.FlutterError(socketConnectionMessages_gKt, (ConnectionState) obj);
                }
            };
            completableFromAction = observableFilter.flatMapCompletable(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda5
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return SocketConnection.ColorUtilsCompanion(function13, obj);
                }
            });
        } else {
            completableFromAction = Completable.fromAction(new Action() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda6
                @Override // io.reactivex.functions.Action
                public final void run() {
                    SocketConnection.IsEnabledMessage(socketConnectionMessages_gKt);
                }
            });
        }
        Observable<ConnectionState> observableColorUtilsCompanion = socketConnectionMessages_gKt.ColorUtilsCompanion();
        final Function1 function14 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SocketConnection.IsEnabledMessageCompanion((ConnectionState) obj));
            }
        };
        Completable completableMergeWith = observableColorUtilsCompanion.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return SocketConnection.Messages_gKt(function14, obj);
            }
        }).firstElement().ignoreElement().mergeWith(completableFromAction);
        Intrinsics.checkNotNullExpressionValue(completableMergeWith, "");
        return completableMergeWith;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler
    public final boolean FlutterError() {
        return Messages_gKt().IsEnabledMessage.ToggleMessage.get() == BaseSocket.SocketState.ColorUtils;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IQuoteConnection
    public final Flowable<Quote> WakelockPlusApi() {
        BaseSocket baseSocket = Messages_gKt().IsEnabledMessage;
        MessageType messageType = MessageType.MediaBrowserCompatConnectionCallback;
        Flowable map = baseSocket.IsEnabledMessageCompanion(messageType).takeWhile(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(BaseSocket$listenPublicationMessage$2.IsEnabledMessage)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenPublicationMessage$3(messageType))).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(BaseSocket$listenPublicationMessage$4.ColorUtils)).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage<?>, Quote>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$registerPublication$$inlined$listenPublicationMessage$default$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Quote invoke(SocketMessage<?> socketMessage) {
                SocketMessage<?> socketMessage2 = socketMessage;
                Intrinsics.checkNotNullParameter(socketMessage2, "");
                Object data = socketMessage2.getData();
                if (data != null) {
                    return (Quote) data;
                }
                throw new NullPointerException("null cannot be cast to non-null type rico.com.br.library.bull.socketsdk.data.model.Quote");
            }
        }));
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IOrderConnection
    public final Single<List<Custody>> IsEnabledMessageCompanion(long p0, String p1, final TradeModule p2) {
        final Maybe maybeEmpty;
        Intrinsics.checkNotNullParameter(p1, "");
        SocketConnection socketConnectionMessages_gKt = Messages_gKt();
        Intrinsics.checkNotNullParameter(p1, "");
        SocketRequest socketRequest = new SocketRequest(MessageType.ITrustedWebActivityCallback, ListCustodyMapper.INSTANCE.request(p0, p1, socketConnectionMessages_gKt.FlutterError.IsEnabledMessage.isTCP$socketsdk_release()));
        BaseSocket baseSocket = socketConnectionMessages_gKt.IsEnabledMessage;
        int iNextInt = Random.INSTANCE.nextInt(10, 32000);
        Maybe maybeCreate = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest, baseSocket, iNextInt, true));
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        if (socketRequest.getResponseType() != null) {
            MessageType responseType = socketRequest.getResponseType();
            maybeEmpty = baseSocket.IsEnabledMessageCompanion(responseType).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends List<? extends Custody>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeCustody$$inlined$sendMessage$default$1
                final /* synthetic */ boolean FlutterError = true;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ MaybeSource<? extends List<? extends Custody>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                    Maybe map;
                    final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                    Intrinsics.checkNotNullParameter(requestResponse2, "");
                    if (!requestResponse2.getIsSuccess() && this.FlutterError) {
                        map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                    } else {
                        map = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeCustody$$inlined$sendMessage$default$1.1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return requestResponse2.getData();
                            }
                        }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeCustody$$inlined$sendMessage$default$1.2
                            @Override // io.reactivex.functions.Function
                            public final T apply(Object obj) {
                                Intrinsics.checkNotNullParameter(obj, "");
                                return (T) ((List) obj);
                            }
                        });
                    }
                    return map;
                }
            }));
            Intrinsics.checkNotNullExpressionValue(maybeEmpty, "");
        } else {
            maybeEmpty = Maybe.empty();
        }
        Maybe maybeFlatMap = maybeCreate.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends List<? extends Custody>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$subscribeCustody$$inlined$sendMessage$default$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ MaybeSource<? extends List<? extends Custody>> invoke(Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "");
                return maybeEmpty;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocketConnection.IsEnabledMessageCompanion(p2, (List) obj);
            }
        };
        Single<List<Custody>> single = maybeFlatMap.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda11
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return SocketConnection.IsEnabledMessageCompanion(function1, obj);
            }
        }).toSingle(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(single, "");
        return single;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IOrderConnection
    public final Flowable<Custody> ToggleMessage() {
        BaseSocket baseSocket = Messages_gKt().IsEnabledMessage;
        MessageType messageType = MessageType.ITrustedWebActivityCallbackDefault;
        Flowable map = baseSocket.IsEnabledMessageCompanion(messageType).takeWhile(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(BaseSocket$listenPublicationMessage$2.IsEnabledMessage)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenPublicationMessage$3(messageType))).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(BaseSocket$listenPublicationMessage$4.ColorUtils)).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage<?>, Custody>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$registerCustodyPublication$$inlined$listenPublicationMessage$default$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Custody invoke(SocketMessage<?> socketMessage) {
                SocketMessage<?> socketMessage2 = socketMessage;
                Intrinsics.checkNotNullParameter(socketMessage2, "");
                Object data = socketMessage2.getData();
                if (data != null) {
                    return (Custody) data;
                }
                throw new NullPointerException("null cannot be cast to non-null type rico.com.br.library.bull.socketsdk.data.model.Custody");
            }
        }));
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IQuoteConnection
    public final Maybe<List<SymbolSearch>> FlutterError(String p0, int p1) {
        final Maybe maybeEmpty;
        Intrinsics.checkNotNullParameter(p0, "");
        SocketConnection socketConnectionMessages_gKt = Messages_gKt();
        Intrinsics.checkNotNullParameter(p0, "");
        MessageType messageType = MessageType.MediaBrowserCompatMediaBrowserImplApi212;
        SearchStockMapper.Companion companion = SearchStockMapper.INSTANCE;
        String upperCase = p0.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        SocketRequest socketRequest = new SocketRequest(messageType, companion.request(upperCase, p1, socketConnectionMessages_gKt.FlutterError.IsEnabledMessage.isTCP$socketsdk_release()));
        BaseSocket baseSocket = socketConnectionMessages_gKt.IsEnabledMessage;
        int iNextInt = Random.INSTANCE.nextInt(10, 32000);
        Maybe maybeCreate = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest, baseSocket, iNextInt, true));
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        if (socketRequest.getResponseType() != null) {
            MessageType responseType = socketRequest.getResponseType();
            maybeEmpty = baseSocket.IsEnabledMessageCompanion(responseType).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends List<? extends SymbolSearch>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$searchStocks$$inlined$sendMessage$default$1
                final /* synthetic */ boolean IsEnabledMessageCompanion = true;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ MaybeSource<? extends List<? extends SymbolSearch>> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                    Maybe map;
                    final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                    Intrinsics.checkNotNullParameter(requestResponse2, "");
                    if (!requestResponse2.getIsSuccess() && this.IsEnabledMessageCompanion) {
                        map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                    } else {
                        map = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$searchStocks$$inlined$sendMessage$default$1.1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return requestResponse2.getData();
                            }
                        }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$searchStocks$$inlined$sendMessage$default$1.2
                            @Override // io.reactivex.functions.Function
                            public final T apply(Object obj) {
                                Intrinsics.checkNotNullParameter(obj, "");
                                return (T) ((List) obj);
                            }
                        });
                    }
                    return map;
                }
            }));
            Intrinsics.checkNotNullExpressionValue(maybeEmpty, "");
        } else {
            maybeEmpty = Maybe.empty();
        }
        Maybe<List<SymbolSearch>> maybeFlatMap = maybeCreate.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends List<? extends SymbolSearch>>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$searchStocks$$inlined$sendMessage$default$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ MaybeSource<? extends List<? extends SymbolSearch>> invoke(Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "");
                return maybeEmpty;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
        return maybeFlatMap;
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler
    public final Observable<ConnectionState> ColorUtilsCompanion() {
        Observable<ConnectionState> observableDistinctUntilChanged = Messages_gKt().ColorUtilsCompanion().observeOn(AndroidSchedulers.ColorUtilsCompanion()).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "");
        return observableDistinctUntilChanged;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(BullSdkConnection bullSdkConnection, final Pair pair) {
        Intrinsics.checkNotNullParameter(bullSdkConnection, "");
        Intrinsics.checkNotNullParameter(pair, "");
        final SocketConnection socketConnectionMessages_gKt = bullSdkConnection.Messages_gKt();
        Intrinsics.checkNotNullParameter(pair, "");
        Flowable flowableFromCallable = Flowable.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.SocketConnection$$ExternalSyntheticLambda20
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SocketConnection.IsEnabledMessageCompanion(socketConnectionMessages_gKt, pair);
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFromCallable, "");
        return flowableFromCallable;
    }

    public static /* synthetic */ SocketConnection FlutterError(BullSdkConnection bullSdkConnection) {
        Intrinsics.checkNotNullParameter(bullSdkConnection, "");
        SocketConfig socketConfig = bullSdkConnection.ColorUtils;
        return new SocketConnection(socketConfig, new BaseTcpSocket(bullSdkConnection.IsEnabledMessage, socketConfig));
    }

    public static /* synthetic */ Publisher FlutterError(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Publisher) function1.invoke(obj);
    }

    public static /* synthetic */ SocketConnection ColorUtilsCompanion(BullSdkConnection bullSdkConnection) {
        Intrinsics.checkNotNullParameter(bullSdkConnection, "");
        SocketConfig socketConfig = bullSdkConnection.ColorUtils;
        return new SocketConnection(socketConfig, new BaseWebSocket(bullSdkConnection.ColorUtilsCompanion, socketConfig));
    }

    private final SocketConnection Messages_gKt() {
        SocketEnvironment socketEnvironment = this.ColorUtils.IsEnabledMessage;
        if (!(socketEnvironment instanceof WebSocketEnvironment)) {
            if (!(socketEnvironment instanceof TcpEnvironment)) {
                throw new NoWhenBranchMatchedException();
            }
            return (SocketConnection) this.FlutterError.getValue();
        }
        return (SocketConnection) this.IsEnabledMessageCompanion.getValue();
    }

    public final String toString() {
        SocketConfig socketConfig = this.ColorUtils;
        TypeChannel typeChannel = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("BullSdkConnection(ColorUtils=");
        sb.append(socketConfig);
        sb.append(", IsEnabledMessage=");
        sb.append(typeChannel);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessage.hashCode();
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final TypeChannel getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BullSdkConnection)) {
            return false;
        }
        BullSdkConnection bullSdkConnection = (BullSdkConnection) p0;
        return Intrinsics.areEqual(this.ColorUtils, bullSdkConnection.ColorUtils) && this.IsEnabledMessage == bullSdkConnection.IsEnabledMessage;
    }
}
