package br.com.xpinc.financeui.bankcontacts.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "", "", "beneficiaryTEDId", "<init>", "(Ljava/lang/String;II)V", "I", "getBeneficiaryTEDId", "()I", "Companion", "CC", "CP", "CS", "CI", "Unknown"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BeneficiaryAccountType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BeneficiaryAccountType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static final Map<String, BeneficiaryAccountType> map;
    private final int beneficiaryTEDId;
    public static final BeneficiaryAccountType CC = new BeneficiaryAccountType("CC", 0, 0);
    public static final BeneficiaryAccountType CP = new BeneficiaryAccountType("CP", 1, 1);
    public static final BeneficiaryAccountType CS = new BeneficiaryAccountType("CS", 2, 2);
    public static final BeneficiaryAccountType CI = new BeneficiaryAccountType("CI", 3, 3);
    public static final BeneficiaryAccountType Unknown = new BeneficiaryAccountType("Unknown", 4, -1);

    private BeneficiaryAccountType(String str, int i, int i2) {
        this.beneficiaryTEDId = i2;
    }

    static {
        BeneficiaryAccountType[] beneficiaryAccountTypeArr$values = $values();
        $VALUES = beneficiaryAccountTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(beneficiaryAccountTypeArr$values);
        INSTANCE = new Companion(null);
        EnumEntries<BeneficiaryAccountType> entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        int i = FlutterError + 103;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 % 2;
        }
        for (BeneficiaryAccountType beneficiaryAccountType : entries) {
            int i3 = FlutterError + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            linkedHashMap.put(beneficiaryAccountType.name(), beneficiaryAccountType);
        }
        map = linkedHashMap;
        int i5 = ColorUtilsCompanion + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static BeneficiaryAccountType IsEnabledMessageCompanion(String p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            BeneficiaryAccountType beneficiaryAccountType = (BeneficiaryAccountType) BeneficiaryAccountType.access$getMap$cp().get(p0);
            if (beneficiaryAccountType != null) {
                return beneficiaryAccountType;
            }
            int i4 = IsEnabledMessageCompanion + 125;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return BeneficiaryAccountType.Unknown;
            }
            int i5 = 38 / 0;
            return BeneficiaryAccountType.Unknown;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BeneficiaryAccountType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryAccountType beneficiaryAccountType = (BeneficiaryAccountType) Enum.valueOf(BeneficiaryAccountType.class, str);
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return beneficiaryAccountType;
    }

    public static BeneficiaryAccountType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (BeneficiaryAccountType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBeneficiaryTEDId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.beneficiaryTEDId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<BeneficiaryAccountType> getEntries() {
        EnumEntries<BeneficiaryAccountType> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 56 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Map<String, BeneficiaryAccountType> map2 = map;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return map2;
    }

    private static final /* synthetic */ BeneficiaryAccountType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new BeneficiaryAccountType[]{CC, CP, CS, CI, Unknown};
        }
        BeneficiaryAccountType[] beneficiaryAccountTypeArr = new BeneficiaryAccountType[2];
        beneficiaryAccountTypeArr[0] = CP;
        beneficiaryAccountTypeArr[1] = CC;
        beneficiaryAccountTypeArr[5] = CS;
        beneficiaryAccountTypeArr[2] = CI;
        beneficiaryAccountTypeArr[3] = Unknown;
        return beneficiaryAccountTypeArr;
    }
}
