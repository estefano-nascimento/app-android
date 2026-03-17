package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "UNKNOWN", "LIMIT", "MARKET", "START"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StrategyExecution {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StrategyExecution[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final StrategyExecution UNKNOWN = new StrategyExecution("UNKNOWN", 0, 0);
    public static final StrategyExecution LIMIT = new StrategyExecution("LIMIT", 1, 76);
    public static final StrategyExecution MARKET = new StrategyExecution("MARKET", 2, 77);
    public static final StrategyExecution START = new StrategyExecution("START", 3, 83);

    private StrategyExecution(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        StrategyExecution[] strategyExecutionArr$values = $values();
        $VALUES = strategyExecutionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyExecutionArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "getValue", "(I)Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final StrategyExecution getValue(int value) {
            return value == StrategyExecution.LIMIT.getCode() ? StrategyExecution.LIMIT : value == StrategyExecution.START.getCode() ? StrategyExecution.START : value == StrategyExecution.MARKET.getCode() ? StrategyExecution.MARKET : StrategyExecution.UNKNOWN;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static StrategyExecution valueOf(String str) {
        return (StrategyExecution) Enum.valueOf(StrategyExecution.class, str);
    }

    public static StrategyExecution[] values() {
        return (StrategyExecution[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @JvmStatic
    public static final StrategyExecution getValue(int i) {
        return INSTANCE.getValue(i);
    }

    public static EnumEntries<StrategyExecution> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StrategyExecution[] $values() {
        return new StrategyExecution[]{UNKNOWN, LIMIT, MARKET, START};
    }
}
