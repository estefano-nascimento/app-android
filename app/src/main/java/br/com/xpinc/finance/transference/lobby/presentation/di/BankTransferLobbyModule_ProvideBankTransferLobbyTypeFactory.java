package br.com.xpinc.finance.transference.lobby.presentation.di;

import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory implements Factory<Integer> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<BankTransferLobbyActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return numColorUtils;
    }

    private BankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory(Provider<BankTransferLobbyActivity> provider) {
        this.ColorUtils = provider;
    }

    private Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(IsEnabledMessage(this.ColorUtils.get()));
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    public static BankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory IsEnabledMessageCompanion(Provider<BankTransferLobbyActivity> provider) {
        int i = 2 % 2;
        BankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory bankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory = new BankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory(provider);
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyModule_ProvideBankTransferLobbyTypeFactory;
    }

    private static int IsEnabledMessage(BankTransferLobbyActivity bankTransferLobbyActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BankTransferLobbyModule.IsEnabledMessage(bankTransferLobbyActivity);
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }
}
