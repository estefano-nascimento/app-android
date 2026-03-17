package androidx.media3.extractor.text.ssa;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes6.dex */
final class SsaDialogueFormat {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    private SsaDialogueFormat(int i, int i2, int i3, int i4, int i5) {
        this.FlutterError = i;
        this.IsEnabledMessage = i2;
        this.IsEnabledMessageCompanion = i3;
        this.ColorUtils = i4;
        this.ColorUtilsCompanion = i5;
    }

    public static SsaDialogueFormat FlutterError(String str) {
        byte b;
        Assertions.ColorUtilsCompanion(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            String lowerCase = Ascii.toLowerCase(strArrSplit[i5].trim());
            lowerCase.hashCode();
            switch (lowerCase.hashCode()) {
                case 100571:
                    b = lowerCase.equals(TtmlNode.END) ? (byte) 0 : (byte) -1;
                    break;
                case 3556653:
                    b = lowerCase.equals("text") ? (byte) 1 : (byte) -1;
                    break;
                case 109757538:
                    b = lowerCase.equals("start") ? (byte) 2 : (byte) -1;
                    break;
                case 109780401:
                    b = lowerCase.equals("style") ? (byte) 3 : (byte) -1;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                i2 = i5;
            } else if (b == 1) {
                i4 = i5;
            } else if (b == 2) {
                i = i5;
            } else if (b == 3) {
                i3 = i5;
            }
        }
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i, i2, i3, i4, strArrSplit.length);
    }
}
