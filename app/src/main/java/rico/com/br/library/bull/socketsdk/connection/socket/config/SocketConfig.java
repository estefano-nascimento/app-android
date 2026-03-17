package rico.com.br.library.bull.socketsdk.connection.socket.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;
import rico.com.br.library.bull.socketsdk.data.model.CustomerConfig;
import rico.com.br.library.bull.socketsdk.data.model.Environment;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 $2\u00020\u0001:\u0001$Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001e\u001a\u00020\u000b8\u0007¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0011\u0010\u0017\u001a\u00020\r8\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0007¢\u0006\u0006\n\u0004\b\"\u0010#R\u0013\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0007¢\u0006\u0006\n\u0004\b\u001b\u0010#"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "", "", "p0", "", "p1", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "p2", "p3", "p4", "p5", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "p6", "Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;", "p7", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "p8", "p9", "<init>", "(IJLrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;JJILokhttp3/logging/HttpLoggingInterceptor$Level;Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;)V", "ToggleMessageCompanion", "I", "FlutterError", "ToggleMessage", "J", "ColorUtilsCompanion", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "IsEnabledMessage", "Messages_gKt", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "ColorUtils", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;", "WakelockPlusApi", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketConfig {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final CustomerConfig ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public SocketEnvironment IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final StringValueProvider WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final HttpLoggingInterceptor.Level WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final StringValueProvider ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final long ColorUtils;

    private SocketConfig(int i, long j, SocketEnvironment socketEnvironment, long j2, long j3, int i2, HttpLoggingInterceptor.Level level, CustomerConfig customerConfig, StringValueProvider stringValueProvider, StringValueProvider stringValueProvider2) {
        Intrinsics.checkNotNullParameter(socketEnvironment, "");
        Intrinsics.checkNotNullParameter(level, "");
        Intrinsics.checkNotNullParameter(customerConfig, "");
        this.FlutterError = i;
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessage = socketEnvironment;
        this.IsEnabledMessageCompanion = j2;
        this.ColorUtils = j3;
        this.Messages_gKt = i2;
        this.WakelockPlusApiCompanion = level;
        this.ToggleMessage = customerConfig;
        this.ToggleMessageCompanion = stringValueProvider;
        this.WakelockPlusApi = stringValueProvider2;
    }

    public /* synthetic */ SocketConfig(int i, long j, SocketEnvironment socketEnvironment, long j2, long j3, int i2, HttpLoggingInterceptor.Level level, CustomerConfig customerConfig, StringValueProvider stringValueProvider, StringValueProvider stringValueProvider2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 3 : i, (i3 & 2) != 0 ? 5L : j, (i3 & 4) != 0 ? Environment.Tcp.INSTANCE.getPROD() : socketEnvironment, (i3 & 8) != 0 ? 60L : j2, (i3 & 16) != 0 ? 10000L : j3, (i3 & 32) != 0 ? 1 : i2, (i3 & 64) != 0 ? HttpLoggingInterceptor.Level.NONE : level, customerConfig, (i3 & 256) != 0 ? null : stringValueProvider, (i3 & 512) != 0 ? null : stringValueProvider2);
    }
}
