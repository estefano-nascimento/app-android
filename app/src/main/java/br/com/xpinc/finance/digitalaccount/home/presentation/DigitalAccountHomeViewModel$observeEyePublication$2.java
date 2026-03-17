package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$observeEyePublication$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(th);
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 81 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = ColorUtils + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountHomeViewModel$observeEyePublication$2(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
