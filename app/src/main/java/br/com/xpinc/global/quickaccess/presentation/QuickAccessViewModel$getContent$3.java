package br.com.xpinc.global.quickaccess.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class QuickAccessViewModel$getContent$3 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        QuickAccessViewModel.ColorUtils((QuickAccessViewModel) this.receiver, th);
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(th);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        int i4 = 4 / 0;
        return Unit.INSTANCE;
    }

    QuickAccessViewModel$getContent$3(Object obj) {
        super(1, obj, QuickAccessViewModel.class, "FlutterError", "FlutterError(Ljava/lang/Throwable;)V", 0);
    }
}
