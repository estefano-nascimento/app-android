package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class FullSegmentEncryptionKeyCache {
    final LinkedHashMap<Uri, byte[]> ColorUtilsCompanion = new LinkedHashMap<Uri, byte[]>(5, 4) { // from class: androidx.media3.exoplayer.hls.FullSegmentEncryptionKeyCache.1
        final /* synthetic */ int ColorUtilsCompanion = 4;

        {
            super(5, 1.0f, false);
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.ColorUtilsCompanion;
        }
    };
}
