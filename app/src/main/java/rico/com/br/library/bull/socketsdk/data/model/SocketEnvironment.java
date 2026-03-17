package rico.com.br.library.bull.socketsdk.data.model;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u001fB1\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0001\u0002 !"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "", "", "url", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "type", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "urlProvider", "<init>", "(Ljava/lang/String;ILrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;)V", "", "isTCP$socketsdk_release", "()Z", "isWebSocket$socketsdk_release", "getURL$socketsdk_release", "()Ljava/lang/String;", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "()V", "I", "getPort", "()I", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "getType", "()Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "getUrlProvider", "()Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "ChannelType", "Lrico/com/br/library/bull/socketsdk/data/model/TcpEnvironment;", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketEnvironment {
    private final int port;
    private final ChannelType type;
    private final String url;
    private final StringValueProvider urlProvider;

    @Deprecated(message = "use inteface stringprovider, we remove url string passing via constructor to avoid null pointer exception")
    public static /* synthetic */ void getUrl$annotations() {
    }

    private SocketEnvironment(String str, int i, ChannelType channelType, StringValueProvider stringValueProvider) {
        this.url = str;
        this.port = i;
        this.type = channelType;
        this.urlProvider = stringValueProvider;
    }

    public /* synthetic */ SocketEnvironment(String str, int i, ChannelType channelType, StringValueProvider stringValueProvider, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, i, channelType, (i2 & 8) != 0 ? null : stringValueProvider, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment$ChannelType;", "", "<init>", "(Ljava/lang/String;I)V", "QUOTE", "TRADE", "ALL"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChannelType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ChannelType[] $VALUES;
        public static final ChannelType QUOTE = new ChannelType("QUOTE", 0);
        public static final ChannelType TRADE = new ChannelType("TRADE", 1);
        public static final ChannelType ALL = new ChannelType("ALL", 2);

        private ChannelType(String str, int i) {
        }

        static {
            ChannelType[] channelTypeArr$values = $values();
            $VALUES = channelTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(channelTypeArr$values);
        }

        public static ChannelType valueOf(String str) {
            return (ChannelType) Enum.valueOf(ChannelType.class, str);
        }

        public static ChannelType[] values() {
            return (ChannelType[]) $VALUES.clone();
        }

        public static EnumEntries<ChannelType> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ ChannelType[] $values() {
            return new ChannelType[]{QUOTE, TRADE, ALL};
        }
    }

    public final boolean isTCP$socketsdk_release() {
        return this instanceof TcpEnvironment;
    }

    public final boolean isWebSocket$socketsdk_release() {
        return this instanceof WebSocketEnvironment;
    }

    public final String getURL$socketsdk_release() {
        String strIsEnabledMessage;
        StringValueProvider stringValueProvider = this.urlProvider;
        if (stringValueProvider != null && (strIsEnabledMessage = stringValueProvider.IsEnabledMessage()) != null) {
            return strIsEnabledMessage;
        }
        String str = this.url;
        return str == null ? "" : str;
    }

    public final StringValueProvider getUrlProvider() {
        return this.urlProvider;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ChannelType getType() {
        return this.type;
    }

    public final int getPort() {
        return this.port;
    }

    public /* synthetic */ SocketEnvironment(String str, int i, ChannelType channelType, StringValueProvider stringValueProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, channelType, stringValueProvider);
    }
}
