package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeViewModel$observeEyeToggleChanges$2 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.ToggleEye, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(InvestmentAccountHomeState.UI.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((SingleLiveEvent) this.receiver).setValue(toggleEye);
            obj.hashCode();
            throw null;
        }
        ((SingleLiveEvent) this.receiver).setValue(toggleEye);
        int i3 = ColorUtils + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(toggleEye);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeViewModel$observeEyeToggleChanges$2(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
