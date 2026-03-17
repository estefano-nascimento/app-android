package com.bumptech.glide.load.data.mediastore;

import android.net.Uri;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.ktor.http.LinkHeader;

/* JADX INFO: loaded from: classes4.dex */
public final class MediaStoreUtil {
    public static boolean ColorUtilsCompanion(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    private MediaStoreUtil() {
    }

    public static boolean IsEnabledMessage(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && LinkHeader.Parameters.Media.equals(uri.getAuthority());
    }

    public static boolean FlutterError(Uri uri) {
        return IsEnabledMessage(uri) && uri.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    public static boolean IsEnabledMessageCompanion(Uri uri) {
        return IsEnabledMessage(uri) && !uri.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }
}
