package rico.com.br.library.bull.socketsdk.connection.socket;

import com.appsamurai.storyly.exoplayer2.common.C;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Cancellable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import okio.ByteString;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.connection.socket.error.BullConnectionRequiredException;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketErrorHandshakeOauth;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.data.mapper.HandshakeMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.EventResult;
import rico.com.br.library.bull.socketsdk.data.model.HandshakeResponse;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 B2\u00020\u0001:\u0005BCDEFB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\t\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u0014\u0010\u001dJ!\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0014\u0010\u001fJ!\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u001a\u0010\u001fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010 J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0!¢\u0006\u0004\b\u000e\u0010\"J\u000f\u0010\u0017\u001a\u00020\u0010H&¢\u0006\u0004\b\u0017\u0010#R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0017\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u001a\u001a\u0004\u0018\u00010.8\u0005@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0016\u0010\u000e\u001a\u0002008\u0004@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\u0017\u00101R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020+0)8\u0005@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b2\u0010-R.\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00104R\u001e\u00107\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R.\u00109\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0002\b\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b08038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00104R*\u0010<\u001a\u0018\u0012\u0004\u0012\u00020:\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020=038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00104R\u0016\u0010@\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010?R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010?R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R,\u0010>\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00130\u0013*\f\u0012\b\u0012\u0006*\u00020\u00130\u00130\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010A"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket;", "", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p0", "<init>", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)V", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Lio/reactivex/Flowable;", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "IsEnabledMessageCompanion", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;)Lio/reactivex/Flowable;", "Lkotlin/Function1;", "Lrico/com/br/library/bull/socketsdk/data/model/EventResult;", "", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "", "p1", "Lio/reactivex/Single;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "()V", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lokio/ByteString;", "ColorUtilsCompanion", "(Lokio/ByteString;)V", "", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;[B)V", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketEvent;", "(Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketEvent;Ljava/lang/String;)V", "(Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketEvent;Lrico/com/br/library/bull/socketsdk/data/model/EventResult;)V", "Lio/reactivex/Observable;", "()Lio/reactivex/Observable;", "()Ljava/lang/String;", "Messages_gKt", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/disposables/CompositeDisposable;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/ConcurrentSkipListSet;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", "WakelockPlusApiCodec", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;", "", "I", "ToggleMessage", "Ljava/util/concurrent/ConcurrentMap;", "Ljava/util/concurrent/ConcurrentMap;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/PublishSubject;", "WakelockPlusApi", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketResponseMapper;", "ToggleMessageCompanion", "Lio/reactivex/BackpressureStrategy;", "ArtificialStackFrames", "WakelockPlusApiCompanion", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$Emitter;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lio/reactivex/Single;", "Companion", "SocketState", "SocketEvent", "Emitter", "ConnectionResultState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseSocket {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final ConcurrentMap<BackpressureStrategy, Flowable<SocketMessage<?>>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    ConcurrentMap<SocketEvent, Function1<EventResult, Unit>> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final ConcurrentMap<MessageType, SocketResponseMapper<?, SocketMessage<?>>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Disposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    protected int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final PublishSubject<EventResult> WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SocketConfig IsEnabledMessageCompanion;
    public AtomicReference<SocketState> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private AtomicReference<ConcurrentSkipListSet<SocketState>> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Single<ConnectionResult> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final ConcurrentMap<BackpressureStrategy, Emitter> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private CompositeDisposable IsEnabledMessage;

    public abstract void ColorUtilsCompanion(ByteString p0);

    public abstract void FlutterError(Function1<? super EventResult, Unit> p0);

    public abstract String IsEnabledMessage();

    public BaseSocket(SocketConfig socketConfig) {
        Intrinsics.checkNotNullParameter(socketConfig, "");
        this.IsEnabledMessageCompanion = socketConfig;
        this.IsEnabledMessage = new CompositeDisposable();
        this.ColorUtils = new AtomicReference<>(new ConcurrentSkipListSet());
        this.ToggleMessage = new AtomicReference<>(SocketState.FlutterError);
        this.Messages_gKt = new ConcurrentHashMap();
        PublishSubject<EventResult> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.WakelockPlusApi = publishSubjectIsEnabledMessage;
        this.ToggleMessageCompanion = new ConcurrentHashMap();
        this.WakelockPlusApiCompanion = new ConcurrentHashMap();
        this.WakelockPlusApiCompanioncodec2 = new ConcurrentHashMap();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = "";
        this.ArtificialStackFrames = "";
        this.WakelockPlusApiCodec = "";
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda8
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                BaseSocket.IsEnabledMessage(this.IsEnabledMessage, observableEmitter);
            }
        });
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.ColorUtils(this.IsEnabledMessageCompanion);
            }
        };
        Observable observableDoOnSubscribe = observableCreate.doOnSubscribe(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda10
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                BaseSocket.ArtificialStackFrames(function1, obj);
            }
        });
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.FlutterError(this.ColorUtilsCompanion);
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = observableDoOnSubscribe.doOnNext(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                BaseSocket.ToggleMessageCompanion(function12, obj);
            }
        }).share().firstOrError();
        for (final BackpressureStrategy backpressureStrategy : BackpressureStrategy.values()) {
            this.WakelockPlusApiCompanion.put(backpressureStrategy, Flowable.create(new FlowableOnSubscribe() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda14
                @Override // io.reactivex.FlowableOnSubscribe
                public final void subscribe(FlowableEmitter flowableEmitter) {
                    BaseSocket.IsEnabledMessageCompanion(this.FlutterError, backpressureStrategy, flowableEmitter);
                }
            }, backpressureStrategy).share());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessage", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SocketState {
        public static final SocketState ColorUtils;
        public static final SocketState ColorUtilsCompanion;
        public static final SocketState FlutterError;
        public static final SocketState IsEnabledMessage;
        public static final SocketState IsEnabledMessageCompanion;
        public static final SocketState Messages_gKt;
        public static final SocketState ToggleMessage;
        private static final /* synthetic */ SocketState[] ToggleMessageCompanion;
        private static final /* synthetic */ EnumEntries WakelockPlusApi;
        public static final SocketState WakelockPlusApiCompanion;

        private SocketState(String str, int i) {
        }

        static {
            SocketState socketState = new SocketState("CONNECTED", 0);
            IsEnabledMessageCompanion = socketState;
            SocketState socketState2 = new SocketState("DISCONNECTED", 1);
            FlutterError = socketState2;
            SocketState socketState3 = new SocketState("ON_DISCONNECT_RETRY", 2);
            WakelockPlusApiCompanion = socketState3;
            SocketState socketState4 = new SocketState("ON_DISCONNECT_RETRY_SCHEDULE", 3);
            ToggleMessage = socketState4;
            SocketState socketState5 = new SocketState("AUTHENTICATING", 4);
            ColorUtilsCompanion = socketState5;
            SocketState socketState6 = new SocketState("AUTHENTICATED", 5);
            ColorUtils = socketState6;
            SocketState socketState7 = new SocketState("CONNECTING", 6);
            IsEnabledMessage = socketState7;
            SocketState socketState8 = new SocketState("DISCONNECTING", 7);
            Messages_gKt = socketState8;
            SocketState[] socketStateArr = {socketState, socketState2, socketState3, socketState4, socketState5, socketState6, socketState7, socketState8};
            ToggleMessageCompanion = socketStateArr;
            WakelockPlusApi = EnumEntriesKt.enumEntries(socketStateArr);
        }

        public static SocketState valueOf(String str) {
            return (SocketState) Enum.valueOf(SocketState.class, str);
        }

        public static SocketState[] values() {
            return (SocketState[]) ToggleMessageCompanion.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketEvent;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SocketEvent {
        public static final SocketEvent ColorUtils;
        public static final SocketEvent ColorUtilsCompanion;
        public static final SocketEvent FlutterError;
        public static final SocketEvent IsEnabledMessage;
        public static final SocketEvent IsEnabledMessageCompanion;
        private static final /* synthetic */ SocketEvent[] ToggleMessageCompanion;
        private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;

        private SocketEvent(String str, int i) {
        }

        static {
            SocketEvent socketEvent = new SocketEvent("ON_CONNECT", 0);
            IsEnabledMessageCompanion = socketEvent;
            SocketEvent socketEvent2 = new SocketEvent("ON_CONNECTING", 1);
            ColorUtils = socketEvent2;
            SocketEvent socketEvent3 = new SocketEvent("ON_DISCONNECT", 2);
            FlutterError = socketEvent3;
            SocketEvent socketEvent4 = new SocketEvent("ON_FAILURE", 3);
            ColorUtilsCompanion = socketEvent4;
            SocketEvent socketEvent5 = new SocketEvent("ALL", 4);
            IsEnabledMessage = socketEvent5;
            SocketEvent[] socketEventArr = {socketEvent, socketEvent2, socketEvent3, socketEvent4, socketEvent5};
            ToggleMessageCompanion = socketEventArr;
            WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(socketEventArr);
        }

        public static SocketEvent valueOf(String str) {
            return (SocketEvent) Enum.valueOf(SocketEvent.class, str);
        }

        public static SocketEvent[] values() {
            return (SocketEvent[]) ToggleMessageCompanion.clone();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$Emitter;", "", "", "p0", "Lio/reactivex/FlowableEmitter;", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "p1", "<init>", "(ZLio/reactivex/FlowableEmitter;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "ColorUtils", "IsEnabledMessageCompanion", "Lio/reactivex/FlowableEmitter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Emitter {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean ColorUtils;
        final FlowableEmitter<SocketMessage<?>> IsEnabledMessageCompanion;

        public Emitter(boolean z, FlowableEmitter<SocketMessage<?>> flowableEmitter) {
            this.ColorUtils = z;
            this.IsEnabledMessageCompanion = flowableEmitter;
        }

        public final String toString() {
            boolean z = this.ColorUtils;
            FlowableEmitter<SocketMessage<?>> flowableEmitter = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("Emitter(ColorUtils=");
            sb.append(z);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(flowableEmitter);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            FlowableEmitter<SocketMessage<?>> flowableEmitter = this.IsEnabledMessageCompanion;
            return (iM * 31) + (flowableEmitter == null ? 0 : flowableEmitter.hashCode());
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Emitter)) {
                return false;
            }
            Emitter emitter = (Emitter) p0;
            return this.ColorUtils == emitter.ColorUtils && Intrinsics.areEqual(this.IsEnabledMessageCompanion, emitter.IsEnabledMessageCompanion);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState;", "", "<init>", "()V", "Connected", "Authenticate", "Connect", "Disconnected", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Authenticate;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Connect;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Connected;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Disconnected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class ConnectionResultState {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Connected;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Connected extends ConnectionResultState {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            final String ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Connected(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.ColorUtils = str;
            }

            public final String toString() {
                String str = this.ColorUtils;
                StringBuilder sb = new StringBuilder("Connected(ColorUtils=");
                sb.append(str);
                sb.append(")");
                return sb.toString();
            }

            public final int hashCode() {
                return this.ColorUtils.hashCode();
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                return (p0 instanceof Connected) && Intrinsics.areEqual(this.ColorUtils, ((Connected) p0).ColorUtils);
            }
        }

        private ConnectionResultState() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Authenticate;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Authenticate extends ConnectionResultState {
            public static final Authenticate INSTANCE = new Authenticate();

            private Authenticate() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Connect;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Connect extends ConnectionResultState {
            public static final Connect INSTANCE = new Connect();

            private Connect() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState$Disconnected;", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$ConnectionResultState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Disconnected extends ConnectionResultState {
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
                super(null);
            }
        }

        public /* synthetic */ ConnectionResultState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ColorUtilsCompanion(final BaseSocket baseSocket, ObservableEmitter observableEmitter, ConnectionResultState connectionResultState) {
        final Maybe maybeEmpty;
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(observableEmitter, "");
        if (connectionResultState instanceof ConnectionResultState.Connected) {
            ConnectionResultState.Connected connected = (ConnectionResultState.Connected) connectionResultState;
            baseSocket.WakelockPlusApiCodec = connected.ColorUtils;
            observableEmitter.onNext(new ConnectionResult(null, true, connected.ColorUtils, 1, null));
        } else if (connectionResultState instanceof ConnectionResultState.Disconnected) {
            observableEmitter.onNext(new ConnectionResult(null, false, null, 5, null));
        } else if (connectionResultState instanceof ConnectionResultState.Connect) {
            try {
                baseSocket.ToggleMessage.set(SocketState.IsEnabledMessage);
                baseSocket.FlutterError((Function1<? super EventResult, Unit>) null);
            } catch (Exception e) {
                observableEmitter.onError(e);
            }
        } else {
            if (!(connectionResultState instanceof ConnectionResultState.Authenticate)) {
                throw new NoWhenBranchMatchedException();
            }
            SocketLogKt.IsEnabledMessage("Performing handshake for connection", 0, baseSocket.IsEnabledMessageCompanion.Messages_gKt, 2);
            final String strIsEnabledMessage = baseSocket.IsEnabledMessage();
            String str = baseSocket.WakelockPlusApiCompanionExternalSyntheticLambda0;
            StringBuilder sb = new StringBuilder("Handshake Token: ");
            sb.append(str);
            SocketLogKt.FlutterError(sb.toString(), 4, baseSocket.IsEnabledMessageCompanion.Messages_gKt);
            String str2 = baseSocket.ArtificialStackFrames;
            StringBuilder sb2 = new StringBuilder("Handshake IID: ");
            sb2.append(str2);
            SocketLogKt.FlutterError(sb2.toString(), 4, baseSocket.IsEnabledMessageCompanion.Messages_gKt);
            MessageType messageType = MessageType.ICustomTabsServiceStub;
            HandshakeMapper.Companion companion = HandshakeMapper.INSTANCE;
            String str3 = baseSocket.WakelockPlusApiCompanionExternalSyntheticLambda0;
            String str4 = baseSocket.ArtificialStackFrames;
            SocketConfig socketConfig = baseSocket.IsEnabledMessageCompanion;
            SocketRequest socketRequest = new SocketRequest(messageType, companion.request(str3, str4, socketConfig, socketConfig.IsEnabledMessage.isTCP$socketsdk_release()));
            int iNextInt = Random.INSTANCE.nextInt(10, 32000);
            Maybe maybeCreate = Maybe.create(new BaseSocket$sendMessage$sendMessage$1(socketRequest, baseSocket, iNextInt, false));
            Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
            if (socketRequest.getResponseType() != null) {
                MessageType responseType = socketRequest.getResponseType();
                maybeEmpty = baseSocket.IsEnabledMessageCompanion(responseType).flatMapSingle(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$2.ColorUtils)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$3(responseType))).map(new BaseSocket$sam$i$io_reactivex_functions_Function$0(BaseSocket$listenResponseMessage$4.FlutterError)).filter(new BaseSocket$sam$i$io_reactivex_functions_Predicate$0(new BaseSocket$listenResponseMessage$5(iNextInt))).firstElement().flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<SocketMessage.RequestResponse<?>, MaybeSource<? extends HandshakeResponse>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$handshakeConnection$$inlined$sendMessage$1
                    final /* synthetic */ boolean FlutterError = false;

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ MaybeSource<? extends HandshakeResponse> invoke(SocketMessage.RequestResponse<?> requestResponse) {
                        Maybe map;
                        final SocketMessage.RequestResponse<?> requestResponse2 = requestResponse;
                        Intrinsics.checkNotNullParameter(requestResponse2, "");
                        if (!requestResponse2.getIsSuccess() && this.FlutterError) {
                            map = Maybe.error(new SocketResponseException(requestResponse2.getResponseBase(), requestResponse2.getError()));
                        } else {
                            map = Maybe.fromCallable(new Callable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$handshakeConnection$$inlined$sendMessage$1.1
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return requestResponse2.getData();
                                }
                            }).map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$handshakeConnection$$inlined$sendMessage$1.2
                                @Override // io.reactivex.functions.Function
                                public final T apply(Object obj) {
                                    Intrinsics.checkNotNullParameter(obj, "");
                                    return (T) ((HandshakeResponse) obj);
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
            Maybe maybeFlatMap = maybeCreate.flatMap(new BaseSocket$sam$i$io_reactivex_functions_Function$0(new Function1<Unit, MaybeSource<? extends HandshakeResponse>>() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$handshakeConnection$$inlined$sendMessage$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ MaybeSource<? extends HandshakeResponse> invoke(Unit unit) {
                    Intrinsics.checkNotNullParameter(unit, "");
                    return maybeEmpty;
                }
            }));
            Intrinsics.checkNotNullExpressionValue(maybeFlatMap, "");
            Maybe maybeTakeUntil = maybeFlatMap.timeout(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.ColorUtilsCompanion()).takeUntil(baseSocket.FlutterError().firstElement());
            final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseSocket.IsEnabledMessage(this.IsEnabledMessageCompanion);
                }
            };
            Maybe maybeDoOnSubscribe = maybeTakeUntil.doOnSubscribe(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda19
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BaseSocket.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(maybeDoOnSubscribe, "");
            SubscribersKt.subscribeBy(maybeDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseSocket.IsEnabledMessageCompanion(strIsEnabledMessage, baseSocket, (Throwable) obj);
                }
            }, (Function0<Unit>) new Function0() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BaseSocket.WakelockPlusApi(this.FlutterError);
                }
            }, new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseSocket.IsEnabledMessageCompanion(strIsEnabledMessage, baseSocket, (HandshakeResponse) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final void IsEnabledMessageCompanion(final BaseSocket baseSocket, final BackpressureStrategy backpressureStrategy, FlowableEmitter flowableEmitter) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(backpressureStrategy, "");
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        baseSocket.WakelockPlusApiCompanioncodec2.put(backpressureStrategy, new Emitter(true, flowableEmitter));
        flowableEmitter.setCancellable(new Cancellable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda7
            @Override // io.reactivex.functions.Cancellable
            public final void ColorUtils() {
                BaseSocket.FlutterError(this.IsEnabledMessageCompanion, backpressureStrategy);
            }
        });
    }

    static final void FlutterError(BaseSocket baseSocket, BackpressureStrategy backpressureStrategy) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(backpressureStrategy, "");
        baseSocket.WakelockPlusApiCompanioncodec2.put(backpressureStrategy, new Emitter(false, null));
    }

    public final Flowable<SocketMessage<?>> IsEnabledMessageCompanion(MessageType p0) {
        BackpressureStrategy backpressureStrategy;
        Intrinsics.checkNotNullParameter(p0, "");
        SocketResponseMapper<?, SocketMessage<?>> socketResponseMapper = this.ToggleMessageCompanion.get(p0);
        if (socketResponseMapper == null || (backpressureStrategy = socketResponseMapper.getBackpressureStrategy()) == null) {
            backpressureStrategy = BackpressureStrategy.LATEST;
        }
        Flowable<SocketMessage<?>> flowable = this.WakelockPlusApiCompanion.get(backpressureStrategy);
        Intrinsics.checkNotNull(flowable);
        return flowable;
    }

    public final Single<ConnectionResult> ColorUtils(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
        this.ArtificialStackFrames = p1;
        Single<ConnectionResult> single = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(single, "");
        return single;
    }

    public void IsEnabledMessageCompanion() {
        for (Emitter emitter : this.WakelockPlusApiCompanioncodec2.values()) {
            if (emitter != null) {
                try {
                    FlowableEmitter<SocketMessage<?>> flowableEmitter = emitter.IsEnabledMessageCompanion;
                    if (flowableEmitter != null && !flowableEmitter.isCancelled()) {
                        emitter.IsEnabledMessageCompanion.onNext(SocketMessage.DisconnectionMessage.INSTANCE);
                    }
                } catch (Exception unused) {
                    SocketLogKt.FlutterError("Couldnt send socket disconnection", 2, this.IsEnabledMessageCompanion.Messages_gKt);
                }
            }
        }
    }

    public final void IsEnabledMessage(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        SocketState socketState = SocketState.FlutterError;
        String strIsEnabledMessage = IsEnabledMessage();
        StringBuilder sb = new StringBuilder("on failure connection: ");
        sb.append(p0);
        SocketLogKt.ColorUtilsCompanion(socketState, strIsEnabledMessage, sb.toString());
        this.ToggleMessage.set(SocketState.FlutterError);
        ColorUtils(SocketEvent.ColorUtilsCompanion, p0);
    }

    protected final void ColorUtils(MessageType p0, byte[] p1) {
        Unit unit;
        BackpressureStrategy backpressureStrategy;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SocketResponseMapper<?, SocketMessage<?>> socketResponseMapper = this.ToggleMessageCompanion.get(p0);
        if (socketResponseMapper != null) {
            try {
                SocketMessage<?> from = socketResponseMapper.parseFrom(p1);
                SocketResponseMapper<?, SocketMessage<?>> socketResponseMapper2 = this.ToggleMessageCompanion.get(p0);
                if (socketResponseMapper2 == null || (backpressureStrategy = socketResponseMapper2.getBackpressureStrategy()) == null) {
                    backpressureStrategy = BackpressureStrategy.LATEST;
                }
                Emitter emitter = this.WakelockPlusApiCompanioncodec2.get(backpressureStrategy);
                unit = null;
                FlowableEmitter<SocketMessage<?>> flowableEmitter = emitter != null ? emitter.IsEnabledMessageCompanion : null;
                if (flowableEmitter != null) {
                    flowableEmitter.onNext(from);
                    unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder("[publishMessage|");
                sb.append(p0);
                sb.append("]: Could not parse data: ");
                sb.append(message);
                SocketLogKt.FlutterError(sb.toString(), 2, this.IsEnabledMessageCompanion.Messages_gKt);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("[Couldnt find mapper for messageType ");
        sb2.append(p0);
        sb2.append("] add in the method 'registerResponseMappers' in the class 'SocketConnection'");
        SocketLogKt.FlutterError(sb2.toString(), 2, this.IsEnabledMessageCompanion.Messages_gKt);
    }

    protected final void ColorUtils(final SocketEvent p0, final String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Disposable disposable = this.ColorUtilsCompanion;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.IsEnabledMessageCompanion.FlutterError == -1 || this.FlutterError <= this.IsEnabledMessageCompanion.FlutterError) {
            FlutterError(p0, new EventResult(true, p1 == null ? "" : p1, SocketState.ToggleMessage, null, null, 24, null));
            String strIsEnabledMessage = IsEnabledMessage();
            StringBuilder sb = new StringBuilder("Retrying to connect socket: ");
            sb.append(strIsEnabledMessage);
            SocketLogKt.IsEnabledMessage(sb.toString(), 0, this.IsEnabledMessageCompanion.Messages_gKt, 2);
            Single<Long> singleTimer = Single.timer(this.FlutterError == 0 ? 0L : this.IsEnabledMessageCompanion.ColorUtilsCompanion, TimeUnit.SECONDS);
            final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BaseSocket.ColorUtilsCompanion(this.FlutterError, (Long) obj));
                }
            };
            this.ColorUtilsCompanion = singleTimer.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda25
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return BaseSocket.FlutterError(function1, obj);
                }
            }).observeOn(Schedulers.ColorUtilsCompanion()).subscribe(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda26
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BaseSocket.IsEnabledMessage(this.ColorUtils, p0, p1);
                }
            });
            this.FlutterError++;
            return;
        }
        boolean z = this.IsEnabledMessageCompanion.FlutterError == -1;
        int i = this.FlutterError;
        StringBuilder sb2 = new StringBuilder("Canceling connection retry indeterminate: ");
        sb2.append(z);
        sb2.append(" / connectionAttempt: ");
        sb2.append(i);
        sb2.append(" / maxAttempt: R{BullSdk.retryAttempt()");
        SocketLogKt.IsEnabledMessage(sb2.toString(), 0, this.IsEnabledMessageCompanion.Messages_gKt, 2);
        IsEnabledMessageCompanion();
    }

    protected final void ColorUtilsCompanion(final SocketEvent p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.get().add(SocketState.FlutterError);
        CompositeDisposable compositeDisposable = this.IsEnabledMessage;
        Single singleDoFinally = Single.just(new EventResult(true, p1 == null ? "" : p1, SocketState.FlutterError, null, null, 24, null)).subscribeOn(Schedulers.ColorUtilsCompanion()).doFinally(new Action() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda27
            @Override // io.reactivex.functions.Action
            public final void run() {
                BaseSocket.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            }
        });
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, (EventResult) obj);
            }
        };
        Consumer consumer = new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda29
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                BaseSocket.ColorUtilsCompanion(function1, obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.FlutterError((Throwable) obj);
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda31
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                BaseSocket.IsEnabledMessageCompanion(function12, obj);
            }
        }));
    }

    public final void FlutterError(final SocketEvent p0, final EventResult p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.get().remove(p1.getState());
        this.ColorUtils.get().add(p1.getState());
        CompositeDisposable compositeDisposable = this.IsEnabledMessage;
        Single singleDoFinally = Single.just(p1).subscribeOn(Schedulers.ColorUtilsCompanion()).doFinally(new Action() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda15
            @Override // io.reactivex.functions.Action
            public final void run() {
                BaseSocket.ColorUtilsCompanion(this.ColorUtils);
            }
        });
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.ColorUtilsCompanion(this.ColorUtils, p0, p1, (EventResult) obj);
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(new Consumer() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda17
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                BaseSocket.WakelockPlusApiCompanioncodec2(function1, obj);
            }
        }));
    }

    private final void ColorUtilsCompanion() {
        if (this.ColorUtils.get().isEmpty()) {
            SocketLogKt.IsEnabledMessage("Cleaning event queue", 0, this.IsEnabledMessageCompanion.Messages_gKt, 2);
            this.IsEnabledMessage.ColorUtilsCompanion();
        }
    }

    public final Observable<Unit> FlutterError() {
        PublishSubject<EventResult> publishSubject = this.WakelockPlusApi;
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BaseSocket.ColorUtils((EventResult) obj));
            }
        };
        Observable<EventResult> observableFilter = publishSubject.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return BaseSocket.IsEnabledMessage(function1, obj);
            }
        });
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.IsEnabledMessageCompanion((EventResult) obj);
            }
        };
        Observable map = observableFilter.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda6
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return BaseSocket.ColorUtils(function12, obj);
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

    public static /* synthetic */ boolean ColorUtils(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        return eventResult.getState() == SocketState.FlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Unit) function1.invoke(obj);
    }

    public static /* synthetic */ Unit FlutterError(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        baseSocket.FlutterError = 0;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ Unit IsEnabledMessage(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        baseSocket.FlutterError(SocketEvent.ColorUtils, new EventResult(true, "Performing handshake for stock connection", SocketState.ColorUtilsCompanion, null, null, 24, null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(BaseSocket baseSocket, Long l) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(l, "");
        return !(baseSocket.ToggleMessage.get() == SocketState.ColorUtils);
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ void ColorUtilsCompanion(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        compositeDisposable.dispose();
    }

    public static /* synthetic */ void IsEnabledMessage(BaseSocket baseSocket, SocketEvent socketEvent, String str) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(socketEvent, "");
        baseSocket.FlutterError(socketEvent, new EventResult(true, str == null ? "" : str, SocketState.WakelockPlusApiCompanion, null, null, 24, null));
    }

    public static /* synthetic */ void ColorUtilsCompanion(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        baseSocket.ColorUtilsCompanion();
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(ConnectionResultState connectionResultState) {
        Intrinsics.checkNotNullParameter(connectionResultState, "");
        return (connectionResultState instanceof ConnectionResultState.Disconnected) || (connectionResultState instanceof ConnectionResultState.Connected);
    }

    public static /* synthetic */ ConnectionResultState WakelockPlusApi(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (ConnectionResultState) function1.invoke(obj);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ObservableEmitter observableEmitter, Throwable th) {
        Intrinsics.checkNotNullParameter(observableEmitter, "");
        Intrinsics.checkNotNullParameter(th, "");
        observableEmitter.onNext(new ConnectionResult(null, false, null, 5, null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ ConnectionResultState ColorUtilsCompanion(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        int i = WhenMappings.$EnumSwitchMapping$0[eventResult.getState().ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ConnectionResultState.Disconnected.INSTANCE : ConnectionResultState.Connect.INSTANCE : ConnectionResultState.Disconnected.INSTANCE : new ConnectionResultState.Connected(eventResult.getServerName()) : ConnectionResultState.Authenticate.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        baseSocket.FlutterError = 0;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean ToggleMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ EventResult Messages_gKt(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (EventResult) function1.invoke(obj);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, BaseSocket baseSocket, HandshakeResponse handshakeResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(baseSocket, "");
        if (handshakeResponse.getConnected()) {
            StringBuilder sb = new StringBuilder("Connection handshake successful --- IP: ");
            sb.append(str);
            SocketLogKt.IsEnabledMessage(sb.toString(), 0, baseSocket.IsEnabledMessageCompanion.Messages_gKt, 2);
            baseSocket.ToggleMessage.set(SocketState.ColorUtils);
            baseSocket.FlutterError(SocketEvent.ColorUtils, new EventResult(true, "Handshake successfully performed", SocketState.ColorUtils, null, handshakeResponse.getServerName(), 8, null));
        } else {
            SocketLogKt.IsEnabledMessage("Connection handshake problem", 0, baseSocket.IsEnabledMessageCompanion.Messages_gKt, 2);
            baseSocket.IsEnabledMessageCompanion();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(Throwable th) {
        th.printStackTrace();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean FlutterError(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        return eventResult.getState() == SocketState.IsEnabledMessageCompanion || eventResult.getState() == SocketState.ColorUtils || eventResult.getState() == SocketState.FlutterError || eventResult.getState() == SocketState.WakelockPlusApiCompanion;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BaseSocket baseSocket, SocketEvent socketEvent, EventResult eventResult, EventResult eventResult2) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(socketEvent, "");
        Intrinsics.checkNotNullParameter(eventResult, "");
        Function1<EventResult, Unit> function1 = baseSocket.Messages_gKt.get(socketEvent);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventResult2);
            function1.invoke(eventResult2);
        }
        Function1<EventResult, Unit> function12 = baseSocket.Messages_gKt.get(SocketEvent.IsEnabledMessage);
        if (function12 != null) {
            Intrinsics.checkNotNull(eventResult2);
            function12.invoke(eventResult2);
        }
        baseSocket.WakelockPlusApi.onNext(eventResult2);
        baseSocket.ColorUtils.get().remove(eventResult.getState());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, BaseSocket baseSocket, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(th, "");
        th.printStackTrace();
        String message = th.getMessage();
        String message2 = new SocketErrorHandshakeOauth(message != null ? message : "", th).getMessage();
        StringBuilder sb = new StringBuilder("HandshakeConnection Error: ");
        sb.append(message2);
        sb.append(" --- Stack: ");
        sb.append(th);
        sb.append(" --- IP: ");
        sb.append(str);
        SocketLogKt.FlutterError(sb.toString(), 2, baseSocket.IsEnabledMessageCompanion.Messages_gKt);
        if (th instanceof BullConnectionRequiredException) {
            baseSocket.IsEnabledMessage("handshake attempt from disconnected socket");
        } else if (th instanceof TimeoutException) {
            StringBuilder sb2 = new StringBuilder("Handshake was not received --- IP: ");
            sb2.append(str);
            baseSocket.IsEnabledMessage(sb2.toString());
        } else {
            baseSocket.IsEnabledMessageCompanion();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessage(final BaseSocket baseSocket, final ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(observableEmitter, "");
        if (baseSocket.ToggleMessage.get() == SocketState.ColorUtils) {
            observableEmitter.onNext(new ConnectionResult(null, true, baseSocket.WakelockPlusApiCodec, 1, null));
            return;
        }
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        PublishSubject<EventResult> publishSubject = baseSocket.WakelockPlusApi;
        final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.IsEnabledMessage((EventResult) obj);
            }
        };
        Observable<R> map = publishSubject.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda32
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return BaseSocket.Messages_gKt(function1, obj);
            }
        });
        final Function1 function12 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BaseSocket.FlutterError((EventResult) obj));
            }
        };
        Observable observableFilter = map.filter(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda34
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return BaseSocket.ToggleMessage(function12, obj);
            }
        });
        final Function1 function13 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.ColorUtilsCompanion((EventResult) obj);
            }
        };
        Observable observableStartWith = observableFilter.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda36
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return BaseSocket.WakelockPlusApi(function13, obj);
            }
        }).startWith(ConnectionResultState.Connect.INSTANCE);
        final Function1 function14 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BaseSocket.ColorUtilsCompanion((BaseSocket.ConnectionResultState) obj));
            }
        };
        Observable observableObserveOn = observableStartWith.takeUntil(new Predicate() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda38
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return BaseSocket.WakelockPlusApiCompanion(function14, obj);
            }
        }).observeOn(Schedulers.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(observableObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.IsEnabledMessageCompanion(observableEmitter, (Throwable) obj);
            }
        }, (Function0<Unit>) new Function0() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseSocket.ColorUtils(observableEmitter);
            }
        }, new Function1() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSocket.ColorUtilsCompanion(this.IsEnabledMessageCompanion, observableEmitter, (BaseSocket.ConnectionResultState) obj);
            }
        }), compositeDisposable);
        observableEmitter.setCancellable(new Cancellable() { // from class: rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket$$ExternalSyntheticLambda22
            @Override // io.reactivex.functions.Cancellable
            public final void ColorUtils() {
                BaseSocket.ColorUtilsCompanion(compositeDisposable);
            }
        });
    }

    public static /* synthetic */ EventResult IsEnabledMessage(EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "");
        return eventResult;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        baseSocket.ColorUtilsCompanion();
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BaseSocket baseSocket, SocketEvent socketEvent, EventResult eventResult) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        Intrinsics.checkNotNullParameter(socketEvent, "");
        Function1<EventResult, Unit> function1 = baseSocket.Messages_gKt.get(socketEvent);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventResult);
            function1.invoke(eventResult);
        }
        Function1<EventResult, Unit> function12 = baseSocket.Messages_gKt.get(SocketEvent.IsEnabledMessage);
        if (function12 != null) {
            Intrinsics.checkNotNull(eventResult);
            function12.invoke(eventResult);
        }
        baseSocket.WakelockPlusApi.onNext(eventResult);
        Disposable disposable = baseSocket.ColorUtilsCompanion;
        if (disposable != null) {
            disposable.dispose();
        }
        synchronized (baseSocket.Messages_gKt) {
            try {
                Function1<EventResult, Unit> function13 = baseSocket.Messages_gKt.get(SocketEvent.IsEnabledMessage);
                if (function13 != null) {
                    baseSocket.Messages_gKt.clear();
                    baseSocket.Messages_gKt.put(SocketEvent.IsEnabledMessage, function13);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                SocketLogKt.FlutterError("Fail clear socket events", 2, baseSocket.IsEnabledMessageCompanion.Messages_gKt);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        baseSocket.ColorUtils.get().remove(SocketState.FlutterError);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(observableEmitter, "");
        observableEmitter.onNext(new ConnectionResult(null, false, null, 5, null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
    }

    public static /* synthetic */ Unit WakelockPlusApi(BaseSocket baseSocket) {
        Intrinsics.checkNotNullParameter(baseSocket, "");
        SocketLogKt.IsEnabledMessage("handshake data problem", 0, baseSocket.IsEnabledMessageCompanion.Messages_gKt, 2);
        baseSocket.IsEnabledMessageCompanion();
        return Unit.INSTANCE;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SocketState.values().length];
            try {
                iArr[SocketState.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocketState.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocketState.FlutterError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SocketState.WakelockPlusApiCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
