package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$12 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            InvestmentAccountHomeActivity.IsEnabledMessage((InvestmentAccountHomeActivity) this.receiver, str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            InvestmentAccountHomeActivity.IsEnabledMessage((InvestmentAccountHomeActivity) this.receiver, str);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(str);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$12(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "ColorUtils", "ColorUtils(Ljava/lang/String;)V", 0);
    }
}
