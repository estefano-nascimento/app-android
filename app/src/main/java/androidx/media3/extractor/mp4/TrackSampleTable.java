package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
final class TrackSampleTable {
    public final int ColorUtils;
    public final int[] ColorUtilsCompanion;
    public final long FlutterError;
    public final long[] IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final long[] ToggleMessage;
    public final Track ToggleMessageCompanion;
    public final int[] WakelockPlusApi;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        Assertions.ColorUtilsCompanion(iArr.length == jArr2.length);
        Assertions.ColorUtilsCompanion(jArr.length == jArr2.length);
        Assertions.ColorUtilsCompanion(iArr2.length == jArr2.length);
        this.ToggleMessageCompanion = track;
        this.IsEnabledMessage = jArr;
        this.WakelockPlusApi = iArr;
        this.ColorUtils = i;
        this.ToggleMessage = jArr2;
        this.ColorUtilsCompanion = iArr2;
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int IsEnabledMessage(long j) {
        for (int iColorUtilsCompanion = Util.ColorUtilsCompanion(this.ToggleMessage, j, false); iColorUtilsCompanion >= 0; iColorUtilsCompanion--) {
            if ((this.ColorUtilsCompanion[iColorUtilsCompanion] & 1) != 0) {
                return iColorUtilsCompanion;
            }
        }
        return -1;
    }

    public final int ColorUtilsCompanion(long j) {
        for (int iColorUtils = Util.ColorUtils(this.ToggleMessage, j, true); iColorUtils < this.ToggleMessage.length; iColorUtils++) {
            if ((this.ColorUtilsCompanion[iColorUtils] & 1) != 0) {
                return iColorUtils;
            }
        }
        return -1;
    }
}
