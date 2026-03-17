package br.com.xpinc.mobile.commons.session.customer.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "", "", "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "Companion", "UNKNOWN", "CONSERVATIVE", "NORMAL", "MODERATE_AGRESSIVE", "AGRESSIVE", "NOT_MAPPED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuitabilityType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int type;
    public static final SuitabilityType UNKNOWN = new SuitabilityType("UNKNOWN", 0, 0);
    public static final SuitabilityType CONSERVATIVE = new SuitabilityType("CONSERVATIVE", 1, 1);
    public static final SuitabilityType NORMAL = new SuitabilityType("NORMAL", 2, 2);
    public static final SuitabilityType MODERATE_AGRESSIVE = new SuitabilityType("MODERATE_AGRESSIVE", 3, 3);
    public static final SuitabilityType AGRESSIVE = new SuitabilityType("AGRESSIVE", 4, 4);
    public static final SuitabilityType NOT_MAPPED = new SuitabilityType("NOT_MAPPED", 5, -1);

    private SuitabilityType(String str, int i, int i2) {
        this.type = i2;
    }

    static {
        SuitabilityType[] suitabilityTypeArr$values = $values();
        $VALUES = suitabilityTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(suitabilityTypeArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 93;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SuitabilityType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (SuitabilityType) Enum.valueOf(SuitabilityType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SuitabilityType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (SuitabilityType[]) $VALUES.clone();
        }
        int i3 = 50 / 0;
        return (SuitabilityType[]) $VALUES.clone();
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.type;
        int i6 = i3 + 83;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static EnumEntries<SuitabilityType> getEntries() {
        EnumEntries<SuitabilityType> enumEntries;
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 72 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ SuitabilityType[] $values() {
        SuitabilityType[] suitabilityTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            suitabilityTypeArr = new SuitabilityType[49];
            suitabilityTypeArr[1] = UNKNOWN;
            suitabilityTypeArr[0] = CONSERVATIVE;
            suitabilityTypeArr[5] = NORMAL;
            suitabilityTypeArr[2] = MODERATE_AGRESSIVE;
            suitabilityTypeArr[4] = AGRESSIVE;
            suitabilityTypeArr[4] = NOT_MAPPED;
        } else {
            suitabilityTypeArr = new SuitabilityType[]{UNKNOWN, CONSERVATIVE, NORMAL, MODERATE_AGRESSIVE, AGRESSIVE, NOT_MAPPED};
        }
        int i4 = i3 + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return suitabilityTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
