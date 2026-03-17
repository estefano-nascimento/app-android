package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$buildUI$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i3 = ColorUtils + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(th);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueViewModel$buildUI$2(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
