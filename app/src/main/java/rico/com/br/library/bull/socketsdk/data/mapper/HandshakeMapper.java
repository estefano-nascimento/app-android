package rico.com.br.library.bull.socketsdk.data.mapper;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.config.MacAddressEnum;
import rico.com.br.library.bull.socketsdk.connection.socket.config.PlatformEnum;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper;
import rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseMapper;
import rico.com.br.library.bull.socketsdk.data.model.CustomerConfig;
import rico.com.br.library.bull.socketsdk.data.model.HandshakeResponse;
import rico.com.br.library.bull.socketsdk.extentions.HandShakeExtesionsKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.HandShakeRequestOuterClass;
import rico.com.br.library.model.RequestBaseOuterClass;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/HandshakeMapper;", "", "<init>", "()V", "Companion", "Request", "Response"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HandshakeMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/HandshakeMapper$Companion;", "", "<init>", "()V", "", "userToken", "iid", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "isTcp", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "request", "(Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;Z)Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;", "response", "()Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SocketRequestMapper request(String userToken, String iid, SocketConfig config, boolean isTcp) {
            Intrinsics.checkNotNullParameter(userToken, "");
            Intrinsics.checkNotNullParameter(config, "");
            return new Request(userToken, iid, config, isTcp);
        }

        public final SocketRequestResponseMapper<HandshakeResponse> response() {
            return new Response();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/HandshakeMapper$Request;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "", "userToken", "iid", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "isTcp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;Z)V", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Request extends SocketRequestBaseMapper {
        private final SocketConfig config;
        private final String iid;
        private final String userToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(String str, String str2, SocketConfig socketConfig, boolean z) {
            super(MessageType.ICustomTabsServiceStubProxy, false, z);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(socketConfig, "");
            this.userToken = str;
            this.iid = str2;
            this.config = socketConfig;
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestBaseMapper
        public final void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest) {
            String str;
            String str2 = "";
            Intrinsics.checkNotNullParameter(baseRequest, "");
            CustomerConfig customerConfig = this.config.ToggleMessage;
            HandShakeRequestOuterClass.HandShakeRequest.Builder builderNewBuilder = HandShakeRequestOuterClass.HandShakeRequest.newBuilder();
            builderNewBuilder.IsEnabledMessageCompanion(customerConfig.getId());
            builderNewBuilder.IsEnabledMessage(this.iid);
            Intrinsics.checkNotNull(builderNewBuilder);
            builderNewBuilder.FlutterError(HandShakeExtesionsKt.FlutterError(builderNewBuilder));
            MacAddressEnum macAddress = customerConfig.getMacAddress();
            if (macAddress != null && (str = macAddress.FlutterError) != null) {
                str2 = str;
            }
            builderNewBuilder.ColorUtils(str2);
            PlatformEnum platform = customerConfig.getPlatform();
            builderNewBuilder.IsEnabledMessage(platform != null ? platform.ColorUtils : 0);
            builderNewBuilder.ColorUtilsCompanion(customerConfig.getPlatformVersion());
            HandShakeRequestOuterClass.HandShakeRequest handShakeRequestBuild = builderNewBuilder.build();
            baseRequest.IsEnabledMessage(this.userToken);
            baseRequest.ColorUtilsCompanion(handShakeRequestBuild);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/HandshakeMapper$Response;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;", "<init>", "()V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;", "defaultData", "()Lrico/com/br/library/bull/socketsdk/data/model/HandshakeResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Response extends SocketRequestResponseBaseMapper<HandshakeResponse> {
        public Response() {
            super(MessageType.ICustomTabsServiceStub);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final HandshakeResponse parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(data, "");
            boolean z = responseBase.getCode() == 0;
            String serverName = responseBase.getHandShakeResponse().getServerName();
            Intrinsics.checkNotNullExpressionValue(serverName, "");
            return new HandshakeResponse(z, serverName);
        }

        @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
        public final HandshakeResponse defaultData() {
            return new HandshakeResponse(false, null, 2, null);
        }
    }
}
