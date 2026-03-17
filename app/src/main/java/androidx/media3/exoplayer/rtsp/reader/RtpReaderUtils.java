package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
class RtpReaderUtils {
    public static long ColorUtilsCompanion(long j, long j2, long j3, int i) {
        return j + Util.ColorUtils(j2 - j3, 1000000L, i);
    }

    private RtpReaderUtils() {
    }
}
