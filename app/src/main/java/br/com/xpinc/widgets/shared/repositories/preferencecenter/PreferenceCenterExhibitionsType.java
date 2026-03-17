package br.com.xpinc.widgets.shared.repositories.preferencecenter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/PreferenceCenterExhibitionsType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterExhibitionsType {
    private static final /* synthetic */ PreferenceCenterExhibitionsType[] IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    public static final PreferenceCenterExhibitionsType ColorUtilsCompanion = new PreferenceCenterExhibitionsType("Control", 0);
    public static final PreferenceCenterExhibitionsType ColorUtils = new PreferenceCenterExhibitionsType("TestA", 1);
    public static final PreferenceCenterExhibitionsType FlutterError = new PreferenceCenterExhibitionsType("TestB", 2);

    private PreferenceCenterExhibitionsType(String str, int i) {
    }

    static {
        PreferenceCenterExhibitionsType[] preferenceCenterExhibitionsTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        IsEnabledMessage = preferenceCenterExhibitionsTypeArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(preferenceCenterExhibitionsTypeArrIsEnabledMessageCompanion);
        int i = WakelockPlusApiCompanion + 105;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static PreferenceCenterExhibitionsType valueOf(String str) {
        PreferenceCenterExhibitionsType preferenceCenterExhibitionsType;
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            preferenceCenterExhibitionsType = (PreferenceCenterExhibitionsType) Enum.valueOf(PreferenceCenterExhibitionsType.class, str);
            int i3 = 29 / 0;
        } else {
            preferenceCenterExhibitionsType = (PreferenceCenterExhibitionsType) Enum.valueOf(PreferenceCenterExhibitionsType.class, str);
        }
        int i4 = WakelockPlusApi + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterExhibitionsType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PreferenceCenterExhibitionsType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (PreferenceCenterExhibitionsType[]) IsEnabledMessage.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ PreferenceCenterExhibitionsType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 103;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterExhibitionsType[] preferenceCenterExhibitionsTypeArr = {ColorUtilsCompanion, ColorUtils, FlutterError};
        int i5 = i2 + 27;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterExhibitionsTypeArr;
    }
}
