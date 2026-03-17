package androidx.media3.extractor.mp3;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class XingFrame {
    public final long ColorUtils;
    public final MpegAudioUtil.Header ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final long IsEnabledMessageCompanion;
    public final long[] ToggleMessage;

    private XingFrame(MpegAudioUtil.Header header, long j, long j2, long[] jArr, int i, int i2) {
        this.ColorUtilsCompanion = new MpegAudioUtil.Header(header);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = j2;
        this.ToggleMessage = jArr;
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
    }

    public static XingFrame IsEnabledMessage(MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        long[] jArr;
        int i;
        int i2;
        int iFlutterError = parsableByteArray.FlutterError();
        int i_BOUNDARY = (iFlutterError & 1) != 0 ? parsableByteArray._BOUNDARY() : -1;
        long jICustomTabsCallbackDefault = (iFlutterError & 2) != 0 ? parsableByteArray.ICustomTabsCallbackDefault() : -1L;
        if ((iFlutterError & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                parsableByteArray.ColorUtils = parsableByteArray.ColorUtils + 1;
                jArr2[i3] = bArr[r8] & 255;
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iFlutterError & 8) != 0) {
            parsableByteArray.IsEnabledMessageCompanion(4);
        }
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= 24) {
            parsableByteArray.IsEnabledMessageCompanion(21);
            int iCoroutineDebuggingKt = parsableByteArray.CoroutineDebuggingKt();
            i = (iCoroutineDebuggingKt & 16773120) >> 12;
            i2 = iCoroutineDebuggingKt & 4095;
        } else {
            i = -1;
            i2 = -1;
        }
        return new XingFrame(header, i_BOUNDARY, jICustomTabsCallbackDefault, jArr, i, i2);
    }

    public final long IsEnabledMessage() {
        long j = this.IsEnabledMessageCompanion;
        return (j == -1 || j == 0) ? C.TIME_UNSET : Util.ColorUtils((j * ((long) this.ColorUtilsCompanion.WakelockPlusApiCompanion)) - 1, this.ColorUtilsCompanion.ColorUtilsCompanion);
    }
}
