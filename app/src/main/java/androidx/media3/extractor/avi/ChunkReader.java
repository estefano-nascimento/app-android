package androidx.media3.extractor.avi;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class ChunkReader {
    private final int ArtificialStackFrames;
    int ColorUtils;
    final int ColorUtilsCompanion;
    int FlutterError;
    final int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    protected final TrackOutput Messages_gKt;
    long[] ToggleMessage;
    int ToggleMessageCompanion;
    int[] WakelockPlusApi;
    private final long WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;

    public ChunkReader(int i, int i2, long j, int i3, TrackOutput trackOutput) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        Assertions.ColorUtilsCompanion(z);
        this.WakelockPlusApiCodec = j;
        this.ArtificialStackFrames = i3;
        this.Messages_gKt = trackOutput;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.IsEnabledMessage = (i2 == 2 ? 1667497984 : 1651965952) | i4;
        this.ColorUtilsCompanion = i2 == 2 ? i4 | 1650720768 : -1;
        this.ToggleMessage = new long[512];
        this.WakelockPlusApi = new int[512];
    }

    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        int i = this.FlutterError;
        int iColorUtils = i - this.Messages_gKt.ColorUtils(extractorInput, i, false);
        this.FlutterError = iColorUtils;
        boolean z = iColorUtils == 0;
        if (z) {
            if (this.IsEnabledMessageCompanion > 0) {
                TrackOutput trackOutput = this.Messages_gKt;
                int i2 = this.ColorUtils;
                trackOutput.ColorUtilsCompanion((this.WakelockPlusApiCodec * ((long) i2)) / ((long) this.ArtificialStackFrames), Arrays.binarySearch(this.WakelockPlusApi, i2) >= 0 ? 1 : 0, this.IsEnabledMessageCompanion, 0, null);
            }
            this.ColorUtils++;
        }
        return z;
    }

    private SeekPoint IsEnabledMessageCompanion(int i) {
        return new SeekPoint(((long) this.WakelockPlusApi[i]) * (this.WakelockPlusApiCodec / ((long) this.ArtificialStackFrames)), this.ToggleMessage[i]);
    }

    public final SeekMap.SeekPoints ColorUtils(long j) {
        int i = (int) (j / (this.WakelockPlusApiCodec / ((long) this.ArtificialStackFrames)));
        int iFlutterError = Util.FlutterError(this.WakelockPlusApi, i, true, true);
        if (this.WakelockPlusApi[iFlutterError] == i) {
            return new SeekMap.SeekPoints(IsEnabledMessageCompanion(iFlutterError));
        }
        SeekPoint seekPointIsEnabledMessageCompanion = IsEnabledMessageCompanion(iFlutterError);
        int i2 = iFlutterError + 1;
        if (i2 < this.ToggleMessage.length) {
            return new SeekMap.SeekPoints(seekPointIsEnabledMessageCompanion, IsEnabledMessageCompanion(i2));
        }
        return new SeekMap.SeekPoints(seekPointIsEnabledMessageCompanion);
    }
}
