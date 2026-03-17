package rico.com.br.library.bull.socketsdk.data.model;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TcpEnvironment;", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "", "url", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "type", "<init>", "(Ljava/lang/String;ILrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;)V", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "urlProvider", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;ILrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TcpEnvironment extends SocketEnvironment {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "use secondary constructor with stringprovider, we remove url passing via constructor to avoid null pointer exception\n")
    public TcpEnvironment(String str, int i, SocketEnvironment.ChannelType channelType) {
        super(str, i, channelType, null, 8, null);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(channelType, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TcpEnvironment(StringValueProvider stringValueProvider, int i, SocketEnvironment.ChannelType channelType) {
        super(null, i, channelType, stringValueProvider, null);
        Intrinsics.checkNotNullParameter(stringValueProvider, "");
        Intrinsics.checkNotNullParameter(channelType, "");
    }
}
