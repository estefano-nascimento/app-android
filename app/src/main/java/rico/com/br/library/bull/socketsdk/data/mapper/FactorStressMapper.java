package rico.com.br.library.bull.socketsdk.data.mapper;

import com.google.protobuf.InvalidProtocolBufferException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.FactorStress;
import rico.com.br.library.bull.socketsdk.extentions.FactorStressEntityExtensionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.FactorStressPublicationOuterClass;
import rico.com.br.library.model.FactorStressRequestOuterClass;
import rico.com.br.library.model.FactorStressResponseOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/FactorStressMapper;", "", "<init>", "()V", "Companion", "Request", "Response", "Publication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FactorStressMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/FactorStressMapper$Companion;", "", "<init>", "()V", "", "stock", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/lang/String;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "publication", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(String stock, boolean isTcp) {
            Intrinsics.checkNotNullParameter(stock, "");
            return new Request(stock, isTcp);
        }

        public final SocketRequestResponseMapper<FactorStress> response() {
            return new Response();
        }

        public final SocketPublicationMapper<FactorStress> publication() {
            return new Publication();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/FactorStressMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "stocks", "", "isTcp", "<init>", "(Ljava/lang/String;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "isValid", "()Z", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final String stocks;

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final boolean isValid() {
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(String str, boolean z) {
            super(MessageType.ICustomTabsCallbackStub, false, z);
            Intrinsics.checkNotNullParameter(str, "");
            this.stocks = str;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            FactorStressRequestOuterClass.FactorStressRequest.Builder builderNewBuilder = FactorStressRequestOuterClass.FactorStressRequest.newBuilder();
            builderNewBuilder.IsEnabledMessageCompanion(this.stocks);
            baseRequest.FlutterError(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/FactorStressMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<FactorStress> {
        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(FactorStress data) {
            return true;
        }

        public Response() {
            super(MessageType.ICustomTabsServiceDefault);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final FactorStress parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            FactorStressResponseOuterClass.FactorStressResponse factorStressResponse = responseBase.getFactorStressResponse();
            Intrinsics.checkNotNullExpressionValue(factorStressResponse, "");
            return FactorStressEntityExtensionKt.IsEnabledMessage(factorStressResponse);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/FactorStressMapper$Publication;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "<init>", "()V", "", "data", "parseData", "([B)Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publication extends SocketPublicationBaseMapper<FactorStress> {
        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(FactorStress data) {
            return true;
        }

        public Publication() {
            super(MessageType.ICustomTabsCallbackDefault);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketPublicationBaseMapper
        public final FactorStress parseData(byte[] data) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(data, "");
            FactorStressPublicationOuterClass.FactorStressPublication from = FactorStressPublicationOuterClass.FactorStressPublication.parseFrom(data);
            Intrinsics.checkNotNullExpressionValue(from, "");
            return FactorStressEntityExtensionKt.IsEnabledMessageCompanion(from);
        }
    }
}
