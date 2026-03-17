package androidx.webkit;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.WebResourceResponse;
import androidx.core.util.Pair;
import androidx.webkit.internal.AssetHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class WebViewAssetLoader {
    private final List<PathMatcher> IsEnabledMessage;

    public interface PathHandler {
        WebResourceResponse handle(String str);
    }

    public static final class AssetsPathHandler implements PathHandler {
        private final AssetHelper IsEnabledMessage;

        public AssetsPathHandler(Context context) {
            this.IsEnabledMessage = new AssetHelper(context);
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        public final WebResourceResponse handle(String str) {
            try {
                AssetHelper assetHelper = this.IsEnabledMessage;
                String strIsEnabledMessage = AssetHelper.IsEnabledMessage(str);
                return new WebResourceResponse(AssetHelper.IsEnabledMessageCompanion(str), null, AssetHelper.FlutterError(strIsEnabledMessage, assetHelper.IsEnabledMessageCompanion.getAssets().open(strIsEnabledMessage, 2)));
            } catch (IOException unused) {
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    public static final class ResourcesPathHandler implements PathHandler {
        private final AssetHelper ColorUtilsCompanion;

        public ResourcesPathHandler(Context context) {
            this.ColorUtilsCompanion = new AssetHelper(context);
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        public final WebResourceResponse handle(String str) {
            try {
                AssetHelper assetHelper = this.ColorUtilsCompanion;
                String strIsEnabledMessage = AssetHelper.IsEnabledMessage(str);
                String[] strArrSplit = strIsEnabledMessage.split("/", -1);
                if (strArrSplit.length != 2) {
                    StringBuilder sb = new StringBuilder("Incorrect resource path: ");
                    sb.append(strIsEnabledMessage);
                    throw new IllegalArgumentException(sb.toString());
                }
                String str2 = strArrSplit[0];
                String strSubstring = strArrSplit[1];
                int iLastIndexOf = strSubstring.lastIndexOf(46);
                if (iLastIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iLastIndexOf);
                }
                int identifier = assetHelper.IsEnabledMessageCompanion.getResources().getIdentifier(strSubstring, str2, assetHelper.IsEnabledMessageCompanion.getPackageName());
                TypedValue typedValue = new TypedValue();
                assetHelper.IsEnabledMessageCompanion.getResources().getValue(identifier, typedValue, true);
                int i = typedValue.type;
                if (i == 3) {
                    return new WebResourceResponse(AssetHelper.IsEnabledMessageCompanion(str), null, AssetHelper.FlutterError(strIsEnabledMessage, assetHelper.IsEnabledMessageCompanion.getResources().openRawResource(identifier)));
                }
                throw new IOException(String.format("Expected %s resource to be of TYPE_STRING but was %d", strIsEnabledMessage, Integer.valueOf(i)));
            } catch (Resources.NotFoundException | IOException unused) {
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    public static final class InternalStoragePathHandler implements PathHandler {
        private static final String[] FlutterError = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
        private final File IsEnabledMessageCompanion;

        public InternalStoragePathHandler(Context context, File file) {
            try {
                File file2 = new File(AssetHelper.IsEnabledMessageCompanion(file));
                this.IsEnabledMessageCompanion = file2;
                String strIsEnabledMessageCompanion = AssetHelper.IsEnabledMessageCompanion(file2);
                String strIsEnabledMessageCompanion2 = AssetHelper.IsEnabledMessageCompanion(context.getCacheDir());
                String strIsEnabledMessageCompanion3 = AssetHelper.IsEnabledMessageCompanion(AssetHelper.FlutterError(context));
                if ((strIsEnabledMessageCompanion.startsWith(strIsEnabledMessageCompanion2) || strIsEnabledMessageCompanion.startsWith(strIsEnabledMessageCompanion3)) && !strIsEnabledMessageCompanion.equals(strIsEnabledMessageCompanion2) && !strIsEnabledMessageCompanion.equals(strIsEnabledMessageCompanion3)) {
                    for (String str : FlutterError) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(strIsEnabledMessageCompanion3);
                        sb.append(str);
                        if (!strIsEnabledMessageCompanion.startsWith(sb.toString())) {
                        }
                    }
                    return;
                }
                StringBuilder sb2 = new StringBuilder("The given directory \"");
                sb2.append(file);
                sb2.append("\" doesn't exist under an allowed app internal storage directory");
                throw new IllegalArgumentException(sb2.toString());
            } catch (IOException e) {
                StringBuilder sb3 = new StringBuilder("Failed to resolve the canonical path for the given directory: ");
                sb3.append(file.getPath());
                throw new IllegalArgumentException(sb3.toString(), e);
            }
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        public final WebResourceResponse handle(String str) {
            try {
                File fileColorUtilsCompanion = AssetHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str);
                if (fileColorUtilsCompanion != null) {
                    return new WebResourceResponse(AssetHelper.IsEnabledMessageCompanion(str), null, AssetHelper.FlutterError(fileColorUtilsCompanion));
                }
            } catch (IOException unused) {
            }
            return new WebResourceResponse(null, null, null);
        }
    }

    static class PathMatcher {
        final boolean ColorUtilsCompanion;
        final String FlutterError;
        final PathHandler IsEnabledMessage;
        final String IsEnabledMessageCompanion;

        PathMatcher(String str, String str2, boolean z, PathHandler pathHandler) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = str2;
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessage = pathHandler;
        }
    }

    public static final class Builder {
        public boolean FlutterError;
        public String ColorUtilsCompanion = "appassets.androidplatform.net";
        public final List<Pair<String, PathHandler>> IsEnabledMessageCompanion = new ArrayList();

        public final WebViewAssetLoader ColorUtilsCompanion() {
            ArrayList arrayList = new ArrayList();
            for (Pair<String, PathHandler> pair : this.IsEnabledMessageCompanion) {
                arrayList.add(new PathMatcher(this.ColorUtilsCompanion, pair.FlutterError, this.FlutterError, pair.ColorUtilsCompanion));
            }
            return new WebViewAssetLoader(arrayList);
        }
    }

    WebViewAssetLoader(List<PathMatcher> list) {
        this.IsEnabledMessage = list;
    }

    public final WebResourceResponse IsEnabledMessageCompanion(Uri uri) {
        WebResourceResponse webResourceResponseHandle;
        Iterator<PathMatcher> it = this.IsEnabledMessage.iterator();
        while (true) {
            PathHandler pathHandler = null;
            if (!it.hasNext()) {
                return null;
            }
            PathMatcher next = it.next();
            if ((!uri.getScheme().equals("http") || next.ColorUtilsCompanion) && ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(next.IsEnabledMessageCompanion) && uri.getPath().startsWith(next.FlutterError))) {
                pathHandler = next.IsEnabledMessage;
            }
            if (pathHandler != null && (webResourceResponseHandle = pathHandler.handle(uri.getPath().replaceFirst(next.FlutterError, ""))) != null) {
                return webResourceResponseHandle;
            }
        }
    }
}
