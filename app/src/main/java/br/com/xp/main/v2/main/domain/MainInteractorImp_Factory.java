package br.com.xp.main.v2.main.domain;

import android.content.SharedPreferences;
import android.content.res.Resources;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProvider;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainInteractorImp_Factory implements Factory<MainInteractorImp> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 1;
    private final Provider<NotificationCache> ColorUtils;
    private final Provider<PrivacySecurityProvider> ColorUtilsCompanion;
    private final Provider<PortfolioProvider> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<CleanUserSession> IsEnabledMessageCompanion;
    private final Provider<FirebaseRemoteConfig> Messages_gKt;
    private final Provider<SelectedFlavor> ToggleMessageCompanion;
    private final Provider<Resources> WakelockPlusApi;
    private final Provider<SharedPreferences> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MainInteractorImp mainInteractorImpIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCodec + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return mainInteractorImpIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private MainInteractorImp_Factory(Provider<CustomerCache> provider, Provider<Resources> provider2, Provider<NotificationCache> provider3, Provider<SharedPreferences> provider4, Provider<FirebaseRemoteConfig> provider5, Provider<PrivacySecurityProvider> provider6, Provider<CleanUserSession> provider7, Provider<SelectedFlavor> provider8, Provider<PortfolioProvider> provider9) {
        this.IsEnabledMessage = provider;
        this.WakelockPlusApi = provider2;
        this.ColorUtils = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.Messages_gKt = provider5;
        this.ColorUtilsCompanion = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.ToggleMessageCompanion = provider8;
        this.FlutterError = provider9;
    }

    private MainInteractorImp IsEnabledMessage() {
        int i = 2 % 2;
        MainInteractorImp mainInteractorImp = new MainInteractorImp(this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return mainInteractorImp;
    }

    public static MainInteractorImp_Factory IsEnabledMessage(Provider<CustomerCache> provider, Provider<Resources> provider2, Provider<NotificationCache> provider3, Provider<SharedPreferences> provider4, Provider<FirebaseRemoteConfig> provider5, Provider<PrivacySecurityProvider> provider6, Provider<CleanUserSession> provider7, Provider<SelectedFlavor> provider8, Provider<PortfolioProvider> provider9) {
        int i = 2 % 2;
        MainInteractorImp_Factory mainInteractorImp_Factory = new MainInteractorImp_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return mainInteractorImp_Factory;
    }
}
