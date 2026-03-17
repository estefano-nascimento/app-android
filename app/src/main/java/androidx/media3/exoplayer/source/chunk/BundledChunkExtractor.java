package androidx.media3.exoplayer.source.chunk;

import android.util.SparseArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.jpeg.JpegExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.png.PngExtractor;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractor;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {
    private long ColorUtils;
    private final SparseArray<BindingTrackOutput> FlutterError = new SparseArray<>();
    private final Extractor IsEnabledMessageCompanion;
    private Format[] Messages_gKt;
    private final int ToggleMessage;
    private final Format ToggleMessageCompanion;
    private SeekMap WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private ChunkExtractor.TrackOutputProvider WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final Factory IsEnabledMessage = new Factory();
    private static final PositionHolder ColorUtilsCompanion = new PositionHolder();

    public static final class Factory implements ChunkExtractor.Factory {
        private SubtitleParser.Factory ColorUtils = new DefaultSubtitleParserFactory();
        private boolean IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final Format ColorUtilsCompanion(Format format) {
            String string;
            if (!this.IsEnabledMessageCompanion || !this.ColorUtils.ColorUtils(format)) {
                return format;
            }
            Format.Builder builder = new Format.Builder(format, (byte) 0);
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("application/x-media3-cues");
            builder.WakelockPlusApiCompanion = this.ColorUtils.ColorUtilsCompanion(format);
            StringBuilder sb = new StringBuilder();
            sb.append(format.MediaBrowserCompatApi21Impl);
            if (format.IPostMessageServiceStub != null) {
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append(format.IPostMessageServiceStub);
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            builder.ColorUtilsCompanion = sb.toString();
            builder.IPostMessageService = Long.MAX_VALUE;
            return new Format(builder, (byte) 0);
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final ChunkExtractor FlutterError(int i, Format format, boolean z, List<Format> list, TrackOutput trackOutput, PlayerId playerId) {
            Extractor fragmentedMp4Extractor;
            String str = format.IPostMessageService_Parcel;
            if (!MimeTypes.ToggleMessage(str)) {
                if (MimeTypes.ToggleMessageCompanion(str)) {
                    fragmentedMp4Extractor = new MatroskaExtractor(this.ColorUtils, this.IsEnabledMessageCompanion ? 1 : 3);
                } else if (Objects.equals(str, com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.IMAGE_JPEG)) {
                    fragmentedMp4Extractor = new JpegExtractor(1);
                } else if (Objects.equals(str, "image/png")) {
                    fragmentedMp4Extractor = new PngExtractor();
                } else {
                    int i2 = z ? 4 : 0;
                    if (!this.IsEnabledMessageCompanion) {
                        i2 |= 32;
                    }
                    fragmentedMp4Extractor = new FragmentedMp4Extractor(this.ColorUtils, i2, null, null, list, trackOutput);
                }
            } else {
                if (!this.IsEnabledMessageCompanion) {
                    return null;
                }
                fragmentedMp4Extractor = new SubtitleExtractor(this.ColorUtils.IsEnabledMessage(format), format);
            }
            if (this.IsEnabledMessageCompanion && !MimeTypes.ToggleMessage(str) && !(fragmentedMp4Extractor.ColorUtils() instanceof FragmentedMp4Extractor) && !(fragmentedMp4Extractor.ColorUtils() instanceof MatroskaExtractor)) {
                fragmentedMp4Extractor = new SubtitleTranscodingExtractor(fragmentedMp4Extractor, this.ColorUtils);
            }
            return new BundledChunkExtractor(fragmentedMp4Extractor, i, format);
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final /* bridge */ /* synthetic */ ChunkExtractor.Factory ColorUtils(boolean z) {
            this.IsEnabledMessageCompanion = z;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final /* bridge */ /* synthetic */ ChunkExtractor.Factory FlutterError(SubtitleParser.Factory factory) {
            this.ColorUtils = (SubtitleParser.Factory) Assertions.FlutterError(factory);
            return this;
        }
    }

    public BundledChunkExtractor(Extractor extractor, int i, Format format) {
        this.IsEnabledMessageCompanion = extractor;
        this.ToggleMessage = i;
        this.ToggleMessageCompanion = format;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final ChunkIndex FlutterError() {
        SeekMap seekMap = this.WakelockPlusApi;
        if (seekMap instanceof ChunkIndex) {
            return (ChunkIndex) seekMap;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final void IsEnabledMessage(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = trackOutputProvider;
        this.ColorUtils = j2;
        if (!this.WakelockPlusApiCompanion) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
            if (j != C.TIME_UNSET) {
                this.IsEnabledMessageCompanion.ColorUtils(0L, j);
            }
            this.WakelockPlusApiCompanion = true;
            return;
        }
        Extractor extractor = this.IsEnabledMessageCompanion;
        if (j == C.TIME_UNSET) {
            j = 0;
        }
        extractor.ColorUtils(0L, j);
        for (int i = 0; i < this.FlutterError.size(); i++) {
            this.FlutterError.valueAt(i).IsEnabledMessage(trackOutputProvider, j2);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion.E_();
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        int iIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(extractorInput, ColorUtilsCompanion);
        Assertions.FlutterError(iIsEnabledMessage != 1);
        return iIsEnabledMessage == 0;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        BindingTrackOutput bindingTrackOutput = this.FlutterError.get(i);
        if (bindingTrackOutput != null) {
            return bindingTrackOutput;
        }
        Assertions.FlutterError(this.Messages_gKt == null);
        BindingTrackOutput bindingTrackOutput2 = new BindingTrackOutput(i, i2, i2 == this.ToggleMessage ? this.ToggleMessageCompanion : null);
        bindingTrackOutput2.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils);
        this.FlutterError.put(i, bindingTrackOutput2);
        return bindingTrackOutput2;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
        Format[] formatArr = new Format[this.FlutterError.size()];
        for (int i = 0; i < this.FlutterError.size(); i++) {
            formatArr[i] = (Format) Assertions.IsEnabledMessageCompanion(this.FlutterError.valueAt(i).FlutterError);
        }
        this.Messages_gKt = formatArr;
    }

    static final class BindingTrackOutput implements TrackOutput {
        private final Format ColorUtils;
        private final int ColorUtilsCompanion;
        public Format FlutterError;
        private final DiscardingTrackOutput IsEnabledMessage = new DiscardingTrackOutput();
        private long IsEnabledMessageCompanion;
        private final int WakelockPlusApi;
        private TrackOutput WakelockPlusApiCompanion;

        public BindingTrackOutput(int i, int i2, Format format) {
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApi = i2;
            this.ColorUtils = format;
        }

        public final void IsEnabledMessage(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j) {
            if (trackOutputProvider == null) {
                this.WakelockPlusApiCompanion = this.IsEnabledMessage;
                return;
            }
            this.IsEnabledMessageCompanion = j;
            TrackOutput trackOutputIsEnabledMessage = trackOutputProvider.IsEnabledMessage(this.WakelockPlusApi);
            this.WakelockPlusApiCompanion = trackOutputIsEnabledMessage;
            Format format = this.FlutterError;
            if (format != null) {
                trackOutputIsEnabledMessage.ColorUtilsCompanion(format);
            }
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(Format format) {
            Format format2 = this.ColorUtils;
            if (format2 != null) {
                format = format.FlutterError(format2);
            }
            this.FlutterError = format;
            ((TrackOutput) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion)).ColorUtilsCompanion(this.FlutterError);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            return ((TrackOutput) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion)).ColorUtils(dataReader, i, z);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
            ((TrackOutput) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion)).FlutterError(parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            long j2 = this.IsEnabledMessageCompanion;
            if (j2 != C.TIME_UNSET && j >= j2) {
                this.WakelockPlusApiCompanion = this.IsEnabledMessage;
            }
            ((TrackOutput) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion)).ColorUtilsCompanion(j, i, i2, i3, cryptoData);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
            TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public final /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
            return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(SeekMap seekMap) {
        this.WakelockPlusApi = seekMap;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final Format[] IsEnabledMessage() {
        return this.Messages_gKt;
    }
}
