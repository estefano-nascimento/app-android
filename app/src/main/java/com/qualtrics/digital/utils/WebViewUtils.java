package com.qualtrics.digital.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0006*\u00020\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013"}, d2 = {"Lcom/qualtrics/digital/utils/WebViewUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Landroid/content/IntentFilter;", "filter", "(Landroid/content/IntentFilter;)Z", "", "url", "createBrowsingIntent", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Ljava/util/regex/Pattern;", "Ljava/util/regex/Pattern;", "BROWSER_URI_SCHEMA"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebViewUtils {
    public static final WebViewUtils INSTANCE = new WebViewUtils();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static final Pattern BROWSER_URI_SCHEMA = Pattern.compile("(?i)((?:http|https|file):\\/\\/|(?:inline|data|about|chrome|javascript):)(.*)");

    private WebViewUtils() {
    }

    private final boolean a(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "");
        if (listQueryIntentActivities.isEmpty()) {
            return false;
        }
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            if (!a(it.next().filter)) {
                return true;
            }
        }
        return false;
    }

    public final Intent createBrowsingIntent(Context context, String url) throws URISyntaxException {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intent uri = Intent.parseUri(url, 1);
        if (BROWSER_URI_SCHEMA.matcher(url).matches()) {
            Intrinsics.checkNotNullExpressionValue(uri, "");
            if (!a(context, uri)) {
                return null;
            }
        }
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        Intent selector = uri.getSelector();
        if (selector != null) {
            selector.addCategory("android.intent.category.BROWSABLE");
            selector.setComponent(null);
        }
        uri.putExtra("com.android.browser.application_id", context.getPackageName());
        uri.addFlags(1476395008);
        return uri;
    }

    private final boolean a(IntentFilter filter) {
        if (filter != null) {
            return filter.countDataAuthorities() == 0 && filter.countDataPaths() == 0;
        }
        return true;
    }
}
