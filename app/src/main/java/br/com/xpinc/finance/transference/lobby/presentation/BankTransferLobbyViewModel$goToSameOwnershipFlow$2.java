package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankTransferLobbyViewModel$goToSameOwnershipFlow$2 extends FunctionReferenceImpl implements Function1<NavigateUsing, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) this.receiver;
        if (i3 == 0) {
            singleLiveEvent.setValue(navigateUsing);
            return;
        }
        singleLiveEvent.setValue(navigateUsing);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavigateUsing navigateUsing) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(navigateUsing);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    BankTransferLobbyViewModel$goToSameOwnershipFlow$2(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
