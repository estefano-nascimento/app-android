package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ContentMetadataMutations {
    final Map<String, Object> IsEnabledMessageCompanion = new HashMap();
    final List<String> ColorUtils = new ArrayList();

    public static ContentMetadataMutations IsEnabledMessage(ContentMetadataMutations contentMetadataMutations, long j) {
        return contentMetadataMutations.FlutterError(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_CONTENT_LENGTH, Long.valueOf(j));
    }

    public static ContentMetadataMutations ColorUtilsCompanion(ContentMetadataMutations contentMetadataMutations, Uri uri) {
        if (uri == null) {
            contentMetadataMutations.ColorUtils.add(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_REDIRECTED_URI);
            contentMetadataMutations.IsEnabledMessageCompanion.remove(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_REDIRECTED_URI);
            return contentMetadataMutations;
        }
        return contentMetadataMutations.FlutterError(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_REDIRECTED_URI, uri.toString());
    }

    private ContentMetadataMutations FlutterError(String str, Object obj) {
        this.IsEnabledMessageCompanion.put((String) Assertions.FlutterError(str), Assertions.FlutterError(obj));
        this.ColorUtils.remove(str);
        return this;
    }
}
