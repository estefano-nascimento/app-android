package androidx.media3.common;

import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaLibraryInfo {
    private static final HashSet<String> ColorUtils = new HashSet<>();
    private static String FlutterError = "media3.common";

    private MediaLibraryInfo() {
    }

    public static String IsEnabledMessage() {
        String str;
        synchronized (MediaLibraryInfo.class) {
            str = FlutterError;
        }
        return str;
    }

    public static void FlutterError(String str) {
        synchronized (MediaLibraryInfo.class) {
            if (ColorUtils.add(str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(FlutterError);
                sb.append(", ");
                sb.append(str);
                FlutterError = sb.toString();
            }
        }
    }
}
