package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/BuildType;", "", "<init>", "(Ljava/lang/String;I)V", "MOCK", "DEBUG", "HOMOL", "MOCKABLE", "RELEASE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BuildType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BuildType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final BuildType MOCK = new BuildType("MOCK", 0);
    public static final BuildType DEBUG = new BuildType("DEBUG", 1);
    public static final BuildType HOMOL = new BuildType("HOMOL", 2);
    public static final BuildType MOCKABLE = new BuildType("MOCKABLE", 3);
    public static final BuildType RELEASE = new BuildType("RELEASE", 4);

    private BuildType(String str, int i) {
    }

    static {
        BuildType[] buildTypeArr$values = $values();
        $VALUES = buildTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(buildTypeArr$values);
        int i = ColorUtils + 83;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 87 / 0;
        }
    }

    public static BuildType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (BuildType) Enum.valueOf(BuildType.class, str);
        }
        throw null;
    }

    public static BuildType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BuildType[] buildTypeArr = (BuildType[]) $VALUES.clone();
        int i4 = FlutterError + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return buildTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<BuildType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<BuildType> enumEntries = $ENTRIES;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ BuildType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new BuildType[]{MOCK, DEBUG, HOMOL, MOCKABLE, RELEASE};
        }
        BuildType[] buildTypeArr = new BuildType[3];
        buildTypeArr[0] = DEBUG;
        buildTypeArr[1] = MOCK;
        buildTypeArr[2] = HOMOL;
        buildTypeArr[3] = MOCKABLE;
        buildTypeArr[4] = RELEASE;
        return buildTypeArr;
    }
}
