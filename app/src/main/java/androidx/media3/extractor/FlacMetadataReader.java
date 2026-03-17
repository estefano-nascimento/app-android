package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class FlacMetadataReader {

    public static final class FlacStreamMetadataHolder {
        public FlacStreamMetadata IsEnabledMessageCompanion;

        public FlacStreamMetadataHolder(FlacStreamMetadata flacStreamMetadata) {
            this.IsEnabledMessageCompanion = flacStreamMetadata;
        }
    }

    public static Metadata IsEnabledMessageCompanion(ExtractorInput extractorInput, boolean z) throws Throwable {
        Metadata metadataIsEnabledMessage = new Id3Peeker().IsEnabledMessage(extractorInput, z ? null : Id3Decoder.IsEnabledMessage);
        if (metadataIsEnabledMessage == null || metadataIsEnabledMessage.entries.length == 0) {
            return null;
        }
        return metadataIsEnabledMessage;
    }

    public static boolean IsEnabledMessageCompanion(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 4);
        return parsableByteArray.ICustomTabsCallbackDefault() == 1716281667;
    }

    public static Metadata IsEnabledMessage(ExtractorInput extractorInput, boolean z) throws Throwable {
        extractorInput.IsEnabledMessageCompanion();
        long jFlutterError = extractorInput.FlutterError();
        Metadata metadataIsEnabledMessageCompanion = IsEnabledMessageCompanion(extractorInput, z);
        extractorInput.IsEnabledMessageCompanion((int) (extractorInput.FlutterError() - jFlutterError));
        return metadataIsEnabledMessageCompanion;
    }

    public static void FlutterError(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.IsEnabledMessage(parsableByteArray.IsEnabledMessage, 0, 4);
        if (parsableByteArray.ICustomTabsCallbackDefault() != 1716281667) {
            throw ParserException.ColorUtils("Failed to read FLAC stream marker.", null);
        }
    }

    public static boolean IsEnabledMessage(ExtractorInput extractorInput, FlacStreamMetadataHolder flacStreamMetadataHolder) throws IOException {
        extractorInput.IsEnabledMessageCompanion();
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[4]);
        extractorInput.IsEnabledMessageCompanion(parsableBitArray.ColorUtils, 0, 4);
        boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(7);
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(24) + 4;
        if (iIsEnabledMessage == 0) {
            byte[] bArr = new byte[38];
            extractorInput.IsEnabledMessage(bArr, 0, 38);
            flacStreamMetadataHolder.IsEnabledMessageCompanion = new FlacStreamMetadata(bArr, 4);
        } else {
            FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.IsEnabledMessageCompanion;
            if (flacStreamMetadata == null) {
                throw new IllegalArgumentException();
            }
            if (iIsEnabledMessage == 3) {
                ParsableByteArray parsableByteArray = new ParsableByteArray(iIsEnabledMessage2);
                extractorInput.IsEnabledMessage(parsableByteArray.IsEnabledMessage, 0, iIsEnabledMessage2);
                flacStreamMetadataHolder.IsEnabledMessageCompanion = flacStreamMetadata.IsEnabledMessage(FlutterError(parsableByteArray));
            } else if (iIsEnabledMessage == 4) {
                ParsableByteArray parsableByteArray2 = new ParsableByteArray(iIsEnabledMessage2);
                extractorInput.IsEnabledMessage(parsableByteArray2.IsEnabledMessage, 0, iIsEnabledMessage2);
                parsableByteArray2.IsEnabledMessageCompanion(4);
                Metadata metadataIsEnabledMessageCompanion = VorbisUtil.IsEnabledMessageCompanion(Arrays.asList(VorbisUtil.IsEnabledMessageCompanion(parsableByteArray2, false, false).FlutterError));
                Metadata metadata = flacStreamMetadata.Messages_gKt;
                if (metadata != null) {
                    metadataIsEnabledMessageCompanion = metadataIsEnabledMessageCompanion == null ? metadata : metadata.IsEnabledMessageCompanion(metadataIsEnabledMessageCompanion.entries);
                }
                flacStreamMetadataHolder.IsEnabledMessageCompanion = new FlacStreamMetadata(flacStreamMetadata.WakelockPlusApiCompanion, flacStreamMetadata.ColorUtilsCompanion, flacStreamMetadata.ToggleMessage, flacStreamMetadata.ColorUtils, flacStreamMetadata.ToggleMessageCompanion, flacStreamMetadata.IsEnabledMessage, flacStreamMetadata.FlutterError, flacStreamMetadata.ArtificialStackFrames, flacStreamMetadata.WakelockPlusApiCodec, metadataIsEnabledMessageCompanion);
            } else if (iIsEnabledMessage == 6) {
                ParsableByteArray parsableByteArray3 = new ParsableByteArray(iIsEnabledMessage2);
                extractorInput.IsEnabledMessage(parsableByteArray3.IsEnabledMessage, 0, iIsEnabledMessage2);
                parsableByteArray3.IsEnabledMessageCompanion(4);
                Metadata metadata2 = new Metadata(ImmutableList.of(PictureFrame.IsEnabledMessageCompanion(parsableByteArray3)));
                Metadata metadata3 = flacStreamMetadata.Messages_gKt;
                if (metadata3 != null) {
                    metadata2 = metadata3.IsEnabledMessageCompanion(metadata2.entries);
                }
                flacStreamMetadataHolder.IsEnabledMessageCompanion = new FlacStreamMetadata(flacStreamMetadata.WakelockPlusApiCompanion, flacStreamMetadata.ColorUtilsCompanion, flacStreamMetadata.ToggleMessage, flacStreamMetadata.ColorUtils, flacStreamMetadata.ToggleMessageCompanion, flacStreamMetadata.IsEnabledMessage, flacStreamMetadata.FlutterError, flacStreamMetadata.ArtificialStackFrames, flacStreamMetadata.WakelockPlusApiCodec, metadata2);
            } else {
                extractorInput.IsEnabledMessageCompanion(iIsEnabledMessage2);
            }
        }
        return zColorUtilsCompanion;
    }

    public static FlacStreamMetadata.SeekTable FlutterError(ParsableByteArray parsableByteArray) {
        parsableByteArray.IsEnabledMessageCompanion(1);
        int iCoroutineDebuggingKt = parsableByteArray.CoroutineDebuggingKt();
        long j = parsableByteArray.ColorUtils;
        long j2 = iCoroutineDebuggingKt;
        int i = iCoroutineDebuggingKt / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jWakelockPlusApi = parsableByteArray.WakelockPlusApi();
            if (jWakelockPlusApi == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jWakelockPlusApi;
            jArrCopyOf2[i2] = parsableByteArray.WakelockPlusApi();
            parsableByteArray.IsEnabledMessageCompanion(2);
            i2++;
        }
        parsableByteArray.IsEnabledMessageCompanion((int) ((j + j2) - ((long) parsableByteArray.ColorUtils)));
        return new FlacStreamMetadata.SeekTable(jArrCopyOf, jArrCopyOf2);
    }

    public static int ColorUtils(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessageCompanion();
        ParsableByteArray parsableByteArray = new ParsableByteArray(2);
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 2);
        int i_CREATION = parsableByteArray._CREATION();
        if ((i_CREATION >> 2) != 16382) {
            extractorInput.IsEnabledMessageCompanion();
            throw ParserException.ColorUtils("First frame does not start with sync code.", null);
        }
        extractorInput.IsEnabledMessageCompanion();
        return i_CREATION;
    }

    private FlacMetadataReader() {
    }
}
