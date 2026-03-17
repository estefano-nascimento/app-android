package androidx.media3.extractor.mp3;

import androidx.media3.extractor.SeekMap;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
interface Seeker extends SeekMap {
    long ColorUtils();

    long FlutterError(long j);

    int IsEnabledMessage();

    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        @Override // androidx.media3.extractor.mp3.Seeker
        public final long ColorUtils() {
            return -1L;
        }

        @Override // androidx.media3.extractor.mp3.Seeker
        public final long FlutterError(long j) {
            return 0L;
        }

        @Override // androidx.media3.extractor.mp3.Seeker
        public final int IsEnabledMessage() {
            return C.RATE_UNSET_INT;
        }

        public UnseekableSeeker() {
            super(C.TIME_UNSET);
        }
    }
}
