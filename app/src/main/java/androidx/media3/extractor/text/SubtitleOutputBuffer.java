package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderOutputBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {
    public long ToggleMessage;
    public Subtitle WakelockPlusApi;

    public final void ColorUtilsCompanion(long j, Subtitle subtitle, long j2) {
        this.FlutterError = j;
        this.WakelockPlusApi = subtitle;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.FlutterError;
        }
        this.ToggleMessage = j2;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessage() {
        return ((Subtitle) Assertions.FlutterError(this.WakelockPlusApi)).IsEnabledMessage();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long IsEnabledMessage(int i) {
        return ((Subtitle) Assertions.FlutterError(this.WakelockPlusApi)).IsEnabledMessage(i) + this.ToggleMessage;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessageCompanion(long j) {
        return ((Subtitle) Assertions.FlutterError(this.WakelockPlusApi)).IsEnabledMessageCompanion(j - this.ToggleMessage);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final List<Cue> FlutterError(long j) {
        return ((Subtitle) Assertions.FlutterError(this.WakelockPlusApi)).FlutterError(j - this.ToggleMessage);
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    public final void FlutterError() {
        super.FlutterError();
        this.WakelockPlusApi = null;
    }
}
