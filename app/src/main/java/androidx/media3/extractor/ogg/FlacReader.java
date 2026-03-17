package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.ogg.StreamReader;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
final class FlacReader extends StreamReader {
    private FlacOggSeeker WakelockPlusApiCompanion;
    private FlacStreamMetadata WakelockPlusApiCompanionExternalSyntheticLambda1;

    FlacReader() {
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final void ColorUtilsCompanion(boolean z) {
        super.ColorUtilsCompanion(z);
        if (z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.WakelockPlusApiCompanion = null;
        }
    }

    static final class FlacOggSeeker implements OggSeeker {
        private FlacStreamMetadata.SeekTable ColorUtils;
        private FlacStreamMetadata ColorUtilsCompanion;
        long IsEnabledMessage = -1;
        private long FlutterError = -1;

        public FlacOggSeeker(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.ColorUtilsCompanion = flacStreamMetadata;
            this.ColorUtils = seekTable;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final void ColorUtilsCompanion(long j) {
            long[] jArr = this.ColorUtils.IsEnabledMessageCompanion;
            this.FlutterError = jArr[Util.ColorUtilsCompanion(jArr, j, true)];
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final SeekMap ColorUtils() {
            Assertions.FlutterError(this.IsEnabledMessage != -1);
            return new FlacSeekTableSeekMap(this.ColorUtilsCompanion, this.IsEnabledMessage);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final long FlutterError(ExtractorInput extractorInput) {
            long j = this.FlutterError;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.FlutterError = -1L;
            return j2;
        }
    }

    public static boolean FlutterError(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= 5) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i + 1;
            if ((bArr[i] & 255) == 127 && parsableByteArray.ICustomTabsCallbackDefault() == 1179402563) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final long IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.IsEnabledMessage[0] != -1) {
            return -1L;
        }
        int i = (parsableByteArray.IsEnabledMessage[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.IsEnabledMessageCompanion(4);
            parsableByteArray.ICustomTabsCallbackStub();
        }
        int iIsEnabledMessageCompanion = FlacFrameReader.IsEnabledMessageCompanion(parsableByteArray, i);
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        return iIsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    @EnsuresNonNullIf
    protected final boolean IsEnabledMessage(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        FlacStreamMetadata flacStreamMetadata = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(bArr, 17);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = flacStreamMetadata2;
            setupData.FlutterError = flacStreamMetadata2.IsEnabledMessageCompanion(Arrays.copyOfRange(bArr, 9, parsableByteArray.ColorUtilsCompanion), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) == 3) {
            FlacStreamMetadata.SeekTable seekTableFlutterError = FlacMetadataReader.FlutterError(parsableByteArray);
            FlacStreamMetadata flacStreamMetadataIsEnabledMessage = flacStreamMetadata.IsEnabledMessage(seekTableFlutterError);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = flacStreamMetadataIsEnabledMessage;
            this.WakelockPlusApiCompanion = new FlacOggSeeker(flacStreamMetadataIsEnabledMessage, seekTableFlutterError);
            return true;
        }
        if (b != -1) {
            return true;
        }
        FlacOggSeeker flacOggSeeker = this.WakelockPlusApiCompanion;
        if (flacOggSeeker != null) {
            flacOggSeeker.IsEnabledMessage = j;
            setupData.ColorUtilsCompanion = this.WakelockPlusApiCompanion;
        }
        Assertions.FlutterError(setupData.FlutterError);
        return false;
    }
}
