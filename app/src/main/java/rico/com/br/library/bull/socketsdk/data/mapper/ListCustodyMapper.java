package rico.com.br.library.bull.socketsdk.data.mapper;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import rico.com.br.library.bull.socketsdk.data.model.Custody;
import rico.com.br.library.bull.socketsdk.data.model.Exchange;
import rico.com.br.library.bull.socketsdk.data.model.TradeModule;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.CustodyEntityOuterClass;
import rico.com.br.library.model.ListCustodyPublicationOuterClass;
import rico.com.br.library.model.ListCustodyRequestOuterClass;
import rico.com.br.library.model.ListCustodyResponseOuterClass;
import rico.com.br.library.model.ListCustodyStockResponseOuterClass;
import rico.com.br.library.model.ListCustodyTypeTradeResponseOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListCustodyMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ListCustodyMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListCustodyMapper$Companion;", "", "<init>", "()V", "", "userCode", "", "stock", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(JLjava/lang/String;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "Lrico/com/br/library/model/CustodyEntityOuterClass$CustodyEntity;", "custodyEntity", "mapCustody", "(Lrico/com/br/library/model/CustodyEntityOuterClass$CustodyEntity;)Lrico/com/br/library/bull/socketsdk/data/model/Custody;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(long userCode, String stock, boolean isTcp) {
            Intrinsics.checkNotNullParameter(stock, "");
            return new Request(userCode, stock, isTcp);
        }

        public final SocketRequestResponseMapper<List<Custody>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Custody> publication() {
            return new Publication();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Custody mapCustody(CustodyEntityOuterClass.CustodyEntity custodyEntity) {
            long clientCode = custodyEntity.getClientCode();
            String stock = custodyEntity.getStock();
            Intrinsics.checkNotNullExpressionValue(stock, "");
            TradeModule value = TradeModule.INSTANCE.getValue(custodyEntity.getModule());
            Exchange value2 = Exchange.INSTANCE.getValue(custodyEntity.getExchange());
            double quantity = custodyEntity.getQuantity();
            long availableQuantity = custodyEntity.getAvailableQuantity();
            double average = custodyEntity.getAverage();
            double bTCQuantity = custodyEntity.getBTCQuantity();
            return new Custody(clientCode, stock, value2, value, quantity, custodyEntity.getGainLoss(), custodyEntity.getGainLossReported(), custodyEntity.getGainLossProjected(), average, custodyEntity.getOpeningQuantity(), availableQuantity, bTCQuantity, custodyEntity.getTotalQuantity(), custodyEntity.getProjectedQuantity());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListCustodyMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "userCode", "", "stock", "", "isTcp", "<init>", "(JLjava/lang/String;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "J", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final String stock;
        private final long userCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(long j, String str, boolean z) {
            super(MessageType.IPostMessageServiceStubProxy, false, z);
            Intrinsics.checkNotNullParameter(str, "");
            this.userCode = j;
            this.stock = str;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            ListCustodyRequestOuterClass.ListCustodyRequest.Builder builderNewBuilder = ListCustodyRequestOuterClass.ListCustodyRequest.newBuilder();
            builderNewBuilder.ColorUtilsCompanion(this.userCode);
            builderNewBuilder.ColorUtilsCompanion(this.stock);
            baseRequest.ColorUtils(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListCustodyMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "", "isValid", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends Custody>> {
        public Response() {
            super(MessageType.ITrustedWebActivityCallback);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends Custody> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<? extends ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder> itemsOrBuilderList = responseBase.getListCustodyMainResponse().getItemsOrBuilderList();
            Intrinsics.checkNotNull(itemsOrBuilderList);
            if (!itemsOrBuilderList.isEmpty()) {
                List<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> valueList = ((ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder) CollectionsKt.first((List) itemsOrBuilderList)).getValueList();
                Intrinsics.checkNotNull(valueList);
                if (!valueList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = valueList.iterator();
                    while (it.hasNext()) {
                        List<ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse> valueList2 = ((ListCustodyStockResponseOuterClass.ListCustodyStockResponse) it.next()).getValueList();
                        Intrinsics.checkNotNullExpressionValue(valueList2, "");
                        arrayList.addAll(valueList2);
                    }
                    List listEmptyList = CollectionsKt.emptyList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        listEmptyList = CollectionsKt.plus((Collection<? extends CustodyEntityOuterClass.CustodyEntity>) listEmptyList, ((ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse) it2.next()).getValue());
                    }
                    List list = listEmptyList;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(ListCustodyMapper.INSTANCE.mapCustody((CustodyEntityOuterClass.CustodyEntity) it3.next()));
                    }
                    return arrayList2;
                }
                return CollectionsKt.emptyList();
            }
            return CollectionsKt.emptyList();
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(List<Custody> data) {
            if (data != null) {
                return !data.isEmpty();
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListCustodyMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/Custody;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Custody> {
        public Publication() {
            super(MessageType.ITrustedWebActivityCallbackDefault);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Custody parseData(byte[] data) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(data, "");
            ListCustodyPublicationOuterClass.ListCustodyPublication from = ListCustodyPublicationOuterClass.ListCustodyPublication.parseFrom(data);
            Companion companion = ListCustodyMapper.INSTANCE;
            CustodyEntityOuterClass.CustodyEntity custody = from.getCustody();
            Intrinsics.checkNotNullExpressionValue(custody, "");
            Custody custodyMapCustody = companion.mapCustody(custody);
            String loggerTag = getLoggerTag();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|Quote]: ");
            sb.append(custodyMapCustody);
            SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
            return custodyMapCustody;
        }
    }
}
