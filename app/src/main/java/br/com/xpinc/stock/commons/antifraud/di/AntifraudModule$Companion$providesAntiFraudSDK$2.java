package br.com.xpinc.stock.commons.antifraud.di;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/commons/antifraud/di/AntifraudModule$Companion$providesAntiFraudSDK$2;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudModule$Companion$providesAntiFraudSDK$2 implements OtpProvider {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    final /* synthetic */ CustomerCache ColorUtils;
    final /* synthetic */ OtpGenerator IsEnabledMessage;

    AntifraudModule$Companion$providesAntiFraudSDK$2(OtpGenerator otpGenerator, CustomerCache customerCache) {
        this.IsEnabledMessage = otpGenerator;
        this.ColorUtils = customerCache;
    }

    private static final Otp ColorUtilsCompanion(Function1 function1, Object obj) {
        Otp otp;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            otp = (Otp) function1.invoke(obj);
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            otp = (Otp) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.IsEnabledMessage, this.ColorUtils.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpColorUtils = AntifraudModule$Companion$providesAntiFraudSDK$2.ColorUtils((CustomerOtp) obj);
                int i5 = ColorUtilsCompanion + 91;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 38 / 0;
                }
                return otpColorUtils;
            }
        };
        Single<Otp> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpIsEnabledMessageCompanion = AntifraudModule$Companion$providesAntiFraudSDK$2.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 121;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return otpIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp ColorUtilsCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Otp otp = new Otp(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
        return otp;
    }

    public static /* synthetic */ Otp IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Otp ColorUtils(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Otp otpColorUtilsCompanion = ColorUtilsCompanion(customerOtp);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        int i5 = ColorUtilsCompanion + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return otpColorUtilsCompanion;
    }
}
