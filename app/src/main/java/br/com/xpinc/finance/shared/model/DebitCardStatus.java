package br.com.xpinc.finance.shared.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/shared/model/DebitCardStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "Inactive", "Ineligible", "Active", "Unknown"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebitCardStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DebitCardStatus[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final Map<Integer, DebitCardStatus> map;
    public static final DebitCardStatus Inactive = new DebitCardStatus("Inactive", 0);
    public static final DebitCardStatus Ineligible = new DebitCardStatus("Ineligible", 1);
    public static final DebitCardStatus Active = new DebitCardStatus("Active", 2);
    public static final DebitCardStatus Unknown = new DebitCardStatus("Unknown", 3);

    private DebitCardStatus(String str, int i) {
    }

    static {
        DebitCardStatus[] debitCardStatusArr$values = $values();
        $VALUES = debitCardStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(debitCardStatusArr$values);
        INSTANCE = new Companion(null);
        DebitCardStatus[] debitCardStatusArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(debitCardStatusArrValues.length), 16));
        int i = ColorUtils + 117;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 % 2;
        }
        for (DebitCardStatus debitCardStatus : debitCardStatusArrValues) {
            linkedHashMap.put(Integer.valueOf(debitCardStatus.ordinal()), debitCardStatus);
        }
        map = linkedHashMap;
        int i3 = ColorUtilsCompanion + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/shared/model/DebitCardStatus$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/shared/model/DebitCardStatus;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/finance/shared/model/DebitCardStatus;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static DebitCardStatus ColorUtilsCompanion(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            DebitCardStatus debitCardStatus = (DebitCardStatus) DebitCardStatus.access$getMap$cp().get(Integer.valueOf(p0));
            if (debitCardStatus == null) {
                StringBuilder sb = new StringBuilder("Unknown ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString());
            }
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return debitCardStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static DebitCardStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (DebitCardStatus) Enum.valueOf(DebitCardStatus.class, str);
        }
        int i3 = 17 / 0;
        return (DebitCardStatus) Enum.valueOf(DebitCardStatus.class, str);
    }

    public static DebitCardStatus[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DebitCardStatus[] debitCardStatusArr = (DebitCardStatus[]) $VALUES.clone();
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return debitCardStatusArr;
        }
        throw null;
    }

    public static EnumEntries<DebitCardStatus> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<DebitCardStatus> enumEntries = $ENTRIES;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Map<Integer, DebitCardStatus> map2 = map;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return map2;
    }

    private static final /* synthetic */ DebitCardStatus[] $values() {
        DebitCardStatus[] debitCardStatusArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            debitCardStatusArr = new DebitCardStatus[2];
            debitCardStatusArr[0] = Inactive;
            debitCardStatusArr[0] = Ineligible;
            debitCardStatusArr[5] = Active;
            debitCardStatusArr[4] = Unknown;
        } else {
            debitCardStatusArr = new DebitCardStatus[]{Inactive, Ineligible, Active, Unknown};
        }
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return debitCardStatusArr;
    }
}
