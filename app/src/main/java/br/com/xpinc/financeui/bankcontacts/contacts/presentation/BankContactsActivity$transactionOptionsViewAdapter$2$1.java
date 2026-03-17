package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsActivity$transactionOptionsViewAdapter$2$1 extends FunctionReferenceImpl implements Function1<LobbyNavigation, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError(LobbyNavigation lobbyNavigation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(lobbyNavigation, "");
            ((BankContactsViewModel) this.receiver).ColorUtils(lobbyNavigation);
            int i3 = 52 / 0;
        } else {
            Intrinsics.checkNotNullParameter(lobbyNavigation, "");
            ((BankContactsViewModel) this.receiver).ColorUtils(lobbyNavigation);
        }
        int i4 = ColorUtils + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(LobbyNavigation lobbyNavigation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(lobbyNavigation);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    BankContactsActivity$transactionOptionsViewAdapter$2$1(Object obj) {
        super(1, obj, BankContactsViewModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;)V", 0);
    }
}
