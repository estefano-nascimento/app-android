package androidx.media3.exoplayer.dash;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.dash.manifest.RangedUri;
import androidx.media3.exoplayer.dash.manifest.Representation;
import androidx.media3.exoplayer.source.chunk.BundledChunkExtractor;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.exoplayer.source.chunk.InitializationChunk;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DashUtil {
    public static DataSpec IsEnabledMessageCompanion(Representation representation, String str, RangedUri rangedUri, int i, Map<String, String> map) {
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = UriUtil.IsEnabledMessageCompanion(str, rangedUri.ColorUtils);
        builder.WakelockPlusApiCompanion = rangedUri.IsEnabledMessage;
        builder.WakelockPlusApi = rangedUri.IsEnabledMessageCompanion;
        String strIsEnabledMessageCompanion = representation.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion == null) {
            strIsEnabledMessageCompanion = UriUtil.IsEnabledMessageCompanion(representation.IsEnabledMessage.get(0).ColorUtilsCompanion, rangedUri.ColorUtils).toString();
        }
        builder.ColorUtils = strIsEnabledMessageCompanion;
        builder.FlutterError = i;
        builder.IsEnabledMessage = map;
        return builder.ColorUtils();
    }

    public static ChunkIndex ColorUtils(DataSource dataSource, int i, Representation representation) throws IOException {
        return ColorUtilsCompanion(dataSource, i, representation);
    }

    private static void ColorUtilsCompanion(DataSource dataSource, Representation representation, int i, ChunkExtractor chunkExtractor, RangedUri rangedUri) throws IOException {
        new InitializationChunk(dataSource, IsEnabledMessageCompanion(representation, representation.IsEnabledMessage.get(0).ColorUtilsCompanion, rangedUri, 0, ImmutableMap.of()), representation.FlutterError, 0, null, chunkExtractor).IsEnabledMessage();
    }

    private DashUtil() {
    }

    private static ChunkIndex ColorUtilsCompanion(DataSource dataSource, int i, Representation representation) throws IOException {
        Extractor fragmentedMp4Extractor;
        if (representation.IsEnabledMessageCompanion == null) {
            return null;
        }
        Format format = representation.FlutterError;
        String str = format.IPostMessageService_Parcel;
        if (str != null && (str.startsWith(MimeTypes.VIDEO_WEBM) || str.startsWith(MimeTypes.AUDIO_WEBM))) {
            fragmentedMp4Extractor = new MatroskaExtractor(SubtitleParser.Factory.ColorUtilsCompanion, 2);
        } else {
            fragmentedMp4Extractor = new FragmentedMp4Extractor(SubtitleParser.Factory.ColorUtilsCompanion, 32);
        }
        BundledChunkExtractor bundledChunkExtractor = new BundledChunkExtractor(fragmentedMp4Extractor, i, format);
        try {
            RangedUri rangedUri = (RangedUri) Assertions.FlutterError(representation.IsEnabledMessageCompanion);
            RangedUri rangedUriColorUtilsCompanion = representation.ColorUtilsCompanion();
            if (rangedUriColorUtilsCompanion != null) {
                RangedUri rangedUriIsEnabledMessage = rangedUri.IsEnabledMessage(rangedUriColorUtilsCompanion, representation.IsEnabledMessage.get(0).ColorUtilsCompanion);
                if (rangedUriIsEnabledMessage == null) {
                    ColorUtilsCompanion(dataSource, representation, 0, bundledChunkExtractor, rangedUri);
                } else {
                    rangedUriColorUtilsCompanion = rangedUriIsEnabledMessage;
                }
                ColorUtilsCompanion(dataSource, representation, 0, bundledChunkExtractor, rangedUriColorUtilsCompanion);
            }
            bundledChunkExtractor.IsEnabledMessageCompanion();
            return bundledChunkExtractor.FlutterError();
        } catch (Throwable th) {
            bundledChunkExtractor.IsEnabledMessageCompanion();
            throw th;
        }
    }
}
