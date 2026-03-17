package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import com.google.android.gms.internal.gtm.zzqq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$8 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.ToggleEye, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void IsEnabledMessage(InvestmentAccountHomeState.UI.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(toggleEye, "");
            InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{(InvestmentAccountHomeActivity) this.receiver, toggleEye}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 816464504, -816464492, zzqq.ColorUtilsCompanion());
            throw null;
        }
        Intrinsics.checkNotNullParameter(toggleEye, "");
        InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{(InvestmentAccountHomeActivity) this.receiver, toggleEye}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 816464504, -816464492, zzqq.ColorUtilsCompanion());
        int i3 = ColorUtilsCompanion + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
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

    InvestmentAccountHomeActivity$setupObservers$1$8(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "onToggleEye", "onToggleEye(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;)V", 0);
    }
}
