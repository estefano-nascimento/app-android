package androidx.media3.extractor.flac;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacStreamMetadata;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class FlacBinarySearchSeeker extends BinarySearchSeeker {
    public FlacBinarySearchSeeker(final FlacStreamMetadata flacStreamMetadata, int i, long j, long j2) {
        long j3;
        long j4;
        Objects.requireNonNull(flacStreamMetadata);
        BinarySearchSeeker.SeekTimestampConverter seekTimestampConverter = new BinarySearchSeeker.SeekTimestampConverter() { // from class: androidx.media3.extractor.flac.FlacBinarySearchSeeker$$ExternalSyntheticLambda0
            @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
            public final long ColorUtils(long j5) {
                FlacStreamMetadata flacStreamMetadata2 = flacStreamMetadata;
                return Util.IsEnabledMessage((j5 * ((long) flacStreamMetadata2.ToggleMessageCompanion)) / 1000000, 0L, flacStreamMetadata2.ArtificialStackFrames - 1);
            }
        };
        FlacTimestampSeeker flacTimestampSeeker = new FlacTimestampSeeker(flacStreamMetadata, i, (byte) 0);
        long jIsEnabledMessage = flacStreamMetadata.IsEnabledMessage();
        long j5 = flacStreamMetadata.ArtificialStackFrames;
        int i2 = flacStreamMetadata.ColorUtils;
        if (i2 > 0) {
            j3 = (((long) i2) + ((long) flacStreamMetadata.ToggleMessage)) / 2;
            j4 = 1;
        } else {
            int i3 = flacStreamMetadata.WakelockPlusApiCompanion;
            j3 = ((((i3 != flacStreamMetadata.ColorUtilsCompanion || i3 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i3) * ((long) flacStreamMetadata.IsEnabledMessage)) * ((long) flacStreamMetadata.FlutterError)) / 8;
            j4 = 64;
        }
        super(seekTimestampConverter, flacTimestampSeeker, jIsEnabledMessage, j5, j, j2, j3 + j4, Math.max(6, flacStreamMetadata.ToggleMessage));
    }

    static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {
        private final int ColorUtils;
        private final FlacStreamMetadata ColorUtilsCompanion;
        private final FlacFrameReader.SampleNumberHolder IsEnabledMessageCompanion;

        /* synthetic */ FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i, byte b) {
            this(flacStreamMetadata, i);
        }

        private FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i) {
            this.ColorUtilsCompanion = flacStreamMetadata;
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = new FlacFrameReader.SampleNumberHolder();
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        public final BinarySearchSeeker.TimestampSearchResult ColorUtils(ExtractorInput extractorInput, long j) throws IOException {
            long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
            long jIsEnabledMessage = IsEnabledMessage(extractorInput);
            long jFlutterError = extractorInput.FlutterError();
            extractorInput.IsEnabledMessage(Math.max(6, this.ColorUtilsCompanion.ToggleMessage));
            long jIsEnabledMessage2 = IsEnabledMessage(extractorInput);
            long jFlutterError2 = extractorInput.FlutterError();
            if (jIsEnabledMessage <= j && jIsEnabledMessage2 > j) {
                return BinarySearchSeeker.TimestampSearchResult.ColorUtils(jFlutterError);
            }
            if (jIsEnabledMessage2 <= j) {
                return BinarySearchSeeker.TimestampSearchResult.FlutterError(jIsEnabledMessage2, jFlutterError2);
            }
            return BinarySearchSeeker.TimestampSearchResult.IsEnabledMessage(jIsEnabledMessage, jColorUtilsCompanion);
        }

        private long IsEnabledMessage(ExtractorInput extractorInput) throws IOException {
            while (extractorInput.FlutterError() < extractorInput.ColorUtils() - 6 && !FlacFrameReader.IsEnabledMessage(extractorInput, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion)) {
                extractorInput.IsEnabledMessage(1);
            }
            if (extractorInput.FlutterError() >= extractorInput.ColorUtils() - 6) {
                extractorInput.IsEnabledMessage((int) (extractorInput.ColorUtils() - extractorInput.FlutterError()));
                return this.ColorUtilsCompanion.ArtificialStackFrames;
            }
            return this.IsEnabledMessageCompanion.IsEnabledMessage;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        public final /* synthetic */ void IsEnabledMessageCompanion() {
            BinarySearchSeeker.TimestampSeeker.CC.ColorUtilsCompanion();
        }
    }
}
