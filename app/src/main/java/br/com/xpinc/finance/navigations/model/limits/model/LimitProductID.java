package br.com.xpinc.finance.navigations.model.limits.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "PIX", "TRANSFERENCE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LimitProductID {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LimitProductID[] $VALUES;
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final LimitProductID PIX = new LimitProductID("PIX", 0);
    public static final LimitProductID TRANSFERENCE = new LimitProductID("TRANSFERENCE", 1);

    private LimitProductID(String str, int i) {
    }

    static {
        LimitProductID[] limitProductIDArr$values = $values();
        $VALUES = limitProductIDArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(limitProductIDArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 51;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 93 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static LimitProductID valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LimitProductID limitProductID = (LimitProductID) Enum.valueOf(LimitProductID.class, str);
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return limitProductID;
        }
        throw null;
    }

    public static LimitProductID[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (LimitProductID[]) $VALUES.clone();
        }
        int i3 = 42 / 0;
        return (LimitProductID[]) $VALUES.clone();
    }

    public static EnumEntries<LimitProductID> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<LimitProductID> enumEntries = $ENTRIES;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ LimitProductID[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LimitProductID[] limitProductIDArr = {PIX, TRANSFERENCE};
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return limitProductIDArr;
    }
}
