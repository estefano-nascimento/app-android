package br.com.xpinc.financecomponenents.otp;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/CoroutineOtpStopwatchImpl;", "Lbr/com/xpinc/financecomponenents/otp/ICoroutineOtpStopWatch;", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/otp/OtpProvider;)V", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineOtpStopwatchImpl implements ICoroutineOtpStopWatch {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final OtpProvider IsEnabledMessage;

    @Inject
    public CoroutineOtpStopwatchImpl(OtpProvider otpProvider) {
        Intrinsics.checkNotNullParameter(otpProvider, "");
        this.IsEnabledMessage = otpProvider;
    }

    public static final /* synthetic */ OtpProvider IsEnabledMessage(CoroutineOtpStopwatchImpl coroutineOtpStopwatchImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpProvider otpProvider = coroutineOtpStopwatchImpl.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return otpProvider;
    }
}
