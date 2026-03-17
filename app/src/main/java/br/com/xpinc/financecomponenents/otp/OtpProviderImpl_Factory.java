package br.com.xpinc.financecomponenents.otp;

import android.content.SharedPreferences;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpProviderImpl_Factory implements Factory<OtpProviderImpl> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<SharedPreferences> FlutterError;
    private final Provider<OtpGenerator> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderImpl otpProviderImplColorUtils = ColorUtils();
        int i4 = ToggleMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return otpProviderImplColorUtils;
    }

    private OtpProviderImpl ColorUtils() {
        int i = 2 % 2;
        OtpProviderImpl otpProviderImpl = new OtpProviderImpl(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return otpProviderImpl;
        }
        throw null;
    }
}
