package br.com.xpinc.riskgenius.scheduledterm.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import com.squareup.moshi.JsonAdapter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class GetScheduledTermUseCase_Factory implements Factory<GetScheduledTermUseCase> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<AuthorizeRequestCache> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<JsonAdapter<TextContent>> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;
    private final Provider<SimulateRiskCache> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private GetScheduledTermUseCase_Factory(Provider<JsonAdapter<TextContent>> provider, Provider<RemoteConfig> provider2, Provider<Resources> provider3, Provider<IReporter> provider4, Provider<AuthorizeRequestCache> provider5, Provider<SimulateRiskCache> provider6) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
        this.WakelockPlusApiCompanion = provider6;
    }

    private GetScheduledTermUseCase IsEnabledMessageCompanion() {
        int i = 2 % 2;
        GetScheduledTermUseCase getScheduledTermUseCase = new GetScheduledTermUseCase(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanion.get());
        int i2 = WakelockPlusApi + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return getScheduledTermUseCase;
    }

    public static GetScheduledTermUseCase_Factory FlutterError(Provider<JsonAdapter<TextContent>> provider, Provider<RemoteConfig> provider2, Provider<Resources> provider3, Provider<IReporter> provider4, Provider<AuthorizeRequestCache> provider5, Provider<SimulateRiskCache> provider6) {
        int i = 2 % 2;
        GetScheduledTermUseCase_Factory getScheduledTermUseCase_Factory = new GetScheduledTermUseCase_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return getScheduledTermUseCase_Factory;
    }
}
