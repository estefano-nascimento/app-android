package androidx.media3.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BinarySearchSeeker {
    protected final BinarySearchSeekMap ColorUtilsCompanion;
    protected SeekOperationParams FlutterError;
    private final int IsEnabledMessage;
    protected final TimestampSeeker IsEnabledMessageCompanion;

    public static final class DefaultSeekTimestampConverter implements SeekTimestampConverter {
        @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
        public final long ColorUtils(long j) {
            return j;
        }
    }

    public interface SeekTimestampConverter {
        long ColorUtils(long j);
    }

    public interface TimestampSeeker {

        /* JADX INFO: renamed from: androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void ColorUtilsCompanion() {
            }
        }

        TimestampSearchResult ColorUtils(ExtractorInput extractorInput, long j) throws IOException;

        void IsEnabledMessageCompanion();
    }

    public BinarySearchSeeker(SeekTimestampConverter seekTimestampConverter, TimestampSeeker timestampSeeker, long j, long j2, long j3, long j4, long j5, int i) {
        this.IsEnabledMessageCompanion = timestampSeeker;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = new BinarySearchSeekMap(seekTimestampConverter, j, 0L, j2, j3, j4, j5);
    }

    public final void ColorUtils(long j) {
        SeekOperationParams seekOperationParams = this.FlutterError;
        if (seekOperationParams == null || seekOperationParams.ToggleMessage != j) {
            this.FlutterError = new SeekOperationParams(j, this.ColorUtilsCompanion.IsEnabledMessage.ColorUtils(j), this.ColorUtilsCompanion.WakelockPlusApi, this.ColorUtilsCompanion.ColorUtils, this.ColorUtilsCompanion.Messages_gKt, this.ColorUtilsCompanion.IsEnabledMessageCompanion, this.ColorUtilsCompanion.ColorUtilsCompanion);
        }
    }

    public final int ColorUtils(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            SeekOperationParams seekOperationParams = (SeekOperationParams) Assertions.IsEnabledMessageCompanion(this.FlutterError);
            long j = seekOperationParams.FlutterError;
            long j2 = seekOperationParams.ColorUtils;
            long j3 = seekOperationParams.Messages_gKt;
            if (j2 - j <= this.IsEnabledMessage) {
                this.FlutterError = null;
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                if (j == extractorInput.ColorUtilsCompanion()) {
                    return 0;
                }
                positionHolder.ColorUtils = j;
                return 1;
            }
            if (!ColorUtilsCompanion(extractorInput, j3)) {
                if (j3 == extractorInput.ColorUtilsCompanion()) {
                    return 0;
                }
                positionHolder.ColorUtils = j3;
                return 1;
            }
            extractorInput.IsEnabledMessageCompanion();
            TimestampSearchResult timestampSearchResultColorUtils = this.IsEnabledMessageCompanion.ColorUtils(extractorInput, seekOperationParams.WakelockPlusApi);
            int i = timestampSearchResultColorUtils.IsEnabledMessageCompanion;
            if (i == -3) {
                this.FlutterError = null;
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                if (j3 == extractorInput.ColorUtilsCompanion()) {
                    return 0;
                }
                positionHolder.ColorUtils = j3;
                return 1;
            }
            if (i == -2) {
                SeekOperationParams.IsEnabledMessage(seekOperationParams, timestampSearchResultColorUtils.FlutterError, timestampSearchResultColorUtils.ColorUtils);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    ColorUtilsCompanion(extractorInput, timestampSearchResultColorUtils.ColorUtils);
                    long unused = timestampSearchResultColorUtils.ColorUtils;
                    this.FlutterError = null;
                    this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    long j4 = timestampSearchResultColorUtils.ColorUtils;
                    if (j4 == extractorInput.ColorUtilsCompanion()) {
                        return 0;
                    }
                    positionHolder.ColorUtils = j4;
                    return 1;
                }
                SeekOperationParams.IsEnabledMessageCompanion(seekOperationParams, timestampSearchResultColorUtils.FlutterError, timestampSearchResultColorUtils.ColorUtils);
            }
        }
    }

    private static boolean ColorUtilsCompanion(ExtractorInput extractorInput, long j) throws IOException {
        long jColorUtilsCompanion = j - extractorInput.ColorUtilsCompanion();
        if (jColorUtilsCompanion < 0 || jColorUtilsCompanion > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        extractorInput.IsEnabledMessageCompanion((int) jColorUtilsCompanion);
        return true;
    }

    protected static class SeekOperationParams {
        private long ColorUtils;
        private final long ColorUtilsCompanion;
        private long FlutterError;
        private long IsEnabledMessage;
        private long IsEnabledMessageCompanion;
        private long Messages_gKt;
        private final long ToggleMessage;
        private final long WakelockPlusApi;

        static /* synthetic */ void IsEnabledMessage(SeekOperationParams seekOperationParams, long j, long j2) {
            seekOperationParams.IsEnabledMessageCompanion = j;
            seekOperationParams.FlutterError = j2;
            seekOperationParams.IsEnabledMessageCompanion();
        }

        static /* synthetic */ void IsEnabledMessageCompanion(SeekOperationParams seekOperationParams, long j, long j2) {
            seekOperationParams.IsEnabledMessage = j;
            seekOperationParams.ColorUtils = j2;
            seekOperationParams.IsEnabledMessageCompanion();
        }

        protected static long FlutterError(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return Util.IsEnabledMessage(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        protected SeekOperationParams(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.ToggleMessage = j;
            this.WakelockPlusApi = j2;
            this.IsEnabledMessageCompanion = j3;
            this.IsEnabledMessage = j4;
            this.FlutterError = j5;
            this.ColorUtils = j6;
            this.ColorUtilsCompanion = j7;
            this.Messages_gKt = FlutterError(j2, j3, j4, j5, j6, j7);
        }

        private void IsEnabledMessageCompanion() {
            this.Messages_gKt = FlutterError(this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion);
        }
    }

    public static final class TimestampSearchResult {
        public static final TimestampSearchResult ColorUtilsCompanion = new TimestampSearchResult(-3, C.TIME_UNSET, -1);
        private final long ColorUtils;
        private final long FlutterError;
        private final int IsEnabledMessageCompanion;

        private TimestampSearchResult(int i, long j, long j2) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = j;
            this.ColorUtils = j2;
        }

        public static TimestampSearchResult IsEnabledMessage(long j, long j2) {
            return new TimestampSearchResult(-1, j, j2);
        }

        public static TimestampSearchResult FlutterError(long j, long j2) {
            return new TimestampSearchResult(-2, j, j2);
        }

        public static TimestampSearchResult ColorUtils(long j) {
            return new TimestampSearchResult(0, C.TIME_UNSET, j);
        }
    }

    public static class BinarySearchSeekMap implements SeekMap {
        private final long ColorUtils;
        private final long ColorUtilsCompanion;
        private final long FlutterError;
        final SeekTimestampConverter IsEnabledMessage;
        private final long IsEnabledMessageCompanion;
        private final long Messages_gKt;
        private final long WakelockPlusApi = 0;

        @Override // androidx.media3.extractor.SeekMap
        public final boolean ColorUtilsCompanion() {
            return true;
        }

        public BinarySearchSeekMap(SeekTimestampConverter seekTimestampConverter, long j, long j2, long j3, long j4, long j5, long j6) {
            this.IsEnabledMessage = seekTimestampConverter;
            this.FlutterError = j;
            this.ColorUtils = j3;
            this.Messages_gKt = j4;
            this.IsEnabledMessageCompanion = j5;
            this.ColorUtilsCompanion = j6;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints ColorUtils(long j) {
            return new SeekMap.SeekPoints(new SeekPoint(j, SeekOperationParams.FlutterError(this.IsEnabledMessage.ColorUtils(j), this.WakelockPlusApi, this.ColorUtils, this.Messages_gKt, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long FlutterError() {
            return this.FlutterError;
        }
    }

    public final boolean ColorUtils() {
        return this.FlutterError != null;
    }

    public final SeekMap FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
