package androidx.media3.exoplayer.source;

import android.media.MediaParser;
import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {

    @Deprecated
    public static final ProgressiveMediaExtractor.Factory ColorUtils = new ProgressiveMediaExtractor.Factory() { // from class: androidx.media3.exoplayer.source.MediaParserExtractorAdapter$$ExternalSyntheticLambda3
        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        public final ProgressiveMediaExtractor IsEnabledMessageCompanion(PlayerId playerId) {
            return MediaParserExtractorAdapter.ColorUtils(playerId);
        }
    };
    private final OutputConsumerAdapterV30 ColorUtilsCompanion;
    private final InputReaderAdapterV30 FlutterError;
    private String IsEnabledMessage;
    private final MediaParser IsEnabledMessageCompanion;

    /* synthetic */ MediaParserExtractorAdapter(PlayerId playerId, Map map, byte b) {
        this(playerId, map);
    }

    static /* synthetic */ ProgressiveMediaExtractor ColorUtils(PlayerId playerId) {
        return new MediaParserExtractorAdapter(playerId, ImmutableMap.of());
    }

    private MediaParserExtractorAdapter(PlayerId playerId, Map<String, Object> map) {
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        this.ColorUtilsCompanion = outputConsumerAdapterV30;
        this.FlutterError = new InputReaderAdapterV30();
        MediaParser mediaParserCreate = MediaParser.create(outputConsumerAdapterV30, new String[0]);
        this.IsEnabledMessageCompanion = mediaParserCreate;
        Boolean bool = Boolean.TRUE;
        mediaParserCreate.setParameter(MediaParserUtil.PARAMETER_EAGERLY_EXPOSE_TRACK_TYPE, bool);
        mediaParserCreate.setParameter(MediaParserUtil.PARAMETER_IN_BAND_CRYPTO_INFO, bool);
        mediaParserCreate.setParameter(MediaParserUtil.PARAMETER_INCLUDE_SUPPLEMENTAL_DATA, bool);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            this.IsEnabledMessageCompanion.setParameter(entry.getKey(), entry.getValue());
        }
        this.IsEnabledMessage = "android.media.mediaparser.UNKNOWN";
        if (Util.ToggleMessage >= 31) {
            androidx.media3.exoplayer.source.mediaparser.MediaParserUtil.nb_(this.IsEnabledMessageCompanion, playerId);
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion.release();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void FlutterError() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.IsEnabledMessage)) {
            this.ColorUtilsCompanion.ToggleMessageCompanion = true;
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final long IsEnabledMessageCompanion() {
        return this.FlutterError.getPosition();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final int IsEnabledMessageCompanion(PositionHolder positionHolder) throws IOException {
        boolean zAdvance = this.IsEnabledMessageCompanion.advance(this.FlutterError);
        InputReaderAdapterV30 inputReaderAdapterV30 = this.FlutterError;
        long j = inputReaderAdapterV30.IsEnabledMessageCompanion;
        inputReaderAdapterV30.IsEnabledMessageCompanion = -1L;
        positionHolder.ColorUtils = j;
        if (zAdvance) {
            return positionHolder.ColorUtils != -1 ? 1 : 0;
        }
        return -1;
    }

    public static final class Factory implements ProgressiveMediaExtractor.Factory {
        private static final Map<String, Object> FlutterError = new HashMap();

        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        public final /* synthetic */ ProgressiveMediaExtractor IsEnabledMessageCompanion(PlayerId playerId) {
            return new MediaParserExtractorAdapter(playerId, FlutterError, (byte) 0);
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void IsEnabledMessage(DataReader dataReader, Uri uri, Map<String, List<String>> map, long j, long j2, ExtractorOutput extractorOutput) throws IOException {
        this.ColorUtilsCompanion.IsEnabledMessage = extractorOutput;
        InputReaderAdapterV30 inputReaderAdapterV30 = this.FlutterError;
        inputReaderAdapterV30.ColorUtilsCompanion = dataReader;
        inputReaderAdapterV30.ColorUtils = j2;
        inputReaderAdapterV30.IsEnabledMessageCompanion = -1L;
        this.FlutterError.FlutterError = j;
        String parserName = this.IsEnabledMessageCompanion.getParserName();
        if (!"android.media.mediaparser.UNKNOWN".equals(parserName)) {
            if (parserName.equals(this.IsEnabledMessage)) {
                return;
            }
            String parserName2 = this.IsEnabledMessageCompanion.getParserName();
            this.IsEnabledMessage = parserName2;
            this.ColorUtilsCompanion.ColorUtils = OutputConsumerAdapterV30.ColorUtils(parserName2);
            return;
        }
        this.IsEnabledMessageCompanion.advance(this.FlutterError);
        String parserName3 = this.IsEnabledMessageCompanion.getParserName();
        this.IsEnabledMessage = parserName3;
        this.ColorUtilsCompanion.ColorUtils = OutputConsumerAdapterV30.ColorUtils(parserName3);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.FlutterError.FlutterError = j;
        MediaParser.SeekMap seekMap = this.ColorUtilsCompanion.Messages_gKt;
        Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> seekPoints = seekMap != null ? seekMap.getSeekPoints(j2) : OutputConsumerAdapterV30.FlutterError;
        this.IsEnabledMessageCompanion.seek(ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(seekPoints.second).position == j ? seekPoints.second : seekPoints.first));
    }
}
