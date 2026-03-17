package br.com.xpinc.credit.network.security;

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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/credit/network/security/CreditAntifraudModule$Companion$providesAntiFraudSDK$2;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreditAntifraudModule$Companion$providesAntiFraudSDK$2 implements OtpProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ CustomerCache ColorUtils;
    final /* synthetic */ OtpGenerator FlutterError;

    CreditAntifraudModule$Companion$providesAntiFraudSDK$2(OtpGenerator otpGenerator, CustomerCache customerCache) {
        this.FlutterError = otpGenerator;
        this.ColorUtils = customerCache;
    }

    private static final Otp IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Otp) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i3 = 23 / 0;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.FlutterError, this.ColorUtils.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.network.security.CreditAntifraudModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpIsEnabledMessage = CreditAntifraudModule$Companion$providesAntiFraudSDK$2.IsEnabledMessage((CustomerOtp) obj);
                int i5 = IsEnabledMessageCompanion + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return otpIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Otp> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.credit.network.security.CreditAntifraudModule$Companion$providesAntiFraudSDK$2$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Otp otpColorUtilsCompanion = CreditAntifraudModule$Companion$providesAntiFraudSDK$2.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return otpColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp ColorUtilsCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Otp otp = new Otp(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return otp;
        }
        throw null;
    }

    public static /* synthetic */ Otp IsEnabledMessage(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Otp otpColorUtilsCompanion = ColorUtilsCompanion(customerOtp);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otpColorUtilsCompanion;
    }

    public static /* synthetic */ Otp ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Otp otpIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return otpIsEnabledMessage;
    }
}
