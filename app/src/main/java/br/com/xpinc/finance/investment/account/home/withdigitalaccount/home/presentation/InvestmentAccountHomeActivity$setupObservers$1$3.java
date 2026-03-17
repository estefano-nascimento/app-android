package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import com.google.android.gms.internal.gtm.zzqq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{(InvestmentAccountHomeActivity) this.receiver, str}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 1842756599, -1842756597, zzqq.ColorUtilsCompanion());
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    InvestmentAccountHomeActivity$setupObservers$1$3(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "FlutterError", "FlutterError(Ljava/lang/String;)V", 0);
    }
}
