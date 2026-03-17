package br.com.xpi.plugins.chartiq_plugin;

import android.content.Context;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/ChartiqPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lbr/com/xpi/plugins/chartiq_plugin/ChartViewFactory;", "IsEnabledMessageCompanion", "Lbr/com/xpi/plugins/chartiq_plugin/ChartViewFactory;", "ColorUtils", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChartiqPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MethodChannel FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ChartViewFactory ColorUtils;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "chartiq_plugin");
        this.FlutterError = methodChannel;
        methodChannel.setMethodCallHandler(this);
        ChartViewFactory chartViewFactory = new ChartViewFactory(methodChannel);
        this.ColorUtils = chartViewFactory;
        p0.getPlatformViewRegistry().registerViewFactory("chartiq_webview", chartViewFactory);
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        Intrinsics.checkNotNullParameter(applicationContext, "");
        int i = chartViewFactory.ColorUtilsCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            chartViewFactory.IsEnabledMessageCompanion.put(Integer.valueOf(i2), new ChartView(applicationContext, chartViewFactory.FlutterError, i2));
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.FlutterError;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.FlutterError = null;
        ChartViewFactory chartViewFactory = this.ColorUtils;
        if (chartViewFactory != null) {
            Iterator<ChartView> it = chartViewFactory.IsEnabledMessageCompanion.values().iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            chartViewFactory.IsEnabledMessageCompanion.clear();
        }
        this.ColorUtils = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, final MethodChannel.Result p1) {
        ChartView chartView;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            String str = p0.method;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 226297280) {
                    if (iHashCode != 1671767583) {
                        if (iHashCode == 1937913574 && str.equals("evaluateJavascript")) {
                            Object objArgument = p0.argument("script");
                            Intrinsics.checkNotNull(objArgument);
                            String str2 = (String) objArgument;
                            Object objArgument2 = p0.argument("id");
                            Intrinsics.checkNotNull(objArgument2);
                            int iIntValue = ((Number) objArgument2).intValue();
                            ChartViewFactory chartViewFactory = this.ColorUtils;
                            if (chartViewFactory != null) {
                                Intrinsics.checkNotNullParameter(str2, "");
                                Intrinsics.checkNotNullParameter(p1, "");
                                ChartView chartView2 = chartViewFactory.IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue));
                                View view = chartView2 != null ? chartView2.getView() : null;
                                WebView webView = view instanceof WebView ? (WebView) view : null;
                                if (webView != null) {
                                    webView.evaluateJavascript(str2, new ValueCallback() { // from class: br.com.xpi.plugins.chartiq_plugin.ChartViewFactory$$ExternalSyntheticLambda0
                                        @Override // android.webkit.ValueCallback
                                        public final void onReceiveValue(Object obj) {
                                            ChartViewFactory.FlutterError(p1, (String) obj);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else if (str.equals("dispose")) {
                        Object objArgument3 = p0.argument("id");
                        Intrinsics.checkNotNull(objArgument3);
                        int iIntValue2 = ((Number) objArgument3).intValue();
                        ChartViewFactory chartViewFactory2 = this.ColorUtils;
                        if (chartViewFactory2 != null) {
                            ChartView chartView3 = chartViewFactory2.IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue2));
                            if (chartView3 != null) {
                                chartView3.dispose();
                            }
                            chartViewFactory2.IsEnabledMessageCompanion.remove(Integer.valueOf(iIntValue2));
                        }
                        p1.success("");
                        return;
                    }
                } else if (str.equals("loadChartIQ")) {
                    Object objArgument4 = p0.argument("id");
                    Intrinsics.checkNotNull(objArgument4);
                    int iIntValue3 = ((Number) objArgument4).intValue();
                    ChartViewFactory chartViewFactory3 = this.ColorUtils;
                    if (chartViewFactory3 != null && (chartView = chartViewFactory3.IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue3))) != null) {
                        chartView.FlutterError();
                    }
                    p1.success("");
                    return;
                }
            }
            p1.notImplemented();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error running ");
            sb.append(p0.method);
            sb.append(": ");
            sb.append(e.getMessage());
            p1.error("INVALID_METHOD_CALL", sb.toString(), null);
        }
    }
}
