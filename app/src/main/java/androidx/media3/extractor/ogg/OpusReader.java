package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import androidx.media3.extractor.ogg.StreamReader;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
final class OpusReader extends StreamReader {
    private static final byte[] WakelockPlusApiCodec = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] WakelockPlusApiCompanion = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean WakelockPlusApiCompanioncodec2;

    OpusReader() {
    }

    public static boolean FlutterError(ParsableByteArray parsableByteArray) {
        return ColorUtils(parsableByteArray, WakelockPlusApiCodec);
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final void ColorUtilsCompanion(boolean z) {
        super.ColorUtilsCompanion(z);
        if (z) {
            this.WakelockPlusApiCompanioncodec2 = false;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    @EnsuresNonNullIf
    protected final boolean IsEnabledMessage(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) throws ParserException {
        if (ColorUtils(parsableByteArray, WakelockPlusApiCodec)) {
            byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtilsCompanion);
            int iIsEnabledMessageCompanion = OpusUtil.IsEnabledMessageCompanion(bArrCopyOf);
            List<byte[]> listColorUtilsCompanion = OpusUtil.ColorUtilsCompanion(bArrCopyOf);
            if (setupData.FlutterError != null) {
                return true;
            }
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS);
            builder.FlutterError = iIsEnabledMessageCompanion;
            builder.ICustomTabsServiceStubProxy = com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE;
            builder._CREATION = listColorUtilsCompanion;
            setupData.FlutterError = new Format(builder, (byte) 0);
            return true;
        }
        byte[] bArr = WakelockPlusApiCompanion;
        if (ColorUtils(parsableByteArray, bArr)) {
            Assertions.IsEnabledMessageCompanion(setupData.FlutterError);
            if (this.WakelockPlusApiCompanioncodec2) {
                return true;
            }
            this.WakelockPlusApiCompanioncodec2 = true;
            parsableByteArray.IsEnabledMessageCompanion(bArr.length);
            Metadata metadataIsEnabledMessageCompanion = VorbisUtil.IsEnabledMessageCompanion(ImmutableList.copyOf(VorbisUtil.IsEnabledMessageCompanion(parsableByteArray, false, false).FlutterError));
            if (metadataIsEnabledMessageCompanion == null) {
                return true;
            }
            Format.Builder builder2 = new Format.Builder(setupData.FlutterError, (byte) 0);
            Metadata metadata = setupData.FlutterError.INotificationSideChannelStubProxy;
            if (metadata != null) {
                metadataIsEnabledMessageCompanion = metadataIsEnabledMessageCompanion.IsEnabledMessageCompanion(metadata.entries);
            }
            builder2.ICustomTabsCallbackStub = metadataIsEnabledMessageCompanion;
            setupData.FlutterError = new Format(builder2, (byte) 0);
            return true;
        }
        Assertions.IsEnabledMessageCompanion(setupData.FlutterError);
        return false;
    }

    private static boolean ColorUtils(ParsableByteArray parsableByteArray, byte[] bArr) {
        boolean z = false;
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < bArr.length) {
            return false;
        }
        int i = parsableByteArray.ColorUtils;
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.IsEnabledMessageCompanion(bArr2, 0, bArr.length);
        if (i >= 0 && i <= parsableByteArray.ColorUtilsCompanion) {
            z = true;
        }
        Assertions.ColorUtilsCompanion(z);
        parsableByteArray.ColorUtils = i;
        return Arrays.equals(bArr2, bArr);
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final long IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        return (((long) this.Messages_gKt) * OpusUtil.ColorUtils(parsableByteArray.IsEnabledMessage)) / 1000000;
    }
}
