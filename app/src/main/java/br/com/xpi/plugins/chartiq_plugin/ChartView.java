package br.com.xpi.plugins.chartiq_plugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/ChartView;", "Lio/flutter/plugin/platform/PlatformView;", "Landroid/content/Context;", "p0", "Lio/flutter/plugin/common/MethodChannel;", "p1", "", "p2", "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/MethodChannel;I)V", "", "dispose", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "FlutterError", "IsEnabledMessageCompanion", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtilsCompanion", "I", "", "Z", "ColorUtils", "Lbr/com/xpi/plugins/chartiq_plugin/ChartLogger;", "IsEnabledMessage", "Lbr/com/xpi/plugins/chartiq_plugin/ChartLogger;", "Landroid/webkit/WebView;", "Landroid/webkit/WebView;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChartView implements PlatformView {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WebView FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils;
    private final ChartLogger IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MethodChannel ColorUtilsCompanion;

    public ChartView(Context context, MethodChannel methodChannel, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(methodChannel, "");
        this.ColorUtilsCompanion = methodChannel;
        this.IsEnabledMessageCompanion = i;
        WebView webView = new WebView(context);
        this.FlutterError = webView;
        this.IsEnabledMessage = new ChartLogger(methodChannel, i);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new LoadedJavascriptInterface(new AnonymousClass1(this)), "Loaded");
        webView.addJavascriptInterface(new QuoteFeedJavascriptInterface(methodChannel, i), "QuoteFeed");
        webView.setWebChromeClient(new WebChromeClient() { // from class: br.com.xpi.plugins.chartiq_plugin.ChartView.2
            AnonymousClass2() {
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage p0) {
                if ((p0 != null ? p0.messageLevel() : null) == ConsoleMessage.MessageLevel.ERROR) {
                    ChartLogger chartLogger = ChartView.this.IsEnabledMessage;
                    String strMessage = p0.message();
                    if (strMessage == null) {
                        strMessage = "";
                    }
                    chartLogger.FlutterError("chart_iq.plugin.webview.console.error", strMessage);
                }
                return super.onConsoleMessage(p0);
            }
        });
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.plugins.chartiq_plugin.ChartView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ChartView.IsEnabledMessage(this.ColorUtils);
            }
        });
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(ChartView chartView) {
        chartView.ColorUtils = true;
        new Handler(Looper.getMainLooper()).post(new ChartView$$ExternalSyntheticLambda0(chartView));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final View getView() {
        return this.FlutterError;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final void dispose() {
        this.FlutterError.removeJavascriptInterface("Loaded");
        this.FlutterError.removeJavascriptInterface("QuoteFeed");
    }

    /* JADX INFO: renamed from: br.com.xpi.plugins.chartiq_plugin.ChartView$1 */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public final void IsEnabledMessage() {
            ChartView.IsEnabledMessageCompanion((ChartView) this.receiver);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            IsEnabledMessage();
            return Unit.INSTANCE;
        }

        AnonymousClass1(Object obj) {
            super(0, obj, ChartView.class, "onChartIQLoaded", "onChartIQLoaded()V", 0);
        }
    }

    /* JADX INFO: renamed from: br.com.xpi.plugins.chartiq_plugin.ChartView$2 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/ChartView$2;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/ConsoleMessage;", "p0", "", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass2 extends WebChromeClient {
        AnonymousClass2() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage p0) {
            if ((p0 != null ? p0.messageLevel() : null) == ConsoleMessage.MessageLevel.ERROR) {
                ChartLogger chartLogger = ChartView.this.IsEnabledMessage;
                String strMessage = p0.message();
                if (strMessage == null) {
                    strMessage = "";
                }
                chartLogger.FlutterError("chart_iq.plugin.webview.console.error", strMessage);
            }
            return super.onConsoleMessage(p0);
        }
    }

    public final void FlutterError() {
        if (this.ColorUtils) {
            this.IsEnabledMessage.FlutterError("chart_iq.plugin.webview.loadJS.alreadyLoaded", "ChartIQ JS already loaded");
            this.ColorUtils = true;
            new Handler(Looper.getMainLooper()).post(new ChartView$$ExternalSyntheticLambda0(this));
        } else {
            this.FlutterError.loadUrl("https://xpmobilestatic.xpi.com.br/stocks-trader/chartiq/8.8.4.2/");
            this.IsEnabledMessage.FlutterError("chart_iq.plugin.webview.loadJS.loaded", "ChartIQ JS Loaded");
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ChartView chartView) {
        Intrinsics.checkNotNullParameter(chartView, "");
        chartView.FlutterError();
    }

    public static /* synthetic */ void FlutterError(ChartView chartView) {
        Intrinsics.checkNotNullParameter(chartView, "");
        chartView.ColorUtilsCompanion.invokeMethod("onChartIQLoaded", MapsKt.mapOf(TuplesKt.to("id", String.valueOf(chartView.IsEnabledMessageCompanion))));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onInputConnectionUnlocked() {
        PlatformView.CC.$default$onInputConnectionUnlocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onInputConnectionLocked() {
        PlatformView.CC.$default$onInputConnectionLocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onFlutterViewDetached() {
        PlatformView.CC.$default$onFlutterViewDetached(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public final /* synthetic */ void onFlutterViewAttached(View view) {
        PlatformView.CC.$default$onFlutterViewAttached(this, view);
    }
}
