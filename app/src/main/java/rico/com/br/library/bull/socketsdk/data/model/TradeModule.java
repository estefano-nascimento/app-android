package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOW", "DAY_TRADE", "SWING_TRADE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TradeModule {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradeModule[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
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
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/TradeModule$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final TradeModule getValue(int value) {
            return value == TradeModule.DAY_TRADE.getCode() ? TradeModule.DAY_TRADE : value == TradeModule.SWING_TRADE.getCode() ? TradeModule.SWING_TRADE : TradeModule.UNKNOW;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TradeModule valueOf(String str) {
        return (TradeModule) Enum.valueOf(TradeModule.class, str);
    }

    public static TradeModule[] values() {
        return (TradeModule[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final TradeModule getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<TradeModule> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ TradeModule[] $values() {
        return new TradeModule[]{UNKNOW, DAY_TRADE, SWING_TRADE};
    }
}
