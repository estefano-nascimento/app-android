package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsActivity$startListeners$3 extends FunctionReferenceImpl implements Function1<LobbyNavigationState, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(LobbyNavigationState lobbyNavigationState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lobbyNavigationState, "");
            BankContactsActivity.ColorUtils((BankContactsActivity) this.receiver, lobbyNavigationState);
            throw null;
        }
        Intrinsics.checkNotNullParameter(lobbyNavigationState, "");
        BankContactsActivity.ColorUtils((BankContactsActivity) this.receiver, lobbyNavigationState);
        int i3 = FlutterError + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(LobbyNavigationState lobbyNavigationState) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(lobbyNavigationState);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    BankContactsActivity$startListeners$3(Object obj) {
        super(1, obj, BankContactsActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/LobbyNavigationState;)V", 0);
    }
}
