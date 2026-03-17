package br.com.xpinc.mobile.commons.flutter.initialization;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FlutterLifecycleObserver$onDestroyApp$1$1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        invoke2(th);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX INFO: renamed from: invoke */
    public final void invoke2(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        ((IReporter) this.receiver).FlutterError(th);
        int i3 = FlutterError + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    FlutterLifecycleObserver$onDestroyApp$1$1(Object obj) {
        super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
    }
}
