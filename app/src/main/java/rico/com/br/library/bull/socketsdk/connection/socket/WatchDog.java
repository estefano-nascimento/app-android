package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.processors.PublishProcessor;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\f\u0012\b\u0012\u0006*\u00020\u00110\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/WatchDog;", "", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "p0", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p1", "<init>", "(Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)V", "ColorUtils", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "ColorUtilsCompanion", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "IsEnabledMessageCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "FlutterError", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/processors/PublishProcessor;", "", "IsEnabledMessage", "Lio/reactivex/processors/PublishProcessor;", "J", "WatchDogState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchDog {
    final BaseSocket ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final SocketConfig IsEnabledMessageCompanion;
    final CompositeDisposable FlutterError;
    PublishProcessor<Long> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private long ColorUtilsCompanion;

    public WatchDog(BaseSocket baseSocket, SocketConfig socketConfig) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(socketConfig, "");
        this.ColorUtils = baseSocket;
        this.IsEnabledMessageCompanion = socketConfig;
        this.FlutterError = new CompositeDisposable();
        PublishProcessor<Long> publishProcessorFlutterError = PublishProcessor.FlutterError();
        Intrinsics.checkNotNullExpressionValue(publishProcessorFlutterError, "");
        this.IsEnabledMessage = publishProcessorFlutterError;
        this.ColorUtilsCompanion = socketConfig.ColorUtils;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/WatchDog$WatchDogState;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class WatchDogState {
        public static final WatchDogState ColorUtilsCompanion;
        public static final WatchDogState FlutterError;
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static final /* synthetic */ WatchDogState[] IsEnabledMessageCompanion;

        static {
            WatchDogState watchDogState = new WatchDogState("ALIVE", 0);
            FlutterError = watchDogState;
            WatchDogState watchDogState2 = new WatchDogState("DEAD", 1);
            ColorUtilsCompanion = watchDogState2;
            WatchDogState[] watchDogStateArr = {watchDogState, watchDogState2};
            IsEnabledMessageCompanion = watchDogStateArr;
            IsEnabledMessage = EnumEntriesKt.enumEntries(watchDogStateArr);
        }

        private WatchDogState(String str, int i) {
        }

        public static WatchDogState valueOf(String str) {
            return (WatchDogState) Enum.valueOf(WatchDogState.class, str);
        }

        public static WatchDogState[] values() {
            return (WatchDogState[]) IsEnabledMessageCompanion.clone();
        }
    }

    public static /* synthetic */ Long FlutterError(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Long) function1.invoke(obj);
    }

    public static /* synthetic */ Unit FlutterError(WatchDog watchDog, Throwable th) {
        Intrinsics.checkNotNullParameter(watchDog, "");
        Intrinsics.checkNotNullParameter(th, "");
        SocketLogKt.IsEnabledMessage("[WatchDog]: *** watch dog signal timeout ***", 4, 0, 4);
        SocketLogKt.IsEnabledMessage("[WatchDog]: disconnection and retrying to connect", 4, 0, 4);
        watchDog.ColorUtils.IsEnabledMessage("Disconnect by watch dog");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ WatchDogState IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (WatchDogState) function1.invoke(obj);
    }

    public static /* synthetic */ WatchDogState IsEnabledMessageCompanion(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return WatchDogState.FlutterError;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Unit) function1.invoke(obj);
    }

    public static /* synthetic */ MaybeSource IsEnabledMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (MaybeSource) function1.invoke(obj);
    }

    public static /* synthetic */ Unit ColorUtils(Long l) {
        Intrinsics.checkNotNullParameter(l, "");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ WatchDogState ColorUtilsCompanion(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "");
        th.printStackTrace();
        return WatchDogState.ColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ Unit FlutterError() {
        SocketLogKt.IsEnabledMessage("[WatchDog]: *** watch dog signal sent ***", 4, 0, 4);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ WatchDogState ToggleMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (WatchDogState) function1.invoke(obj);
    }

    public static /* synthetic */ Long IsEnabledMessage(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "");
        return (Long) pair.getSecond();
    }

    public static /* synthetic */ Unit ColorUtils(WatchDog watchDog, WatchDogState watchDogState) {
        Intrinsics.checkNotNullParameter(watchDog, "");
        int i = watchDogState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[watchDogState.ordinal()];
        if (i == 1) {
            SocketLogKt.IsEnabledMessage("[WatchDog]: *** socket connection is alive ***", 4, 0, 4);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SocketLogKt.IsEnabledMessage("[WatchDog]: *** watch dog signal timeout ***", 4, 0, 4);
            SocketLogKt.IsEnabledMessage("[WatchDog]: disconnection and retrying to connect", 4, 0, 4);
            watchDog.ColorUtils.IsEnabledMessage("Disconnect by watch dog");
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ MaybeSource ColorUtilsCompanion(WatchDog watchDog, SocketRequest socketRequest, Long l) {
        final Maybe maybeEmpty;
        Maybe maybeJust;
        Intrinsics.checkNotNullParameter(watchDog, "");
        Intrinsics.checkNotNullParameter(socketRequest, "");
        Intrinsics.checkNotNullParameter(l, "");
        boolean z = System.currentTimeMillis() - l.longValue() > watchDog.ColorUtilsCompanion;
        BaseSocket baseSocket = watchDog.ColorUtils;
        int iNextInt = Random.INSTANCE.nextInt(10, 32000);
        Maybe maybeCreate = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest, baseSocket, iNextInt, true));
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        if (socketRequest.getResponseType() != null) {
            MessageType responseType = socketRequest.getResponseType();
            maybeEmpty = baseSocket.IsEnabledMessageCompanion(responseType).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends Boolean>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$start$lambda$14$$inlined$sendMessage$default$1
                final /* synthetic */ boolean IsEnabledMessage = true;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ MaybeSource<? extends Boolean> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                    Maybe map;
                    final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                    Intrinsics.checkNotNullParameter(requestResponse2, "");
                    if (!requestResponse2.getIsSuccess() && this.IsEnabledMessage) {
                        map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                    } else {
                        map = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$start$lambda$14$$inlined$sendMessage$default$1.1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return requestResponse2.getData();
                            }
                        }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$start$lambda$14$$inlined$sendMessage$default$1.2
                            @Override // io.reactivex.functions.Function
                            public final T apply(Object obj) {
                                Intrinsics.checkNotNullParameter(obj, "");
                                return (T) ((Boolean) obj);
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
        Maybe maybeFlatMap = maybeCreate.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends Boolean>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$start$lambda$14$$inlined$sendMessage$default$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ MaybeSource<? extends Boolean> invoke(Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "");
                return maybeEmpty;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchDog.FlutterError();
            }
        };
        Maybe maybeDoOnSubscribe = maybeFlatMap.doOnSubscribe(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                WatchDog.WakelockPlusApi(function1, obj);
            }
        });
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchDog.IsEnabledMessage((Boolean) obj);
            }
        };
        Maybe maybeDoOnSuccess = maybeDoOnSubscribe.doOnSuccess(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda15
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                WatchDog.ToggleMessageCompanion(function12, obj);
            }
        });
        final Function1 function13 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WatchDog.ColorUtils((Boolean) obj));
            }
        };
        Maybe maybeFilter = maybeDoOnSuccess.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda17
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return WatchDog.ColorUtils(function13, obj);
            }
        });
        final Function1 function14 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchDog.IsEnabledMessageCompanion((Boolean) obj);
            }
        };
        Maybe map = maybeFilter.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda19
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return WatchDog.Messages_gKt(function14, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        Maybe<Long> maybeDelay = watchDog.IsEnabledMessage.firstElement().delay(100L, TimeUnit.MILLISECONDS);
        final Function1 function15 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchDog.ColorUtils((Long) obj);
            }
        };
        MaybeSource map2 = maybeDelay.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return WatchDog.ColorUtilsCompanion(function15, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (z) {
            SocketLogKt.IsEnabledMessage("[WatchDog]: watch signal check", 4, 0, 4);
            Maybe maybeFirstElement = Maybe.mergeArray(map, map2).firstElement();
            final Function1 function16 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WatchDog.IsEnabledMessageCompanion((Unit) obj);
                }
            };
            maybeJust = maybeFirstElement.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.WatchDog$$ExternalSyntheticLambda12
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return WatchDog.ToggleMessage(function16, obj);
                }
            });
        } else {
            SocketLogKt.IsEnabledMessage("[WatchDog]: watch dog signal unnecessary", 4, 0, 4);
            maybeJust = Maybe.just(WatchDogState.FlutterError);
        }
        return maybeJust;
    }

    public static /* synthetic */ boolean ColorUtils(Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "");
        return bool.booleanValue();
    }

    public static /* synthetic */ Unit IsEnabledMessage(Boolean bool) {
        if (bool.booleanValue()) {
            SocketLogKt.IsEnabledMessage("[WatchDog]: *** watch dog signal received ***", 4, 0, 4);
        } else {
            SocketLogKt.IsEnabledMessage("[WatchDog]: *** watch dog signal not received ***", 4, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit Messages_gKt(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Unit) function1.invoke(obj);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WatchDogState.values().length];
            try {
                iArr[WatchDogState.FlutterError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatchDogState.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
