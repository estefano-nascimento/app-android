package rico.com.br.library.bull.socketsdk.data.mapper;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.Order;
import rico.com.br.library.bull.socketsdk.extentions.OrderEntityExtensionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.ListOrdersRequestOuterClass;
import rico.com.br.library.model.OrderEntityOuterClass;
import rico.com.br.library.model.OrderPublicationOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListOrderEntityMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ListOrderEntityMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0010¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListOrderEntityMapper$Companion;", "", "<init>", "()V", "", "userCode", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/lang/Integer;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SocketRequestMapper request$default(Companion companion, Integer num, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            return companion.request(num, z);
        }

        public final SocketRequestMapper request(Integer userCode, boolean isTcp) {
            return new Request(userCode, isTcp);
        }

        public final SocketRequestResponseMapper<List<Order>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Order> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListOrderEntityMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "userCode", "", "isTcp", "<init>", "(Ljava/lang/Integer;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final Integer userCode;

        public Request(Integer num, boolean z) {
            super(MessageType.ITrustedWebActivityServiceDefault, true, z);
            this.userCode = num;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            ListOrdersRequestOuterClass.ListOrdersRequest.Builder builderNewBuilder = ListOrdersRequestOuterClass.ListOrdersRequest.newBuilder();
            if (this.userCode != null) {
                builderNewBuilder.IsEnabledMessage(r1.intValue());
            }
            baseRequest.ColorUtils(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListOrderEntityMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "", "isValid", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends Order>> {
        public Response() {
            super(MessageType.ITrustedWebActivityCallbackStub);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends Order> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<OrderEntityOuterClass.OrderEntity> orderEntityList = responseBase.getListOrdersResponse().getOrderEntityList();
            Intrinsics.checkNotNullExpressionValue(orderEntityList, "");
            ArrayList arrayList = new ArrayList();
            for (Object obj : orderEntityList) {
                String stock = ((OrderEntityOuterClass.OrderEntity) obj).getStock();
                Intrinsics.checkNotNullExpressionValue(stock, "");
                if (stock.length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList<OrderEntityOuterClass.OrderEntity> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (OrderEntityOuterClass.OrderEntity orderEntity : arrayList2) {
                Intrinsics.checkNotNull(orderEntity);
                Order orderIsEnabledMessage = OrderEntityExtensionKt.IsEnabledMessage(orderEntity);
                String loggerTag = getLoggerTag();
                StringBuilder sb = new StringBuilder("[");
                sb.append(loggerTag);
                sb.append("|Order]: ");
                sb.append(orderIsEnabledMessage);
                SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
                arrayList3.add(orderIsEnabledMessage);
            }
            return arrayList3;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(List<Order> data) {
            if (data != null) {
                return !data.isEmpty();
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListOrderEntityMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/Order;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/Order;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Order> {
        public Publication() {
            super(MessageType.AudioAttributesImplApi21Parcelizer);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Order parseData(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "");
            OrderEntityOuterClass.OrderEntity order = OrderPublicationOuterClass.OrderPublication.parseFrom(data).getOrder();
            Intrinsics.checkNotNullExpressionValue(order, "");
            Order orderIsEnabledMessage = OrderEntityExtensionKt.IsEnabledMessage(order);
            String loggerTag = getLoggerTag();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|Order]: ");
            sb.append(orderIsEnabledMessage);
            SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
            return orderIsEnabledMessage;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(Order data) {
            return (data != null ? data.getStock() : null) != null;
        }
    }
}
