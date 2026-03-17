package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model.StepSelectTransferenceBankNavigation;
import br.com.xpinc.mobile.commons.mvp.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankFragment$setupObservers$1 extends FunctionReferenceImpl implements Function1<StepSelectTransferenceBankNavigation, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(StepSelectTransferenceBankNavigation stepSelectTransferenceBankNavigation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankNavigation, "");
        StepSelectTransferenceBankFragment.IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1205137785, R.id.ColorUtils(), -1205137783, new Object[]{(StepSelectTransferenceBankFragment) this.receiver, stepSelectTransferenceBankNavigation}, R.id.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(StepSelectTransferenceBankNavigation stepSelectTransferenceBankNavigation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stepSelectTransferenceBankNavigation);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepSelectTransferenceBankFragment$setupObservers$1(Object obj) {
        super(1, obj, StepSelectTransferenceBankFragment.class, "onNavigate", "onNavigate(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;)V", 0);
    }
}
