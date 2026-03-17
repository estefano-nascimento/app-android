package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            int i3 = 27 / 0;
        } else {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
        }
        int i4 = ColorUtils + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(th);
        if (i3 != 0) {
            unit = Unit.INSTANCE;
            int i4 = 1 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = IsEnabledMessageCompanion + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return unit;
    }

    DigitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
