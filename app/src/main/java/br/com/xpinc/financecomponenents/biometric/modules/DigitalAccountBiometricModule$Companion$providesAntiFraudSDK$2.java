package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2 implements OtpProvider {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ br.com.xpinc.financecomponenents.otp.OtpProvider ColorUtils;
    final /* synthetic */ long IsEnabledMessage = 29;

    DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2(br.com.xpinc.financecomponenents.otp.OtpProvider otpProvider) {
        this.ColorUtils = otpProvider;
    }

    private static final Otp ColorUtilsCompanion(long j, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Otp otp = new Otp(j, str);
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return otp;
    }

    private static final Otp ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single<String> singleColorUtils = this.ColorUtils.ColorUtils();
        final long j = this.IsEnabledMessage;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2.IsEnabledMessage(j, (String) obj);
                }
                int i4 = 50 / 0;
                return DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2.IsEnabledMessage(j, (String) obj);
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpFlutterError = DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return otpFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ Otp IsEnabledMessage(long j, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(j, str);
        }
        ColorUtilsCompanion(j, str);
        throw null;
    }

    public static /* synthetic */ Otp FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Otp otpColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = FlutterError + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otpColorUtilsCompanion;
    }
}
