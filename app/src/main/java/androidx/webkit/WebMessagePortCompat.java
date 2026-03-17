package androidx.webkit;

import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WebMessagePortCompat {

    public static abstract class WebMessageCallbackCompat {
        public void onMessage(WebMessagePortCompat webMessagePortCompat, WebMessageCompat webMessageCompat) {
        }
    }

    public abstract WebMessagePort ColorUtils();

    public abstract InvocationHandler ColorUtilsCompanion();

    public abstract void ColorUtilsCompanion(WebMessageCompat webMessageCompat);

    public abstract void ColorUtilsCompanion(WebMessageCallbackCompat webMessageCallbackCompat);

    public abstract void IsEnabledMessage();
}
