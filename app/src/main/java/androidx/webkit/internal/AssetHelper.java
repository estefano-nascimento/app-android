package androidx.webkit.internal;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetHelper {
    public final Context IsEnabledMessageCompanion;

    public AssetHelper(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    public static InputStream FlutterError(String str, InputStream inputStream) throws IOException {
        return str.endsWith(".svgz") ? new GZIPInputStream(inputStream) : inputStream;
    }

    public static String IsEnabledMessage(String str) {
        return (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
    }

    public static InputStream FlutterError(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        return file.getPath().endsWith(".svgz") ? new GZIPInputStream(fileInputStream) : fileInputStream;
    }

    public static File ColorUtilsCompanion(File file, String str) throws IOException {
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(file);
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(strIsEnabledMessageCompanion)) {
            return new File(canonicalPath);
        }
        return null;
    }

    public static String IsEnabledMessageCompanion(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath.endsWith("/")) {
            return canonicalPath;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(canonicalPath);
        sb.append("/");
        return sb.toString();
    }

    public static File FlutterError(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ApiHelperForN.IsEnabledMessage(context);
        }
        return context.getCacheDir().getParentFile();
    }

    public static String IsEnabledMessageCompanion(String str) {
        String strColorUtils = MimeUtil.ColorUtils(str);
        return strColorUtils == null ? "text/plain" : strColorUtils;
    }
}
