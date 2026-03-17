package rico.com.br.library.bull.socketsdk.data.mapper;

import br.com.rico.mobile.modules.shared.websocket.data.protoenum.Action;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.UnitBaseMapper;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.SubscriberRequestOuterClass;
import rico.com.br.library.model.SubscribersOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/UnsubscribeMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnsubscribeMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/UnsubscribeMapper$Companion;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "requestType", "", "", "stocks", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/util/List;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(MessageType requestType, List<String> stocks, boolean isTcp) {
            Intrinsics.checkNotNullParameter(requestType, "");
            return new Request(requestType, stocks, isTcp);
        }

        public final SocketRequestResponseMapper<Unit> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/UnsubscribeMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "requestType", "", "", "stocks", "", "isTcp", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/util/List;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "isValid", "()Z", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final MessageType requestType;
        private final List<String> stocks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(MessageType messageType, List<String> list, boolean z) {
            super(MessageType.MediaBrowserCompatMediaBrowserImplBase6, false, z);
            Intrinsics.checkNotNullParameter(messageType, "");
            this.requestType = messageType;
            this.stocks = list;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            SubscribersOuterClass.Subscribers.Builder builderNewBuilder = SubscribersOuterClass.Subscribers.newBuilder();
            builderNewBuilder.IsEnabledMessage(this.requestType.FlutterError);
            builderNewBuilder.ColorUtils(this.stocks);
            SubscribersOuterClass.Subscribers subscribersBuild = builderNewBuilder.build();
            SubscriberRequestOuterClass.SubscriberRequest.Builder builderNewBuilder2 = SubscriberRequestOuterClass.SubscriberRequest.newBuilder();
            builderNewBuilder2.IsEnabledMessageCompanion(Action.FlutterError.IsEnabledMessageCompanion);
            builderNewBuilder2.FlutterError(subscribersBuild);
            baseRequest.IsEnabledMessage(builderNewBuilder2.build());
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final boolean isValid() {
            return this.stocks != null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/UnsubscribeMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/UnitBaseMapper;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends UnitBaseMapper {
        public Response() {
            super(MessageType.MediaBrowserCompatMediaBrowserImplBase4);
        }
    }
}
