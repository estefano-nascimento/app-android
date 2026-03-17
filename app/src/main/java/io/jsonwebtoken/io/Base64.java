package io.jsonwebtoken.io;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
final class Base64 {
    private static final int[] ColorUtils;
    static final Base64 ColorUtilsCompanion;
    static final Base64 FlutterError;
    private static final char[] IsEnabledMessage;
    private static final char[] IsEnabledMessageCompanion;
    private static final int Messages_gKt;
    private static final int[] ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private final int[] WakelockPlusApi;
    private final char[] WakelockPlusApiCompanion;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        IsEnabledMessageCompanion = charArray;
        IsEnabledMessage = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        int[] iArr = new int[256];
        ToggleMessage = iArr;
        int[] iArr2 = new int[256];
        ColorUtils = iArr2;
        Messages_gKt = 255;
        Arrays.fill(iArr, -1);
        System.arraycopy(iArr, 0, iArr2, 0, 256);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            ToggleMessage[IsEnabledMessageCompanion[i]] = i;
            ColorUtils[IsEnabledMessage[i]] = i;
        }
        ToggleMessage[61] = 0;
        ColorUtils[61] = 0;
        ColorUtilsCompanion = new Base64(false);
        FlutterError = new Base64(true);
    }

    private Base64(boolean z) {
        this.ToggleMessageCompanion = z;
        this.WakelockPlusApiCompanion = z ? IsEnabledMessage : IsEnabledMessageCompanion;
        this.WakelockPlusApi = z ? ColorUtils : ToggleMessage;
    }
}
