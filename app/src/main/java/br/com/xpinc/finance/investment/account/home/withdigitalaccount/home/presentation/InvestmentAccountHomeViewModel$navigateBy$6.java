package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeViewModel$navigateBy$6 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((SingleLiveEvent) this.receiver).setValue(investmentAccountHomeState);
            obj.hashCode();
            throw null;
        }
        ((SingleLiveEvent) this.receiver).setValue(investmentAccountHomeState);
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(investmentAccountHomeState);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    InvestmentAccountHomeViewModel$navigateBy$6(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
