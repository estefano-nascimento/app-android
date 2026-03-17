package androidx.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import com.appsamurai.storyly.exoplayer2.extractor.audio.WavUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class WavHeaderReader {
    public static boolean IsEnabledMessage(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeaderIsEnabledMessageCompanion = ChunkHeader.IsEnabledMessageCompanion(extractorInput, parsableByteArray);
        if (chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion != 1380533830 && chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion != 1380333108) {
            return false;
        }
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 4);
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        int iFlutterError = parsableByteArray.FlutterError();
        if (iFlutterError == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder("Unsupported form type: ");
        sb.append(iFlutterError);
        Log.FlutterError("WavHeaderReader", sb.toString());
        return false;
    }

    public static long ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeaderIsEnabledMessageCompanion = ChunkHeader.IsEnabledMessageCompanion(extractorInput, parsableByteArray);
        if (chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion != 1685272116) {
            extractorInput.IsEnabledMessageCompanion();
            return -1L;
        }
        extractorInput.IsEnabledMessage(8);
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 8);
        long jColorUtilsCompanion = parsableByteArray.ColorUtilsCompanion();
        extractorInput.IsEnabledMessageCompanion(((int) chunkHeaderIsEnabledMessageCompanion.FlutterError) + 8);
        return jColorUtilsCompanion;
    }

    public static WavFormat IsEnabledMessageCompanion(ExtractorInput extractorInput) throws IOException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        ChunkHeader chunkHeaderIsEnabledMessage = IsEnabledMessage(WavUtil.FMT_FOURCC, extractorInput, parsableByteArray);
        Assertions.FlutterError(chunkHeaderIsEnabledMessage.FlutterError >= 16);
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 16);
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        int iToggleMessageCompanion = parsableByteArray.ToggleMessageCompanion();
        int iToggleMessageCompanion2 = parsableByteArray.ToggleMessageCompanion();
        int iMessages_gKt = parsableByteArray.Messages_gKt();
        int iMessages_gKt2 = parsableByteArray.Messages_gKt();
        int iToggleMessageCompanion3 = parsableByteArray.ToggleMessageCompanion();
        int iToggleMessageCompanion4 = parsableByteArray.ToggleMessageCompanion();
        int i = ((int) chunkHeaderIsEnabledMessage.FlutterError) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            extractorInput.IsEnabledMessageCompanion(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = Util.ColorUtilsCompanion;
        }
        extractorInput.IsEnabledMessageCompanion((int) (extractorInput.FlutterError() - extractorInput.ColorUtilsCompanion()));
        return new WavFormat(iToggleMessageCompanion, iToggleMessageCompanion2, iMessages_gKt, iMessages_gKt2, iToggleMessageCompanion3, iToggleMessageCompanion4, bArr);
    }

    public static Pair<Long, Long> ColorUtils(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessageCompanion();
        ChunkHeader chunkHeaderIsEnabledMessage = IsEnabledMessage(1684108385, extractorInput, new ParsableByteArray(8));
        extractorInput.IsEnabledMessageCompanion(8);
        return Pair.create(Long.valueOf(extractorInput.ColorUtilsCompanion()), Long.valueOf(chunkHeaderIsEnabledMessage.FlutterError));
    }

    private static ChunkHeader IsEnabledMessage(int i, ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException {
        ChunkHeader chunkHeaderIsEnabledMessageCompanion = ChunkHeader.IsEnabledMessageCompanion(extractorInput, parsableByteArray);
        while (chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion != i) {
            StringBuilder sb = new StringBuilder("Ignoring unknown WAV chunk: ");
            sb.append(chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion);
            Log.ColorUtils("WavHeaderReader", sb.toString());
            long j = chunkHeaderIsEnabledMessageCompanion.FlutterError;
            long j2 = 8 + j;
            if (chunkHeaderIsEnabledMessageCompanion.FlutterError % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                StringBuilder sb2 = new StringBuilder("Chunk is too large (~2GB+) to skip; id: ");
                sb2.append(chunkHeaderIsEnabledMessageCompanion.IsEnabledMessageCompanion);
                throw ParserException.IsEnabledMessageCompanion(sb2.toString());
            }
            extractorInput.IsEnabledMessageCompanion((int) j2);
            chunkHeaderIsEnabledMessageCompanion = ChunkHeader.IsEnabledMessageCompanion(extractorInput, parsableByteArray);
        }
        return chunkHeaderIsEnabledMessageCompanion;
    }

    private WavHeaderReader() {
    }

    static final class ChunkHeader {
        public final long FlutterError;
        public final int IsEnabledMessageCompanion;

        private ChunkHeader(int i, long j) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = j;
        }

        public static ChunkHeader IsEnabledMessageCompanion(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException {
            extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 8);
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            return new ChunkHeader(parsableByteArray.FlutterError(), parsableByteArray.WakelockPlusApiCompanion());
        }
    }
}
