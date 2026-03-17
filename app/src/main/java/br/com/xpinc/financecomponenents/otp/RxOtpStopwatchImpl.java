package br.com.xpinc.financecomponenents.otp;

import br.com.xpinc.financecomponenents.otp.OtpState;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/RxOtpStopwatchImpl;", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/otp/OtpProvider;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/financecomponenents/otp/OtpState;", "IsEnabledMessage", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RxOtpStopwatchImpl implements IRxOtpStopWatch {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final OtpProvider IsEnabledMessageCompanion;

    @Inject
    public RxOtpStopwatchImpl(OtpProvider otpProvider) {
        Intrinsics.checkNotNullParameter(otpProvider, "");
        this.IsEnabledMessageCompanion = otpProvider;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch
    public final Single<OtpState> IsEnabledMessage() {
        int i = 2 % 2;
        Single<CustomerOtp> singleIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.otp.RxOtpStopwatchImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = RxOtpStopwatchImpl.ColorUtils((CustomerOtp) obj);
                int i5 = ColorUtils + 113;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.financecomponenents.otp.RxOtpStopwatchImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = RxOtpStopwatchImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
        return singleFlatMap;
    }

    private static final SingleSource IsEnabledMessageCompanion(CustomerOtp customerOtp) {
        Single singleJust;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        if (customerOtp.getExpirationTime() == 30) {
            int i4 = IsEnabledMessage + 79;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            singleJust = Single.just(OtpState.TakeAction.INSTANCE);
            Intrinsics.checkNotNull(singleJust);
        } else {
            singleJust = Single.just(new OtpState.StopwatchPlaceholder(customerOtp.getExpirationTime()));
            Intrinsics.checkNotNull(singleJust);
            int i6 = IsEnabledMessage + 27;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return singleJust;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtils(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(customerOtp);
        int i4 = ColorUtils + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }
}
