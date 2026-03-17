package rico.com.br.library.bull.socketsdk.data.model;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.OrderOperationRequest;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001e\u001f\u001dB3\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u0082\u0001\u0002 !"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest;", "", "", "", "stocks", "", "clientCode", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "module", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "<init>", "(Ljava/util/List;ILrico/com/br/library/bull/socketsdk/data/model/TradeModule;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)V", "Ljava/util/List;", "getStocks", "()Ljava/util/List;", "I", "getClientCode", "()I", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "getModule", "()Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "setModule", "(Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;)V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "getTimeInForce", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "setTimeInForce", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)V", "Companion", "Reset", "Reverse", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reset;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reverse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OrderOperationRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int clientCode;
    private TradeModule module;
    private final List<String> stocks;
    private OrderTimeInForce timeInForce;

    private OrderOperationRequest(List<String> list, int i, TradeModule tradeModule, OrderTimeInForce orderTimeInForce) {
        this.stocks = list;
        this.clientCode = i;
        this.module = tradeModule;
        this.timeInForce = orderTimeInForce;
    }

    public /* synthetic */ OrderOperationRequest(List list, int i, TradeModule tradeModule, OrderTimeInForce orderTimeInForce, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, (i2 & 4) != 0 ? TradeModule.SWING_TRADE : tradeModule, (i2 & 8) != 0 ? OrderTimeInForce.DAY : orderTimeInForce, null);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\n\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reset;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest;", "", "clientCode", "", "", "stocks", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "", "cancelPendingOrders", "<init>", "(ILjava/util/List;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Z)V", "Z", "getCancelPendingOrders", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Reset extends OrderOperationRequest {
        private final boolean cancelPendingOrders;

        public /* synthetic */ Reset(int i, List list, OrderTimeInForce orderTimeInForce, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, list, orderTimeInForce, (i2 & 8) != 0 ? false : z);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reset(int i, List<String> list, OrderTimeInForce orderTimeInForce, boolean z) {
            super(list, i, null, orderTimeInForce, 4, null);
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
            this.cancelPendingOrders = z;
        }

        public final boolean getCancelPendingOrders() {
            return this.cancelPendingOrders;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reverse;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest;", "", "clientCode", "", "", "stocks", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "<init>", "(ILjava/util/List;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Reverse extends OrderOperationRequest {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reverse(int i, List<String> list, OrderTimeInForce orderTimeInForce) {
            super(list, i, null, orderTimeInForce, 4, null);
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Companion;", "", "<init>", "()V", "", "clientCode", "", "", "stocks", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "", "cancelPendingOrders", "Lkotlin/Function1;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest;", "", "Lkotlin/ExtensionFunctionType;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reset;", "reset", "(ILjava/util/List;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;ZLkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reset;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reverse;", "reverse", "(ILjava/util/List;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Lkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reverse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Reset reset$default(Companion companion, int i, List list, OrderTimeInForce orderTimeInForce, boolean z, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.data.model.OrderOperationRequest$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OrderOperationRequest.Companion.reset$lambda$0((OrderOperationRequest) obj2);
                    }
                };
            }
            return companion.reset(i, list, orderTimeInForce, z2, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit reset$lambda$0(OrderOperationRequest orderOperationRequest) {
            Intrinsics.checkNotNullParameter(orderOperationRequest, "");
            return Unit.INSTANCE;
        }

        public final Reset reset(int clientCode, List<String> stocks, OrderTimeInForce timeInForce, boolean cancelPendingOrders, Function1<? super OrderOperationRequest, Unit> build) {
            Intrinsics.checkNotNullParameter(stocks, "");
            Intrinsics.checkNotNullParameter(timeInForce, "");
            Intrinsics.checkNotNullParameter(build, "");
            Reset reset = new Reset(clientCode, stocks, timeInForce, cancelPendingOrders);
            build.invoke(reset);
            return reset;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Reverse reverse$default(Companion companion, int i, List list, OrderTimeInForce orderTimeInForce, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.data.model.OrderOperationRequest$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OrderOperationRequest.Companion.reverse$lambda$2((OrderOperationRequest.Reverse) obj2);
                    }
                };
            }
            return companion.reverse(i, list, orderTimeInForce, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit reverse$lambda$2(Reverse reverse) {
            Intrinsics.checkNotNullParameter(reverse, "");
            return Unit.INSTANCE;
        }

        public final Reverse reverse(int clientCode, List<String> stocks, OrderTimeInForce timeInForce, Function1<? super Reverse, Unit> build) {
            Intrinsics.checkNotNullParameter(stocks, "");
            Intrinsics.checkNotNullParameter(timeInForce, "");
            Intrinsics.checkNotNullParameter(build, "");
            Reverse reverse = new Reverse(clientCode, stocks, timeInForce);
            build.invoke(reverse);
            return reverse;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.timeInForce = orderTimeInForce;
    }

    public final void setModule(TradeModule tradeModule) {
        Intrinsics.checkNotNullParameter(tradeModule, "");
        this.module = tradeModule;
    }

    public final OrderTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final List<String> getStocks() {
        return this.stocks;
    }

    public final TradeModule getModule() {
        return this.module;
    }

    public final int getClientCode() {
        return this.clientCode;
    }

    public /* synthetic */ OrderOperationRequest(List list, int i, TradeModule tradeModule, OrderTimeInForce orderTimeInForce, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, tradeModule, orderTimeInForce);
    }
}
