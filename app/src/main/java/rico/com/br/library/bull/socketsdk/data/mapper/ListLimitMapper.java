package rico.com.br.library.bull.socketsdk.data.mapper;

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
import rico.com.br.library.bull.socketsdk.data.model.Limit;
import rico.com.br.library.bull.socketsdk.extentions.LimitEntityExtensionsKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.LimitEntityOuterClass;
import rico.com.br.library.model.LimitPublicationOuterClass;
import rico.com.br.library.model.ListLimitEntityKeyPairOuterClass;
import rico.com.br.library.model.ListLimitRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListLimitMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ListLimitMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0011¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListLimitMapper$Companion;", "", "<init>", "()V", "", "codUser", "", "streamable", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/lang/Integer;ZZ)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SocketRequestMapper request$default(Companion companion, Integer num, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.request(num, z, z2);
        }

        public final SocketRequestMapper request(Integer codUser, boolean streamable, boolean isTcp) {
            return new Request(codUser, streamable, isTcp);
        }

        public final SocketRequestResponseMapper<List<Limit>> response() {
            return new Response();
        }

        public final SocketPublicationMapper<Limit> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListLimitMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "codUser", "", "streamable", "isTcp", "<init>", "(Ljava/lang/Integer;ZZ)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Ljava/lang/Integer;", "getCodUser", "()Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final Integer codUser;

        public Request(Integer num, boolean z, boolean z2) {
            super(MessageType.IPostMessageService_Parcel, z, z2);
            this.codUser = num;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            ListLimitRequestOuterClass.ListLimitRequest.Builder builderNewBuilder = ListLimitRequestOuterClass.ListLimitRequest.newBuilder();
            Integer num = this.codUser;
            if (num != null) {
                builderNewBuilder.IsEnabledMessageCompanion(num.intValue());
            }
            baseRequest.IsEnabledMessageCompanion(builderNewBuilder.build());
        }

        public final Integer getCodUser() {
            return this.codUser;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListLimitMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/util/List;", "", "isValid", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<List<? extends Limit>> {
        public Response() {
            super(MessageType.ITrustedWebActivityService);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final List<? extends Limit> parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            List<? extends ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder> limitsOrBuilderList = responseBase.getListLimitResponse().getLimitsOrBuilderList();
            Intrinsics.checkNotNullExpressionValue(limitsOrBuilderList, "");
            List<? extends Limit> listEmptyList = CollectionsKt.emptyList();
            Iterator<T> it = limitsOrBuilderList.iterator();
            while (it.hasNext()) {
                LimitEntityOuterClass.LimitEntity value = ((ListLimitEntityKeyPairOuterClass.ListLimitEntityKeyPairOrBuilder) it.next()).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "");
                listEmptyList = CollectionsKt.plus((Collection<? extends Limit>) listEmptyList, LimitEntityExtensionsKt.IsEnabledMessage(value));
            }
            return listEmptyList;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(List<Limit> data) {
            if (data != null) {
                return !data.isEmpty();
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/ListLimitMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/Limit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<Limit> {
        public Publication() {
            super(MessageType.IPostMessageService);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final Limit parseData(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "");
            LimitEntityOuterClass.LimitEntity limit = LimitPublicationOuterClass.LimitPublication.parseFrom(data).getLimit();
            Intrinsics.checkNotNullExpressionValue(limit, "");
            return LimitEntityExtensionsKt.IsEnabledMessage(limit);
        }
    }
}
