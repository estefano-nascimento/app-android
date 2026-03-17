package br.com.xpi.plugins.chartiq_plugin;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/QuoteFeedJavascriptInterface;", "", "Lio/flutter/plugin/common/MethodChannel;", "p0", "", "p1", "<init>", "(Lio/flutter/plugin/common/MethodChannel;I)V", "", "value", "", "postMessage", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtils", "I", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuoteFeedJavascriptInterface {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private final MethodChannel IsEnabledMessage;

    public QuoteFeedJavascriptInterface(MethodChannel methodChannel, int i) {
        Intrinsics.checkNotNullParameter(methodChannel, "");
        this.IsEnabledMessage = methodChannel;
        this.ColorUtilsCompanion = i;
    }

    @JavascriptInterface
    public final void postMessage(final String value) {
        Intrinsics.checkNotNullParameter(value, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.plugins.chartiq_plugin.QuoteFeedJavascriptInterface$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                QuoteFeedJavascriptInterface.IsEnabledMessage(this.IsEnabledMessageCompanion, value);
            }
        });
    }

    public static /* synthetic */ void IsEnabledMessage(QuoteFeedJavascriptInterface quoteFeedJavascriptInterface, String str) {
        Intrinsics.checkNotNullParameter(quoteFeedJavascriptInterface, "");
        Intrinsics.checkNotNullParameter(str, "");
        quoteFeedJavascriptInterface.IsEnabledMessage.invokeMethod("onQuoteFeed", MapsKt.mapOf(TuplesKt.to("id", String.valueOf(quoteFeedJavascriptInterface.ColorUtilsCompanion)), TuplesKt.to("value", str)));
    }
}
