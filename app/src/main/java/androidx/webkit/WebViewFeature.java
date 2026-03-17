package androidx.webkit;

import android.content.Context;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewFeature {

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface WebViewStartupFeature {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface WebViewSupportFeature {
    }

    private WebViewFeature() {
    }

    public static boolean FlutterError(String str) {
        return WebViewFeatureInternal.IsEnabledMessageCompanion(str);
    }

    public static boolean ColorUtilsCompanion(Context context, String str) {
        return WebViewFeatureInternal.IsEnabledMessage(str, context);
    }
}
