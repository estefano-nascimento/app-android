package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaDrmCallbackException extends IOException {
    public final long ColorUtils;
    public final Uri FlutterError;
    public final DataSpec IsEnabledMessage;
    public final Map<String, List<String>> IsEnabledMessageCompanion;

    public MediaDrmCallbackException(DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j, Throwable th) {
        super(th);
        this.IsEnabledMessage = dataSpec;
        this.FlutterError = uri;
        this.IsEnabledMessageCompanion = map;
        this.ColorUtils = j;
    }
}
