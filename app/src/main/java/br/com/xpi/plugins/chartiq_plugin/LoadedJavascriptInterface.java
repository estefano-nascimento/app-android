package br.com.xpi.plugins.chartiq_plugin;

import android.webkit.JavascriptInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/LoadedJavascriptInterface;", "", "Lkotlin/Function0;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "postMessage", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LoadedJavascriptInterface {
    private final Function0<Unit> IsEnabledMessage;

    public LoadedJavascriptInterface(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.IsEnabledMessage = function0;
    }

    @JavascriptInterface
    public final void postMessage(String value) {
        Intrinsics.checkNotNullParameter(value, "");
        this.IsEnabledMessage.invoke();
    }
}
