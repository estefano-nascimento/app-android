package br.com.xpinc.mobile.soma.cards;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardBetweenAccountsState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardBetweenAccountsState {
    private static final /* synthetic */ SomaXpCardBetweenAccountsState[] ColorUtilsCompanion;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final SomaXpCardBetweenAccountsState ColorUtils = new SomaXpCardBetweenAccountsState("SUCCESS", 0);
    public static final SomaXpCardBetweenAccountsState IsEnabledMessageCompanion = new SomaXpCardBetweenAccountsState("ERROR", 1);

    private SomaXpCardBetweenAccountsState(String str, int i) {
    }

    static {
        SomaXpCardBetweenAccountsState[] somaXpCardBetweenAccountsStateArrColorUtils = ColorUtils();
        ColorUtilsCompanion = somaXpCardBetweenAccountsStateArrColorUtils;
        FlutterError = EnumEntriesKt.enumEntries(somaXpCardBetweenAccountsStateArrColorUtils);
        int i = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static SomaXpCardBetweenAccountsState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardBetweenAccountsState somaXpCardBetweenAccountsState = (SomaXpCardBetweenAccountsState) Enum.valueOf(SomaXpCardBetweenAccountsState.class, str);
        int i4 = IsEnabledMessage + 79;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaXpCardBetweenAccountsState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SomaXpCardBetweenAccountsState[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (SomaXpCardBetweenAccountsState[]) ColorUtilsCompanion.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ SomaXpCardBetweenAccountsState[] ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaXpCardBetweenAccountsState[] somaXpCardBetweenAccountsStateArr = {ColorUtils, IsEnabledMessageCompanion};
        int i5 = i2 + 65;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return somaXpCardBetweenAccountsStateArr;
    }
}
