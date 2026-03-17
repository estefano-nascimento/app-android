package br.com.xpinc.mobile.commons.preference;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/OptionsEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsEnum {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    public static final OptionsEnum FlutterError = new OptionsEnum("SHARED_PREFERENCES_NAME", "sharedPreferencesName");
    private static final /* synthetic */ OptionsEnum[] IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    private OptionsEnum(String str, String str2) {
        this.IsEnabledMessageCompanion = str2;
    }

    static {
        OptionsEnum[] optionsEnumArrColorUtilsCompanion = ColorUtilsCompanion();
        IsEnabledMessage = optionsEnumArrColorUtilsCompanion;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(optionsEnumArrColorUtilsCompanion);
        int i = Messages_gKt + 1;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static OptionsEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        OptionsEnum optionsEnum = (OptionsEnum) Enum.valueOf(OptionsEnum.class, str);
        int i4 = IsEnabledMessageCompanion + 5;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return optionsEnum;
    }

    public static OptionsEnum[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        OptionsEnum[] optionsEnumArr = (OptionsEnum[]) IsEnabledMessage.clone();
        int i3 = WakelockPlusApiCompanion + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return optionsEnumArr;
        }
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ OptionsEnum[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        OptionsEnum[] optionsEnumArr = {FlutterError};
        int i5 = i3 + 13;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return optionsEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
