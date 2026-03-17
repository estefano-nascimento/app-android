package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(th);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = FlutterError + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    DigitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
