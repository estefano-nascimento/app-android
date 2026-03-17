package androidx.profileinstaller;

import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
class DexProfileData {
    final String ColorUtils;
    int[] ColorUtilsCompanion;
    final String FlutterError;
    int IsEnabledMessage;
    final long IsEnabledMessageCompanion;
    final TreeMap<Integer, Integer> ToggleMessage;
    final int ToggleMessageCompanion;
    long WakelockPlusApi = 0;
    final int WakelockPlusApiCompanion;

    DexProfileData(String str, String str2, long j, int i, int i2, int i3, int[] iArr, TreeMap<Integer, Integer> treeMap) {
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = i;
        this.WakelockPlusApiCompanion = i2;
        this.ToggleMessageCompanion = i3;
        this.ColorUtilsCompanion = iArr;
        this.ToggleMessage = treeMap;
    }
}
