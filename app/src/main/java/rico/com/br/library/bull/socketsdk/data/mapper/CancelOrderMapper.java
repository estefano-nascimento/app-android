package rico.com.br.library.bull.socketsdk.data.mapper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.UnitBaseMapper;
import rico.com.br.library.bull.socketsdk.data.model.OrderTicket;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.CancelOrderRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/CancelOrderMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancelOrderMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/CancelOrderMapper$Companion;", "", "<init>", "()V", "", "codUser", "", "orderId", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "orderTicket", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(int codUser, String orderId, OrderTicket orderTicket, boolean isTcp) {
            Intrinsics.checkNotNullParameter(orderId, "");
            Intrinsics.checkNotNullParameter(orderTicket, "");
            return new Request(codUser, orderId, orderTicket, isTcp);
        }

        public final SocketRequestResponseMapper<Unit> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/CancelOrderMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "codUser", "", "orderId", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "orderTicketObj", "", "isTcp", "<init>", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "I", "Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final int codUser;
        private final String orderId;
        private final OrderTicket orderTicketObj;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(int i, String str, OrderTicket orderTicket, boolean z) {
            super(MessageType.ColorUtils, false, z);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(orderTicket, "");
            this.codUser = i;
            this.orderId = str;
            this.orderTicketObj = orderTicket;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            CancelOrderRequestOuterClass.CancelOrderRequest.Builder builderNewBuilder = CancelOrderRequestOuterClass.CancelOrderRequest.newBuilder();
            builderNewBuilder.IsEnabledMessageCompanion(this.codUser);
            builderNewBuilder.IsEnabledMessage(this.orderTicketObj.getCode());
            builderNewBuilder.ColorUtilsCompanion(this.orderId);
            builderNewBuilder.IsEnabledMessage("HISTORY");
            baseRequest.ColorUtilsCompanion(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/CancelOrderMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/UnitBaseMapper;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends UnitBaseMapper {
        public Response() {
            super(MessageType.Messages_gKt);
        }
    }
}
