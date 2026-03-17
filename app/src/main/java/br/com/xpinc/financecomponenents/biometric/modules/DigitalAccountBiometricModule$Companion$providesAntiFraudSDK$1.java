package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1 implements OtpProvider {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ br.com.xpinc.financecomponenents.otp.OtpProvider FlutterError;
    final /* synthetic */ long IsEnabledMessageCompanion = 29;

    DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1(br.com.xpinc.financecomponenents.otp.OtpProvider otpProvider) {
        this.FlutterError = otpProvider;
    }

    private static final Otp ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return otp;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Otp FlutterError(long j, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Otp otp = new Otp(j, str);
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return otp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single<String> singleColorUtils = this.FlutterError.ColorUtils();
        final long j = this.IsEnabledMessageCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpIsEnabledMessage = DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1.IsEnabledMessage(j, (String) obj);
                int i5 = IsEnabledMessageCompanion + 111;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return otpIsEnabledMessage;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1.IsEnabledMessageCompanion(function1, obj);
                    throw null;
                }
                Otp otpIsEnabledMessageCompanion = DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return otpIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ Otp IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Otp otpColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = ColorUtils + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return otpColorUtilsCompanion;
    }

    public static /* synthetic */ Otp IsEnabledMessage(long j, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Otp otpFlutterError = FlutterError(j, str);
        int i4 = ColorUtils + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return otpFlutterError;
    }
}
