package br.com.xpinc.financecomponenents.otp.di;

import android.content.SharedPreferences;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OtpProviderModule_ProvidesOtpProviderFactory implements Factory<OtpProvider> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<OtpGenerator> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final OtpProviderModule IsEnabledMessage;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;
    private final Provider<CustomerCache> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        OtpProvider otpProviderColorUtils = ColorUtils();
        int i4 = Messages_gKt + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpProviderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private OtpProviderModule_ProvidesOtpProviderFactory(OtpProviderModule otpProviderModule, Provider<SelectedEnvironment> provider, Provider<OtpGenerator> provider2, Provider<CustomerCache> provider3, Provider<SharedPreferences> provider4, Provider<IReporter> provider5) {
        this.IsEnabledMessage = otpProviderModule;
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.FlutterError = provider5;
    }

    private OtpProvider ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpProvider otpProviderColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i4 = Messages_gKt + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return otpProviderColorUtils;
    }

    public static OtpProviderModule_ProvidesOtpProviderFactory IsEnabledMessageCompanion(OtpProviderModule otpProviderModule, Provider<SelectedEnvironment> provider, Provider<OtpGenerator> provider2, Provider<CustomerCache> provider3, Provider<SharedPreferences> provider4, Provider<IReporter> provider5) {
        int i = 2 % 2;
        OtpProviderModule_ProvidesOtpProviderFactory otpProviderModule_ProvidesOtpProviderFactory = new OtpProviderModule_ProvidesOtpProviderFactory(otpProviderModule, provider, provider2, provider3, provider4, provider5);
        int i2 = Messages_gKt + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otpProviderModule_ProvidesOtpProviderFactory;
    }

    private static OtpProvider ColorUtils(OtpProviderModule otpProviderModule, SelectedEnvironment selectedEnvironment, OtpGenerator otpGenerator, CustomerCache customerCache, SharedPreferences sharedPreferences, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(otpProviderModule.ColorUtilsCompanion(selectedEnvironment, otpGenerator, customerCache, sharedPreferences, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        OtpProvider otpProvider = (OtpProvider) objIsEnabledMessage;
        int i4 = Messages_gKt + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpProvider;
        }
        obj.hashCode();
        throw null;
    }
}
