package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes6.dex */
abstract class TagPayloadReader {
    protected final TrackOutput FlutterError;

    protected abstract boolean FlutterError(ParsableByteArray parsableByteArray) throws ParserException;

    protected abstract boolean IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, long j) throws ParserException;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(TrackOutput trackOutput) {
        this.FlutterError = trackOutput;
    }

    public final boolean IsEnabledMessage(ParsableByteArray parsableByteArray, long j) throws ParserException {
        return FlutterError(parsableByteArray) && IsEnabledMessageCompanion(parsableByteArray, j);
    }
}
