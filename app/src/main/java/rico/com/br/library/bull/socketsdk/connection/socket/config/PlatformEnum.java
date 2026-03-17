package rico.com.br.library.bull.socketsdk.connection.socket.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/config/PlatformEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessage", "I", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformEnum {
    public static final PlatformEnum ColorUtils;
    public static final PlatformEnum ColorUtilsCompanion;
    public static final PlatformEnum FlutterError;
    public static final PlatformEnum IsEnabledMessageCompanion;
    private static final /* synthetic */ PlatformEnum[] ToggleMessage;
    private static final /* synthetic */ EnumEntries WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final int ColorUtils;

    private PlatformEnum(String str, int i, int i2) {
        this.ColorUtils = i2;
    }

    static {
        PlatformEnum platformEnum = new PlatformEnum("MOBILE_ANDROID_XP_TRADER", 0, 2);
        FlutterError = platformEnum;
        PlatformEnum platformEnum2 = new PlatformEnum("RICO", 1, 6);
        IsEnabledMessageCompanion = platformEnum2;
        PlatformEnum platformEnum3 = new PlatformEnum("LEADER", 2, 9);
        ColorUtilsCompanion = platformEnum3;
        PlatformEnum platformEnum4 = new PlatformEnum("XP", 3, 11);
        ColorUtils = platformEnum4;
        PlatformEnum[] platformEnumArr = {platformEnum, platformEnum2, platformEnum3, platformEnum4};
        ToggleMessage = platformEnumArr;
        WakelockPlusApi = EnumEntriesKt.enumEntries(platformEnumArr);
    }

    public static PlatformEnum valueOf(String str) {
        return (PlatformEnum) Enum.valueOf(PlatformEnum.class, str);
    }

    public static PlatformEnum[] values() {
        return (PlatformEnum[]) ToggleMessage.clone();
    }
}
