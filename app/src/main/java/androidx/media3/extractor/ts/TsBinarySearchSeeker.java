package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class TsBinarySearchSeeker extends BinarySearchSeeker {
    public TsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j, long j2, int i, int i2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new TsPcrSeeker(i, timestampAdjuster, i2), j, j + 1, 0L, j2, 188L, 940);
    }

    static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {
        private final TimestampAdjuster ColorUtilsCompanion;
        private final int FlutterError;
        private final int IsEnabledMessage;
        private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray();

        public TsPcrSeeker(int i, TimestampAdjuster timestampAdjuster, int i2) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = timestampAdjuster;
            this.FlutterError = i2;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        public final BinarySearchSeeker.TimestampSearchResult ColorUtils(ExtractorInput extractorInput, long j) throws IOException {
            int iFlutterError;
            int iFlutterError2;
            long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
            int iMin = (int) Math.min(this.FlutterError, extractorInput.ColorUtils() - jColorUtilsCompanion);
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(iMin);
            extractorInput.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage, 0, iMin);
            ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
            int i = parsableByteArray.ColorUtilsCompanion;
            long j2 = -1;
            long j3 = -1;
            long j4 = -9223372036854775807L;
            while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= 188 && (iFlutterError2 = (iFlutterError = TsUtil.FlutterError(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtils, i)) + 188) <= i) {
                long jColorUtilsCompanion2 = TsUtil.ColorUtilsCompanion(parsableByteArray, iFlutterError, this.IsEnabledMessage);
                if (jColorUtilsCompanion2 != C.TIME_UNSET) {
                    long jFlutterError = this.ColorUtilsCompanion.FlutterError(jColorUtilsCompanion2);
                    if (jFlutterError > j) {
                        if (j4 == C.TIME_UNSET) {
                            return BinarySearchSeeker.TimestampSearchResult.IsEnabledMessage(jFlutterError, jColorUtilsCompanion);
                        }
                        return BinarySearchSeeker.TimestampSearchResult.ColorUtils(jColorUtilsCompanion + j3);
                    }
                    if (100000 + jFlutterError > j) {
                        return BinarySearchSeeker.TimestampSearchResult.ColorUtils(jColorUtilsCompanion + ((long) iFlutterError));
                    }
                    j3 = iFlutterError;
                    j4 = jFlutterError;
                }
                Assertions.ColorUtilsCompanion(iFlutterError2 >= 0 && iFlutterError2 <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = iFlutterError2;
                j2 = iFlutterError2;
            }
            if (j4 != C.TIME_UNSET) {
                return BinarySearchSeeker.TimestampSearchResult.FlutterError(j4, jColorUtilsCompanion + j2);
            }
            return BinarySearchSeeker.TimestampSearchResult.ColorUtilsCompanion;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        public final void IsEnabledMessageCompanion() {
            ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
            byte[] bArr = Util.ColorUtilsCompanion;
            int length = bArr.length;
            parsableByteArray.IsEnabledMessage = bArr;
            parsableByteArray.ColorUtilsCompanion = length;
            parsableByteArray.ColorUtils = 0;
        }
    }
}
