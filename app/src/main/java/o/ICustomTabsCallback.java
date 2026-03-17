package o;

/* JADX INFO: loaded from: classes5.dex */
public class ICustomTabsCallback {
    public int ColorUtilsCompanion;
    public int FlutterError;
    public int IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    public static int IsEnabledMessageCompanion(int i) {
        ColorUtils colorUtils = ColorUtils.FlutterError;
        return ((colorUtils.ColorUtils[0][(i >>> 24) & 255] + colorUtils.ColorUtils[1][(i >>> 16) & 255]) ^ colorUtils.ColorUtils[2][(i >>> 8) & 255]) + colorUtils.ColorUtils[3][i & 255];
    }
}
