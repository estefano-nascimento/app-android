package br.com.xpinc.stock.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/stock/presentation/Push;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Push {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ Push[] ColorUtilsCompanion;
    public static final Push FlutterError = new Push("MARGIN_LOAN");
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final int IsEnabledMessageCompanion = 1;

    private Push(String str) {
    }

    static {
        Push[] pushArrColorUtils = ColorUtils();
        ColorUtilsCompanion = pushArrColorUtils;
        ColorUtils = EnumEntriesKt.enumEntries(pushArrColorUtils);
        int i = WakelockPlusApiCompanion + 65;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 38 / 0;
        }
    }

    public static Push valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Push push = (Push) Enum.valueOf(Push.class, str);
        int i4 = Messages_gKt + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return push;
    }

    public static Push[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Push[]) ColorUtilsCompanion.clone();
        }
        throw null;
    }

    private static final /* synthetic */ Push[] ColorUtils() {
        Push[] pushArr;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            pushArr = new Push[0];
            pushArr[0] = FlutterError;
        } else {
            pushArr = new Push[]{FlutterError};
        }
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pushArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
