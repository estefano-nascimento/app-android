package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StrategyExecution;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "LIMIT", "MARKET", "START"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StrategyExecution {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StrategyExecution[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final StrategyExecution UNKNOWN = new StrategyExecution("UNKNOWN", 0);
    public static final StrategyExecution LIMIT = new StrategyExecution("LIMIT", 1);
    public static final StrategyExecution MARKET = new StrategyExecution("MARKET", 2);
    public static final StrategyExecution START = new StrategyExecution("START", 3);

    private StrategyExecution(String str, int i) {
    }

    static {
        StrategyExecution[] strategyExecutionArr$values = $values();
        $VALUES = strategyExecutionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyExecutionArr$values);
        int i = FlutterError + 89;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static StrategyExecution valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StrategyExecution strategyExecution = (StrategyExecution) Enum.valueOf(StrategyExecution.class, str);
        int i4 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strategyExecution;
    }

    public static StrategyExecution[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (StrategyExecution[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<StrategyExecution> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<StrategyExecution> enumEntries = $ENTRIES;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ StrategyExecution[] $values() {
        StrategyExecution[] strategyExecutionArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            strategyExecutionArr = new StrategyExecution[4];
            strategyExecutionArr[0] = UNKNOWN;
            strategyExecutionArr[1] = LIMIT;
            strategyExecutionArr[2] = MARKET;
            strategyExecutionArr[4] = START;
        } else {
            strategyExecutionArr = new StrategyExecution[]{UNKNOWN, LIMIT, MARKET, START};
        }
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strategyExecutionArr;
        }
        throw null;
    }
}
