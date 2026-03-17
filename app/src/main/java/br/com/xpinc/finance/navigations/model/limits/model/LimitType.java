package br.com.xpinc.finance.navigations.model.limits.model;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "Undefined", "Day", "NonBusinessDay", "Night", "NightBeneficiary", "NightMyAccounts", "DayWithdraw", "NightWithdraw", "NightJuridicPerson", "Beneficiary"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LimitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LimitType[] $VALUES;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private static final Map<String, LimitType> map;
    private static final Map<Integer, LimitType> mapOrdinal;
    public static final LimitType Undefined = new LimitType("Undefined", 0);
    public static final LimitType Day = new LimitType("Day", 1);
    public static final LimitType NonBusinessDay = new LimitType("NonBusinessDay", 2);
    public static final LimitType Night = new LimitType("Night", 3);
    public static final LimitType NightBeneficiary = new LimitType("NightBeneficiary", 4);
    public static final LimitType NightMyAccounts = new LimitType("NightMyAccounts", 5);
    public static final LimitType DayWithdraw = new LimitType("DayWithdraw", 6);
    public static final LimitType NightWithdraw = new LimitType("NightWithdraw", 7);
    public static final LimitType NightJuridicPerson = new LimitType("NightJuridicPerson", 8);
    public static final LimitType Beneficiary = new LimitType("Beneficiary", 9);

    private LimitType(String str, int i) {
    }

    static {
        int i = 0;
        LimitType[] limitTypeArr$values = $values();
        $VALUES = limitTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(limitTypeArr$values);
        INSTANCE = new Companion(null);
        LimitType[] limitTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(limitTypeArrValues.length), 16));
        int length = limitTypeArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            LimitType limitType = limitTypeArrValues[i2];
            linkedHashMap.put(limitType.name(), limitType);
            i2++;
            int i3 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
        }
        map = linkedHashMap;
        LimitType[] limitTypeArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(limitTypeArrValues2.length), 16));
        int length2 = limitTypeArrValues2.length;
        int i5 = 2 % 2;
        while (i < length2) {
            int i6 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                LimitType limitType2 = limitTypeArrValues2[i];
                linkedHashMap2.put(Integer.valueOf(limitType2.ordinal()), limitType2);
                i += 48;
            } else {
                LimitType limitType3 = limitTypeArrValues2[i];
                linkedHashMap2.put(Integer.valueOf(limitType3.ordinal()), limitType3);
                i++;
            }
        }
        mapOrdinal = linkedHashMap2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType$Companion;", "", "<init>", "()V", "", "", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "map", "Ljava/util/Map;", "", "mapOrdinal"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static LimitType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LimitType limitType = (LimitType) Enum.valueOf(LimitType.class, str);
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return limitType;
    }

    public static LimitType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        LimitType[] limitTypeArr = (LimitType[]) $VALUES.clone();
        int i3 = FlutterError + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return limitTypeArr;
    }

    public static EnumEntries<LimitType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        EnumEntries<LimitType> enumEntries = $ENTRIES;
        int i4 = i3 + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return enumEntries;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ Map access$getMapOrdinal$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Map<Integer, LimitType> map2 = mapOrdinal;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return map2;
        }
        throw null;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<String, LimitType> map2 = map;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    private static final /* synthetic */ LimitType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LimitType[] limitTypeArr = {Undefined, Day, NonBusinessDay, Night, NightBeneficiary, NightMyAccounts, DayWithdraw, NightWithdraw, NightJuridicPerson, Beneficiary};
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return limitTypeArr;
        }
        throw null;
    }
}
