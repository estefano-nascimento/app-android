package br.com.xpinc.mobile.facialbiometrics.shared.log;

import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"log", "", "message", "", FirebaseAnalytics.Param.LEVEL, "", "facialbiometrics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricLogKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static /* synthetic */ void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(str, 3);
        int i4 = FlutterError + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
    }

    private static void ColorUtilsCompanion(String str, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        LogLevel logLevel = LogLevel.INSTANCE;
        FacialBiometricsConfig.Companion companion = FacialBiometricsConfig.INSTANCE;
        if (!LogLevel.IsEnabledMessage(FacialBiometricsConfig.Companion.IsEnabledMessage(), 1)) {
            int i3 = ColorUtilsCompanion + 85;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                LogLevel logLevel2 = LogLevel.INSTANCE;
                FacialBiometricsConfig.Companion companion2 = FacialBiometricsConfig.INSTANCE;
                if (!LogLevel.IsEnabledMessage(FacialBiometricsConfig.Companion.IsEnabledMessage(), 4)) {
                    return;
                }
            } else {
                LogLevel logLevel3 = LogLevel.INSTANCE;
                FacialBiometricsConfig.Companion companion3 = FacialBiometricsConfig.INSTANCE;
                if (!LogLevel.IsEnabledMessage(FacialBiometricsConfig.Companion.IsEnabledMessage(), 3)) {
                    return;
                }
            }
        }
        LogLevel logLevel4 = LogLevel.INSTANCE;
        String strIsEnabledMessageCompanion = LogLevel.IsEnabledMessageCompanion(3);
        StringBuilder sb = new StringBuilder("FacialBiometricsSDK[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("]");
        String string = sb.toString();
        FacialBiometricsConfig.Companion companion4 = FacialBiometricsConfig.INSTANCE;
        FacialBiometricsConfig.Companion.FlutterError().ColorUtils(string, str);
        int i4 = FlutterError + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 2;
        }
    }
}
