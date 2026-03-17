package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankTransferLobbyViewModel$goToBetweenMyXpAccountsFlow$2 extends FunctionReferenceImpl implements Function1<NavigateUsing, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final void FlutterError(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(navigateUsing);
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(navigateUsing);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    BankTransferLobbyViewModel$goToBetweenMyXpAccountsFlow$2(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
