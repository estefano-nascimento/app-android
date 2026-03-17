package br.com.xp.push.shoppingCart.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "TERM", "ORDER", "ROLLOUT_ORDER", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicPushType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DynamicPushType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;
    public static final DynamicPushType TERM = new DynamicPushType("TERM", 0, FirebaseAnalytics.Param.TERM);
    public static final DynamicPushType ORDER = new DynamicPushType("ORDER", 1, "order");
    public static final DynamicPushType ROLLOUT_ORDER = new DynamicPushType("ROLLOUT_ORDER", 2, "orderCombo");
    public static final DynamicPushType UNKNOWN = new DynamicPushType("UNKNOWN", 3, "");

    private DynamicPushType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        DynamicPushType[] dynamicPushTypeArr$values = $values();
        $VALUES = dynamicPushTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicPushTypeArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 73;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static DynamicPushType ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            for (DynamicPushType dynamicPushType : DynamicPushType.values()) {
                if (Intrinsics.areEqual(dynamicPushType.getType(), p0)) {
                    int i2 = IsEnabledMessageCompanion + 65;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return dynamicPushType;
                }
            }
            int i4 = IsEnabledMessageCompanion + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static DynamicPushType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DynamicPushType dynamicPushType = (DynamicPushType) Enum.valueOf(DynamicPushType.class, str);
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dynamicPushType;
    }

    public static DynamicPushType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (DynamicPushType[]) $VALUES.clone();
        }
        int i3 = 37 / 0;
        return (DynamicPushType[]) $VALUES.clone();
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<DynamicPushType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EnumEntries<DynamicPushType> enumEntries = $ENTRIES;
        int i4 = i2 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ DynamicPushType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        DynamicPushType[] dynamicPushTypeArr = {TERM, ORDER, ROLLOUT_ORDER, UNKNOWN};
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return dynamicPushTypeArr;
        }
        throw null;
    }
}
