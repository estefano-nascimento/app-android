package br.com.xpinc.finance.financecomponents.patterns.strategy.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/patterns/strategy/model/BrandNavigationId;", "", "", Constants.IDENTIFIER, "", "navigationId", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "I", "getNavigationId", "()I", "Companion", "RICO", "XP"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrandNavigationId extends Enum<BrandNavigationId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BrandNavigationId[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final BrandNavigationId RICO = new BrandNavigationId("RICO", 0, "rico", 10);
    public static final BrandNavigationId XP = new BrandNavigationId("XP", 1, "xp", 2);
    private static final Map<String, BrandNavigationId> map;
    private final String identifier;
    private final int navigationId;

    private BrandNavigationId(String str, int i, String str2, int i2) {
        super(str, i);
        this.identifier = str2;
        this.navigationId = i2;
    }

    static {
        int i = 0;
        BrandNavigationId[] brandNavigationIdArr$values = $values();
        $VALUES = brandNavigationIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(brandNavigationIdArr$values);
        INSTANCE = new Companion(null);
        BrandNavigationId[] brandNavigationIdArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(brandNavigationIdArrValues.length), 16));
        int length = brandNavigationIdArrValues.length;
        while (i < length) {
            BrandNavigationId brandNavigationId = brandNavigationIdArrValues[i];
            linkedHashMap.put(brandNavigationId.identifier, brandNavigationId);
            i++;
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        map = linkedHashMap;
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/patterns/strategy/model/BrandNavigationId$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/model/BrandNavigationId;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/patterns/strategy/model/BrandNavigationId;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static BrandNavigationId FlutterError(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Map mapAccess$getMap$cp = BrandNavigationId.access$getMap$cp();
                String lowerCase = p0.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                BrandNavigationId brandNavigationId = (BrandNavigationId) mapAccess$getMap$cp.get(lowerCase);
                int i3 = 71 / 0;
                if (brandNavigationId != null) {
                    return brandNavigationId;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Map mapAccess$getMap$cp2 = BrandNavigationId.access$getMap$cp();
                String lowerCase2 = p0.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                BrandNavigationId brandNavigationId2 = (BrandNavigationId) mapAccess$getMap$cp2.get(lowerCase2);
                if (brandNavigationId2 != null) {
                    return brandNavigationId2;
                }
            }
            int i4 = ColorUtils + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return BrandNavigationId.XP;
            }
            int i5 = 75 / 0;
            return BrandNavigationId.XP;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static BrandNavigationId valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (BrandNavigationId) Enum.valueOf(BrandNavigationId.class, str);
        }
        throw null;
    }

    public static BrandNavigationId[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BrandNavigationId[] brandNavigationIdArr = (BrandNavigationId[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return brandNavigationIdArr;
    }

    public final int getNavigationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.navigationId;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return i4;
    }

    public final String getIdentifier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.identifier;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static EnumEntries<BrandNavigationId> getEntries() {
        EnumEntries<BrandNavigationId> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 39 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        Map<String, BrandNavigationId> map2;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            map2 = map;
            int i4 = 91 / 0;
        } else {
            map2 = map;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    private static final /* synthetic */ BrandNavigationId[] $values() {
        BrandNavigationId[] brandNavigationIdArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            brandNavigationIdArr = new BrandNavigationId[5];
            brandNavigationIdArr[0] = RICO;
            brandNavigationIdArr[1] = XP;
        } else {
            brandNavigationIdArr = new BrandNavigationId[]{RICO, XP};
        }
        int i4 = i3 + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return brandNavigationIdArr;
    }
}
