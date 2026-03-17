package rico.com.br.library.bull.socketsdk.data.model;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "", "url", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "endpoint", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;)V", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "urlProvider", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;)V", "Ljava/lang/String;", "getEndpoint", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebSocketEnvironment extends SocketEnvironment {
    private final String endpoint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "use secondary constructor with stringprovider, we remove url passing via constructor to avoid null pointer exception\n")
    public WebSocketEnvironment(String str, int i, String str2, SocketEnvironment.ChannelType channelType) {
        super(str, i, channelType, null, 8, null);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(channelType, "");
        this.endpoint = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketEnvironment(StringValueProvider stringValueProvider, int i, String str, SocketEnvironment.ChannelType channelType) {
        super(null, i, channelType, stringValueProvider, 1, null);
        Intrinsics.checkNotNullParameter(stringValueProvider, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(channelType, "");
        this.endpoint = str;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }
}
