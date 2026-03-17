package rico.com.br.library.bull.socketsdk.data.mapper;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.GenioSimulateRequest;
import rico.com.br.library.bull.socketsdk.data.model.GenioSimulateResponse;
import rico.com.br.library.bull.socketsdk.extentions.GenioEntityExtensionsKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.GenioSimulateRequestOuterClass;
import rico.com.br.library.model.GenioSimulateResponseOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/GenioEntityMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GenioEntityMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/GenioEntityMapper$Companion;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;", "genioSimulateRequest", "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(GenioSimulateRequest genioSimulateRequest, boolean isTcp) {
            Intrinsics.checkNotNullParameter(genioSimulateRequest, "");
            return new Request(genioSimulateRequest, isTcp);
        }

        public final SocketRequestResponseMapper<GenioSimulateResponse> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/GenioEntityMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;", "genioSimulateRequest", "", "isTcp", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final GenioSimulateRequest genioSimulateRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(GenioSimulateRequest genioSimulateRequest, boolean z) {
            super(MessageType.ICustomTabsCallback_Parcel, false, z);
            Intrinsics.checkNotNullParameter(genioSimulateRequest, "");
            this.genioSimulateRequest = genioSimulateRequest;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            Intrinsics.checkNotNullParameter(baseRequest, "");
            GenioSimulateRequestOuterClass.GenioSimulateRequest.Builder builderNewBuilder = GenioSimulateRequestOuterClass.GenioSimulateRequest.newBuilder();
            builderNewBuilder.ColorUtils(this.genioSimulateRequest.getAccountId());
            builderNewBuilder.FlutterError(this.genioSimulateRequest.getSymbol());
            builderNewBuilder.IsEnabledMessage(this.genioSimulateRequest.getAmmount());
            builderNewBuilder.ColorUtilsCompanion(this.genioSimulateRequest.getDelta());
            builderNewBuilder.IsEnabledMessage(this.genioSimulateRequest.getTermId());
            baseRequest.ColorUtils(builderNewBuilder.build());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/GenioEntityMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "", "isValid", "(Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<GenioSimulateResponse> {
        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper, rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
        public final boolean isValid(GenioSimulateResponse data) {
            return data != null;
        }

        public Response() {
            super(MessageType.ICustomTabsCallbackStubProxy);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final GenioSimulateResponse parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse = responseBase.getGenioSimulateResponse();
            Intrinsics.checkNotNullExpressionValue(genioSimulateResponse, "");
            return GenioEntityExtensionsKt.IsEnabledMessageCompanion(genioSimulateResponse);
        }
    }
}
