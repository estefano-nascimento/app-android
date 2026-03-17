package br.com.xpinc.stock.commons.otpprovider.domain;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class OtpProviderInteractorImpl_Factory implements Factory<OtpProviderInteractorImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<OtpGenerator> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderInteractorImpl otpProviderInteractorImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return otpProviderInteractorImplColorUtils;
        }
        throw null;
    }

    private OtpProviderInteractorImpl ColorUtils() {
        int i = 2 % 2;
        OtpProviderInteractorImpl otpProviderInteractorImpl = new OtpProviderInteractorImpl(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return otpProviderInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
