package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class BaseAppModule_ProvidesRiskGeniusConfigFactory implements Factory<XpRiskGeniusConfig> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<Moshi> FlutterError;
    private final Provider<Set<Interceptor>> IsEnabledMessage;
    private final BaseAppModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusConfig xpRiskGeniusConfigFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xpRiskGeniusConfigFlutterError;
    }

    private BaseAppModule_ProvidesRiskGeniusConfigFactory(BaseAppModule baseAppModule, Provider<Set<Interceptor>> provider, Provider<SelectedEnvironment> provider2, Provider<Moshi> provider3) {
        this.IsEnabledMessageCompanion = baseAppModule;
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private XpRiskGeniusConfig FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        }
        FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BaseAppModule_ProvidesRiskGeniusConfigFactory FlutterError(BaseAppModule baseAppModule, Provider<Set<Interceptor>> provider, Provider<SelectedEnvironment> provider2, Provider<Moshi> provider3) {
        int i = 2 % 2;
        BaseAppModule_ProvidesRiskGeniusConfigFactory baseAppModule_ProvidesRiskGeniusConfigFactory = new BaseAppModule_ProvidesRiskGeniusConfigFactory(baseAppModule, provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return baseAppModule_ProvidesRiskGeniusConfigFactory;
    }

    private static XpRiskGeniusConfig FlutterError(BaseAppModule baseAppModule, Set<Interceptor> set, SelectedEnvironment selectedEnvironment, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusConfig xpRiskGeniusConfig = (XpRiskGeniusConfig) Preconditions.IsEnabledMessage(baseAppModule.IsEnabledMessage(set, selectedEnvironment, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return xpRiskGeniusConfig;
        }
        throw null;
    }
}
