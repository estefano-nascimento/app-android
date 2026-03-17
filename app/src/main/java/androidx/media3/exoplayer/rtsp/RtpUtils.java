package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes6.dex */
public final class RtpUtils {
    public static DataSpec IsEnabledMessageCompanion(int i) {
        return new DataSpec(Uri.parse(Util.IsEnabledMessage("%s:%d", "rtp://0.0.0.0", Integer.valueOf(i))));
    }

    private RtpUtils() {
    }
}
