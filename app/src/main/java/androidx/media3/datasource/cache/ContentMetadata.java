package androidx.media3.datasource.cache;

import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
public interface ContentMetadata {
    long FlutterError(String str);

    String FlutterError(String str, String str2);

    /* JADX INFO: renamed from: androidx.media3.datasource.cache.ContentMetadata$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long IsEnabledMessageCompanion(ContentMetadata contentMetadata) {
            return contentMetadata.FlutterError(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_CONTENT_LENGTH);
        }

        public static Uri FlutterError(ContentMetadata contentMetadata) {
            String strFlutterError = contentMetadata.FlutterError(com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata.KEY_REDIRECTED_URI, null);
            if (strFlutterError == null) {
                return null;
            }
            return Uri.parse(strFlutterError);
        }
    }
}
