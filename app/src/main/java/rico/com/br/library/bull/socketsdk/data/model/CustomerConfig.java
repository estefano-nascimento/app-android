package rico.com.br.library.bull.socketsdk.data.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import rico.com.br.library.bull.socketsdk.connection.socket.config.MacAddressEnum;
import rico.com.br.library.bull.socketsdk.connection.socket.config.PlatformEnum;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;", "", "", "id", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/MacAddressEnum;", "macAddress", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/PlatformEnum;", "platform", "", RemoteConfigConstants.RequestFieldKey.PLATFORM_VERSION, "requestId", "", "streamable", "<init>", "(ILrico/com/br/library/bull/socketsdk/connection/socket/config/MacAddressEnum;Lrico/com/br/library/bull/socketsdk/connection/socket/config/PlatformEnum;Ljava/lang/String;IZ)V", "I", "getId", "()I", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/MacAddressEnum;", "getMacAddress", "()Lrico/com/br/library/bull/socketsdk/connection/socket/config/MacAddressEnum;", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/PlatformEnum;", "getPlatform", "()Lrico/com/br/library/bull/socketsdk/connection/socket/config/PlatformEnum;", "Ljava/lang/String;", "getPlatformVersion", "()Ljava/lang/String;", "getRequestId", "Z", "getStreamable", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomerConfig {
    private final int id;
    private final MacAddressEnum macAddress;
    private final PlatformEnum platform;
    private final String platformVersion;
    private final int requestId;
    private final boolean streamable;

    public CustomerConfig(int i, MacAddressEnum macAddressEnum, PlatformEnum platformEnum, String str, int i2, boolean z) {
        this.id = i;
        this.macAddress = macAddressEnum;
        this.platform = platformEnum;
        this.platformVersion = str;
        this.requestId = i2;
        this.streamable = z;
    }

    public /* synthetic */ CustomerConfig(int i, MacAddressEnum macAddressEnum, PlatformEnum platformEnum, String str, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : macAddressEnum, (i3 & 4) != 0 ? null : platformEnum, (i3 & 8) == 0 ? str : null, (i3 & 16) != 0 ? 2 : i2, (i3 & 32) != 0 ? true : z);
    }

    public final boolean getStreamable() {
        return this.streamable;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    public final PlatformEnum getPlatform() {
        return this.platform;
    }

    public final MacAddressEnum getMacAddress() {
        return this.macAddress;
    }

    public final int getId() {
        return this.id;
    }
}
