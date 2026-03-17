package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ts.TsPayloadReader;

/* JADX INFO: loaded from: classes6.dex */
public interface ElementaryStreamReader {
    void ColorUtilsCompanion(boolean z);

    void FlutterError(long j, int i);

    void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);

    void IsEnabledMessage();

    void IsEnabledMessage(ParsableByteArray parsableByteArray) throws ParserException;
}
