package br.com.xpinc.finance.transference.lobby.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyUIModel_Factory implements Factory<BankTransferLobbyUIModel> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IRunningAppStrategy> ColorUtils;
    private final Provider<Integer> ColorUtilsCompanion;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankTransferLobbyUIModel bankTransferLobbyUIModelIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return bankTransferLobbyUIModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BankTransferLobbyUIModel_Factory(Provider<Integer> provider, Provider<IRunningAppStrategy> provider2, Provider<Resources> provider3) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private BankTransferLobbyUIModel IsEnabledMessage() {
        int i = 2 % 2;
        BankTransferLobbyUIModel bankTransferLobbyUIModel = new BankTransferLobbyUIModel(this.ColorUtilsCompanion.get().intValue(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyUIModel;
    }

    public static BankTransferLobbyUIModel_Factory IsEnabledMessage(Provider<Integer> provider, Provider<IRunningAppStrategy> provider2, Provider<Resources> provider3) {
        int i = 2 % 2;
        BankTransferLobbyUIModel_Factory bankTransferLobbyUIModel_Factory = new BankTransferLobbyUIModel_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyUIModel_Factory;
    }
}
