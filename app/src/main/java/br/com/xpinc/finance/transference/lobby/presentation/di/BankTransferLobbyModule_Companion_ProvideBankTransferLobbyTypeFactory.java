package br.com.xpinc.finance.transference.lobby.presentation.di;

import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.finance.transference.lobby.presentation.di.BankTransferLobbyModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BankTransferLobbyModule_Companion_ProvideBankTransferLobbyTypeFactory implements Factory<Integer> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final BankTransferLobbyModule.Companion ColorUtils;
    private final Provider<BankTransferLobbyActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private Integer IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(IsEnabledMessage(this.ColorUtils, this.IsEnabledMessage.get()));
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    private static int IsEnabledMessage(BankTransferLobbyModule.Companion companion, BankTransferLobbyActivity bankTransferLobbyActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = companion.ColorUtils(bankTransferLobbyActivity);
        int i4 = FlutterError + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iColorUtils;
    }
}
