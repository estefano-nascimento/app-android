package rico.com.br.library.bull.socketsdk.connection.socket.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\t"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/config/MacAddressEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MacAddressEnum {
    public static final MacAddressEnum ColorUtils;
    private static final /* synthetic */ MacAddressEnum[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final String FlutterError;

    private MacAddressEnum(String str, String str2) {
        this.FlutterError = str2;
    }

    static {
        MacAddressEnum macAddressEnum = new MacAddressEnum("XP", "XP Android");
        ColorUtils = macAddressEnum;
        MacAddressEnum[] macAddressEnumArr = {macAddressEnum};
        FlutterError = macAddressEnumArr;
        IsEnabledMessage = EnumEntriesKt.enumEntries(macAddressEnumArr);
    }

    public static MacAddressEnum valueOf(String str) {
        return (MacAddressEnum) Enum.valueOf(MacAddressEnum.class, str);
    }

    public static MacAddressEnum[] values() {
        return (MacAddressEnum[]) FlutterError.clone();
    }
}
