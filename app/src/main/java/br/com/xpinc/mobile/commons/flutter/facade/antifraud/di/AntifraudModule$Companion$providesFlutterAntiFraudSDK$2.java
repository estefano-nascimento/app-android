package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntifraudModule$Companion$providesFlutterAntiFraudSDK$2;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudModule$Companion$providesFlutterAntiFraudSDK$2 implements OtpProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final /* synthetic */ CustomerCache $customerCache;
    final /* synthetic */ OtpGenerator $otpGenerator;

    AntifraudModule$Companion$providesFlutterAntiFraudSDK$2(OtpGenerator otpGenerator, CustomerCache customerCache) {
        this.$otpGenerator = otpGenerator;
        this.$customerCache = customerCache;
    }

    private static final Otp takeOtp$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.$otpGenerator, this.$customerCache.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule$Companion$providesFlutterAntiFraudSDK$2$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Otp otpM467$r8$lambda$tzUdIBEWRMgmBjV1Vfz_Q5EYx4 = AntifraudModule$Companion$providesFlutterAntiFraudSDK$2.m467$r8$lambda$tzUdIBEWRMgmBjV1Vfz_Q5EYx4((CustomerOtp) obj);
                if (i4 != 0) {
                    int i5 = 32 / 0;
                }
                return otpM467$r8$lambda$tzUdIBEWRMgmBjV1Vfz_Q5EYx4;
            }
        };
        Single<Otp> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule$Companion$providesFlutterAntiFraudSDK$2$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return AntifraudModule$Companion$providesFlutterAntiFraudSDK$2.m466$r8$lambda$bgNIap07KMSDRHhiXEE6qjRo8w(function12, obj);
                }
                AntifraudModule$Companion$providesFlutterAntiFraudSDK$2.m466$r8$lambda$bgNIap07KMSDRHhiXEE6qjRo8w(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp takeOtp$lambda$0(CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Otp otp = new Otp(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return otp;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$tzUdIBEWRMgmBjV1Vf-z_Q5EYx4, reason: not valid java name */
    public static /* synthetic */ Otp m467$r8$lambda$tzUdIBEWRMgmBjV1Vfz_Q5EYx4(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Otp otpTakeOtp$lambda$0 = takeOtp$lambda$0(customerOtp);
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        int i5 = ColorUtils + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return otpTakeOtp$lambda$0;
    }

    /* JADX INFO: renamed from: $r8$lambda$-bgNIap07KMSDRHhiXEE6qjRo8w, reason: not valid java name */
    public static /* synthetic */ Otp m466$r8$lambda$bgNIap07KMSDRHhiXEE6qjRo8w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Otp otpTakeOtp$lambda$1 = takeOtp$lambda$1(function1, obj);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpTakeOtp$lambda$1;
    }
}
