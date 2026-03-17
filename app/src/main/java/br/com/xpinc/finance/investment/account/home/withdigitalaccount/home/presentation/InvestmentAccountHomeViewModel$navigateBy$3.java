package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeViewModel$navigateBy$3 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void IsEnabledMessage(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(investmentAccountHomeState);
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(investmentAccountHomeState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    InvestmentAccountHomeViewModel$navigateBy$3(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
