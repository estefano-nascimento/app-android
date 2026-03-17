package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
abstract class StreamReader {
    long ColorUtilsCompanion;
    boolean FlutterError;
    ExtractorOutput IsEnabledMessage;
    OggSeeker IsEnabledMessageCompanion;
    int Messages_gKt;
    TrackOutput ToggleMessage;
    int WakelockPlusApi;
    private long WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    final OggPacket ColorUtils = new OggPacket();
    SetupData ToggleMessageCompanion = new SetupData();

    @EnsuresNonNullIf
    protected abstract boolean IsEnabledMessage(ParsableByteArray parsableByteArray, long j, SetupData setupData) throws IOException;

    protected abstract long IsEnabledMessageCompanion(ParsableByteArray parsableByteArray);

    static class SetupData {
        OggSeeker ColorUtilsCompanion;
        Format FlutterError;

        SetupData() {
        }
    }

    final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.IsEnabledMessage = extractorOutput;
        this.ToggleMessage = trackOutput;
        ColorUtilsCompanion(true);
    }

    protected void ColorUtilsCompanion(boolean z) {
        int i;
        if (z) {
            this.ToggleMessageCompanion = new SetupData();
            this.ColorUtilsCompanion = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.WakelockPlusApiCompanion = 0L;
    }

    final void IsEnabledMessage(long j, long j2) {
        OggPacket oggPacket = this.ColorUtils;
        oggPacket.ColorUtils.ColorUtils();
        oggPacket.FlutterError.ColorUtilsCompanion(0);
        oggPacket.IsEnabledMessageCompanion = -1;
        oggPacket.IsEnabledMessage = false;
        if (j == 0) {
            ColorUtilsCompanion(!this.WakelockPlusApiCompanioncodec2);
        } else if (this.WakelockPlusApi != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (((long) this.Messages_gKt) * j2) / 1000000;
            ((OggSeeker) Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion)).ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.WakelockPlusApi = 2;
        }
    }

    @EnsuresNonNullIf
    final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        while (this.ColorUtils.IsEnabledMessage(extractorInput)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = extractorInput.ColorUtilsCompanion() - this.ColorUtilsCompanion;
            if (!IsEnabledMessage(this.ColorUtils.FlutterError, this.ColorUtilsCompanion, this.ToggleMessageCompanion)) {
                return true;
            }
            this.ColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
        }
        this.WakelockPlusApi = 3;
        return false;
    }

    @RequiresNonNull
    final int ColorUtils(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long jFlutterError = this.IsEnabledMessageCompanion.FlutterError(extractorInput);
        if (jFlutterError >= 0) {
            positionHolder.ColorUtils = jFlutterError;
            return 1;
        }
        if (jFlutterError < -1) {
            ColorUtilsCompanion(-(jFlutterError + 2));
        }
        if (!this.WakelockPlusApiCompanioncodec2) {
            this.IsEnabledMessage.IsEnabledMessageCompanion((SeekMap) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.ColorUtils()));
            this.WakelockPlusApiCompanioncodec2 = true;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 <= 0 && !this.ColorUtils.IsEnabledMessage(extractorInput)) {
            this.WakelockPlusApi = 3;
            return -1;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
        ParsableByteArray parsableByteArray = this.ColorUtils.FlutterError;
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(parsableByteArray);
        if (jIsEnabledMessageCompanion >= 0) {
            long j = this.WakelockPlusApiCompanion;
            if (j + jIsEnabledMessageCompanion >= this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                long j2 = (j * 1000000) / ((long) this.Messages_gKt);
                this.ToggleMessage.FlutterError(parsableByteArray, parsableByteArray.ColorUtilsCompanion);
                this.ToggleMessage.ColorUtilsCompanion(j2, 1, parsableByteArray.ColorUtilsCompanion, 0, null);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
            }
        }
        this.WakelockPlusApiCompanion += jIsEnabledMessageCompanion;
        return 0;
    }

    static final class UnseekableOggSeeker implements OggSeeker {
        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final void ColorUtilsCompanion(long j) {
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final long FlutterError(ExtractorInput extractorInput) {
            return -1L;
        }

        private UnseekableOggSeeker() {
        }

        /* synthetic */ UnseekableOggSeeker(byte b) {
            this();
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public final SeekMap ColorUtils() {
            return new SeekMap.Unseekable(C.TIME_UNSET);
        }
    }

    protected void ColorUtilsCompanion(long j) {
        this.WakelockPlusApiCompanion = j;
    }
}
