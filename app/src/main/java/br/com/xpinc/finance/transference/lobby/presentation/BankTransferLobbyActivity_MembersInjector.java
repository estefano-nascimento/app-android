package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyActivity_MembersInjector implements MembersInjector<BankTransferLobbyActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static void FlutterError(BankTransferLobbyActivity bankTransferLobbyActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        bankTransferLobbyActivity.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
    }
}
