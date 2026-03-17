package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeWithoutActivationFragment$shortcutListAdapter$2$1 extends FunctionReferenceImpl implements Function1<ShortcutItem, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(ShortcutItem shortcutItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shortcutItem, "");
        InvestmentAccountHomeWithoutActivationFragment.ColorUtils(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{(InvestmentAccountHomeWithoutActivationFragment) this.receiver, shortcutItem}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 712395230, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -712395222);
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ShortcutItem shortcutItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(shortcutItem);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeWithoutActivationFragment$shortcutListAdapter$2$1(Object obj) {
        super(1, obj, InvestmentAccountHomeWithoutActivationFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)V", 0);
    }
}
