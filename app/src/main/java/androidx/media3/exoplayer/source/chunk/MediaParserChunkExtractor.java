package androidx.media3.exoplayer.source.chunk;

import android.media.MediaParser;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaParserChunkExtractor implements ChunkExtractor {
    public static final ChunkExtractor.Factory ColorUtilsCompanion = new ChunkExtractor.Factory() { // from class: androidx.media3.exoplayer.source.chunk.MediaParserChunkExtractor$$ExternalSyntheticLambda1
        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final /* synthetic */ ChunkExtractor.Factory FlutterError(SubtitleParser.Factory factory) {
            return ChunkExtractor.Factory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final /* synthetic */ Format ColorUtilsCompanion(Format format) {
            return ChunkExtractor.Factory.CC.FlutterError(format);
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final /* synthetic */ ChunkExtractor.Factory ColorUtils(boolean z) {
            return ChunkExtractor.Factory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.Factory
        public final ChunkExtractor FlutterError(int i, Format format, boolean z, List list, TrackOutput trackOutput, PlayerId playerId) {
            return MediaParserChunkExtractor.ColorUtilsCompanion(i, format, list, playerId);
        }
    };
    private final MediaParser ColorUtils;
    private final DiscardingTrackOutput FlutterError;
    private final InputReaderAdapterV30 IsEnabledMessage;
    private final OutputConsumerAdapterV30 IsEnabledMessageCompanion;
    private Format[] ToggleMessage;
    private long ToggleMessageCompanion;
    private final TrackOutputProviderAdapter WakelockPlusApi;
    private ChunkExtractor.TrackOutputProvider WakelockPlusApiCompanion;

    static /* synthetic */ ChunkExtractor ColorUtilsCompanion(int i, Format format, List list, PlayerId playerId) {
        if (MimeTypes.ToggleMessage(format.IPostMessageService_Parcel)) {
            return null;
        }
        return new MediaParserChunkExtractor(i, format, list, playerId);
    }

    private MediaParserChunkExtractor(int i, Format format, List<Format> list, PlayerId playerId) {
        Boolean bool = Boolean.TRUE;
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30(format, i, true);
        this.IsEnabledMessageCompanion = outputConsumerAdapterV30;
        this.IsEnabledMessage = new InputReaderAdapterV30();
        String str = MimeTypes.ToggleMessageCompanion((String) Assertions.FlutterError(format.IPostMessageService_Parcel)) ? "android.media.mediaparser.MatroskaParser" : "android.media.mediaparser.FragmentedMp4Parser";
        outputConsumerAdapterV30.ColorUtils = OutputConsumerAdapterV30.ColorUtils(str);
        MediaParser mediaParserCreateByName = MediaParser.createByName(str, outputConsumerAdapterV30);
        this.ColorUtils = mediaParserCreateByName;
        mediaParserCreateByName.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_IN_BAND_CRYPTO_INFO, bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_INCLUDE_SUPPLEMENTAL_DATA, bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_EAGERLY_EXPOSE_TRACK_TYPE, bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_EXPOSE_DUMMY_SEEK_MAP, bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_EXPOSE_CHUNK_INDEX_AS_MEDIA_FORMAT, bool);
        mediaParserCreateByName.setParameter(MediaParserUtil.PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS, bool);
        ArrayList arrayList = new ArrayList();
        byte b = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(androidx.media3.exoplayer.source.mediaparser.MediaParserUtil.IsEnabledMessage(list.get(i2)));
        }
        this.ColorUtils.setParameter(MediaParserUtil.PARAMETER_EXPOSE_CAPTION_FORMATS, arrayList);
        if (Util.ToggleMessage >= 31) {
            androidx.media3.exoplayer.source.mediaparser.MediaParserUtil.nb_(this.ColorUtils, playerId);
        }
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion = list;
        this.WakelockPlusApi = new TrackOutputProviderAdapter(this, b);
        this.FlutterError = new DiscardingTrackOutput();
        this.ToggleMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final void IsEnabledMessageCompanion() {
        this.ColorUtils.release();
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        MediaParser.SeekMap seekMap = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        long j = this.ToggleMessageCompanion;
        if (j != C.TIME_UNSET && seekMap != null) {
            this.ColorUtils.seek(ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(seekMap.getSeekPoints(j).first));
            this.ToggleMessageCompanion = C.TIME_UNSET;
        }
        InputReaderAdapterV30 inputReaderAdapterV30 = this.IsEnabledMessage;
        long jColorUtils = extractorInput.ColorUtils();
        inputReaderAdapterV30.ColorUtilsCompanion = extractorInput;
        inputReaderAdapterV30.ColorUtils = jColorUtils;
        inputReaderAdapterV30.IsEnabledMessageCompanion = -1L;
        return this.ColorUtils.advance(this.IsEnabledMessage);
    }

    class TrackOutputProviderAdapter implements ExtractorOutput {
        @Override // androidx.media3.extractor.ExtractorOutput
        public void IsEnabledMessageCompanion(SeekMap seekMap) {
        }

        private TrackOutputProviderAdapter() {
        }

        /* synthetic */ TrackOutputProviderAdapter(MediaParserChunkExtractor mediaParserChunkExtractor, byte b) {
            this();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public TrackOutput IsEnabledMessage(int i, int i2) {
            return MediaParserChunkExtractor.this.WakelockPlusApiCompanion != null ? MediaParserChunkExtractor.this.WakelockPlusApiCompanion.IsEnabledMessage(i2) : MediaParserChunkExtractor.this.FlutterError;
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public void ColorUtilsCompanion() {
            Format[] formatArr;
            MediaParserChunkExtractor mediaParserChunkExtractor = MediaParserChunkExtractor.this;
            OutputConsumerAdapterV30 outputConsumerAdapterV30 = mediaParserChunkExtractor.IsEnabledMessageCompanion;
            if (outputConsumerAdapterV30.WakelockPlusApiCompanioncodec2) {
                Format[] formatArr2 = new Format[outputConsumerAdapterV30.ArtificialStackFrames.size()];
                for (int i = 0; i < outputConsumerAdapterV30.ArtificialStackFrames.size(); i++) {
                    formatArr2[i] = (Format) Assertions.FlutterError(outputConsumerAdapterV30.ArtificialStackFrames.get(i));
                }
                formatArr = formatArr2;
            } else {
                formatArr = null;
            }
            mediaParserChunkExtractor.ToggleMessage = formatArr;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final ChunkIndex FlutterError() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final void IsEnabledMessage(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.WakelockPlusApiCompanion = trackOutputProvider;
        this.IsEnabledMessageCompanion.WakelockPlusApi = j2;
        this.IsEnabledMessageCompanion.IsEnabledMessage = this.WakelockPlusApi;
        this.ToggleMessageCompanion = j;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    public final Format[] IsEnabledMessage() {
        return this.ToggleMessage;
    }
}
