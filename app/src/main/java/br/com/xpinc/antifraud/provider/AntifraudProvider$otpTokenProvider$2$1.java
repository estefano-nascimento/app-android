package br.com.xpinc.antifraud.provider;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/antifraud/provider/AntifraudProvider$otpTokenProvider$2$1;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProvider$otpTokenProvider$2$1 implements OtpTokenProvider {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final /* synthetic */ AntifraudProvider IsEnabledMessageCompanion;

    AntifraudProvider$otpTokenProvider$2$1(AntifraudProvider antifraudProvider) {
        this.IsEnabledMessageCompanion = antifraudProvider;
    }

    private static final OtpToken IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OtpToken otpToken = (OtpToken) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpToken;
    }

    private static final OtpToken IsEnabledMessageCompanion(Otp otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        OtpToken otpToken = new OtpToken(otp.ColorUtilsCompanion(), otp.ColorUtils());
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otpToken;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider
    public final Single<OtpToken> FlutterError() {
        int i = 2 % 2;
        Object[] objArr = {this.IsEnabledMessageCompanion};
        Single<Otp> singleTakeOtp = ((AntifraudConfig) AntifraudProvider.ColorUtils(512753077, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -512753076, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr)).IsEnabledMessage().ToggleMessage().takeOtp();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$otpTokenProvider$2$1$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                OtpToken otpTokenColorUtilsCompanion = AntifraudProvider$otpTokenProvider$2$1.ColorUtilsCompanion((Otp) obj);
                int i5 = IsEnabledMessageCompanion + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return otpTokenColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleTakeOtp.map(new Function() { // from class: br.com.xpinc.antifraud.provider.AntifraudProvider$otpTokenProvider$2$1$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OtpToken otpTokenColorUtilsCompanion = AntifraudProvider$otpTokenProvider$2$1.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    int i5 = 18 / 0;
                }
                return otpTokenColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 68 / 0;
        }
        return map;
    }

    public static /* synthetic */ OtpToken ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ OtpToken ColorUtilsCompanion(Otp otp) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpToken otpTokenIsEnabledMessageCompanion = IsEnabledMessageCompanion(otp);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otpTokenIsEnabledMessageCompanion;
    }
}
