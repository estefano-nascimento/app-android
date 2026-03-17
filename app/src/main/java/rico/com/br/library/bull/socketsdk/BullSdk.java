package rico.com.br.library.bull.socketsdk;

import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionResult;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionState;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionStateResult;
import rico.com.br.library.bull.socketsdk.data.model.EventResult;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;
import rico.com.br.library.bull.socketsdk.domain.BullSdkConnection;
import rico.com.br.library.bull.socketsdk.domain.IBullSdk;
import rico.com.br.library.bull.socketsdk.domain.IControlConnectionHandler;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0006\"\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0015\u0010\u0011\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0015\u0010\n\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lrico/com/br/library/bull/socketsdk/BullSdk;", "Lrico/com/br/library/bull/socketsdk/domain/IBullSdk;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "p0", "<init>", "([Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)V", "", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "IsEnabledMessageCompanion", "([Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)Ljava/util/List;", "Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "FlutterError", "([Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;)Lio/reactivex/Observable;", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "ColorUtils", "([Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;)Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "[Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "IsEnabledMessage", "Lrico/com/br/library/bull/socketsdk/domain/BullSdkConnection;", "Lkotlin/Lazy;", "", "Lrico/com/br/library/bull/socketsdk/domain/IControlConnectionHandler;", "ColorUtilsCompanion", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BullSdk implements IBullSdk {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SocketConfig[] IsEnabledMessage;
    private final Map<TypeChannel, IControlConnectionHandler> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Lazy ColorUtils;

    public BullSdk(SocketConfig... socketConfigArr) {
        Intrinsics.checkNotNullParameter(socketConfigArr, "");
        this.IsEnabledMessage = socketConfigArr;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: rico.com.br.library.bull.socketsdk.BullSdk$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BullSdk.FlutterError(this.FlutterError);
            }
        });
        this.ColorUtils = lazy;
        Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: rico.com.br.library.bull.socketsdk.BullSdk$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BullSdk.IsEnabledMessageCompanion(this.IsEnabledMessage);
            }
        });
        this.IsEnabledMessageCompanion = lazy2;
        this.ColorUtilsCompanion = MapsKt.mapOf(TuplesKt.to(((BullSdkConnection) lazy.getValue()).getIsEnabledMessage(), (BullSdkConnection) lazy.getValue()), TuplesKt.to(((BullSdkConnection) lazy2.getValue()).getIsEnabledMessage(), (BullSdkConnection) lazy2.getValue()));
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IBullSdk
    public final Observable<ConnectionStateResult> FlutterError(TypeChannel... p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Observable<ConnectionStateResult> observableEmpty = Observable.empty();
        for (final TypeChannel typeChannel : p0) {
            Observable<ConnectionState> observableColorUtilsCompanion = ((IControlConnectionHandler) MapsKt.getValue(this.ColorUtilsCompanion, typeChannel)).ColorUtilsCompanion();
            final Function1 function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.BullSdk$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BullSdk.IsEnabledMessageCompanion(typeChannel, (ConnectionState) obj);
                }
            };
            observableEmpty = observableEmpty.mergeWith(observableColorUtilsCompanion.map(new Function() { // from class: rico.com.br.library.bull.socketsdk.BullSdk$$ExternalSyntheticLambda1
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return BullSdk.IsEnabledMessageCompanion(function1, obj);
                }
            }));
        }
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "");
        return observableEmpty;
    }

    private final SocketConfig ColorUtils(SocketEnvironment.ChannelType... p0) {
        SocketConfig socketConfig;
        SocketConfig[] socketConfigArr = this.IsEnabledMessage;
        if (socketConfigArr.length == 0) {
            throw new InvalidParameterException();
        }
        if (socketConfigArr.length == 1) {
            return (SocketConfig) ArraysKt.first(socketConfigArr);
        }
        int length = socketConfigArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                socketConfig = null;
                break;
            }
            SocketConfig socketConfig2 = socketConfigArr[i];
            if (ArraysKt.contains(p0, socketConfig2.IsEnabledMessage.getType())) {
                socketConfig = socketConfig2;
                break;
            }
            i++;
        }
        if (socketConfig != null) {
            return socketConfig;
        }
        throw new InvalidParameterException();
    }

    @Override // rico.com.br.library.bull.socketsdk.domain.IBullSdk
    public final List<ConnectionResult> IsEnabledMessageCompanion(TypeChannel... p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList(p0.length);
        for (TypeChannel typeChannel : p0) {
            arrayList.add(new ConnectionResult(typeChannel, ((IControlConnectionHandler) MapsKt.getValue(this.ColorUtilsCompanion, typeChannel)).FlutterError(), null, 4, null));
        }
        return arrayList;
    }

    public static /* synthetic */ ConnectionResult IsEnabledMessage(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (ConnectionResult) function1.invoke(obj);
    }

    public static /* synthetic */ EventResult ColorUtils(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (EventResult) function1.invoke(obj);
    }

    public static /* synthetic */ ConnectionStateResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (ConnectionStateResult) function1.invoke(obj);
    }

    public static /* synthetic */ ConnectionResult ColorUtilsCompanion(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (ConnectionResult) function1.invoke(obj);
    }

    public static /* synthetic */ BullSdkConnection FlutterError(BullSdk bullSdk) {
        Intrinsics.checkNotNullParameter(bullSdk, "");
        return new BullSdkConnection(bullSdk.ColorUtils(SocketEnvironment.ChannelType.QUOTE, SocketEnvironment.ChannelType.ALL), TypeChannel.QUOTE);
    }

    public static /* synthetic */ ConnectionStateResult IsEnabledMessageCompanion(TypeChannel typeChannel, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(connectionState, "");
        return new ConnectionStateResult(typeChannel, connectionState);
    }

    public static /* synthetic */ EventResult ColorUtils(TypeChannel typeChannel, EventResult eventResult) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(eventResult, "");
        eventResult.setTypeChannel(typeChannel);
        return eventResult;
    }

    public static /* synthetic */ ConnectionResult FlutterError(TypeChannel typeChannel, ConnectionResult connectionResult) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        return new ConnectionResult(typeChannel, connectionResult.getConnected(), connectionResult.getServerName());
    }

    public static /* synthetic */ ConnectionResult ColorUtilsCompanion(TypeChannel typeChannel, ConnectionResult connectionResult) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        return new ConnectionResult(typeChannel, connectionResult.getConnected(), connectionResult.getServerName());
    }

    public static /* synthetic */ BullSdkConnection IsEnabledMessageCompanion(BullSdk bullSdk) {
        Intrinsics.checkNotNullParameter(bullSdk, "");
        return new BullSdkConnection(bullSdk.ColorUtils(SocketEnvironment.ChannelType.TRADE, SocketEnvironment.ChannelType.ALL), TypeChannel.ORDER);
    }
}
