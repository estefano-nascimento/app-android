package rico.com.br.library.bull.socketsdk.data.mapper;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;
import rico.com.br.library.model.SearchStockRequestOuterClass;
import rico.com.br.library.model.StockSummaryOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/SearchStockMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchStockMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/SearchStockMapper$Companion;", "", "<init>", "()V", "", "symbol", "", "currentPage", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/lang/String;IZ)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SocketRequestMapper request$default(Companion companion, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return companion.request(str, i, z);
        }

        public final SocketRequestMapper request(String symbol, int currentPage, boolean isTcp) {
            Intrinsics.checkNotNullParameter(symbol, "");
            return new Request(symbol, currentPage, isTcp);
        }

        public final SocketRequestResponseMapper<List<SymbolSearch>> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/SearchStockMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "symbol", "", "currentPage", "", "isTcp", "<init>", "(Ljava/lang/String;IZ)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Ljava/lang/String;", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final int currentPage;
        private final String symbol;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(String str, int i, boolean z) {
            super(MessageType.MediaBrowserCompatMediaBrowserImplApi214, false, z);
            Intrinsics.checkNotNullParameter(str, "");
            this.symbol = str;
            this.currentPage = i;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            SearchStockRequestOuterClass.SearchStockRequest.Builder builderNewBuilder = SearchStockRequestOuterClass.SearchStockRequest.newBuilder();
            builderNewBuilder.FlutterError(this.symbol);
            builderNewBuilder.IsEnabledMessageCompanion(this.currentPage);
            builderNewBuilder.IsEnabledMessageCompanion();
            baseRequest.ColorUtils(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/SearchStockMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "defaultData", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends SymbolSearch>> {
        public Response() {
            super(MessageType.MediaBrowserCompatMediaBrowserImplApi212);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends SymbolSearch> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<StockSummaryOuterClass.StockSummary> stocksList = responseBase.getSearchStockResponse().getStocksList();
            Intrinsics.checkNotNullExpressionValue(stocksList, "");
            List<StockSummaryOuterClass.StockSummary> list = stocksList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (StockSummaryOuterClass.StockSummary stockSummary : list) {
                arrayList.add(new SymbolSearch(stockSummary.getStock(), stockSummary.getDescription()));
            }
            return arrayList;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends SymbolSearch> defaultData() {
            return CollectionsKt.emptyList();
        }
    }
}
