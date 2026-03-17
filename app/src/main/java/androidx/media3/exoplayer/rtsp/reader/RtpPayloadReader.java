package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes6.dex */
public interface RtpPayloadReader {

    public interface Factory {
    }

    void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException;

    void FlutterError(long j);

    void IsEnabledMessageCompanion(long j, long j2);

    void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i);
}
