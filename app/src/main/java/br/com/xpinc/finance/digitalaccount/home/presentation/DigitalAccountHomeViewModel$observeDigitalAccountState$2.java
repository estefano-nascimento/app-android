package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$observeDigitalAccountState$2 extends FunctionReferenceImpl implements Function1<DigitalAccountState, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtilsCompanion(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountState, "");
        DigitalAccountHomeViewModel.ColorUtils((DigitalAccountHomeViewModel) this.receiver, digitalAccountState);
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(digitalAccountState);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeViewModel$observeDigitalAccountState$2(Object obj) {
        super(1, obj, DigitalAccountHomeViewModel.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;)V", 0);
    }
}
