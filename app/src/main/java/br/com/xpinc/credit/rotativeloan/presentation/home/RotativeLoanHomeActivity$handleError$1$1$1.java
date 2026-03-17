package br.com.xpinc.credit.rotativeloan.presentation.home;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanHomeActivity$handleError$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeViewModel.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{(RotativeLoanHomeViewModel) this.receiver}, ErrorTypeConstructor.ColorUtils(), 1105962456, -1105962455, ErrorTypeConstructor.ColorUtils());
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    RotativeLoanHomeActivity$handleError$1$1$1(Object obj) {
        super(0, obj, RotativeLoanHomeViewModel.class, "fetchContent", "fetchContent()V", 0);
    }
}
