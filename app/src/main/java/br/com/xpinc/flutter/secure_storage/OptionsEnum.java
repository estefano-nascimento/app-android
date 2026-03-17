package br.com.xpinc.flutter.secure_storage;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/OptionsEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OptionsEnum {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    public static final OptionsEnum ColorUtils = new OptionsEnum("SHARED_PREFERENCES_NAME", "sharedPreferencesName");
    private static final /* synthetic */ OptionsEnum[] FlutterError = ColorUtilsCompanion();

    private OptionsEnum(String str, String str2) {
        this.IsEnabledMessage = str2;
    }

    static {
        int i = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 55 / 0;
        }
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static OptionsEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OptionsEnum[] optionsEnumArr = (OptionsEnum[]) FlutterError.clone();
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return optionsEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OptionsEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OptionsEnum optionsEnum = (OptionsEnum) Enum.valueOf(OptionsEnum.class, str);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return optionsEnum;
        }
        throw null;
    }

    private static final /* synthetic */ OptionsEnum[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        OptionsEnum[] optionsEnumArr = {ColorUtils};
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return optionsEnumArr;
        }
        throw null;
    }
}
