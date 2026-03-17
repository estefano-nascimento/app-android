package rico.com.br.library.bull.socketsdk.data.mapper;

import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.UnitBaseMapper;
import rico.com.br.library.bull.socketsdk.data.model.OrderRequest;
import rico.com.br.library.bull.socketsdk.data.model.StrategyExecution;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.NewOrderRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/NewOrderMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewOrderMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/NewOrderMapper$Companion;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "newOrder", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(OrderRequest newOrder, boolean isTcp) {
            Intrinsics.checkNotNullParameter(newOrder, "");
            return new Request(newOrder, isTcp);
        }

        public final SocketRequestResponseMapper<Unit> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/NewOrderMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "newOrder", "", "isTcp", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private static final int TYPE_STOP_DEFAULT = 49;
        private final OrderRequest newOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(OrderRequest orderRequest, boolean z) {
            super(MessageType.ITrustedWebActivityServiceStub, false, z);
            Intrinsics.checkNotNullParameter(orderRequest, "");
            this.newOrder = orderRequest;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            NewOrderRequestOuterClass.NewOrderRequest.Builder builderNewBuilder = NewOrderRequestOuterClass.NewOrderRequest.newBuilder();
            OrderRequest orderRequest = this.newOrder;
            builderNewBuilder.IsEnabledMessage(orderRequest.getStock());
            builderNewBuilder.ColorUtils(orderRequest.getSide().getCode());
            builderNewBuilder.IsEnabledMessageCompanion(orderRequest.getModule().getCode());
            builderNewBuilder.Messages_gKt(orderRequest.getTypeStop().getIntCode());
            builderNewBuilder.IsEnabledMessage(orderRequest.getOrderTicket().getCode());
            builderNewBuilder.ToggleMessageCompanion(orderRequest.getTimeInForce().getCode());
            builderNewBuilder.FlutterError(orderRequest.getClientCode());
            Double quantity = orderRequest.getQuantity();
            if (quantity != null) {
                builderNewBuilder.ColorUtilsCompanion(quantity.doubleValue());
            }
            Double entryLimitPrice = orderRequest.getEntryLimitPrice();
            if (entryLimitPrice != null) {
                builderNewBuilder.FlutterError(entryLimitPrice.doubleValue());
            }
            Double entryTriggerPrice = orderRequest.getEntryTriggerPrice();
            if (entryTriggerPrice != null) {
                builderNewBuilder.ColorUtils(entryTriggerPrice.doubleValue());
            }
            Double stopLimitPrice = orderRequest.getStopLimitPrice();
            if (stopLimitPrice != null) {
                builderNewBuilder.Messages_gKt(stopLimitPrice.doubleValue());
            }
            Double stopTriggerPrice = orderRequest.getStopTriggerPrice();
            if (stopTriggerPrice != null) {
                builderNewBuilder.WakelockPlusApi(stopTriggerPrice.doubleValue());
            }
            Double reductionLimitPrice = orderRequest.getReductionLimitPrice();
            if (reductionLimitPrice != null) {
                builderNewBuilder.WakelockPlusApiCompanion(reductionLimitPrice.doubleValue());
            }
            Double reductionTriggerPrice = orderRequest.getReductionTriggerPrice();
            if (reductionTriggerPrice != null) {
                builderNewBuilder.ToggleMessageCompanion(reductionTriggerPrice.doubleValue());
            }
            Double objectiveLimitPrice = orderRequest.getObjectiveLimitPrice();
            if (objectiveLimitPrice != null) {
                builderNewBuilder.IsEnabledMessageCompanion(objectiveLimitPrice.doubleValue());
            }
            Double objectiveTriggerPrice = orderRequest.getObjectiveTriggerPrice();
            if (objectiveTriggerPrice != null) {
                builderNewBuilder.IsEnabledMessage(objectiveTriggerPrice.doubleValue());
            }
            Double reductionQuantity = orderRequest.getReductionQuantity();
            if (reductionQuantity != null) {
                builderNewBuilder.ToggleMessage(reductionQuantity.doubleValue());
            }
            StrategyExecution executionType = orderRequest.getExecutionType();
            if (executionType != null) {
                builderNewBuilder.ColorUtilsCompanion(executionType.getCode());
            }
            Date validityDateUnix = orderRequest.getValidityDateUnix();
            if (validityDateUnix != null) {
                builderNewBuilder.ColorUtilsCompanion(validityDateUnix.getTime());
            }
            if (orderRequest.getComponentId() != null) {
                builderNewBuilder.ColorUtils(orderRequest.getComponentId());
            }
            Boolean skipCheckAuthorizerSuitability = orderRequest.getSkipCheckAuthorizerSuitability();
            if (skipCheckAuthorizerSuitability != null) {
                builderNewBuilder.ColorUtilsCompanion(skipCheckAuthorizerSuitability.booleanValue());
            }
            Boolean customByPassIntention = orderRequest.getCustomByPassIntention();
            if (customByPassIntention != null) {
                builderNewBuilder.IsEnabledMessage(customByPassIntention.booleanValue());
            }
            baseRequest.FlutterError(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/NewOrderMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/UnitBaseMapper;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends UnitBaseMapper {
        public Response() {
            super(MessageType.ITrustedWebActivityService_Parcel);
        }
    }
}
