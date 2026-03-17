package br.com.xpinc.financecomponenents.biometric;

import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/FacialBiometrictSdkFactory$create$1;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometrictSdkFactory$create$1 implements OtpTokenProvider {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ FacialBiometrictSdkFactory ColorUtilsCompanion;

    FacialBiometrictSdkFactory$create$1(FacialBiometrictSdkFactory facialBiometrictSdkFactory) {
        this.ColorUtilsCompanion = facialBiometrictSdkFactory;
    }

    private static final OtpToken FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OtpToken otpToken = (OtpToken) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpToken;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider
    public final Single<OtpToken> FlutterError() {
        int i = 2 % 2;
        Single<CustomerOtp> singleIsEnabledMessageCompanion = FacialBiometrictSdkFactory.FlutterError(this.ColorUtilsCompanion).IsEnabledMessageCompanion();
        final FacialBiometrictSdkFactory facialBiometrictSdkFactory = this.ColorUtilsCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.FacialBiometrictSdkFactory$create$1$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OtpToken otpTokenFlutterError = FacialBiometrictSdkFactory$create$1.FlutterError(facialBiometrictSdkFactory, (CustomerOtp) obj);
                if (i4 != 0) {
                    int i5 = 25 / 0;
                }
                return otpTokenFlutterError;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.financecomponenents.biometric.FacialBiometrictSdkFactory$create$1$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OtpToken otpTokenColorUtilsCompanion = FacialBiometrictSdkFactory$create$1.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return otpTokenColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final OtpToken ColorUtilsCompanion(FacialBiometrictSdkFactory facialBiometrictSdkFactory, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometrictSdkFactory, "");
        Intrinsics.checkNotNullParameter(customerOtp, "");
        OtpToken otpTokenIsEnabledMessageCompanion = FacialBiometrictSdkFactory.IsEnabledMessageCompanion(customerOtp);
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return otpTokenIsEnabledMessageCompanion;
    }

    public static /* synthetic */ OtpToken ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpToken otpTokenFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtils + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return otpTokenFlutterError;
    }

    public static /* synthetic */ OtpToken FlutterError(FacialBiometrictSdkFactory facialBiometrictSdkFactory, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpToken otpTokenColorUtilsCompanion = ColorUtilsCompanion(facialBiometrictSdkFactory, customerOtp);
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpTokenColorUtilsCompanion;
    }
}
