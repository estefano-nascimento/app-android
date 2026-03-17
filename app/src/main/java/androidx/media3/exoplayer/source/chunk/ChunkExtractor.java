package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface ChunkExtractor {

    public interface Factory {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.source.chunk.ChunkExtractor$Factory$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Factory ColorUtilsCompanion(Factory factory) {
                return factory;
            }

            public static Format FlutterError(Format format) {
                return format;
            }

            public static Factory FlutterError(Factory factory) {
                return factory;
            }
        }

        Factory ColorUtils(boolean z);

        Format ColorUtilsCompanion(Format format);

        Factory FlutterError(SubtitleParser.Factory factory);

        ChunkExtractor FlutterError(int i, Format format, boolean z, List<Format> list, TrackOutput trackOutput, PlayerId playerId);
    }

    public interface TrackOutputProvider {
        TrackOutput IsEnabledMessage(int i);
    }

    boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException;

    ChunkIndex FlutterError();

    void IsEnabledMessage(TrackOutputProvider trackOutputProvider, long j, long j2);

    Format[] IsEnabledMessage();

    void IsEnabledMessageCompanion();
}
