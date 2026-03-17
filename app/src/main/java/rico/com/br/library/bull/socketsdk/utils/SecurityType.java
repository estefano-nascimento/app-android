package rico.com.br.library.bull.socketsdk.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017"}, d2 = {"Lrico/com/br/library/bull/socketsdk/utils/SecurityType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "_BOUNDARY", "I", "IsEnabledMessageCompanion", "ICustomTabsCallback", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "Messages_gKt", "WakelockPlusApiCompanioncodec2", "FlutterError", "WakelockPlusApi", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "ToggleMessageCompanion", "ColorUtils", "WakelockPlusApiCompanion", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecurityType {
    public static final SecurityType ArtificialStackFrames;
    public static final SecurityType ColorUtils;
    public static final SecurityType ColorUtilsCompanion;
    public static final SecurityType FlutterError;
    public static final SecurityType ICustomTabsCallback;
    private static final /* synthetic */ SecurityType[] ICustomTabsCallbackDefault;
    public static final SecurityType IsEnabledMessage;
    public static final SecurityType IsEnabledMessageCompanion;
    public static final SecurityType Messages_gKt;
    public static final SecurityType ToggleMessage;
    public static final SecurityType ToggleMessageCompanion;
    public static final SecurityType WakelockPlusApi;
    public static final SecurityType WakelockPlusApiCodec;
    public static final SecurityType WakelockPlusApiCompanion;
    public static final SecurityType WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final SecurityType WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final SecurityType WakelockPlusApiCompanioncodec2;
    private static final /* synthetic */ EnumEntries _CREATION;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    private SecurityType(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        SecurityType securityType = new SecurityType("UNKNOWN", 0, 0);
        ICustomTabsCallback = securityType;
        SecurityType securityType2 = new SecurityType("COMMOM_STOCK", 1, 1);
        IsEnabledMessage = securityType2;
        SecurityType securityType3 = new SecurityType("PREFERRED_STOCK", 2, 2);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = securityType3;
        SecurityType securityType4 = new SecurityType("OTHER_STOCKS", 3, 3);
        ArtificialStackFrames = securityType4;
        SecurityType securityType5 = new SecurityType("OPTION", 4, 4);
        Messages_gKt = securityType5;
        SecurityType securityType6 = new SecurityType("TERM", 5, 5);
        WakelockPlusApiCompanioncodec2 = securityType6;
        SecurityType securityType7 = new SecurityType("FRACTIONARY", 6, 6);
        FlutterError = securityType7;
        SecurityType securityType8 = new SecurityType("AUCTION", 7, 7);
        IsEnabledMessageCompanion = securityType8;
        SecurityType securityType9 = new SecurityType("OPTION_EXERCISE", 8, 8);
        WakelockPlusApi = securityType9;
        SecurityType securityType10 = new SecurityType("FUTURE", 9, 9);
        ColorUtilsCompanion = securityType10;
        SecurityType securityType11 = new SecurityType("SPOT_MARKET", 10, 10);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = securityType11;
        SecurityType securityType12 = new SecurityType("SPOT_OPTION", 11, 11);
        WakelockPlusApiCodec = securityType12;
        SecurityType securityType13 = new SecurityType("FUTURE_OPTION", 12, 12);
        ToggleMessageCompanion = securityType13;
        SecurityType securityType14 = new SecurityType("FORWARD_MARKETS", 13, 13);
        ColorUtils = securityType14;
        SecurityType securityType15 = new SecurityType("INDEX", 14, 14);
        WakelockPlusApiCompanion = securityType15;
        SecurityType securityType16 = new SecurityType("OTHER", 15, 15);
        ToggleMessage = securityType16;
        SecurityType[] securityTypeArr = {securityType, securityType2, securityType3, securityType4, securityType5, securityType6, securityType7, securityType8, securityType9, securityType10, securityType11, securityType12, securityType13, securityType14, securityType15, securityType16};
        ICustomTabsCallbackDefault = securityTypeArr;
        _CREATION = EnumEntriesKt.enumEntries(securityTypeArr);
    }

    public static SecurityType valueOf(String str) {
        return (SecurityType) Enum.valueOf(SecurityType.class, str);
    }

    public static SecurityType[] values() {
        return (SecurityType[]) ICustomTabsCallbackDefault.clone();
    }
}
