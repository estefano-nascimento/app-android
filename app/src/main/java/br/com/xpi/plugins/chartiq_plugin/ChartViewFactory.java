package br.com.xpi.plugins.chartiq_plugin;

import android.content.Context;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/ChartViewFactory;", "Lio/flutter/plugin/platform/PlatformViewFactory;", "Lio/flutter/plugin/common/MethodChannel;", "p0", "<init>", "(Lio/flutter/plugin/common/MethodChannel;)V", "Landroid/content/Context;", "", "p1", "", "p2", "Lio/flutter/plugin/platform/PlatformView;", "create", "(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/PlatformView;", "ColorUtilsCompanion", "I", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "", "Lbr/com/xpi/plugins/chartiq_plugin/ChartView;", "Ljava/util/Map;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChartViewFactory extends PlatformViewFactory {
    final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Map<Integer, ChartView> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final MethodChannel FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartViewFactory(MethodChannel methodChannel) {
        super(StandardMessageCodec.INSTANCE);
        Intrinsics.checkNotNullParameter(methodChannel, "");
        this.FlutterError = methodChannel;
        this.IsEnabledMessageCompanion = new LinkedHashMap();
        this.ColorUtilsCompanion = 3;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public final PlatformView create(Context p0, int p1, Object p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != 0) {
            int i = (this.ColorUtilsCompanion + p1) - 1;
            this.IsEnabledMessageCompanion.put(Integer.valueOf(i), new ChartView(p0, this.FlutterError, i));
        }
        if (this.IsEnabledMessageCompanion.get(Integer.valueOf(p1)) == null) {
            this.IsEnabledMessageCompanion.put(Integer.valueOf(p1), new ChartView(p0, this.FlutterError, p1));
        }
        ChartView chartView = this.IsEnabledMessageCompanion.get(Integer.valueOf(p1));
        Intrinsics.checkNotNull(chartView);
        return chartView;
    }

    public static /* synthetic */ void FlutterError(MethodChannel.Result result, String str) {
        Intrinsics.checkNotNullParameter(result, "");
        result.success(str);
    }
}
