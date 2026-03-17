package androidx.media3.extractor.avi;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.NoOpExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AviExtractor implements Extractor {
    private boolean ArtificialStackFrames;
    private ChunkReader[] ColorUtils;
    private final ChunkHeaderHolder ColorUtilsCompanion;
    private long FlutterError;
    private AviMainHeaderChunk IsEnabledMessage;
    private ChunkReader IsEnabledMessageCompanion;
    private ExtractorOutput Messages_gKt;
    private int ToggleMessage;
    private long ToggleMessageCompanion;
    private long WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final ParsableByteArray WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final SubtitleParser.Factory _BOUNDARY;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    @Deprecated
    public AviExtractor() {
        this(1, SubtitleParser.Factory.ColorUtilsCompanion);
    }

    public AviExtractor(int i, SubtitleParser.Factory factory) {
        this._BOUNDARY = factory;
        byte b = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (i & 1) == 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ParsableByteArray(12);
        this.ColorUtilsCompanion = new ChunkHeaderHolder(b);
        this.Messages_gKt = new NoOpExtractorOutput();
        this.ColorUtils = new ChunkReader[0];
        this.ToggleMessageCompanion = -1L;
        this.WakelockPlusApi = -1L;
        this.ToggleMessage = -1;
        this.FlutterError = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.WakelockPlusApiCodec = 0;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this._BOUNDARY);
        }
        this.Messages_gKt = extractorOutput;
        this.WakelockPlusApiCompanioncodec2 = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0367  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r22, androidx.media3.extractor.PositionHolder r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.avi.AviExtractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput, androidx.media3.extractor.PositionHolder):int");
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        int i;
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.IsEnabledMessageCompanion = null;
        for (ChunkReader chunkReader : this.ColorUtils) {
            if (chunkReader.ToggleMessageCompanion == 0) {
                chunkReader.ColorUtils = 0;
            } else {
                chunkReader.ColorUtils = chunkReader.WakelockPlusApi[Util.ColorUtilsCompanion(chunkReader.ToggleMessage, j, true)];
            }
        }
        if (j != 0) {
            i = 6;
        } else {
            if (this.ColorUtils.length == 0) {
                this.WakelockPlusApiCodec = 0;
                return;
            }
            i = 3;
        }
        this.WakelockPlusApiCodec = i;
    }

    private ChunkReader IsEnabledMessageCompanion(int i) {
        for (ChunkReader chunkReader : this.ColorUtils) {
            if (chunkReader.IsEnabledMessage == i || chunkReader.ColorUtilsCompanion == i) {
                return chunkReader;
            }
        }
        return null;
    }

    class AviSeekMap implements SeekMap {
        private final long FlutterError;

        @Override // androidx.media3.extractor.SeekMap
        public final boolean ColorUtilsCompanion() {
            return true;
        }

        public AviSeekMap(long j) {
            this.FlutterError = j;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints ColorUtils(long j) {
            SeekMap.SeekPoints seekPointsColorUtils = AviExtractor.this.ColorUtils[0].ColorUtils(j);
            for (int i = 1; i < AviExtractor.this.ColorUtils.length; i++) {
                SeekMap.SeekPoints seekPointsColorUtils2 = AviExtractor.this.ColorUtils[i].ColorUtils(j);
                if (seekPointsColorUtils2.ColorUtils.ColorUtils < seekPointsColorUtils.ColorUtils.ColorUtils) {
                    seekPointsColorUtils = seekPointsColorUtils2;
                }
            }
            return seekPointsColorUtils;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long FlutterError() {
            return this.FlutterError;
        }
    }

    static class ChunkHeaderHolder {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int IsEnabledMessage;

        private ChunkHeaderHolder() {
        }

        /* synthetic */ ChunkHeaderHolder(byte b) {
            this();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage, 0, 12);
        ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion() != 1179011410) {
            return false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(4);
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion() == 541677121;
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
