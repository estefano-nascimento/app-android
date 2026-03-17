package br.com.xpinc.finance.transference.service.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "Companion", "Undefined", "Sent", "Scheduled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WithdrawalStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WithdrawalStatus[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static final Map<Integer, WithdrawalStatus> map;
    public static final WithdrawalStatus Undefined = new WithdrawalStatus("Undefined", 0);
    public static final WithdrawalStatus Sent = new WithdrawalStatus("Sent", 1);
    public static final WithdrawalStatus Scheduled = new WithdrawalStatus("Scheduled", 2);

    private WithdrawalStatus(String str, int i) {
    }

    static {
        int i = 0;
        WithdrawalStatus[] withdrawalStatusArr$values = $values();
        $VALUES = withdrawalStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(withdrawalStatusArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        WithdrawalStatus[] withdrawalStatusArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(withdrawalStatusArrValues.length), 16));
        int length = withdrawalStatusArrValues.length;
        while (i < length) {
            WithdrawalStatus withdrawalStatus = withdrawalStatusArrValues[i];
            linkedHashMap.put(Integer.valueOf(withdrawalStatus.ordinal()), withdrawalStatus);
            i++;
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        map = linkedHashMap;
        int i5 = IsEnabledMessage + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 == 1) {
            return "Indefinido";
        }
        if (i4 != 2) {
            if (i4 == 3) {
                return "Solicitado";
            }
            throw new NoWhenBranchMatchedException();
        }
        int i5 = IsEnabledMessageCompanion + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return "Agendado";
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static WithdrawalStatus ColorUtilsCompanion(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            WithdrawalStatus withdrawalStatus = (WithdrawalStatus) WithdrawalStatus.access$getMap$cp().get(Integer.valueOf(p0));
            if (withdrawalStatus == null) {
                throw new IllegalArgumentException();
            }
            int i4 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return withdrawalStatus;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static WithdrawalStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) Enum.valueOf(WithdrawalStatus.class, str);
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return withdrawalStatus;
    }

    public static WithdrawalStatus[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (WithdrawalStatus[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<WithdrawalStatus> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        EnumEntries<WithdrawalStatus> enumEntries = $ENTRIES;
        int i4 = i3 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return enumEntries;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[WithdrawalStatus.values().length];
            try {
                iArr[WithdrawalStatus.Undefined.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WithdrawalStatus.Scheduled.ordinal()] = 2;
                int i = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WithdrawalStatus.Sent.ordinal()] = 3;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Map<Integer, WithdrawalStatus> map2 = map;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return map2;
    }

    private static final /* synthetic */ WithdrawalStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        WithdrawalStatus[] withdrawalStatusArr = {Undefined, Sent, Scheduled};
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return withdrawalStatusArr;
    }
}
