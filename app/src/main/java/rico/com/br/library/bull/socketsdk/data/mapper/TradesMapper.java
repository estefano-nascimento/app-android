package rico.com.br.library.bull.socketsdk.data.mapper;

import com.google.protobuf.InvalidProtocolBufferException;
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
import rico.com.br.library.bull.socketsdk.data.model.Trade;
import rico.com.br.library.bull.socketsdk.extentions.DoubleExtentionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;
import rico.com.br.library.model.TradeEntityKeyPairOuterClass;
import rico.com.br.library.model.TradesPublicationOuterClass;
import rico.com.br.library.model.TradesRequestOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/TradesMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TradesMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEEP_DEFAULT = 50;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00040\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/TradesMapper$Companion;", "", "<init>", "()V", "", "", "stocks", "", "isTcp", "", "deep", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/util/List;ZLjava/lang/Integer;)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "DEEP_DEFAULT", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SocketRequestMapper request$default(Companion companion, List list, boolean z, Integer num, int i, Object obj) {
            if ((i & 4) != 0) {
                num = 50;
            }
            return companion.request(list, z, num);
        }

        public final SocketRequestMapper request(List<String> stocks, boolean isTcp, Integer deep) {
            return new Request(stocks, false, isTcp, deep, 2, null);
        }

        public final SocketRequestResponseMapper<List<Trade>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Trade> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/TradesMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "", "stocks", "", "streamable", "isTcp", "", "deepTrade", "<init>", "(Ljava/util/List;ZZLjava/lang/Integer;)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "isValid", "()Z", "Ljava/util/List;", "Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final Integer deepTrade;
        private final List<String> stocks;

        public /* synthetic */ Request(List list, boolean z, boolean z2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? true : z, z2, num);
        }

        public Request(List<String> list, boolean z, boolean z2, Integer num) {
            super(MessageType.MediaBrowserCompatMediaBrowserServiceCallbackImpl, z, z2);
            this.stocks = list;
            this.deepTrade = num;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            TradesRequestOuterClass.TradesRequest.Builder builderNewBuilder = TradesRequestOuterClass.TradesRequest.newBuilder();
            Integer num = this.deepTrade;
            builderNewBuilder.ColorUtilsCompanion(num != null ? num.intValue() : 50);
            builderNewBuilder.IsEnabledMessageCompanion(this.stocks);
            baseRequest.ColorUtils(builderNewBuilder.build());
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final boolean isValid() {
            return this.stocks != null;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/TradesMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "", "isValid", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends Trade>> {
        public Response() {
            super(MessageType.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends Trade> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<TradeEntityKeyPairOuterClass.TradeEntityKeyPair> tradesList = responseBase.getTradesResponse().getTradesList();
            Intrinsics.checkNotNullExpressionValue(tradesList, "");
            List<TradeEntityKeyPairOuterClass.TradeEntityKeyPair> list = tradesList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TradeEntityKeyPairOuterClass.TradeEntityKeyPair tradeEntityKeyPair : list) {
                String key = tradeEntityKeyPair.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "");
                double price = tradeEntityKeyPair.getValue().getPrice();
                double qty = tradeEntityKeyPair.getValue().getQty();
                String buyer = tradeEntityKeyPair.getValue().getBuyer();
                Intrinsics.checkNotNullExpressionValue(buyer, "");
                String seller = tradeEntityKeyPair.getValue().getSeller();
                Intrinsics.checkNotNullExpressionValue(seller, "");
                Trade trade = new Trade(key, price, qty, buyer, seller, tradeEntityKeyPair.getValue().getTradeTimeUnix(), tradeEntityKeyPair.getValue().getTradeVolume());
                String loggerTag = getLoggerTag();
                StringBuilder sb = new StringBuilder("[");
                sb.append(loggerTag);
                sb.append("|Trade]: ");
                sb.append(trade);
                SocketLogKt.IsEnabledMessage(sb.toString(), 9, 0, 4);
                arrayList.add(trade);
            }
            return arrayList;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(List<Trade> data) {
            if (data != null) {
                return !data.isEmpty();
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/TradesMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/Trade;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Trade> {
        public Publication() {
            super(MessageType.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Trade parseData(byte[] data) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(data, "");
            TradesPublicationOuterClass.TradesPublication from = TradesPublicationOuterClass.TradesPublication.parseFrom(data);
            String stock = from.getStock();
            Intrinsics.checkNotNullExpressionValue(stock, "");
            double price = from.getTrade().getPrice();
            double qty = from.getTrade().getQty();
            String buyer = from.getTrade().getBuyer();
            Intrinsics.checkNotNullExpressionValue(buyer, "");
            String seller = from.getTrade().getSeller();
            Intrinsics.checkNotNullExpressionValue(seller, "");
            Trade trade = new Trade(stock, price, qty, buyer, seller, from.getTrade().getTradeTimeUnix(), from.getTrade().getTradeVolume());
            String loggerTag = getLoggerTag();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|Trade]: ");
            sb.append(trade);
            SocketLogKt.IsEnabledMessage(sb.toString(), 9, 0, 4);
            return trade;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(Trade data) {
            return DoubleExtentionKt.FlutterError(data != null ? Double.valueOf(data.getPrice()) : null);
        }
    }
}
