package androidx.media3.extractor;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes6.dex */
public final class DolbyVisionConfig {
    public final String FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public static DolbyVisionConfig IsEnabledMessage(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.IsEnabledMessageCompanion(2);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        byte b = bArr[i];
        int i2 = (b & 255) >> 1;
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        int i4 = (((bArr2[i3] & 255) >> 3) & 31) | ((b & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        sb.append(i4 >= 10 ? "." : ".0");
        sb.append(i4);
        return new DolbyVisionConfig(i2, i4, sb.toString());
    }

    private DolbyVisionConfig(int i, int i2, String str) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = str;
    }
}
