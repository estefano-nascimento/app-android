package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankTransferLobbyViewModel$goToOtherOwnershipFlow$2 extends FunctionReferenceImpl implements Function1<NavigateUsing, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ((SingleLiveEvent) this.receiver).setValue(navigateUsing);
            throw null;
        }
        ((SingleLiveEvent) this.receiver).setValue(navigateUsing);
        int i3 = IsEnabledMessageCompanion + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(navigateUsing);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    BankTransferLobbyViewModel$goToOtherOwnershipFlow$2(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
