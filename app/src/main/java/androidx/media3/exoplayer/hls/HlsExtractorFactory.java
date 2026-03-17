package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface HlsExtractorFactory {
    public static final HlsExtractorFactory FlutterError = new DefaultHlsExtractorFactory();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.HlsExtractorFactory$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static HlsExtractorFactory ColorUtilsCompanion(HlsExtractorFactory hlsExtractorFactory) {
            return hlsExtractorFactory;
        }

        public static HlsExtractorFactory FlutterError(HlsExtractorFactory hlsExtractorFactory) {
            return hlsExtractorFactory;
        }

        public static Format IsEnabledMessageCompanion(Format format) {
            return format;
        }
    }

    HlsExtractorFactory ColorUtilsCompanion(SubtitleParser.Factory factory);

    Format IsEnabledMessage(Format format);

    HlsMediaChunkExtractor IsEnabledMessage(Uri uri, Format format, List<Format> list, TimestampAdjuster timestampAdjuster, Map<String, List<String>> map, ExtractorInput extractorInput, PlayerId playerId) throws IOException;

    HlsExtractorFactory IsEnabledMessageCompanion(boolean z);
}
