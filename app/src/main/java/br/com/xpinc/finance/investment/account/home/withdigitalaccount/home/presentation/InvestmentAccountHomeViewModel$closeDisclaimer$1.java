package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeViewModel$closeDisclaimer$1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
        } else {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    InvestmentAccountHomeViewModel$closeDisclaimer$1(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
