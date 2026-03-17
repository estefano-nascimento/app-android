package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/AppName;", "", "<init>", "(Ljava/lang/String;I)V", "APP_XP_INVESTIMENTOS", "APP_XP_MOBILE", "APP_RICO", "APP_B2B"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppName[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    public static final AppName APP_XP_INVESTIMENTOS = new AppName("APP_XP_INVESTIMENTOS", 0);
    public static final AppName APP_XP_MOBILE = new AppName("APP_XP_MOBILE", 1);
    public static final AppName APP_RICO = new AppName("APP_RICO", 2);
    public static final AppName APP_B2B = new AppName("APP_B2B", 3);

    private AppName(String str, int i) {
    }

    static {
        AppName[] appNameArr$values = $values();
        $VALUES = appNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(appNameArr$values);
        int i = ColorUtils + 43;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AppName valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppName appName = (AppName) Enum.valueOf(AppName.class, str);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return appName;
        }
        throw null;
    }

    public static AppName[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppName[] appNameArr = (AppName[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appNameArr;
    }

    public static EnumEntries<AppName> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AppName> enumEntries = $ENTRIES;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AppName[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new AppName[]{APP_XP_INVESTIMENTOS, APP_XP_MOBILE, APP_RICO, APP_B2B};
        }
        AppName[] appNameArr = new AppName[4];
        appNameArr[0] = APP_XP_INVESTIMENTOS;
        appNameArr[1] = APP_XP_MOBILE;
        appNameArr[3] = APP_RICO;
        appNameArr[5] = APP_B2B;
        return appNameArr;
    }
}
