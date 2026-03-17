package br.com.xpinc.mobile.commons.extensions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\bj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/CommonsDateKnownFormat;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "WakelockPlusApiCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsDateKnownFormat {
    private static int ArtificialStackFrames = 1;
    private static final /* synthetic */ CommonsDateKnownFormat[] ToggleMessage;
    private static final /* synthetic */ EnumEntries WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    public static final CommonsDateKnownFormat ColorUtils = new CommonsDateKnownFormat("DATE", 0, "dd/MM/yyyy");
    public static final CommonsDateKnownFormat FlutterError = new CommonsDateKnownFormat("SHORT_DATE", 1, "dd/MM/yy");
    public static final CommonsDateKnownFormat IsEnabledMessage = new CommonsDateKnownFormat("DATE_TIME", 2, "dd/MM/yyyy HH:mm");
    public static final CommonsDateKnownFormat ColorUtilsCompanion = new CommonsDateKnownFormat("SHORT_DATE_TIME", 3, "dd/MM/yy HH:mm");
    public static final CommonsDateKnownFormat IsEnabledMessageCompanion = new CommonsDateKnownFormat("MONTH_AND_YEAR", 4, "MM/yyyy");
    public static final CommonsDateKnownFormat ToggleMessageCompanion = new CommonsDateKnownFormat("SHORT_MONTH_AND_YEAR", 5, "MM/yy");
    public static final CommonsDateKnownFormat Messages_gKt = new CommonsDateKnownFormat("TIMEZONE", 6, "yyyy-MM-dd'T'HH:mm:ss");

    private CommonsDateKnownFormat(String str, int i, String str2) {
        this.IsEnabledMessageCompanion = str2;
    }

    static {
        CommonsDateKnownFormat[] commonsDateKnownFormatArrColorUtils = ColorUtils();
        ToggleMessage = commonsDateKnownFormatArrColorUtils;
        WakelockPlusApi = EnumEntriesKt.enumEntries(commonsDateKnownFormatArrColorUtils);
        int i = ArtificialStackFrames + 115;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public static CommonsDateKnownFormat valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return (CommonsDateKnownFormat) Enum.valueOf(CommonsDateKnownFormat.class, str);
        }
        int i3 = 97 / 0;
        return (CommonsDateKnownFormat) Enum.valueOf(CommonsDateKnownFormat.class, str);
    }

    public static CommonsDateKnownFormat[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        CommonsDateKnownFormat[] commonsDateKnownFormatArr = (CommonsDateKnownFormat[]) ToggleMessage.clone();
        int i3 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return commonsDateKnownFormatArr;
    }

    private static final /* synthetic */ CommonsDateKnownFormat[] ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 41;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        CommonsDateKnownFormat[] commonsDateKnownFormatArr = {ColorUtils, FlutterError, IsEnabledMessage, ColorUtilsCompanion, IsEnabledMessageCompanion, ToggleMessageCompanion, Messages_gKt};
        int i5 = i2 + 55;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return commonsDateKnownFormatArr;
    }
}
