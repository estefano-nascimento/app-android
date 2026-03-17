package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$shouldShowClipboardBanner$4 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(th);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return unit;
    }

    DigitalAccountHomeViewModel$shouldShowClipboardBanner$4(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
