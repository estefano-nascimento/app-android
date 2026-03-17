package br.com.xp.productoperations.acquisition.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0015\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "Ljava/lang/Integer;", "getCode", "()Ljava/lang/Integer;", "Companion", "FUNDS", "QUANTITY_FUNDS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionType[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer code;
    public static final AcquisitionType FUNDS = new AcquisitionType("FUNDS", 0, 0);
    public static final AcquisitionType QUANTITY_FUNDS = new AcquisitionType("QUANTITY_FUNDS", 1, 1);

    private AcquisitionType(String str, int i, Integer num) {
        this.code = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ AcquisitionType(String str, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = IsEnabledMessage + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            num = 0;
            int i5 = FlutterError + 25;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
        }
        this(str, i, num);
    }

    static {
        AcquisitionType[] acquisitionTypeArr$values = $values();
        $VALUES = acquisitionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionTypeArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 33;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;", "IsEnabledMessageCompanion", "(Ljava/lang/Integer;)Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @JvmStatic
        public static AcquisitionType IsEnabledMessageCompanion(Integer p0) {
            int i = 2 % 2;
            if (p0 != null && p0.intValue() == 0) {
                return AcquisitionType.FUNDS;
            }
            if (p0 != null) {
                int i2 = IsEnabledMessageCompanion + 95;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iIntValue = p0.intValue();
                if (i3 == 0 ? iIntValue == 1 : iIntValue == 0) {
                    int i4 = IsEnabledMessageCompanion + 125;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return AcquisitionType.QUANTITY_FUNDS;
                }
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (AcquisitionType) Enum.valueOf(AcquisitionType.class, str);
        }
        int i3 = 12 / 0;
        return (AcquisitionType) Enum.valueOf(AcquisitionType.class, str);
    }

    public static AcquisitionType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionType[] acquisitionTypeArr = (AcquisitionType[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTypeArr;
    }

    public final Integer getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.code;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    @JvmStatic
    public static final AcquisitionType getValue(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Companion.IsEnabledMessageCompanion(num);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionType acquisitionTypeIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion(num);
        int i3 = IsEnabledMessage + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTypeIsEnabledMessageCompanion;
    }

    public static EnumEntries<AcquisitionType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionType> enumEntries = $ENTRIES;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionType[] acquisitionTypeArr = {FUNDS, QUANTITY_FUNDS};
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
