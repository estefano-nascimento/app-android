package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "DAY_TRADE", "SWING_TRADE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TradeModule {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradeModule[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final TradeModule UNKNOW = new TradeModule("UNKNOW", 0, 0);
    public static final TradeModule DAY_TRADE = new TradeModule("DAY_TRADE", 1, 1);
    public static final TradeModule SWING_TRADE = new TradeModule("SWING_TRADE", 2, 2);

    private TradeModule(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        TradeModule[] tradeModuleArr$values = $values();
        $VALUES = tradeModuleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tradeModuleArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 45;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/TradeModule$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "IsEnabledMessage", "(I)Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @JvmStatic
        public static TradeModule IsEnabledMessage(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                if (p0 == TradeModule.DAY_TRADE.getCode()) {
                    return TradeModule.DAY_TRADE;
                }
                if (p0 != TradeModule.SWING_TRADE.getCode()) {
                    return TradeModule.UNKNOW;
                }
                TradeModule tradeModule = TradeModule.SWING_TRADE;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return tradeModule;
            }
            TradeModule.DAY_TRADE.getCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static TradeModule IsEnabledMessageCompanion(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(p0, "DAY_TRADE")) {
                int i4 = ColorUtils + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return TradeModule.DAY_TRADE;
            }
            if (!Intrinsics.areEqual(p0, "SWING_TRADE")) {
                return TradeModule.UNKNOW;
            }
            int i6 = ColorUtils + 5;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return TradeModule.SWING_TRADE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TradeModule valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TradeModule tradeModule = (TradeModule) Enum.valueOf(TradeModule.class, str);
        int i4 = ColorUtilsCompanion + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return tradeModule;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TradeModule[] values() {
        TradeModule[] tradeModuleArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            tradeModuleArr = (TradeModule[]) $VALUES.clone();
            int i3 = 24 / 0;
        } else {
            tradeModuleArr = (TradeModule[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tradeModuleArr;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.code;
        if (i3 == 0) {
            int i5 = 52 / 0;
        }
        return i4;
    }

    @JvmStatic
    public static final TradeModule getValue(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        TradeModule tradeModuleIsEnabledMessage = Companion.IsEnabledMessage(i);
        int i5 = ColorUtils + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tradeModuleIsEnabledMessage;
    }

    public static EnumEntries<TradeModule> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ TradeModule[] $values() {
        TradeModule[] tradeModuleArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            tradeModuleArr = new TradeModule[5];
            tradeModuleArr[1] = UNKNOW;
            tradeModuleArr[1] = DAY_TRADE;
            tradeModuleArr[3] = SWING_TRADE;
        } else {
            tradeModuleArr = new TradeModule[]{UNKNOW, DAY_TRADE, SWING_TRADE};
        }
        int i4 = i2 + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return tradeModuleArr;
    }
}
