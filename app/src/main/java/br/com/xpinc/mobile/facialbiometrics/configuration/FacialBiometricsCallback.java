package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "", "finishFlow", "", "startFlow", "flow", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "showOtpDialog", "otp", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "facialbiometrics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacialBiometricsCallback {
    void ColorUtilsCompanion(OtpToken otpToken);

    void FlutterError();

    void FlutterError(FacialBiometricsFlow facialBiometricsFlow);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        public static void FlutterError(FacialBiometricsFlow facialBiometricsFlow) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(facialBiometricsFlow, "");
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        public static void ColorUtils(OtpToken otpToken) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(otpToken, "");
            int i4 = IsEnabledMessage + 55;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 90 / 0;
            }
        }
    }
}
