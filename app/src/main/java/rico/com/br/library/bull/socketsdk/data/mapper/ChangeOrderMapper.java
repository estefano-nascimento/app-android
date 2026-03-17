package rico.com.br.library.bull.socketsdk.data.mapper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.UnitBaseMapper;
import rico.com.br.library.bull.socketsdk.data.model.Order;
import rico.com.br.library.bull.socketsdk.data.model.OrderTicket;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.ChangeOrderRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ChangeOrderMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChangeOrderMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ChangeOrderMapper$Companion;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "order", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Lrico/com/br/library/bull/socketsdk/data/model/Order;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(Order order, boolean isTcp) {
            Intrinsics.checkNotNullParameter(order, "");
            return new Request(order, isTcp);
        }

        public final SocketRequestResponseMapper<Unit> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ChangeOrderMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "order", "", "isTcp", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/Order;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Lrico/com/br/library/bull/socketsdk/data/model/Order;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final Order order;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(Order order, boolean z) {
            super(MessageType.WakelockPlusApi, false, z);
            Intrinsics.checkNotNullParameter(order, "");
            this.order = order;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            ChangeOrderRequestOuterClass.ChangeOrderRequest.Builder builderNewBuilder = ChangeOrderRequestOuterClass.ChangeOrderRequest.newBuilder();
            Long clientCode = this.order.getClientCode();
            Intrinsics.checkNotNull(clientCode);
            builderNewBuilder.ColorUtils(clientCode.longValue());
            builderNewBuilder.ColorUtils(this.order.getClOrderID());
            builderNewBuilder.IsEnabledMessage(this.order.getStock());
            builderNewBuilder.IsEnabledMessage(this.order.getSideCode());
            builderNewBuilder.ColorUtilsCompanion(OrderTicket.REGULAR.getCode());
            Double quantity = this.order.getQuantity();
            if (quantity != null) {
                builderNewBuilder.ColorUtilsCompanion(quantity.doubleValue());
            }
            Double maxFloor = this.order.getMaxFloor();
            if (maxFloor != null) {
                builderNewBuilder.ColorUtils(maxFloor.doubleValue());
            }
            Double entryLimitPrice = this.order.getEntryLimitPrice();
            if (entryLimitPrice != null) {
                builderNewBuilder.IsEnabledMessageCompanion(entryLimitPrice.doubleValue());
            }
            baseRequest.ColorUtils(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ChangeOrderMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/UnitBaseMapper;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends UnitBaseMapper {
        public Response() {
            super(MessageType.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }
}
