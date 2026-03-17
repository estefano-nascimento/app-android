package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PaymentLandingPageFlag_Factory implements Factory<PaymentLandingPageFlag> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PaymentLandingPageFlag paymentLandingPageFlagIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 25 / 0;
        }
        return paymentLandingPageFlagIsEnabledMessageCompanion;
    }

    private PaymentLandingPageFlag IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PaymentLandingPageFlag paymentLandingPageFlag = new PaymentLandingPageFlag(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return paymentLandingPageFlag;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
