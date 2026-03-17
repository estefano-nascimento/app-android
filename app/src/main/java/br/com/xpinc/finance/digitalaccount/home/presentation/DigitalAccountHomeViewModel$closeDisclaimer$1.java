package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$closeDisclaimer$1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i3 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountHomeViewModel$closeDisclaimer$1(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
