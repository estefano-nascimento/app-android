package br.com.xpi.plugins.chartiq_plugin;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpi/plugins/chartiq_plugin/ChartLogger;", "", "Lio/flutter/plugin/common/MethodChannel;", "p0", "", "p1", "<init>", "(Lio/flutter/plugin/common/MethodChannel;I)V", "", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessage", "I"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ChartLogger {
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MethodChannel IsEnabledMessage;

    public ChartLogger(MethodChannel methodChannel, int i) {
        Intrinsics.checkNotNullParameter(methodChannel, "");
        this.IsEnabledMessage = methodChannel;
        this.FlutterError = i;
    }

    public final void FlutterError(final String p0, final String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.plugins.chartiq_plugin.ChartLogger$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChartLogger.FlutterError(this.ColorUtils, p0, p1);
            }
        });
    }

    public static /* synthetic */ void FlutterError(ChartLogger chartLogger, String str, String str2) {
        Intrinsics.checkNotNullParameter(chartLogger, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        chartLogger.IsEnabledMessage.invokeMethod("onLog", MapsKt.mapOf(TuplesKt.to("id", String.valueOf(chartLogger.FlutterError)), TuplesKt.to(Constants.IDENTIFIER, str), TuplesKt.to("message", str2)));
    }
}
