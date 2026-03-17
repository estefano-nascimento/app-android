package rico.com.br.library.bull.socketsdk.data.mapper;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.OfferBookEntityMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.BookType;
import rico.com.br.library.bull.socketsdk.data.model.OfferBookEntity;
import rico.com.br.library.bull.socketsdk.extentions.BookingEntityExtensionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.OfferBookEntityKeyPairOuterClass;
import rico.com.br.library.model.OfferBookEntityOuterClass;
import rico.com.br.library.model.OfferBookPublicationOuterClass;
import rico.com.br.library.model.OfferBookRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/OfferBookEntityMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OfferBookEntityMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0014\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0018\u00010\u000f0\u0013¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/OfferBookEntityMapper$Companion;", "", "<init>", "()V", "", "", "stocks", "", "deepParam", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/util/List;IZ)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lkotlin/Pair;", "Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SocketRequestMapper request$default(Companion companion, List list, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 50;
            }
            return companion.request(list, i, z);
        }

        public final SocketRequestMapper request(List<String> stocks, int deepParam, boolean isTcp) {
            Intrinsics.checkNotNullParameter(stocks, "");
            return new Request(stocks, deepParam, false, isTcp, 4, null);
        }

        public final SocketRequestResponseMapper<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/OfferBookEntityMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "", "stocks", "", "deepParam", "", "streamable", "isTcp", "<init>", "(Ljava/util/List;IZZ)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Ljava/util/List;", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final int deepParam;
        private final List<String> stocks;

        public /* synthetic */ Request(List list, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, i, (i2 & 4) != 0 ? true : z, z2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(List<String> list, int i, boolean z, boolean z2) {
            super(MessageType.INotificationSideChannelStubProxy, z, z2);
            Intrinsics.checkNotNullParameter(list, "");
            this.stocks = list;
            this.deepParam = i;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            OfferBookRequestOuterClass.OfferBookRequest.Builder builderNewBuilder = OfferBookRequestOuterClass.OfferBookRequest.newBuilder();
            builderNewBuilder.FlutterError(this.stocks);
            builderNewBuilder.ColorUtils(this.deepParam);
            baseRequest.ColorUtilsCompanion(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000e\u001a\u00020\r2 \u0010\n\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/OfferBookEntityMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "Lkotlin/Pair;", "", "Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Lkotlin/Pair;", "", "isValid", "(Lkotlin/Pair;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>> {
        public Response() {
            super(MessageType.INotificationSideChannelStub);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            try {
                List<OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair> offerBookList = responseBase.getOfferBookResponse().getOfferBookList();
                Intrinsics.checkNotNullExpressionValue(offerBookList, "");
                List listEmptyList = CollectionsKt.emptyList();
                Iterator<T> it = offerBookList.iterator();
                while (it.hasNext()) {
                    List list = listEmptyList;
                    List<OfferBookEntityOuterClass.OfferBookEntity> valueList = ((OfferBookEntityKeyPairOuterClass.OfferBookEntityKeyPair) it.next()).getValueList();
                    Intrinsics.checkNotNullExpressionValue(valueList, "");
                    List<OfferBookEntityOuterClass.OfferBookEntity> list2 = valueList;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(BookingEntityExtensionKt.ColorUtilsCompanion((OfferBookEntityOuterClass.OfferBookEntity) it2.next(), (String) null));
                    }
                    listEmptyList = CollectionsKt.plus((Collection) list, (Iterable) arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listEmptyList) {
                    OfferBookEntity offerBookEntity = (OfferBookEntity) obj;
                    if (offerBookEntity.getType() == BookType.BID_BUY || offerBookEntity.getType() == BookType.ASK_SELL) {
                        arrayList2.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList2) {
                    BookType type = ((OfferBookEntity) obj2).getType();
                    Object obj3 = linkedHashMap.get(type);
                    if (obj3 == null) {
                        obj3 = (List) new ArrayList();
                        linkedHashMap.put(type, obj3);
                    }
                    ((List) obj3).add(obj2);
                }
                List listEmptyList2 = (List) linkedHashMap.get(BookType.BID_BUY);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                List listEmptyList3 = (List) linkedHashMap.get(BookType.ASK_SELL);
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                return new Pair<>(listEmptyList2, listEmptyList3);
            } catch (Exception unused) {
                return new Pair<>(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> data) {
            return data != null && (data.getFirst().isEmpty() ^ true) && (data.getSecond().isEmpty() ^ true);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\t\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\u000b2 \u0010\b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/OfferBookEntityMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lkotlin/Pair;", "", "Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "<init>", "()V", "", "data", "parseData", "([B)Lkotlin/Pair;", "", "isValid", "(Lkotlin/Pair;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>>> {
        public Publication() {
            super(MessageType.RemoteActionCompatParcelizer);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Pair<? extends List<? extends OfferBookEntity>, ? extends List<? extends OfferBookEntity>> parseData(byte[] data) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(data, "");
            OfferBookPublicationOuterClass.OfferBookPublication from = OfferBookPublicationOuterClass.OfferBookPublication.parseFrom(data);
            List<OfferBookEntityOuterClass.OfferBookEntity> offerBookEntityList = from.getOfferBookEntityList();
            Intrinsics.checkNotNullExpressionValue(offerBookEntityList, "");
            List<OfferBookEntityOuterClass.OfferBookEntity> list = offerBookEntityList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BookingEntityExtensionKt.ColorUtilsCompanion((OfferBookEntityOuterClass.OfferBookEntity) it.next(), from.getStock()));
            }
            ArrayList arrayList2 = arrayList;
            String loggerTag = getLoggerTag();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|OfferBookEntity]: ");
            sb.append(arrayList2);
            SocketLogKt.IsEnabledMessage(sb.toString(), 8, 0, 4);
            ArrayList arrayList3 = arrayList2;
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
            List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList3);
            CollectionsKt.retainAll(mutableList, new Function1() { // from class: rico.com.br.library.bull.socketsdk.data.mapper.OfferBookEntityMapper$Publication$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OfferBookEntityMapper.Publication.parseData$lambda$1((OfferBookEntity) obj));
                }
            });
            CollectionsKt.retainAll(mutableList2, new Function1() { // from class: rico.com.br.library.bull.socketsdk.data.mapper.OfferBookEntityMapper$Publication$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OfferBookEntityMapper.Publication.parseData$lambda$2((OfferBookEntity) obj));
                }
            });
            String loggerTag2 = getLoggerTag();
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(loggerTag2);
            sb2.append("|Booking]: ");
            sb2.append(arrayList2);
            SocketLogKt.IsEnabledMessage(sb2.toString(), 10, 0, 4);
            return new Pair<>(mutableList, mutableList2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parseData$lambda$1(OfferBookEntity offerBookEntity) {
            Intrinsics.checkNotNullParameter(offerBookEntity, "");
            return offerBookEntity.getType() == BookType.BID_BUY;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parseData$lambda$2(OfferBookEntity offerBookEntity) {
            Intrinsics.checkNotNullParameter(offerBookEntity, "");
            return offerBookEntity.getType() == BookType.ASK_SELL;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> data) {
            if (data != null) {
                return (data.getFirst().isEmpty() ^ true) || (data.getSecond().isEmpty() ^ true);
            }
            return false;
        }
    }
}
