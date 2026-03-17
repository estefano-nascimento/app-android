package rico.com.br.library.bull.socketsdk.data.mapper;

import java.util.ArrayList;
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
import rico.com.br.library.bull.socketsdk.data.model.Quote;
import rico.com.br.library.bull.socketsdk.extentions.DoubleExtentionKt;
import rico.com.br.library.bull.socketsdk.extentions.QuoteEntityExtensionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.QuoteEntityKeyPairOuterClass;
import rico.com.br.library.model.QuotePublicationOuterClass;
import rico.com.br.library.model.QuoteRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/QuoteMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuoteMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00040\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0010¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/QuoteMapper$Companion;", "", "<init>", "()V", "", "", "stocks", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/util/List;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(List<String> stocks, boolean isTcp) {
            return new Request(stocks, false, isTcp, 2, null);
        }

        public final SocketRequestResponseMapper<List<Quote>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Quote> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/QuoteMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "", "stocks", "", "streamable", "isTcp", "<init>", "(Ljava/util/List;ZZ)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "isValid", "()Z", "Ljava/util/List;", "getStocks", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final List<String> stocks;

        public /* synthetic */ Request(List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? true : z, z2);
        }

        public Request(List<String> list, boolean z, boolean z2) {
            super(MessageType.AudioAttributesImplBaseParcelizer, z, z2);
            this.stocks = list;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            QuoteRequestOuterClass.QuoteRequest.Builder builderNewBuilder = QuoteRequestOuterClass.QuoteRequest.newBuilder();
            builderNewBuilder.FlutterError(this.stocks);
            baseRequest.ColorUtils(builderNewBuilder.build());
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final boolean isValid() {
            return this.stocks != null;
        }

        public final List<String> getStocks() {
            return this.stocks;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/QuoteMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "", "isValid", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends Quote>> {
        public Response() {
            super(MessageType.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends Quote> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair> quoteList = responseBase.getQuoteResponse().getQuoteList();
            Intrinsics.checkNotNullExpressionValue(quoteList, "");
            ArrayList arrayList = new ArrayList();
            for (Object obj : quoteList) {
                String stock = ((QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair) obj).getValue().getStock();
                Intrinsics.checkNotNullExpressionValue(stock, "");
                if (stock.length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Quote quoteFlutterError = QuoteEntityExtensionKt.FlutterError(((QuoteEntityKeyPairOuterClass.QuoteEntityKeyPair) it.next()).getValue(), true);
                String loggerTag = getLoggerTag();
                StringBuilder sb = new StringBuilder("[");
                sb.append(loggerTag);
                sb.append("|Quote]: ");
                sb.append(quoteFlutterError);
                SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
                arrayList3.add(quoteFlutterError);
            }
            return arrayList3;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(List<Quote> data) {
            if (data != null) {
                return !data.isEmpty();
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/QuoteMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/Quote;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Quote> {
        public Publication() {
            super(MessageType.MediaBrowserCompatConnectionCallback);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Quote parseData(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "");
            Quote quoteFlutterError = QuoteEntityExtensionKt.FlutterError(QuotePublicationOuterClass.QuotePublication.parseFrom(data).getQuote(), false);
            String loggerTag = getLoggerTag();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|Quote]: ");
            sb.append(quoteFlutterError);
            SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
            return quoteFlutterError;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(Quote data) {
            return (data != null && DoubleExtentionKt.FlutterError(data.getValue())) || !((data == null || data.getStatus() == null) && ((data == null || data.getBestBuyQuantity() == null) && ((data == null || data.getBestBuyValue() == null) && ((data == null || data.getBestSellValue() == null) && (data == null || data.getBestSellQuantity() == null)))));
        }
    }
}
