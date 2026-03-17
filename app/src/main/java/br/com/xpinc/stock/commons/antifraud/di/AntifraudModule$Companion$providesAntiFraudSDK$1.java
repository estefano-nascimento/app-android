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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/commons/antifraud/di/AntifraudModule$Companion$providesAntiFraudSDK$1;", "Lbr/com/xpinc/antifraud/OtpProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "takeOtp", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudModule$Companion$providesAntiFraudSDK$1 implements OtpProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ CustomerCache ColorUtils;
    final /* synthetic */ OtpGenerator IsEnabledMessageCompanion;

    AntifraudModule$Companion$providesAntiFraudSDK$1(OtpGenerator otpGenerator, CustomerCache customerCache) {
        this.IsEnabledMessageCompanion = otpGenerator;
        this.ColorUtils = customerCache;
    }

    private static final Otp FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i3 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtils.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule$Companion$providesAntiFraudSDK$1$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpColorUtilsCompanion = AntifraudModule$Companion$providesAntiFraudSDK$1.ColorUtilsCompanion((CustomerOtp) obj);
                int i5 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return otpColorUtilsCompanion;
                }
                throw null;
            }
        };
        Single<Otp> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule$Companion$providesAntiFraudSDK$1$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpColorUtils = AntifraudModule$Companion$providesAntiFraudSDK$1.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return otpColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp IsEnabledMessage(CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Otp otp = new Otp(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return otp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Otp ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Otp otpFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return otpFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Otp ColorUtilsCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(customerOtp);
        }
        IsEnabledMessage(customerOtp);
        throw null;
    }
}
