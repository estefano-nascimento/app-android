package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class FlacStreamMetadata {
    public final long ArtificialStackFrames;
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    final Metadata Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final SeekTable WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanion;

    private static int FlutterError(int i) {
        switch (i) {
            case 8000:
                return 4;
            case com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    private static int IsEnabledMessage(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static class SeekTable {
        public final long[] FlutterError;
        public final long[] IsEnabledMessageCompanion;

        public SeekTable(long[] jArr, long[] jArr2) {
            this.IsEnabledMessageCompanion = jArr;
            this.FlutterError = jArr2;
        }
    }

    public FlacStreamMetadata(byte[] bArr, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        int i2 = i * 8;
        int i3 = i2 / 8;
        parsableBitArray.FlutterError = i3;
        parsableBitArray.IsEnabledMessage = i2 - (i3 * 8);
        parsableBitArray.FlutterError();
        this.WakelockPlusApiCompanion = parsableBitArray.IsEnabledMessage(16);
        this.ColorUtilsCompanion = parsableBitArray.IsEnabledMessage(16);
        this.ToggleMessage = parsableBitArray.IsEnabledMessage(24);
        this.ColorUtils = parsableBitArray.IsEnabledMessage(24);
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(20);
        this.ToggleMessageCompanion = iIsEnabledMessage;
        this.WakelockPlusApi = FlutterError(iIsEnabledMessage);
        this.IsEnabledMessage = parsableBitArray.IsEnabledMessage(3) + 1;
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(5) + 1;
        this.FlutterError = iIsEnabledMessage2;
        this.IsEnabledMessageCompanion = IsEnabledMessage(iIsEnabledMessage2);
        this.ArtificialStackFrames = parsableBitArray.FlutterError(36);
        this.WakelockPlusApiCodec = null;
        this.Messages_gKt = null;
    }

    FlacStreamMetadata(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, SeekTable seekTable, Metadata metadata) {
        this.WakelockPlusApiCompanion = i;
        this.ColorUtilsCompanion = i2;
        this.ToggleMessage = i3;
        this.ColorUtils = i4;
        this.ToggleMessageCompanion = i5;
        this.WakelockPlusApi = FlutterError(i5);
        this.IsEnabledMessage = i6;
        this.FlutterError = i7;
        this.IsEnabledMessageCompanion = IsEnabledMessage(i7);
        this.ArtificialStackFrames = j;
        this.WakelockPlusApiCodec = seekTable;
        this.Messages_gKt = metadata;
    }

    public final long IsEnabledMessage() {
        long j = this.ArtificialStackFrames;
        if (j == 0) {
            return C.TIME_UNSET;
        }
        return (j * 1000000) / ((long) this.ToggleMessageCompanion);
    }

    public final Format IsEnabledMessageCompanion(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i = this.ColorUtils;
        if (i <= 0) {
            i = -1;
        }
        Metadata metadata2 = this.Messages_gKt;
        if (metadata2 != null) {
            metadata = metadata == null ? metadata2 : metadata2.IsEnabledMessageCompanion(metadata.entries);
        }
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_FLAC);
        builder.ICustomTabsCallback = i;
        builder.FlutterError = this.IsEnabledMessage;
        builder.ICustomTabsServiceStubProxy = this.ToggleMessageCompanion;
        builder.ICustomTabsCallback_Parcel = Util.FlutterError(this.FlutterError);
        builder._CREATION = Collections.singletonList(bArr);
        builder.ICustomTabsCallbackStub = metadata;
        return new Format(builder, (byte) 0);
    }

    public final FlacStreamMetadata IsEnabledMessage(SeekTable seekTable) {
        return new FlacStreamMetadata(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.ToggleMessage, this.ColorUtils, this.ToggleMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ArtificialStackFrames, seekTable, this.Messages_gKt);
    }
}
