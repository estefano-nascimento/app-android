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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntifraudModule$Companion$providesFlutterAntiFraudSDK$1;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudModule$Companion$providesFlutterAntiFraudSDK$1 implements OtpProvider {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ CustomerCache $customerCache;
    final /* synthetic */ OtpGenerator $otpGenerator;

    AntifraudModule$Companion$providesFlutterAntiFraudSDK$1(OtpGenerator otpGenerator, CustomerCache customerCache) {
        this.$otpGenerator = otpGenerator;
        this.$customerCache = customerCache;
    }

    private static final Otp takeOtp$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Otp) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i3 = 3 / 0;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.$otpGenerator, this.$customerCache.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule$Companion$providesFlutterAntiFraudSDK$1$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Otp otp$r8$lambda$BIo_o0uO3DxeKbu17S1JSmvIUpk = AntifraudModule$Companion$providesFlutterAntiFraudSDK$1.$r8$lambda$BIo_o0uO3DxeKbu17S1JSmvIUpk((CustomerOtp) obj);
                int i5 = IsEnabledMessage + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return otp$r8$lambda$BIo_o0uO3DxeKbu17S1JSmvIUpk;
            }
        };
        Single<Otp> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule$Companion$providesFlutterAntiFraudSDK$1$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpM465$r8$lambda$RegNRgELZvuA2ix4vobDxePygY = AntifraudModule$Companion$providesFlutterAntiFraudSDK$1.m465$r8$lambda$RegNRgELZvuA2ix4vobDxePygY(function1, obj);
                int i5 = ColorUtilsCompanion + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return otpM465$r8$lambda$RegNRgELZvuA2ix4vobDxePygY;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp takeOtp$lambda$0(CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Otp otp = new Otp(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otp;
    }

    /* JADX INFO: renamed from: $r8$lambda$RegNRgELZvuA2ix-4vobDxePygY, reason: not valid java name */
    public static /* synthetic */ Otp m465$r8$lambda$RegNRgELZvuA2ix4vobDxePygY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            takeOtp$lambda$1(function1, obj);
            throw null;
        }
        Otp otpTakeOtp$lambda$1 = takeOtp$lambda$1(function1, obj);
        int i3 = IsEnabledMessageCompanion + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return otpTakeOtp$lambda$1;
        }
        throw null;
    }

    public static /* synthetic */ Otp $r8$lambda$BIo_o0uO3DxeKbu17S1JSmvIUpk(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Otp otpTakeOtp$lambda$0 = takeOtp$lambda$0(customerOtp);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        int i5 = FlutterError + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return otpTakeOtp$lambda$0;
    }
}
