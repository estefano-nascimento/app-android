package br.com.xpinc.finance.transference.lobby.domain.analytics;

import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyAnalytics_Factory implements Factory<BankTransferLobbyAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IAnalytics> IsEnabledMessage;
    private final Provider<BankTransferLobbyActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        BankTransferLobbyAnalytics bankTransferLobbyAnalyticsColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return bankTransferLobbyAnalyticsColorUtils;
    }

    private BankTransferLobbyAnalytics_Factory(Provider<IAnalytics> provider, Provider<BankTransferLobbyActivity> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private BankTransferLobbyAnalytics ColorUtils() {
        int i = 2 % 2;
        BankTransferLobbyAnalytics bankTransferLobbyAnalytics = new BankTransferLobbyAnalytics(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyAnalytics;
    }

    public static BankTransferLobbyAnalytics_Factory ColorUtils(Provider<IAnalytics> provider, Provider<BankTransferLobbyActivity> provider2) {
        int i = 2 % 2;
        BankTransferLobbyAnalytics_Factory bankTransferLobbyAnalytics_Factory = new BankTransferLobbyAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return bankTransferLobbyAnalytics_Factory;
        }
        throw null;
    }
}
