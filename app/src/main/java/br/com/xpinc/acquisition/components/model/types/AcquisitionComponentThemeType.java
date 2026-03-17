package br.com.xpinc.acquisition.components.model.types;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "DEFAULT", "INVERSE", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentThemeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionComponentThemeType[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;
    public static final AcquisitionComponentThemeType DEFAULT = new AcquisitionComponentThemeType("DEFAULT", 0, "default");
    public static final AcquisitionComponentThemeType INVERSE = new AcquisitionComponentThemeType("INVERSE", 1, "inverse");
    public static final AcquisitionComponentThemeType UNKNOWN = new AcquisitionComponentThemeType("UNKNOWN", 2, "");

    private AcquisitionComponentThemeType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        AcquisitionComponentThemeType[] acquisitionComponentThemeTypeArr$values = $values();
        $VALUES = acquisitionComponentThemeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionComponentThemeTypeArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 99;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentThemeType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static AcquisitionComponentThemeType ColorUtilsCompanion(String p0) {
            AcquisitionComponentThemeType[] acquisitionComponentThemeTypeArrValues;
            int length;
            int i;
            AcquisitionComponentThemeType acquisitionComponentThemeType;
            int i2 = 2 % 2;
            int i3 = FlutterError + 47;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                acquisitionComponentThemeTypeArrValues = AcquisitionComponentThemeType.values();
                length = acquisitionComponentThemeTypeArrValues.length;
                i = 1;
            } else {
                acquisitionComponentThemeTypeArrValues = AcquisitionComponentThemeType.values();
                length = acquisitionComponentThemeTypeArrValues.length;
                i = 0;
            }
            while (true) {
                if (i >= length) {
                    acquisitionComponentThemeType = null;
                    break;
                }
                int i4 = FlutterError + 25;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                acquisitionComponentThemeType = acquisitionComponentThemeTypeArrValues[i];
                if (Intrinsics.areEqual(acquisitionComponentThemeType.getType(), p0)) {
                    break;
                }
                i++;
            }
            if (acquisitionComponentThemeType != null) {
                return acquisitionComponentThemeType;
            }
            int i6 = IsEnabledMessageCompanion + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return AcquisitionComponentThemeType.UNKNOWN;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionComponentThemeType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentThemeType acquisitionComponentThemeType = (AcquisitionComponentThemeType) Enum.valueOf(AcquisitionComponentThemeType.class, str);
        int i4 = IsEnabledMessageCompanion + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentThemeType;
    }

    public static AcquisitionComponentThemeType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentThemeType[] acquisitionComponentThemeTypeArr = (AcquisitionComponentThemeType[]) $VALUES.clone();
        int i3 = IsEnabledMessageCompanion + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionComponentThemeTypeArr;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public static EnumEntries<AcquisitionComponentThemeType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<AcquisitionComponentThemeType> enumEntries = $ENTRIES;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AcquisitionComponentThemeType[] $values() {
        AcquisitionComponentThemeType[] acquisitionComponentThemeTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            acquisitionComponentThemeTypeArr = new AcquisitionComponentThemeType[3];
            acquisitionComponentThemeTypeArr[1] = DEFAULT;
            acquisitionComponentThemeTypeArr[0] = INVERSE;
            acquisitionComponentThemeTypeArr[4] = UNKNOWN;
        } else {
            acquisitionComponentThemeTypeArr = new AcquisitionComponentThemeType[]{DEFAULT, INVERSE, UNKNOWN};
        }
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return acquisitionComponentThemeTypeArr;
    }
}
