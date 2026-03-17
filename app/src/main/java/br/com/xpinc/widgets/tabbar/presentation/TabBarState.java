package br.com.xpinc.widgets.tabbar.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/presentation/TabBarState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarState {
    private static final /* synthetic */ TabBarState[] FlutterError;
    private static int IsEnabledMessage = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public static final TabBarState ColorUtilsCompanion = new TabBarState("HIDDEN", 0);
    public static final TabBarState ColorUtils = new TabBarState("SHOWN", 1);

    private TabBarState(String str, int i) {
    }

    static {
        TabBarState[] tabBarStateArrFlutterError = FlutterError();
        FlutterError = tabBarStateArrFlutterError;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(tabBarStateArrFlutterError);
        int i = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TabBarState valueOf(String str) {
        TabBarState tabBarState;
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            tabBarState = (TabBarState) Enum.valueOf(TabBarState.class, str);
            int i3 = 42 / 0;
        } else {
            tabBarState = (TabBarState) Enum.valueOf(TabBarState.class, str);
        }
        int i4 = Messages_gKt + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarState;
        }
        throw null;
    }

    public static TabBarState[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (TabBarState[]) FlutterError.clone();
        }
        throw null;
    }

    private static final /* synthetic */ TabBarState[] FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        TabBarState[] tabBarStateArr = {ColorUtilsCompanion, ColorUtils};
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return tabBarStateArr;
    }
}
