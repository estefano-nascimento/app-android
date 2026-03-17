package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.TrackOutput;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscardingTrackOutput implements TrackOutput {
    private final byte[] IsEnabledMessageCompanion = new byte[4096];

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(Format format) {
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        int iColorUtilsCompanion = dataReader.ColorUtilsCompanion(this.IsEnabledMessageCompanion, 0, Math.min(this.IsEnabledMessageCompanion.length, i));
        if (iColorUtilsCompanion != -1) {
            return iColorUtilsCompanion;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
        TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
        return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
    }
}
