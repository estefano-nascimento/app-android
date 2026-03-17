package br.com.xpinc.finance.transference.lobby.domain.interactor;

import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyInteractor_Factory implements Factory<BankTransferLobbyInteractor> {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Integer> ColorUtilsCompanion;
    private final Provider<IBetweenMyAccountsFeatureToggle> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankTransferLobbyInteractor bankTransferLobbyInteractorFlutterError = FlutterError();
        int i4 = FlutterError + 43;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bankTransferLobbyInteractorFlutterError;
    }

    private BankTransferLobbyInteractor_Factory(Provider<IBetweenMyAccountsFeatureToggle> provider, Provider<Integer> provider2, Provider<String> provider3, Provider<CustomerCache> provider4) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private BankTransferLobbyInteractor FlutterError() {
        int i = 2 % 2;
        BankTransferLobbyInteractor bankTransferLobbyInteractor = new BankTransferLobbyInteractor(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get().intValue(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bankTransferLobbyInteractor;
        }
        throw null;
    }

    public static BankTransferLobbyInteractor_Factory ColorUtils(Provider<IBetweenMyAccountsFeatureToggle> provider, Provider<Integer> provider2, Provider<String> provider3, Provider<CustomerCache> provider4) {
        int i = 2 % 2;
        BankTransferLobbyInteractor_Factory bankTransferLobbyInteractor_Factory = new BankTransferLobbyInteractor_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApiCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyInteractor_Factory;
    }
}
