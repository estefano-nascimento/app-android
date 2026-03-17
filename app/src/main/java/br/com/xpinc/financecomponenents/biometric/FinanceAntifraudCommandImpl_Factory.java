package br.com.xpinc.financecomponenents.biometric;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.finance.logger.IFinanceUILogger;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FinanceAntifraudCommandImpl_Factory implements Factory<FinanceAntifraudCommandImpl> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<UserSessionManager> ColorUtilsCompanion;
    private final Provider<AntifraudSDK> FlutterError;
    private final Provider<IFinanceUILogger> IsEnabledMessage;
    private final Provider<AppCompatActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceAntifraudCommandImpl_Factory(Provider<AppCompatActivity> provider, Provider<UserSessionManager> provider2, Provider<AntifraudSDK> provider3, Provider<IFinanceUILogger> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
    }

    private FinanceAntifraudCommandImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FinanceAntifraudCommandImpl financeAntifraudCommandImpl = new FinanceAntifraudCommandImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return financeAntifraudCommandImpl;
    }

    public static FinanceAntifraudCommandImpl_Factory FlutterError(Provider<AppCompatActivity> provider, Provider<UserSessionManager> provider2, Provider<AntifraudSDK> provider3, Provider<IFinanceUILogger> provider4) {
        int i = 2 % 2;
        FinanceAntifraudCommandImpl_Factory financeAntifraudCommandImpl_Factory = new FinanceAntifraudCommandImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return financeAntifraudCommandImpl_Factory;
        }
        throw null;
    }
}
