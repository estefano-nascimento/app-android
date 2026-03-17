package br.com.xpinc.acquisition.base.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionValueType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "PERCENTAGE", "CURRENCY", "NUMBER", "TEXT", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionValueType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionValueType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String type;
    public static final AcquisitionValueType PERCENTAGE = new AcquisitionValueType("PERCENTAGE", 0, "percentage");
    public static final AcquisitionValueType CURRENCY = new AcquisitionValueType("CURRENCY", 1, FirebaseAnalytics.Param.CURRENCY);
    public static final AcquisitionValueType NUMBER = new AcquisitionValueType("NUMBER", 2, "number");
    public static final AcquisitionValueType TEXT = new AcquisitionValueType("TEXT", 3, "text");
    public static final AcquisitionValueType UNKNOWN = new AcquisitionValueType("UNKNOWN", 4, "");

    private AcquisitionValueType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        AcquisitionValueType[] acquisitionValueTypeArr$values = $values();
        $VALUES = acquisitionValueTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionValueTypeArr$values);
        int i = ColorUtilsCompanion + 83;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 80 / 0;
        }
    }

    public static AcquisitionValueType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionValueType acquisitionValueType = (AcquisitionValueType) Enum.valueOf(AcquisitionValueType.class, str);
        int i3 = IsEnabledMessage + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionValueType;
    }

    public static AcquisitionValueType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionValueType[] acquisitionValueTypeArr = (AcquisitionValueType[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionValueTypeArr;
    }

    public final String getType() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.type;
            int i4 = 45 / 0;
        } else {
            str = this.type;
        }
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<AcquisitionValueType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionValueType> enumEntries = $ENTRIES;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionValueType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionValueType[] acquisitionValueTypeArr = {PERCENTAGE, CURRENCY, NUMBER, TEXT, UNKNOWN};
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionValueTypeArr;
    }
}
