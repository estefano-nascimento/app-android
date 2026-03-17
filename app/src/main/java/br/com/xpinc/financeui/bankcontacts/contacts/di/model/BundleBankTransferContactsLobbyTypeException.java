package br.com.xpinc.financeui.bankcontacts.contacts.di.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/di/model/BundleBankTransferContactsLobbyTypeException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BundleBankTransferContactsLobbyTypeException extends Exception {
    private static int ColorUtils = 0;
    public static final BundleBankTransferContactsLobbyTypeException INSTANCE = new BundleBankTransferContactsLobbyTypeException();
    private static int IsEnabledMessageCompanion = 1;

    private BundleBankTransferContactsLobbyTypeException() {
        super("You shall not pass! Dagger cannot resolve this kind of object.");
    }

    static {
        int i = ColorUtils + 41;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
