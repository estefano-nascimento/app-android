package br.com.xpinc.mobile.soma.mygoalprojection;

import android.os.SystemClock;
import android.view.View;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    public static int FlutterError;
    private static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 8486013;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        FlutterError = iUptimeMillis;
        return iUptimeMillis;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        View view = (View) obj;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = view;
            unit = (Unit) SomaXpMyGoalProjectionChartView.ColorUtils(objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1492923115, 1492923118, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
            int i3 = 2 / 0;
        } else {
            objArr[0] = view;
            unit = (Unit) SomaXpMyGoalProjectionChartView.ColorUtils(objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1492923115, 1492923118, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        }
        int i4 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
