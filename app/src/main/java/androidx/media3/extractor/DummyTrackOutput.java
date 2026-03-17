package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.TrackOutput;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DummyTrackOutput implements TrackOutput {
    private final DiscardingTrackOutput FlutterError = new DiscardingTrackOutput();

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(Format format) {
        this.FlutterError.ColorUtilsCompanion(format);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int ColorUtils(DataReader dataReader, int i, boolean z) throws IOException {
        return this.FlutterError.ColorUtils(dataReader, i, z);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void FlutterError(ParsableByteArray parsableByteArray, int i) {
        this.FlutterError.FlutterError(parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        return this.FlutterError.FlutterError(dataReader, i, z, i2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
        this.FlutterError.IsEnabledMessage(parsableByteArray, i, i2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        this.FlutterError.ColorUtilsCompanion(j, i, i2, i3, cryptoData);
    }
}
