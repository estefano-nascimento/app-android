package br.com.xpinc.stock.commons.preferences;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StocksPreferencesKeys {
    private static final /* synthetic */ StocksPreferencesKeys[] ColorUtils;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    public static final StocksPreferencesKeys IsEnabledMessage = new StocksPreferencesKeys("STOCK_TRADING_SETTINGS", "stockTradingSettings");
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    private StocksPreferencesKeys(String str, String str2) {
        this.IsEnabledMessage = str2;
    }

    static {
        StocksPreferencesKeys[] stocksPreferencesKeysArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtils = stocksPreferencesKeysArrIsEnabledMessageCompanion;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(stocksPreferencesKeysArrIsEnabledMessageCompanion);
        int i = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static StocksPreferencesKeys valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StocksPreferencesKeys stocksPreferencesKeys = (StocksPreferencesKeys) Enum.valueOf(StocksPreferencesKeys.class, str);
        int i4 = IsEnabledMessageCompanion + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stocksPreferencesKeys;
    }

    public static StocksPreferencesKeys[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (StocksPreferencesKeys[]) ColorUtils.clone();
        }
        int i3 = 78 / 0;
        return (StocksPreferencesKeys[]) ColorUtils.clone();
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final /* synthetic */ StocksPreferencesKeys[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        Messages_gKt = i3 % 128;
        StocksPreferencesKeys[] stocksPreferencesKeysArr = i3 % 2 == 0 ? new StocksPreferencesKeys[]{IsEnabledMessage} : new StocksPreferencesKeys[]{IsEnabledMessage};
        int i4 = i2 + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return stocksPreferencesKeysArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
