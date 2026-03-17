package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface ExoTrackSelection extends TrackSelection {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.trackselection.ExoTrackSelection$-CC */
    public final /* synthetic */ class CC {
        public static void ColorUtils() {
        }

        public static boolean ColorUtilsCompanion() {
            return false;
        }

        public static void FlutterError() {
        }

        public static void IsEnabledMessage() {
        }

        public static long IsEnabledMessageCompanion() {
            return -2147483647L;
        }
    }

    public interface Factory {
        ExoTrackSelection[] IsEnabledMessageCompanion(Definition[] definitionArr, BandwidthMeter bandwidthMeter);
    }

    Object ColorUtils();

    boolean ColorUtils(long j, Chunk chunk, List<? extends MediaChunk> list);

    int ColorUtilsCompanion();

    void ColorUtilsCompanion(float f);

    int FlutterError();

    void FlutterError(boolean z);

    void IsEnabledMessage();

    boolean IsEnabledMessage(int i, long j);

    int IsEnabledMessageCompanion(long j, List<? extends MediaChunk> list);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr);

    boolean IsEnabledMessageCompanion(int i, long j);

    long ToggleMessage();

    int WakelockPlusApi();

    void WakelockPlusApiCodec();

    Format WakelockPlusApiCompanion();

    void WakelockPlusApiCompanionExternalSyntheticLambda1();

    public static final class Definition {
        public final int ColorUtils;
        public final int[] ColorUtilsCompanion;
        public final TrackGroup FlutterError;

        public Definition(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0);
        }

        public Definition(TrackGroup trackGroup, int[] iArr, int i) {
            if (iArr.length == 0) {
                Log.ColorUtilsCompanion("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.FlutterError = trackGroup;
            this.ColorUtilsCompanion = iArr;
            this.ColorUtils = i;
        }
    }
}
