package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.DataReader;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface ProgressiveMediaExtractor {

    public interface Factory {
        ProgressiveMediaExtractor IsEnabledMessageCompanion(PlayerId playerId);
    }

    void ColorUtils();

    void FlutterError();

    void IsEnabledMessage(DataReader dataReader, Uri uri, Map<String, List<String>> map, long j, long j2, ExtractorOutput extractorOutput) throws IOException;

    int IsEnabledMessageCompanion(PositionHolder positionHolder) throws IOException;

    long IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(long j, long j2);
}
